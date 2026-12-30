package com.charbel.jesusforme.data;

import android.content.Context;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class ContentRepository {

    private static Map<Integer, Entry> entries;

    private ContentRepository() {
    }

    public static Entry load(Context context, int code) {
        Entry entry = getEntries(context).get(code);
        if (entry == null) {
            throw new IllegalArgumentException("No content found for code " + code);
        }
        return entry;
    }

    private static synchronized Map<Integer, Entry> getEntries(Context context) {
        if (entries != null) {
            return entries;
        }

        Context appContext = context.getApplicationContext();
        String[] files;
        try {
            files = appContext.getAssets().list("content");
        } catch (IOException e) {
            throw new IllegalStateException("Unable to list content assets", e);
        }

        Map<Integer, Entry> loadedEntries = new HashMap<>();
        for (String file : files) {
            if (!file.endsWith(".json")) {
                continue;
            }
            StringBuilder json = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    appContext.getAssets().open("content/" + file),
                    StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    json.append(line);
                }
            } catch (IOException e) {
                throw new IllegalStateException("Unable to read content/" + file, e);
            }

            try {
                JSONObject root = new JSONObject(json.toString());
                Iterator<String> codes = root.keys();
                while (codes.hasNext()) {
                    String code = codes.next();
                    int id = Integer.parseInt(code);
                    if (loadedEntries.containsKey(id)) {
                        throw new IllegalStateException(
                                "Duplicate content code " + id + " in content/" + file);
                    }
                    JSONObject item = root.getJSONObject(code);
                    loadedEntries.put(
                            id,
                            new Entry(item.getString("title"), item.getString("body")));
                }
            } catch (JSONException | NumberFormatException e) {
                throw new IllegalStateException("Invalid content/" + file, e);
            }
        }

        if (loadedEntries.isEmpty()) {
            throw new IllegalStateException("No JSON files found in assets/content");
        }
        entries = Collections.unmodifiableMap(loadedEntries);
        return entries;
    }

    public static final class Entry {
        private final String title;
        private final String body;

        private Entry(String title, String body) {
            this.title = title;
            this.body = body;
        }

        public String getTitle() {
            return title;
        }

        public String getData() {
            return body;
        }
    }
}

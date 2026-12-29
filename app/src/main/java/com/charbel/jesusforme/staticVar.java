package com.charbel.jesusforme;

import android.content.Context;

import com.charbel.jesusforme.data.ContentRepository;

public class staticVar {

    public static int code = 0;
    public static boolean cameFromList = false;
    public static String cameFromListTitle = "";
    public static int cameFromListcode = 1;

    private static int groupNumber = -1;

    public static ContentRepository.Entry getContent(Context context) {
        return ContentRepository.load(context, code);
    }

    public static void setGroupNumber(int code) {
        groupNumber = code;
    }

    public static int getGroupNumber() {
        return groupNumber;
    }
}


package com.charbel.jesusforme.data;

public class DesignTools {

    static String CollorPart1 = "#800000"; // Maron
    static String CollorPart2 = "blue";
    static String CollorPart3 = "#006600"; //green

    public static String Split1(String rec) { // Blue
        String cleaned = rec.replace("&nbsp;", " ").replace('\u00A0', ' ');

        // Split on en dash or hyphen, ignoring surrounding spaces
        String[] parts = cleaned.split("\\s*[\\u2013-]\\s*");

        if (parts.length < 2) {
            return "<font color=\"" + CollorPart1 + "\">" + rec + " </font><br />\r\n";
        }
        return "<font color=\"" + CollorPart1 + "\">" + parts[0].trim() + " </font>&nbsp; – &nbsp;<font color=\"" + CollorPart2 + "\"> " + parts[1].trim() + "</font><br />\r\n";

    }

    public static String Split2(String rec) { // Green
          String cleaned = rec.replace("&nbsp;", " ").replace('\u00A0', ' ');

        // Split on en dash or hyphen, ignoring surrounding spaces
        String[] parts = cleaned.split("\\s*[\\u2013-]\\s*");

        if (parts.length < 2) {
            return "<font color=\"" + CollorPart1 + "\">" + rec + " </font><br />\r\n";
        }
        return "<font color=\"" + CollorPart1 + "\">" + parts[0].trim() + " </font>&nbsp; – <font color=\"" + CollorPart3 + "\"> " + parts[1].trim() + "</font><br />\r\n";

    }
}

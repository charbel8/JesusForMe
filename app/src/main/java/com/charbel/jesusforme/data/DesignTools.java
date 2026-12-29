
package com.charbel.jesusforme.data;

public class DesignTools {
    
   static String CollorPart1="#800000";
   static String CollorPart2="blue";
   static String CollorPart3="green";
    
      public static String Split1(String rec) {
        String[] record = rec.split(rec, '–');

        if (record.length < 2) {
            return rec;
        }
        return "<font color=\""+CollorPart1+"\">" + record[0] + " </font>&nbsp; – <font color=\""+CollorPart2+"\"> " + record[1] + "</font><br />";

    }
    
    
     public static String Split2(String rec) {
        String[] record = rec.split(rec, '-');

        if (record.length < 2) {
            return rec;
        }
        return "<font color=\""+CollorPart1+"\">" + record[0] + " </font>&nbsp; – <font color=\""+CollorPart3+"\"> " + record[1] + "</font><br />";

    }
}

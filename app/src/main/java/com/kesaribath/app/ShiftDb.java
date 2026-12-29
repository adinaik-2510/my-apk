package com.kesaribath.app;

import android.content.*;
import android.database.*;
import android.database.sqlite.*;
import java.util.*;

public class ShiftDb extends SQLiteOpenHelper {
    public static final String[] LEAVES = {"Casual Leave", "Sick Leave", "Planned Leave", "LOP"};
    public ShiftDb(Context c) { super(c, "kesaribath.db", null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE days(day TEXT PRIMARY KEY, morning INTEGER NOT NULL DEFAULT 0, afternoon INTEGER NOT NULL DEFAULT 0, night INTEGER NOT NULL DEFAULT 0, leave_type TEXT)");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldV,int newV) {}
    public Day get(String date) {
        Day d = new Day(); d.date=date;
        try(Cursor c=getReadableDatabase().rawQuery("SELECT morning,afternoon,night,leave_type FROM days WHERE day=?",new String[]{date})) {
            if(c.moveToFirst()){ d.morning=c.getInt(0)==1; d.afternoon=c.getInt(1)==1; d.night=c.getInt(2)==1; d.leave=c.isNull(3)?null:c.getString(3); }
        }
        return d;
    }
    public void save(Day d) {
        ContentValues v=new ContentValues(); v.put("day",d.date); v.put("morning",d.morning?1:0); v.put("afternoon",d.afternoon?1:0); v.put("night",d.night?1:0);
        if(d.leave==null) v.putNull("leave_type"); else v.put("leave_type",d.leave);
        getWritableDatabase().insertWithOnConflict("days",null,v,SQLiteDatabase.CONFLICT_REPLACE);
    }

    public java.util.List<Day> monthDays(String month) {
        java.util.List<Day> out=new java.util.ArrayList<>();
        try(Cursor c=getReadableDatabase().rawQuery("SELECT day,morning,afternoon,night,leave_type FROM days WHERE substr(day,1,7)=? ORDER BY day",new String[]{month})) {
            while(c.moveToNext()){ Day d=new Day(); d.date=c.getString(0); d.morning=c.getInt(1)==1; d.afternoon=c.getInt(2)==1; d.night=c.getInt(3)==1; d.leave=c.isNull(4)?null:c.getString(4); out.add(d); }
        } return out;
    }
    public int monthHours(String month) {
        int total=0;
        try(Cursor c=getReadableDatabase().rawQuery("SELECT morning,afternoon,night FROM days WHERE substr(day,1,7)=?",new String[]{month})) {
            while(c.moveToNext()) total += (c.getInt(0)*6)+(c.getInt(1)*6)+(c.getInt(2)*12);
        }
        return total;
    }
    public int monthShiftHours(String month,int shift) {
        String column=shift==0?"morning":(shift==1?"afternoon":"night");int multiplier=shift==2?12:6;
        try(Cursor c=getReadableDatabase().rawQuery("SELECT COALESCE(SUM("+column+"),0) FROM days WHERE substr(day,1,7)=?",new String[]{month})) { return c.moveToFirst()?c.getInt(0)*multiplier:0; }
    }
    public int monthShiftCount(String month) {
        int n=0;
        try(Cursor c=getReadableDatabase().rawQuery("SELECT morning+afternoon+night FROM days WHERE substr(day,1,7)=?",new String[]{month})) { while(c.moveToNext()) n+=c.getInt(0); }
        return n;
    }
    public int leaveCount(String month,String leave) {
        try(Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM days WHERE substr(day,1,7)=? AND leave_type=?",new String[]{month,leave})) { return c.moveToFirst()?c.getInt(0):0; }
    }
    public static class Day { String date; boolean morning,afternoon,night; String leave; int hours(){return (morning?6:0)+(afternoon?6:0)+(night?12:0);} }
}

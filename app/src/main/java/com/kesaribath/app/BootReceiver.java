package com.kesaribath.app;
import android.content.*;
public class BootReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){ if(Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())) { android.content.SharedPreferences p=c.getSharedPreferences("prefs",0); ReminderReceiver.schedule(c,p.getInt("hour",20),p.getInt("minute",0)); } }
}

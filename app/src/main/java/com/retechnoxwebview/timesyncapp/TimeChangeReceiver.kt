package com.retechnoxwebview.timesyncapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class TimeChangeReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        Log.d("TimeChangeReceiver", "System time/timezone changed or device rebooted")

        // Retrieve the user-selected time from SharedPreferences
        val prefs = context.getSharedPreferences("sync_prefs", Context.MODE_PRIVATE)
        val time = prefs.getString("last_saved_time", null)

        if (time != null) {
            val parts = time.split(":")
            val hour = parts[0].toInt()
            val minute = parts[1].toInt()

            // Re-schedule the sync using last saved time
            SyncScheduler.scheduleSync(context.applicationContext, hour, minute)
            Log.d("TimeChangeReceiver", "Re-scheduled sync for $hour:$minute")
        } else {
            Log.d("TimeChangeReceiver", "No saved sync time found — skipping reschedule")
        }
    }
}
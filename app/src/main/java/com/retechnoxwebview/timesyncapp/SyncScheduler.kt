package com.retechnoxwebview.timesyncapp

import android.content.Context
import androidx.work.*
import java.util.*
import java.util.concurrent.TimeUnit

object SyncScheduler {

    fun scheduleSync(context: Context, hour: Int, minute: Int) {
        val delay = calculateDelay(hour, minute)

        val workRequest = OneTimeWorkRequestBuilder<DailySyncWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .addTag("one_time_sync")
            .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork("one_time_sync", ExistingWorkPolicy.REPLACE, workRequest)
    }

    // Calculate time difference between now and target time
    private fun calculateDelay(hour: Int, minute: Int): Long {
        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return target.timeInMillis - now.timeInMillis
    }
}
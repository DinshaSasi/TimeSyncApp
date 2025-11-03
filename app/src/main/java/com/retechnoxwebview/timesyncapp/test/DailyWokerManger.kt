package com.retechnoxwebview.timesyncapp.test

import android.content.Context
import android.content.ContextParams
import android.widget.Toast
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date

class DailyWokerManger(private val context:Context,
    paramsParams: WorkerParameters):CoroutineWorker(context,paramsParams) {
    override suspend fun doWork(): Result = withContext(Dispatchers.IO){
        try{
            val pref = context.getSharedPreferences("",Context.MODE_PRIVATE)
            val time = pref.getString("",null);
            val now = SimpleDateFormat.getInstance().format(Date());

            if (time != null && time == now){
                val message= "Time synced at $now"

                pref.edit().putString("status",message);

                withContext(Dispatchers.Main){
                    Toast.makeText(context,message,Toast.LENGTH_SHORT).show()
                }
            }
            Result.success()
        }catch (e:Exception){
            Result.failure()
        }
    }
}
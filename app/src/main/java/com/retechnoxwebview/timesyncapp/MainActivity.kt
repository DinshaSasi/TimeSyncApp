package com.retechnoxwebview.timesyncapp

import android.app.TimePickerDialog
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.retechnoxwebview.timesyncapp.adapter.SyncTimeAdapter
import com.retechnoxwebview.timesyncapp.data.AppDatabase
import com.retechnoxwebview.timesyncapp.data.SyncTime
import com.retechnoxwebview.timesyncapp.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar

class MainActivity : AppCompatActivity() , SharedPreferences.OnSharedPreferenceChangeListener{

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: SyncTimeAdapter
    private val dao by lazy { AppDatabase.getDatabase(this).syncTimeDao() }
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = SyncTimeAdapter(emptyList())
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.btnPickTime.setOnClickListener { pickTime() }

        prefs = getSharedPreferences("sync_prefs", MODE_PRIVATE)
        prefs.registerOnSharedPreferenceChangeListener(this)

        loadSavedTimes()
        updateSyncStatus()

    }

    private fun pickTime() {
        val cal = Calendar.getInstance()
        TimePickerDialog(this, { _, hour, minute ->
            val timeText = String.format("%02d:%02d", hour, minute)
            val newTime = SyncTime(timeText = timeText)

            lifecycleScope.launch {
                // Save picked time to Room DB
                dao.insert(newTime)
                loadSavedTimes()

                // Save last selected time in SharedPreferences for WorkManager
                prefs.edit().putString("last_saved_time", timeText).apply()
                val status = prefs.getString("last_sync_status","Time Processing at $timeText")
                binding.tvStatus.text = status

                SyncScheduler.scheduleSync(applicationContext, hour, minute)
            }

        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
    }

    private fun loadSavedTimes() {
        lifecycleScope.launch {
            val list = withContext(Dispatchers.IO) { dao.getLast10() }
            adapter.updateData(list)
        }
    }

    private fun updateSyncStatus() {
        val prefs = getSharedPreferences("sync_prefs", MODE_PRIVATE)
        val status = prefs.getString("last_sync_status", "No sync yet")
        binding.tvStatus.text = status

        // Update status every 1 minute
//        binding.root.postDelayed({ updateSyncStatus() }, 60_000)
    }

    override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences?, key: String?) {
        if (key == "last_sync_status") {
            runOnUiThread {
                updateSyncStatus()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        prefs.unregisterOnSharedPreferenceChangeListener(this)
    }
}

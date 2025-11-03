package com.retechnoxwebview.timesyncapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sync_times")
data class SyncTime(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val timeText: String
)
package com.retechnoxwebview.timesyncapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SyncTimeDao {
    @Insert
    suspend fun insert(syncTime: SyncTime)

    @Query("SELECT * FROM sync_times ORDER BY id DESC LIMIT 10")
    suspend fun getLast10(): List<SyncTime>
}
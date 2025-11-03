package com.retechnoxwebview.timesyncapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [SyncTime::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun syncTimeDao(): SyncTimeDao

    companion object {
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sync_db"
                ).build()
            }
            return INSTANCE!!
        }
    }
}
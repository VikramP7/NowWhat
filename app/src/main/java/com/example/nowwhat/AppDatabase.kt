package com.example.nowwhat

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [HourEntry::class, Activity::class, ScheduleEntry::class, Note::class, ZoneChange::class],
    version = 5, exportSchema = true,
    autoMigrations = [AutoMigration(from = 3, to = 4)]
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun hourEntryDao(): HourEntryDao
    abstract fun activityDao(): ActivityDao
    abstract fun scheduleDao(): ScheduleDao
    abstract fun noteDao(): NoteDao
    abstract fun zoneChangeDao(): ZoneChangeDAO
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nowwhat.db"
                ).fallbackToDestructiveMigrationFrom(true, 1, 2)
                    .addMigrations(MIGRATION_4_5)
                    .build().also { INSTANCE = it }
            }
        }
    }
}
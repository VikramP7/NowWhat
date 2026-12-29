package com.example.nowwhat

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_4_5 = object : Migration(4, 5) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // 1. Give every copy of an hour the newest non-empty plan and actual
        db.execSQL("""
            UPDATE hour_entries SET
              plannedActivityId = (SELECT d.plannedActivityId FROM hour_entries d
                WHERE d.timestamp = hour_entries.timestamp AND d.plannedActivityId IS NOT NULL
                ORDER BY d.id DESC LIMIT 1),
              actualActivityId = (SELECT d.actualActivityId FROM hour_entries d
                WHERE d.timestamp = hour_entries.timestamp AND d.actualActivityId IS NOT NULL
                ORDER BY d.id DESC LIMIT 1)
        """)
        // 2. Keep only the highest id for each hour
        db.execSQL("DELETE FROM hour_entries WHERE id NOT IN (SELECT MAX(id) FROM hour_entries GROUP BY timestamp)")


        // 3. Create the unique index
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_hour_entries_timestamp` ON `hour_entries` (`timestamp`)")

        // 4. Create the zone_changes table
        db.execSQL("CREATE TABLE IF NOT EXISTS `zone_changes` (`timestamp` INTEGER NOT NULL, `zoneId` TEXT NOT NULL, PRIMARY KEY(`timestamp`))")
    }
}
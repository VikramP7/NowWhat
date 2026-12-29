package com.example.nowwhat

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ZoneChangeDAO {
    @Insert
    suspend fun insertAll(zoneChanges: List<ZoneChange>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertZoneChange(zoneChange: ZoneChange)

    @Transaction
    suspend fun moveZoneChange(oldTimestamp: Long, updated: ZoneChange) {
        deleteByTimestamp(oldTimestamp)
        upsertZoneChange(updated)
    }

    @Query("SELECT * FROM zone_changes ORDER BY timestamp ASC")
    fun getAll(): Flow<List<ZoneChange>>

    @Query("DELETE FROM zone_changes WHERE timestamp = :timestamp")
    suspend fun deleteByTimestamp(timestamp: Long)

    @Query("DELETE FROM zone_changes")
    suspend fun deleteAll()
}
package com.example.nowwhat

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "zone_changes")
data class ZoneChange(
    @PrimaryKey val timestamp: Long,
    val zoneId: String
)

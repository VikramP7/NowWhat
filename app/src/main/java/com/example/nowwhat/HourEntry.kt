package com.example.nowwhat

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "hour_entries",
    indices = [Index(value = ["timestamp"], unique = true)]
)
data class HourEntry(
    val timestamp: Long,
    val plannedActivityId: Long?, // activity ID
    val actualActivityId: Long?, // activity ID
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
)
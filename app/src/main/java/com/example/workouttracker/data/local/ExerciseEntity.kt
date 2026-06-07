package com.example.workouttracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val exerciseName: String,
    val muscleGroup: String,
    val isCompleted: Boolean,
    val lastCompletedTimestamp: Long? = null,
    val cooldownHours: Int = 48
)

package com.example.contactmanager.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "appointments",
    foreignKeys = [
        ForeignKey(
            entity = ContactEntity::class,
            parentColumns = ["id"],
            childColumns = ["contactId"],
            onDelete = ForeignKey.SET_NULL
        )
    ]
)
data class AppointmentEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val contactId: Int? = null,
    val title: String,
    val description: String? = null,
    val date: String,
    val time: String,
    val location: String? = null,
    val status: String = "Đã lên lịch",
    val type: String? = null,
    val reminderMinutes: Int = 30,
    val createdAt: String,
    val updatedAt: String
)
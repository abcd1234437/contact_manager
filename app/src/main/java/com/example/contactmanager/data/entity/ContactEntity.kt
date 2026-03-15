package com.example.contactmanager.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class ContactEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fullName: String,
    val phonePrimary: String,
    val phoneSecondary: String? = null,
    val email: String? = null,
    val company: String? = null,
    val position: String? = null,
    val address: String? = null,
    val avatarUri: String? = null,
    val tags: String? = null,
    val isFavorite: Boolean = false,
    val createdAt: String,
    val updatedAt: String,
    val lastInteractionAt: String? = null
)
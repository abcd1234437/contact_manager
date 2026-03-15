package com.example.contactmanager.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.contactmanager.data.dao.AppointmentDao
import com.example.contactmanager.data.dao.ContactDao
import com.example.contactmanager.data.dao.InteractionDao
import com.example.contactmanager.data.dao.NoteDao
import com.example.contactmanager.data.entity.AppointmentEntity
import com.example.contactmanager.data.entity.ContactEntity
import com.example.contactmanager.data.entity.InteractionEntity
import com.example.contactmanager.data.entity.NoteEntity

@Database(
    entities = [
        ContactEntity::class,
        AppointmentEntity::class,
        NoteEntity::class,
        InteractionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun contactDao(): ContactDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun noteDao(): NoteDao
    abstract fun interactionDao(): InteractionDao
}
package com.example.contactmanager.data.dao

import androidx.room.*
import com.example.contactmanager.data.entity.ContactEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    @Insert
    suspend fun insertContact(contact: ContactEntity)

    @Update
    suspend fun updateContact(contact: ContactEntity)

    @Delete
    suspend fun deleteContact(contact: ContactEntity)

    @Query("SELECT * FROM contacts ORDER BY fullName ASC")
    fun getAllContacts(): Flow<List<ContactEntity>>

    @Query("SELECT * FROM contacts WHERE isFavorite = 1 ORDER BY fullName ASC")
    fun getFavoriteContacts(): Flow<List<ContactEntity>>

    @Query("""
    SELECT * FROM contacts
    WHERE fullName LIKE '%' || :keyword || '%'
       OR phonePrimary LIKE '%' || :keyword || '%'
       OR phoneSecondary LIKE '%' || :keyword || '%'
       OR email LIKE '%' || :keyword || '%'
    ORDER BY fullName ASC
""")
    fun searchContacts(keyword: String): Flow<List<ContactEntity>>

    @Query("SELECT COUNT(*) FROM contacts")
    suspend fun getContactCount(): Int
}
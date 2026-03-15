package com.example.contactmanager.data.repository

import com.example.contactmanager.data.dao.ContactDao
import com.example.contactmanager.data.entity.ContactEntity
import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {

    fun getAllContacts(): Flow<List<ContactEntity>> {
        return contactDao.getAllContacts()
    }

    suspend fun insertContact(contact: ContactEntity) {
        contactDao.insertContact(contact)
    }

    suspend fun updateContact(contact: ContactEntity) {
        contactDao.updateContact(contact)
    }

    suspend fun deleteContact(contact: ContactEntity) {
        contactDao.deleteContact(contact)
    }

    fun searchContacts(keyword: String): Flow<List<ContactEntity>> {
        return contactDao.searchContacts(keyword)
    }

    suspend fun getContactCount(): Int {
        return contactDao.getContactCount()
    }
}
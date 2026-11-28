package com.example.data

import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {
    val allContacts: Flow<List<ContactEntity>> = contactDao.getAllContacts()

    fun searchContacts(query: String): Flow<List<ContactEntity>> {
        return contactDao.searchContacts(query)
    }

    suspend fun insert(contact: ContactEntity) {
        contactDao.insertContact(contact)
    }

    suspend fun update(contact: ContactEntity) {
        contactDao.updateContact(contact)
    }

    suspend fun delete(id: Int) {
        contactDao.deleteContactById(id)
    }
}

package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ContactEntity
import com.example.data.ContactRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DirectoryViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ContactRepository

    val allContacts: StateFlow<List<ContactEntity>>

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val searchResults: StateFlow<List<ContactEntity>>

    private val _isAdminAuthenticated = MutableStateFlow(false)
    val isAdminAuthenticated: StateFlow<Boolean> = _isAdminAuthenticated.asStateFlow()

    private val _loginError = MutableStateFlow("")
    val loginError: StateFlow<String> = _loginError.asStateFlow()

    init {
        val contactDao = AppDatabase.getDatabase(application).contactDao()
        repository = ContactRepository(contactDao)

        allContacts = repository.allContacts
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

        searchResults = _searchQuery
            .flatMapLatest { query ->
                repository.searchContacts(query)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun loginAdmin(pass: String): Boolean {
        if (pass == "7508") {
            _isAdminAuthenticated.value = true
            _loginError.value = ""
            return true
        } else {
            _loginError.value = "Galat Password! Kripya sahi password (7508) darj karein."
            return false
        }
    }

    fun logoutAdmin() {
        _isAdminAuthenticated.value = false
    }

    fun addContact(name: String, phone: String) {
        viewModelScope.launch {
            repository.insert(ContactEntity(name = name, phone = phone))
        }
    }

    fun updateContact(contact: ContactEntity) {
        viewModelScope.launch {
            repository.update(contact)
        }
    }

    fun deleteContact(id: Int) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}

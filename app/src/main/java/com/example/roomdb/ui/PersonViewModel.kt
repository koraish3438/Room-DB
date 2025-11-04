package com.example.roomdb.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.roomdb.data.PersonModel
import com.example.roomdb.data.PersonDatabase
import com.example.roomdb.data.PersonRepository
import kotlinx.coroutines.launch

class PersonViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PersonRepository
    val allPerson: LiveData<List<PersonModel>>

    init {
        val dao = PersonDatabase.getDatabase(application).personDao()
        repository = PersonRepository(dao)
        allPerson = repository.allPerson
    }

    fun insert(person: PersonModel) = viewModelScope.launch {
        repository.insert(person)
    }

    fun delete(person: PersonModel) = viewModelScope.launch {
        repository.delete(person)
    }

    fun update(person: PersonModel) = viewModelScope.launch {
        repository.update(person)
    }
}

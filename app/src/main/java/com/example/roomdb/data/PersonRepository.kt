package com.example.roomdb.data

class PersonRepository(private val dao: PersonDao) {

    val allPerson = dao.getAllPersons()

    suspend fun insert(person: PersonModel) = dao.insert(person)

    suspend fun delete(person: PersonModel) = dao.delete(person)

    suspend fun update(person: PersonModel) = dao.update(person)
}
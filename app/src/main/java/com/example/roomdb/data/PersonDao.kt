package com.example.roomdb.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface PersonDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(person: PersonModel)

    @Update
    suspend fun update(person: PersonModel)

    @Delete
    suspend fun delete(person: PersonModel)

    @Query("SELECT * FROM person_table ORDER BY id DESC")
    fun getAllPersons(): LiveData<List<PersonModel>>
}

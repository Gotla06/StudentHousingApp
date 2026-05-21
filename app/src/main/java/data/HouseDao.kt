package com.example.studenthousingapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface HouseDao {

    @Insert
    suspend fun insertHouse(house: House)

    @Query("SELECT * FROM houses")
    suspend fun getAllHouses(): List<House>

    @Query("SELECT * FROM houses WHERE price <= :maxPrice")
    suspend fun filterByPrice(maxPrice: Int): List<House>
}
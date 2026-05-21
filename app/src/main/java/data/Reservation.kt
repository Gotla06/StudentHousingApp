package com.example.studenthousingapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservations")

data class Reservation(

    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,

    val houseId:Int,

    val userId:Int,

    val reference:String
)
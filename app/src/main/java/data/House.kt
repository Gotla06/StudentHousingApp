package com.example.studenthousingapp.data

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "houses")
data class House(
    @PrimaryKey(autoGenerate = false)
    var id: String = "",
    var title: String = "",
    var price: Int = 0,
    var location: String = "",
    var type: String = "",
    var amenities: String = "",
    var availability: String = "",
    var deposit: Int = 0,
    var imageUrl: String = "",
    var reserved: Boolean = false,
    var providerId: String = ""
) : Parcelable
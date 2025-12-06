
package com.example.robotshop.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "buyers")
data class Buyer(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val address: String,
    val email: String,
    val phone: String
)

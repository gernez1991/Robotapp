
package com.example.robotshop.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BuyerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(buyer: Buyer): Long

    @Query("SELECT * FROM buyers ORDER BY id DESC")
    fun getAll(): Flow<List<Buyer>>
}

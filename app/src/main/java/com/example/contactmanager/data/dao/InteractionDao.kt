package com.example.contactmanager.data.dao

import androidx.room.*
import com.example.contactmanager.data.entity.InteractionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InteractionDao {

    @Insert
    suspend fun insertInteraction(interaction: InteractionEntity)

    @Query("SELECT * FROM interactions ORDER BY interactionTime DESC")
    fun getAllInteractions(): Flow<List<InteractionEntity>>

    @Query("SELECT COUNT(*) FROM interactions")
    suspend fun getInteractionCount(): Int
}
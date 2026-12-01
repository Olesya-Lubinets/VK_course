package com.example.vk_course.data.local


import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import androidx.room.Dao
import androidx.room.Update

@Dao
interface ApplicationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(Application: ApplicationDTO)

    @Query("SELECT * FROM applications")
    fun getAll(): Flow<List<ApplicationDTO>>

    @Query("SELECT * FROM applications WHERE id = :id")
    fun getByID(id: String): Flow<ApplicationDTO?>

    @Query("SELECT * FROM applications WHERE id = :id")
    suspend fun getByIDOnce(id: String): ApplicationDTO?

    @Query("DELETE FROM applications WHERE id = :appId")
    suspend fun deleteAppById(appId: String)

    @Query("UPDATE applications SET isInWishlist = :isInWishlist WHERE id = :id")
    suspend fun updateWishlistStatus(id: String, isInWishlist: Boolean)

    @Update
    suspend fun update(entity: ApplicationDTO)
}

package com.nallanudi.app.data.db

import androidx.room.*
import com.nallanudi.app.data.model.Term
import kotlinx.coroutines.flow.Flow

@Dao
interface TermDao {

    @Query("SELECT * FROM terms WHERE subject = :subject AND (englishWord LIKE '%' || :query || '%' OR kannadaWord LIKE '%' || :query || '%') ORDER BY englishWord ASC")
    fun searchTermsBySubject(query: String, subject: String): Flow<List<Term>>

    @Query("SELECT * FROM terms WHERE (englishWord LIKE '%' || :query || '%' OR kannadaWord LIKE '%' || :query || '%') ORDER BY englishWord ASC")
    fun searchAllTerms(query: String): Flow<List<Term>>

    @Query("SELECT * FROM terms WHERE isSaved = 1 ORDER BY englishWord ASC")
    fun getSavedTerms(): Flow<List<Term>>

    @Query("SELECT * FROM terms WHERE id = :id")
    suspend fun getTermById(id: Int): Term?

    @Query("SELECT * FROM terms ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomTerm(): Term?

    @Update
    suspend fun updateTerm(term: Term)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(terms: List<Term>)

    @Query("SELECT COUNT(*) FROM terms")
    suspend fun getCount(): Int
}

package com.nallanudi.app.data.repository

import com.nallanudi.app.data.db.TermDao
import com.nallanudi.app.data.model.Term
import kotlinx.coroutines.flow.Flow

class TermRepository(private val termDao: TermDao) {

    fun getSavedTerms(): Flow<List<Term>> = termDao.getSavedTerms()

    fun searchTerms(query: String, subject: String): Flow<List<Term>> {
        return if (subject.equals("ALL", ignoreCase = true)) {
            termDao.searchAllTerms(query)
        } else {
            termDao.searchTermsBySubject(query, subject)
        }
    }

    suspend fun getRandomTerm(): Term? = termDao.getRandomTerm()

    suspend fun toggleSaved(term: Term) {
        termDao.updateTerm(term.copy(isSaved = !term.isSaved))
    }
}

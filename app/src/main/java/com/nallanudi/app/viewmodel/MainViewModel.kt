package com.nallanudi.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nallanudi.app.data.model.Subject
import com.nallanudi.app.data.model.Term
import com.nallanudi.app.data.repository.TermRepository
import com.nallanudi.app.util.TTSManager
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: TermRepository,
    private val ttsManager: TTSManager? = null
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedSubject = MutableStateFlow(Subject.ALL)
    val selectedSubject: StateFlow<Subject> = _selectedSubject

    // 🔥 SAVED TERMS – ALWAYS AVAILABLE
    val savedTerms: StateFlow<List<Term>> = repository.getSavedTerms()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _wordOfDay = MutableStateFlow<Term?>(null)
    val wordOfDay: StateFlow<Term?> = _wordOfDay

    @OptIn(ExperimentalCoroutinesApi::class)
    val searchResults: StateFlow<List<Term>> =
        combine(_searchQuery, _selectedSubject) { query, subject ->
            Pair(query, subject)
        }.flatMapLatest { (query, subject) ->
            repository.searchTerms(query, subject.name)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        refreshWordOfDay()
    }

    fun onSearchQueryChange(q: String) { _searchQuery.value = q }
    fun onSubjectChange(s: Subject) { _selectedSubject.value = s }

    fun refreshWordOfDay() {
        viewModelScope.launch {
            _wordOfDay.value = repository.getRandomTerm()
        }
    }

    fun toggleSaved(term: Term) {
        viewModelScope.launch {
            repository.toggleSaved(term)
        }
    }

    fun speakWord(text: String) {
        ttsManager?.speak(text)
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager?.shutdown()
    }
}

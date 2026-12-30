package com.translia.dictionary.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.translia.dictionary.data.speech.SpeechManager
import com.translia.dictionary.domain.model.CategoryInfo
import com.translia.dictionary.domain.model.DictionaryEntry
import com.translia.dictionary.domain.model.HistoryEntry
import com.translia.dictionary.domain.repository.DictionaryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = true,
    val totalWords: Int = 0,
    val wordOfTheDay: DictionaryEntry? = null,
    val categories: List<CategoryInfo> = emptyList(),
    val recentHistory: List<HistoryEntry> = emptyList(),
    val featuredWords: List<DictionaryEntry> = emptyList(),
    val savedCount: Int = 0
)

class HomeViewModel(
    private val repository: DictionaryRepository,
    private val speechManager: SpeechManager
) : ViewModel() {

    private val _wordOfTheDay = MutableStateFlow<DictionaryEntry?>(null)
    private val _featuredWords = MutableStateFlow<List<DictionaryEntry>>(emptyList())
    private val _isLoading = MutableStateFlow(true)

    val uiState: StateFlow<HomeUiState> = combine(
        repository.totalWordCount,
        repository.categories,
        repository.recentHistory,
        repository.bookmarkedWords,
        combine(_wordOfTheDay, _featuredWords, _isLoading) { wotd, featured, loading ->
            Triple(wotd, featured, loading)
        }
    ) { total, cats, history, bookmarks, local ->
        val (wotd, featured, loading) = local
        val bookmarkedIds = bookmarks.map { it.id }.toSet()
        HomeUiState(
            isLoading = loading,
            totalWords = total,
            wordOfTheDay = wotd?.copy(isBookmarked = bookmarkedIds.contains(wotd.id)),
            categories = cats,
            recentHistory = history.take(6),
            featuredWords = featured.map { it.copy(isBookmarked = bookmarkedIds.contains(it.id)) },
            savedCount = bookmarks.size
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            _wordOfTheDay.value = repository.getWordOfTheDay()
            _featuredWords.value = repository.getFeaturedEntries(6)
            _isLoading.value = false
        }
    }

    fun toggleBookmark(entryId: Int) {
        viewModelScope.launch {
            repository.toggleBookmark(entryId)
        }
    }

    fun speakTamil(entry: DictionaryEntry) {
        speechManager.speakTamil(entry.tamilWord, entry.transliteration)
    }

    companion object {
        fun factory(
            repository: DictionaryRepository,
            speechManager: SpeechManager
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return HomeViewModel(repository, speechManager) as T
            }
        }
    }
}

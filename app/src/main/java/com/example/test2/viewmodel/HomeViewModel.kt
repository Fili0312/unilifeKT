package com.example.test2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test2.data.entity.Category
import com.example.test2.data.entity.Event
import com.example.test2.repository.CategoryRepository
import com.example.test2.repository.EventRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

class HomeViewModel : ViewModel() {

    private val categoryRepo = CategoryRepository()
    private val eventRepo = EventRepository()

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val events: StateFlow<List<Event>> = _events.asStateFlow()

    var dateStart = "2025-01-01"
    var dateEnd = "2025-12-31"
    var selectedCategoryId: String = ""

    init {
        loadCategories()
        loadEvents()
    }

    fun loadCategories() {
        viewModelScope.launch {
            try {
                categoryRepo.setUrl("controllers/categoria/readAll.php")
                val json = categoryRepo.getJson()
                categoryRepo.parseJson(json)
                _categories.value = categoryRepo.getCategories()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadEvents(ds: String = dateStart, de: String = dateEnd, cat: String = selectedCategoryId) {
        viewModelScope.launch {
            try {
                val start = if (ds.isNotEmpty()) ds else LocalDate.now().toString()
                val end = if (de.isNotEmpty()) de else LocalDate.now().toString()

                var url = "controllers/evento/read.php?ds=$start&de=$end"
                if (cat.isNotEmpty()) url += "&cat=$cat"

                eventRepo.setUrl(url)
                val json = eventRepo.getJson()
                eventRepo.parseJson(json)
                _events.value = eventRepo.getEvents()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updateFilter(newCategoryId: String) {
        selectedCategoryId = newCategoryId
        loadEvents()
    }

    fun updateDateRange(start: String, end: String) {
        dateStart = start
        dateEnd = end
        loadEvents()
    }
}

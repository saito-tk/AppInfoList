package com.saitotk.appinfolist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.saitotk.appinfolist.data.AppInfo
import com.saitotk.appinfolist.repository.AppRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppListViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = AppRepository(application)
    
    private val _allApps = MutableStateFlow<List<AppInfo>>(emptyList())
    private val _appList = MutableStateFlow<List<AppInfo>>(emptyList())
    val appList: StateFlow<List<AppInfo>> = _appList
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery
    
    private val _hideSystemApps = MutableStateFlow(false)
    val hideSystemApps: StateFlow<Boolean> = _hideSystemApps
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    init {
        loadApps()
        observeSearchQuery()
    }
    
    private fun observeSearchQuery() {
        viewModelScope.launch {
            _searchQuery.collect { query ->
                filterApps(query)
            }
        }
    }
    
    private fun loadApps() {
        viewModelScope.launch(Dispatchers.IO) {
            _isLoading.value = true
            try {
                val apps = repository.getInstalledApps()
                _allApps.value = apps
                filterApps(_searchQuery.value)
            } catch (e: Exception) {
                _allApps.value = emptyList()
                _appList.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    private fun filterApps(query: String) {
        val filteredApps = if (query.isBlank()) {
            _allApps.value
        } else {
            _allApps.value.filter { app ->
                app.appName.contains(query, ignoreCase = true) ||
                app.packageName.contains(query, ignoreCase = true)
            }
        }
        _appList.value = filteredApps
    }
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    fun clearSearch() {
        _searchQuery.value = ""
    }
    
    fun refreshApps() {
        loadApps()
    }
}
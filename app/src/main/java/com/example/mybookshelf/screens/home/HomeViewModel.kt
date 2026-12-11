package com.example.mybookshelf.screens.home

import android.util.Patterns
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mybookshelf.domain.model.Book
import com.example.mybookshelf.domain.repository.BooksRepository

class HomeViewModel(private val repository: BooksRepository): ViewModel() {
    private val _bookListFull = MutableLiveData<List<Book>>()

    private val _bookList = MutableLiveData<List<Book>>()
    val bookList:LiveData<List<Book>> = _bookList
    init {
        _bookListFull.value = repository.getAllBooks()
        _bookList.value = _bookListFull.value?.let { filterBookList(it, 0) }
    }










}
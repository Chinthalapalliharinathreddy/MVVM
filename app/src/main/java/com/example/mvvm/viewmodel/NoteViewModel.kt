package com.example.mvvm.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.mvvm.model.Note

class NoteViewModel:ViewModel() {
    var title= mutableStateOf("")
    var description=mutableStateOf("")
    var searchText=mutableStateOf("")

    private var noteId=0
    private val notes=mutableStateListOf<Note>()

    fun addNote(){
        if(title.value.isNotBlank()&&description.value.isNotBlank()){
            notes.add(
                Note(
                    id=noteId++,
                    title = title.value,
                    description = description.value
                )
            )
            title.value=""
            description.value=""
        }
    }
    fun deleteNote(note:Note){
        notes.remove(note)
    }

    fun filterNotes():List<Note>{
        return if(searchText.value.isBlank()){
            notes
        }else{
            notes.filter{
                it.title.contains(searchText.value,ignoreCase = true)||
                it.description.contains(searchText.value,ignoreCase = true)
            }
        }
    }
}
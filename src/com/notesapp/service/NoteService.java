package com.notesapp.service;

import com.notesapp.model.Note;
import com.notesapp.exception.NoteAppException;
import java.util.List;

public interface NoteService {
    void loadNotes() throws NoteAppException; // Load at startup
    void saveNotes() throws NoteAppException; // Save at exit

    // These now work on RAM, not File
    void createNote(String title, String content);
    List<Note> getAllNotes();
    void updateNote(int id, String newTitle, String newContent) throws NoteAppException;
    void deleteNote(int id) throws NoteAppException;
}

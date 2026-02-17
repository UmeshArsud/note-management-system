package com.notesapp.service.impl;

import com.notesapp.exception.NoteAppException;
import com.notesapp.model.Note;
import com.notesapp.service.NoteService;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileNoteServiceImpl implements NoteService {

    private static final String FILE_PATH = "notes_db.txt";

    private List<Note> notesCache = new ArrayList<>();

    // 1. LOAD FROM FILE (Called once at startup)
    @Override
    public void loadNotes() throws NoteAppException {
        File file = new File(FILE_PATH);
        if (!file.exists()) return; // Nothing to load

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Formatting: ID|Title|Content|Date
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    notesCache.add(new Note(id, parts[1], parts[2], parts[3]));
                }
            }
            System.out.println("Data loaded into memory successfully.");
        } catch (IOException e) {
            throw new NoteAppException("Failed to load data.", e);
        }
    }

    // 2. SAVE TO FILE (Called once at exit)
    @Override
    public void saveNotes() throws NoteAppException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Note note : notesCache) {
                writer.write(note.toFileString());
                writer.newLine();
            }
            System.out.println("Data persisted to file successfully.");
        } catch (IOException e) {
            throw new NoteAppException("Failed to save data.", e);
        }
    }


    @Override
    public void createNote(String title, String content) {
        int id = (int) (System.currentTimeMillis() % 100000);
        Note note = new Note(id, title, content);
        notesCache.add(note); // Only adding to List, not File yet
    }

    @Override
    public List<Note> getAllNotes() {
        return notesCache; // Just return the list! No file reading.
    }

    @Override
    public void updateNote(int id, String newTitle, String newContent) throws NoteAppException {
        for (Note note : notesCache) {
            if (note.getId() == id) {
                // Modifying the object
                // (In a real app, you might need setters in Note.java)
                // Assuming Note is mutable we replace it:
                int index = notesCache.indexOf(note);
                notesCache.set(index, new Note(id, newTitle, newContent));
                return;
            }
        }
        throw new NoteAppException("Note ID " + id + " not found.");
    }

    @Override
    public void deleteNote(int id) throws NoteAppException {
        boolean removed = notesCache.removeIf(n -> n.getId() == id);
        if (!removed) {
            throw new NoteAppException("Note ID " + id + " not found.");
        }
    }
}
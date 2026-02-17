package com.notesapp;

import com.notesapp.exception.NoteAppException;
import com.notesapp.service.NoteService;
import com.notesapp.service.impl.FileNoteServiceImpl;
import com.notesapp.util.InputUtil;

public class Main {

    private static final NoteService noteService = new FileNoteServiceImpl();

    public static void main(String[] args) {
        // LOAD DATA
        try {
            System.out.println("Initializing... Loading data...");
            noteService.loadNotes();
        } catch (NoteAppException e) {
            System.out.println("Warning: Could not load previous notes. Starting fresh.");
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputUtil.readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> createNote();
                    case 2 -> readNotes();
                    case 3 -> updateNote();
                    case 4 -> deleteNote();
                    case 5 -> {
                        // SAVE DATA ON EXIT
                        System.out.println("Saving changes...");
                        noteService.saveNotes();
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        InputUtil.close();
    }

    private static void printMenu() {
        System.out.println("\n--- NOTES APP ---");
        System.out.println("1. Add Note");
        System.out.println("2. View Notes");
        System.out.println("3. Update Note");
        System.out.println("4. Delete Note");
        System.out.println("5. Save & Exit");
    }

    private static void createNote() {
        String title = InputUtil.readString("Title: ");
        String content = InputUtil.readString("Content: ");
        noteService.createNote(title, content);
        System.out.println("Note added to memory (will save on exit).");
    }

    private static void readNotes() {
        var notes = noteService.getAllNotes();
        if(notes.isEmpty()) System.out.println("Empty.");
        else notes.forEach(System.out::println);
    }

    private static void updateNote() throws NoteAppException {
        int id = InputUtil.readInt("ID to update: ");
        String t = InputUtil.readString("New Title: ");
        String c = InputUtil.readString("New Content: ");
        noteService.updateNote(id, t, c);
        System.out.println("Updated in memory.");
    }

    private static void deleteNote() throws NoteAppException {
        int id = InputUtil.readInt("ID to delete: ");
        noteService.deleteNote(id);
        System.out.println("Deleted from memory.");
    }
}

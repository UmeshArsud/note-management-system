package com.notesapp.exception;

public class NoteAppException extends Exception {

    public NoteAppException(String message) {
        super(message);
    }

    public NoteAppException(String message, Throwable cause) {
        super(message, cause);
    }
}

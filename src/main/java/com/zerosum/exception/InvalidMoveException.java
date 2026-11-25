package com.zerosum.exception;

// Checked, so every caller of Board.drop must decide what an illegal move means (re-ask, or treat as a bug).
public class InvalidMoveException extends Exception {

    public InvalidMoveException(String message) {
        super(message);
    }
}

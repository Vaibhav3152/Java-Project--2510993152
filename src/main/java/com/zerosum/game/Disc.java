package com.zerosum.game;

// The three states of a board cell; X always moves first, so opponent() is how turns alternate.
public enum Disc {
    EMPTY('.'), X('X'), O('O');

    // The character Board.render() prints for this cell.
    private final char symbol;

    Disc(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    // EMPTY has no opponent; returning EMPTY keeps the method simple instead of throwing.
    public Disc opponent() {
        if (this == X) {
            return O;
        }
        if (this == O) {
            return X;
        }
        return EMPTY;
    }
}

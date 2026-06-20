package com.tss.tictactoe;

public class Position {
    private final int row;
    private final int col;
    private Symbol symbol;
    private boolean available;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
        this.symbol = Symbol.EMPTY;
        this.available = true;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean place(Symbol symbol) {
        if (!available || symbol == Symbol.EMPTY) {
            return false;
        }
        this.symbol = symbol;
        this.available = false;
        return true;
    }
}

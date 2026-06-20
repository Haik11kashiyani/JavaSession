package com.tss.tictactoe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class PlayGround {
    private final int rows;
    private final int cols;
    private final List<List<Position>> cells;
    private final List<WinningRule> rules;

    public PlayGround(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            List<Position> rowCells = new ArrayList<>();
            for (int col = 0; col < cols; col++) {
                rowCells.add(new Position(row, col));
            }
            cells.add(rowCells);
        }
        this.rules = Arrays.asList(new RowPattern(), new ColumnPattern(), new DiagonalPattern());
    }

    public Optional<Position> findPosition(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return Optional.empty();
        }
        return Optional.of(cells.get(row).get(col));
    }

    public boolean placeSymbol(int row, int col, Symbol symbol) {
        return findPosition(row, col).map(position -> position.place(symbol)).orElse(false);
    }

    public List<Position> getRowPositions(int row) {
        return new ArrayList<>(cells.get(row));
    }

    public List<Position> getColumnPositions(int col) {
        List<Position> column = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            column.add(cells.get(row).get(col));
        }
        return column;
    }

    public List<Position> getPrimaryDiagonal() {
        List<Position> diagonal = new ArrayList<>();
        for (int index = 0; index < Math.min(rows, cols); index++) {
            diagonal.add(cells.get(index).get(index));
        }
        return diagonal;
    }

    public List<Position> getSecondaryDiagonal() {
        List<Position> diagonal = new ArrayList<>();
        for (int index = 0; index < Math.min(rows, cols); index++) {
            diagonal.add(cells.get(index).get(cols - 1 - index));
        }
        return diagonal;
    }

    public boolean hasWinner(Symbol symbol) {
        for (WinningRule rule : rules) {
            if (rule.isWinner(this, symbol)) {
                return true;
            }
        }
        return false;
    }

    public boolean isFull() {
        for (List<Position> row : cells) {
            for (Position position : row) {
                if (position.isAvailable()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void printBoard() {
        String separator = "---+---+---";
        for (int row = 0; row < rows; row++) {
            StringBuilder builder = new StringBuilder();
            for (int col = 0; col < cols; col++) {
                builder.append(" ").append(cells.get(row).get(col).getSymbol()).append(" ");
                if (col < cols - 1) {
                    builder.append("|");
                }
            }
            System.out.println(builder.toString());
            if (row < rows - 1) {
                System.out.println(separator);
            }
        }
    }
}

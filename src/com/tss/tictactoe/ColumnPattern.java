package com.tss.tictactoe;

import java.util.List;

public class ColumnPattern implements WinningRule {
    @Override
    public boolean isWinner(PlayGround playGround, Symbol symbol) {
        for (int col = 0; col < 3; col++) {
            List<Position> positions = playGround.getColumnPositions(col);
            boolean columnWin = true;
            for (Position position : positions) {
                if (position.getSymbol() != symbol) {
                    columnWin = false;
                    break;
                }
            }
            if (columnWin) {
                return true;
            }
        }
        return false;
    }
}

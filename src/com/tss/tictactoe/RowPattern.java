package com.tss.tictactoe;

import java.util.List;

public class RowPattern implements WinningRule {
    @Override
    public boolean isWinner(PlayGround playGround, Symbol symbol) {
        for (int row = 0; row < 3; row++) {
            List<Position> positions = playGround.getRowPositions(row);
            boolean rowWin = true;
            for (Position position : positions) {
                if (position.getSymbol() != symbol) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) {
                return true;
            }
        }
        return false;
    }
}

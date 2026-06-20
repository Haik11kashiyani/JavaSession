package com.tss.tictactoe;

import java.util.List;

public class DiagonalPattern implements WinningRule {
    @Override
    public boolean isWinner(PlayGround playGround, Symbol symbol) {
        List<Position> primary = playGround.getPrimaryDiagonal();
        boolean primaryWin = true;
        for (Position position : primary) {
            if (position.getSymbol() != symbol) {
                primaryWin = false;
                break;
            }
        }

        if (primaryWin) {
            return true;
        }

        List<Position> secondary = playGround.getSecondaryDiagonal();
        boolean secondaryWin = true;
        for (Position position : secondary) {
            if (position.getSymbol() != symbol) {
                secondaryWin = false;
                break;
            }
        }
        return secondaryWin;
    }
}

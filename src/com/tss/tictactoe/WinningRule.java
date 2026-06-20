package com.tss.tictactoe;

public interface WinningRule {
    boolean isWinner(PlayGround playGround, Symbol symbol);
}

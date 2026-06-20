package com.tss.tictactoe;

import java.util.Optional;

public class Move {
    private final Player player;
    private final int row;
    private final int col;

    public Move(Player player, int row, int col) {
        this.player = player;
        this.row = row;
        this.col = col;
    }

    public boolean execute(PlayGround playGround) {
        Optional<Position> position = playGround.findPosition(row, col);
        return position.map(pos -> pos.place(player.getSymbol())).orElse(false);
    }
}

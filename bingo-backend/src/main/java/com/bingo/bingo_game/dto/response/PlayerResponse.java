package com.bingo.bingo_game.dto.response;

import com.bingo.bingo_game.model.Player;

import java.util.UUID;

public record PlayerResponse (
    UUID playerId,
    String name,
    int wins,
    int score
    ){
    public static PlayerResponse from(Player player){
        return new PlayerResponse(
                player.getPlayerId(),
                player.getName(),
                player.getWins(),
                player.getScore()
        );
    }
}

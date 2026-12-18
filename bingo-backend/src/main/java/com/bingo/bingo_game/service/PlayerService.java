package com.bingo.bingo_game.service;

import com.bingo.bingo_game.model.Player;

import java.util.UUID;

public interface PlayerService {
    public Player createPlayer(String name , String phoneNumber);

    public Player getPlayerById(UUID id);
}

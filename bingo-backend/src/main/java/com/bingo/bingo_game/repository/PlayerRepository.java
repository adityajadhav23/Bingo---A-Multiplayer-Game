package com.bingo.bingo_game.repository;

import com.bingo.bingo_game.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PlayerRepository extends JpaRepository<Player, UUID> {
    boolean existByPhoneNumber(String phoneNumber);
}

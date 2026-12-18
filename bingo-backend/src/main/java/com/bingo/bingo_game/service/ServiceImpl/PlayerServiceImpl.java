package com.bingo.bingo_game.service.ServiceImpl;

import com.bingo.bingo_game.model.Player;
import com.bingo.bingo_game.repository.PlayerRepository;
import com.bingo.bingo_game.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {
    private final PlayerRepository playerRepository;

    public Player createPlayer(String name, String phoneNumber) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name is required");
        }
        if(playerRepository.existByPhoneNumber(phoneNumber)){
            throw new IllegalStateException("User with this phone number already exists");
        }

        return playerRepository.save(new Player(name , phoneNumber));
    }
}

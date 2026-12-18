package com.bingo.bingo_game.service.ServiceImpl;

import com.bingo.bingo_game.model.Player;
import com.bingo.bingo_game.repository.PlayerRepository;
import com.bingo.bingo_game.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {
    private final PlayerRepository playerRepository;

    // create new player
    public Player createPlayer(String name, String phoneNumber) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name is required");
        }
        if(playerRepository.existByPhoneNumber(phoneNumber)){
            throw new IllegalStateException("User with this phone number already exists");
        }

        return playerRepository.save(new Player(name , phoneNumber));
    }

    // get user by id
    public Player getPlayerById(UUID id){
        if(id == null){
            throw new IllegalArgumentException("Cant Search");
        }

        return playerRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No Player Found with ID: " + id));
    }
}

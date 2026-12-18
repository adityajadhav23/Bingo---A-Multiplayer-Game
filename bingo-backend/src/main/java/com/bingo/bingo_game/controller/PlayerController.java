package com.bingo.bingo_game.controller;

import com.bingo.bingo_game.dto.request.CreatePlayerRequest;
import com.bingo.bingo_game.dto.response.PlayerResponse;
import com.bingo.bingo_game.model.Player;
import com.bingo.bingo_game.service.PlayerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequiredArgsConstructor
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerService playerService;

    @PostMapping("/create")
    public ResponseEntity<PlayerResponse> createPlayer(@Valid @RequestBody CreatePlayerRequest request){

        Player player = playerService.createPlayer(request.name(), request.phoneNumber());
        return ResponseEntity.status(HttpStatus.CREATED).body(PlayerResponse.from(player));
    }
}

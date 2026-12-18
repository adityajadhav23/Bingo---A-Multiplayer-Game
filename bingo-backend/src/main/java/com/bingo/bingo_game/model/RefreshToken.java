package com.bingo.bingo_game.model;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class RefreshToken {
    @Id
    private UUID tokenId;
    private String token;
    private UUID playerId;
    //setters
    private LocalDateTime expiryTime;

    public RefreshToken(UUID playerId , String token , LocalDateTime expiryTime){
        this.tokenId = UUID.randomUUID();
        this.playerId = playerId;
        this.token = token;
        this.expiryTime = expiryTime;
    }

    //getters
    public String getToken() {return token;}
    public UUID getTokenId() {return tokenId;}
    public LocalDateTime getExpiryTime() {return expiryTime;}
    public UUID getPlayerId() {return playerId;}

    public void setToken(String token) {this.token = token;}
}

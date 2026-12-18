package com.bingo.bingo_game.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID playerId;

    @Column(nullable = false)
    String name;

    private int wins;
    private int score;
    private String phoneNumber;

    public Player(String name , String phoneNumber){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.score = 0;
        this.wins = 0;
    };
}

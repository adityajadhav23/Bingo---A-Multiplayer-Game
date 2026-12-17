package com.bingo.bingo_game.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Entity
public class Board {
    @Id
    private UUID boardId;
    private UUID playerId;
    private UUID gameId;
    private int[][] numbers = new int[6][6];
    private boolean[][] marked = new boolean[6][6];
    private int linesCompleted;

    public Board(UUID playerId , UUID gameId){
        this.playerId = playerId;
        this.gameId = gameId;
        this.boardId = UUID.randomUUID();
        this.linesCompleted = 0;

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 36; i++) {
            list.add(i);
        }
        Collections.shuffle(list);
        int index = 0;

        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 6; col++) {
                numbers[row][col] = list.get(index);
                index++;
            }
        }
    }

    //getters
    public UUID getBoardId(){return boardId;}
    public UUID getPlayerId(){return playerId;}
    public UUID getGameId() {return gameId;}
    public int[][] getNumbers(){return numbers;}
    public boolean[][] getMarked(){return marked;}
    public int getLinesCompleted(){return linesCompleted;}

}

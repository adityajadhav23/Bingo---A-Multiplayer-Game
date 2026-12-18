package com.bingo.bingo_game.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreatePlayerRequest(
        @NotBlank(message = "Name is Required")
        String name,

        @NotBlank(message = "Phone Number Cant be Blank")
        @Pattern(regexp = "\\d{10}" , message = "Phone Number must be of 10 digits")
        String phoneNumber
){}

package com.example.board.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardDto {
    private Long id;
    @NotBlank(message = "Title required")
    @Size(max = 100, message = "Max 100 chars")
    private String title;
    @NotBlank(message = "Author required")
    @Size(max = 20, message = "Max 20 chars")
    private String author;
    @NotBlank(message = "Password required")
    @Size(min = 4, max = 50)
    private String password;
    @NotBlank(message = "Content required")
    private String content;
    private Integer views;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean deleted;
}

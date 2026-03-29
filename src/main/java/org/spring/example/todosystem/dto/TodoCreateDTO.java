package org.spring.example.todosystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TodoCreateDTO {
    @NotBlank(message = "Title is required")
    private String title;

    private String description;
}
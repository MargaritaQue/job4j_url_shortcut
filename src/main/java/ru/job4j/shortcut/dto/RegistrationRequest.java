package ru.job4j.shortcut.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationRequest {

    @NotBlank(message = "Site must not be empty")
    @Pattern(
            regexp = "^(https?://)?([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$",
            message = "Site must be a valid domain"
    )
    private String site;
}

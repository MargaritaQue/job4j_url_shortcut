package ru.job4j.shortcut.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConvertRequest {

    @NotBlank(message = "Url must not be empty")
    @Pattern(
            regexp = "^(https?://).+",
            message = "Url must start with http:// or https://"
    )
    private String url;
}

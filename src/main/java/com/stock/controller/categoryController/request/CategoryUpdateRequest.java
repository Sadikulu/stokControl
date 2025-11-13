package com.stock.controller.categoryController.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryUpdateRequest {

    @Size(min = 2,max = 80,message = "Your subject '${validatedValue}' must be between {min} and {max} chars long")
    @NotBlank(message = "Please provide the title of the category")
    private String title;

}

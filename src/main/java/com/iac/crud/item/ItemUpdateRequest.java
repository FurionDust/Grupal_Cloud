package com.iac.crud.item;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ItemUpdateRequest {

    @NotBlank
    @Size(max = 120)
    public String name;

    @Size(max = 500)
    public String description;
}

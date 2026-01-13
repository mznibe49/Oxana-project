package com.ecommerce.catalog.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryDTO {
    
    private Long id;
    
    @NotBlank(message = "Le nom de la catégorie est obligatoire")
    private String name;
    
    private String description;
    
    private Long parentCategoryId;

    // Constructeurs
    public CategoryDTO() {
    }

    public CategoryDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getParentCategoryId() {
        return parentCategoryId;
    }

    public void setParentCategoryId(Long parentCategoryId) {
        this.parentCategoryId = parentCategoryId;
    }
}

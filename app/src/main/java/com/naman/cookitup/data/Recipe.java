package com.naman.cookitup.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "recipes")
public class Recipe {
    @PrimaryKey(autoGenerate = true)
    public long id = 0;
    
    public String recipeName;
    public String ingredients;
    
    public Recipe() {}
    
    public Recipe(String recipeName, String ingredients) {
        this.recipeName = recipeName;
        this.ingredients = ingredients;
    }
}


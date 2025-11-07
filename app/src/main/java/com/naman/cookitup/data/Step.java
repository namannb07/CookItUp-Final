package com.naman.cookitup.data;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
    tableName = "steps",
    foreignKeys = @ForeignKey(
        entity = Recipe.class,
        parentColumns = "id",
        childColumns = "recipeId",
        onDelete = ForeignKey.CASCADE
    )
)
public class Step {
    @PrimaryKey(autoGenerate = true)
    public long id = 0;
    
    public long recipeId;
    public int stepNumber;
    public String description;
    public String duration;
    
    public Step() {}
    
    public Step(long recipeId, int stepNumber, String description, String duration) {
        this.recipeId = recipeId;
        this.stepNumber = stepNumber;
        this.description = description;
        this.duration = duration;
    }
}


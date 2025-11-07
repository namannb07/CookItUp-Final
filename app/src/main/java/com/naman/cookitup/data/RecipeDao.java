package com.naman.cookitup.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import kotlinx.coroutines.flow.Flow;
import java.util.List;

@Dao
public interface RecipeDao {
    
    // Recipe operations
    @Query("SELECT * FROM recipes ORDER BY id DESC")
    Flow<List<Recipe>> getAllRecipes();
    
    @Query("SELECT * FROM recipes WHERE id = :id")
    Recipe getRecipeById(long id);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertRecipe(Recipe recipe);
    
    @Query("DELETE FROM recipes WHERE id = :id")
    void deleteRecipe(long id);
    
    // Step operations
    @Query("SELECT * FROM steps WHERE recipeId = :recipeId ORDER BY stepNumber ASC")
    List<Step> getStepsByRecipeId(long recipeId);
    
    @Query("SELECT * FROM steps WHERE recipeId = :recipeId ORDER BY stepNumber ASC")
    Flow<List<Step>> getStepsByRecipeIdFlow(long recipeId);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertStep(Step step);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertSteps(List<Step> steps);
    
    @Query("DELETE FROM steps WHERE recipeId = :recipeId")
    void deleteStepsByRecipeId(long recipeId);
}


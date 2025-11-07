package com.naman.cookitup.repository;

import com.naman.cookitup.data.Recipe;
import com.naman.cookitup.data.RecipeDao;
import com.naman.cookitup.data.Step;
import kotlinx.coroutines.flow.Flow;
import java.util.List;

public class RecipeRepository {
    private RecipeDao recipeDao;
    
    public RecipeRepository(RecipeDao recipeDao) {
        this.recipeDao = recipeDao;
    }
    
    // Recipe operations
    public Flow<List<Recipe>> getAllRecipes() {
        return recipeDao.getAllRecipes();
    }
    
    public Recipe getRecipeById(long id) {
        return recipeDao.getRecipeById(id);
    }
    
    public long insertRecipe(Recipe recipe) {
        return recipeDao.insertRecipe(recipe);
    }
    
    public void deleteRecipe(long id) {
        recipeDao.deleteStepsByRecipeId(id);
        recipeDao.deleteRecipe(id);
    }
    
    // Step operations
    public List<Step> getStepsByRecipeId(long recipeId) {
        return recipeDao.getStepsByRecipeId(recipeId);
    }
    
    public Flow<List<Step>> getStepsByRecipeIdFlow(long recipeId) {
        return recipeDao.getStepsByRecipeIdFlow(recipeId);
    }
    
    public long insertStep(Step step) {
        return recipeDao.insertStep(step);
    }
    
    public void insertSteps(List<Step> steps) {
        recipeDao.insertSteps(steps);
    }
}


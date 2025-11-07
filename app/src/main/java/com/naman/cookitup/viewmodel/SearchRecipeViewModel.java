package com.naman.cookitup.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewModelScope;
import com.naman.cookitup.api.RetrofitClient;
import com.naman.cookitup.data.Recipe;
import com.naman.cookitup.data.Step;
import com.naman.cookitup.data.TheMealDBMeal;
import com.naman.cookitup.data.TheMealDBResponse;
import com.naman.cookitup.repository.RecipeRepository;
import kotlinx.coroutines.launch;
import java.util.ArrayList;
import java.util.List;

public class SearchRecipeViewModel extends ViewModel {
    private RecipeRepository repository;
    private MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    private MutableLiveData<List<TheMealDBMeal>> searchResults = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private MutableLiveData<Boolean> isSaving = new MutableLiveData<>(false);
    private MutableLiveData<Boolean> saveSuccess = new MutableLiveData<>(false);
    
    public SearchRecipeViewModel(RecipeRepository repository) {
        this.repository = repository;
    }
    
    public LiveData<String> getSearchQuery() {
        return searchQuery;
    }
    
    public LiveData<List<TheMealDBMeal>> getSearchResults() {
        return searchResults;
    }
    
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
    
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }
    
    public LiveData<Boolean> getIsSaving() {
        return isSaving;
    }
    
    public LiveData<Boolean> getSaveSuccess() {
        return saveSuccess;
    }
    
    public void updateSearchQuery(String query) {
        searchQuery.setValue(query);
    }
    
    public void searchRecipes() {
        String query = searchQuery.getValue() != null ? searchQuery.getValue().trim() : "";
        if (query.isEmpty()) {
            errorMessage.setValue("Please enter a recipe name to search");
            return;
        }
        
        viewModelScope.launch(() -> {
            isLoading.postValue(true);
            errorMessage.postValue(null);
            saveSuccess.postValue(false);
            
            try {
                retrofit2.Response<TheMealDBResponse> response = 
                    com.naman.cookitup.api.RetrofitClient.INSTANCE.getTheMealDBApiService().searchMeals(query);
                
                if (response.isSuccessful() && response.body() != null) {
                    List<TheMealDBMeal> meals = response.body().meals;
                    if (meals != null && !meals.isEmpty()) {
                        searchResults.postValue(meals);
                    } else {
                        searchResults.postValue(new ArrayList<>());
                        errorMessage.postValue("No recipes found for \"" + query + "\"");
                    }
                } else {
                    searchResults.postValue(new ArrayList<>());
                    errorMessage.postValue("Failed to search recipes. Please try again.");
                }
            } catch (Exception e) {
                searchResults.postValue(new ArrayList<>());
                String error = e.getMessage();
                errorMessage.postValue("Error: " + (error != null ? error : "Unknown error occurred"));
            } finally {
                isLoading.postValue(false);
            }
            return null;
        });
    }
    
    public void saveRecipe(TheMealDBMeal meal) {
        viewModelScope.launch(() -> {
            isSaving.postValue(true);
            errorMessage.postValue(null);
            saveSuccess.postValue(false);
            
            try {
                Recipe recipe = new Recipe(meal.strMeal, meal.getIngredientsList());
                long recipeId = repository.insertRecipe(recipe);
                
                List<String> instructions = meal.getInstructionsAsSteps();
                if (instructions != null && !instructions.isEmpty()) {
                    List<Step> steps = new ArrayList<>();
                    for (int i = 0; i < instructions.size(); i++) {
                        Step step = new Step(recipeId, i + 1, instructions.get(i), "");
                        steps.add(step);
                    }
                    repository.insertSteps(steps);
                }
                
                saveSuccess.postValue(true);
            } catch (Exception e) {
                String error = e.getMessage();
                errorMessage.postValue("Failed to save recipe: " + 
                    (error != null ? error : "Unknown error"));
            } finally {
                isSaving.postValue(false);
            }
            return null;
        });
    }
    
    public void clearError() {
        errorMessage.setValue(null);
    }
    
    public void clearSaveSuccess() {
        saveSuccess.setValue(false);
    }
    
    public void clearSearch() {
        searchQuery.setValue("");
        searchResults.setValue(new ArrayList<>());
        errorMessage.setValue(null);
    }
}


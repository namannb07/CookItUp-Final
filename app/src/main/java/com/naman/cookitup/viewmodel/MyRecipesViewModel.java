package com.naman.cookitup.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewModelScope;
import com.naman.cookitup.data.Recipe;
import com.naman.cookitup.repository.RecipeRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.launch;
import java.util.ArrayList;
import java.util.List;

public class MyRecipesViewModel extends ViewModel {
    private RecipeRepository repository;
    private MutableLiveData<List<Recipe>> allRecipes = new MutableLiveData<>();
    
    public MyRecipesViewModel(RecipeRepository repository) {
        this.repository = repository;
        observeRecipes();
    }
    
    private void observeRecipes() {
        viewModelScope.launch(() -> {
            Flow<List<Recipe>> flow = repository.getAllRecipes();
            flow.collect(new kotlin.jvm.functions.Function1<List<Recipe>, kotlin.Unit>() {
                @Override
                public kotlin.Unit invoke(List<Recipe> recipes) {
                    allRecipes.postValue(recipes);
                    return kotlin.Unit.INSTANCE;
                }
            });
            return null;
        });
    }
    
    public LiveData<List<Recipe>> getAllRecipes() {
        return allRecipes;
    }
    
    public Recipe getRecipeById(long id) {
        return repository.getRecipeById(id);
    }
    
    public void deleteRecipe(long id) {
        viewModelScope.launch(() -> {
            repository.deleteRecipe(id);
            return null;
        });
    }
}


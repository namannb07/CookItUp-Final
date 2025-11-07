package com.naman.cookitup.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewModelScope;
import com.naman.cookitup.data.Recipe;
import com.naman.cookitup.data.Step;
import com.naman.cookitup.repository.RecipeRepository;
import kotlinx.coroutines.launch;
import java.util.ArrayList;
import java.util.List;

public class AddRecipeViewModel extends ViewModel {
    private RecipeRepository repository;
    private MutableLiveData<String> recipeName = new MutableLiveData<>("");
    private MutableLiveData<String> ingredients = new MutableLiveData<>("");
    private MutableLiveData<List<StepData>> steps = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<String> currentStepDescription = new MutableLiveData<>("");
    private MutableLiveData<String> currentStepDuration = new MutableLiveData<>("");
    private MutableLiveData<Boolean> isSaving = new MutableLiveData<>(false);
    
    public static class StepData {
        public int stepNumber;
        public String description;
        public String duration;
        
        public StepData(int stepNumber, String description, String duration) {
            this.stepNumber = stepNumber;
            this.description = description;
            this.duration = duration;
        }
    }
    
    public AddRecipeViewModel(RecipeRepository repository) {
        this.repository = repository;
    }
    
    public LiveData<String> getRecipeName() {
        return recipeName;
    }
    
    public LiveData<String> getIngredients() {
        return ingredients;
    }
    
    public LiveData<List<StepData>> getSteps() {
        return steps;
    }
    
    public LiveData<String> getCurrentStepDescription() {
        return currentStepDescription;
    }
    
    public LiveData<String> getCurrentStepDuration() {
        return currentStepDuration;
    }
    
    public LiveData<Boolean> getIsSaving() {
        return isSaving;
    }
    
    public void updateRecipeName(String name) {
        recipeName.setValue(name);
    }
    
    public void updateIngredients(String ingredients) {
        this.ingredients.setValue(ingredients);
    }
    
    public void updateCurrentStepDescription(String description) {
        currentStepDescription.setValue(description);
    }
    
    public void updateCurrentStepDuration(String duration) {
        currentStepDuration.setValue(duration);
    }
    
    public void addStep() {
        String description = currentStepDescription.getValue() != null ? 
            currentStepDescription.getValue().trim() : "";
        String duration = currentStepDuration.getValue() != null ? 
            currentStepDuration.getValue().trim() : "";
        
        if (!description.isEmpty() && !duration.isEmpty()) {
            List<StepData> currentSteps = steps.getValue() != null ? 
                new ArrayList<>(steps.getValue()) : new ArrayList<>();
            StepData newStep = new StepData(
                currentSteps.size() + 1,
                description,
                duration
            );
            currentSteps.add(newStep);
            steps.setValue(currentSteps);
            currentStepDescription.setValue("");
            currentStepDuration.setValue("");
        }
    }
    
    public void removeStep(int stepNumber) {
        List<StepData> currentSteps = steps.getValue() != null ? 
            new ArrayList<>(steps.getValue()) : new ArrayList<>();
        List<StepData> filtered = new ArrayList<>();
        for (StepData step : currentSteps) {
            if (step.stepNumber != stepNumber) {
                filtered.add(step);
            }
        }
        // Renumber steps
        for (int i = 0; i < filtered.size(); i++) {
            filtered.get(i).stepNumber = i + 1;
        }
        steps.setValue(filtered);
    }
    
    public void saveRecipe() {
        String name = recipeName.getValue() != null ? recipeName.getValue().trim() : "";
        String ingredients = this.ingredients.getValue() != null ? 
            this.ingredients.getValue().trim() : "";
        List<StepData> stepList = steps.getValue() != null ? steps.getValue() : new ArrayList<>();
        
        if (name.isEmpty() || stepList.isEmpty()) {
            return;
        }
        
        isSaving.setValue(true);
        
        viewModelScope.launch(() -> {
            try {
                Recipe recipe = new Recipe(name, ingredients);
                long recipeId = repository.insertRecipe(recipe);
                
                List<Step> stepEntities = new ArrayList<>();
                for (StepData stepData : stepList) {
                    Step step = new Step(recipeId, stepData.stepNumber, 
                        stepData.description, stepData.duration);
                    stepEntities.add(step);
                }
                repository.insertSteps(stepEntities);
                
                recipeName.postValue("");
                this.ingredients.postValue("");
                steps.postValue(new ArrayList<>());
                currentStepDescription.postValue("");
                currentStepDuration.postValue("");
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                isSaving.postValue(false);
            }
            return null;
        });
    }
}


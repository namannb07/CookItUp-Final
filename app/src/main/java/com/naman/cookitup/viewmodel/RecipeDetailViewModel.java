package com.naman.cookitup.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewModelScope;
import com.naman.cookitup.data.Step;
import com.naman.cookitup.repository.RecipeRepository;
import kotlinx.coroutines.launch;
import java.util.ArrayList;
import java.util.List;

public class RecipeDetailViewModel extends ViewModel {
    private RecipeRepository repository;
    private MutableLiveData<List<Step>> steps = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<Integer> currentStepIndex = new MutableLiveData<>(0);
    private MutableLiveData<Boolean> isCookingMode = new MutableLiveData<>(false);
    private MutableLiveData<Integer> remainingTimeSeconds = new MutableLiveData<>(0);
    private MutableLiveData<Boolean> isTimerRunning = new MutableLiveData<>(false);
    
    public RecipeDetailViewModel(RecipeRepository repository) {
        this.repository = repository;
    }
    
    public LiveData<List<Step>> getSteps() {
        return steps;
    }
    
    public LiveData<Integer> getCurrentStepIndex() {
        return currentStepIndex;
    }
    
    public LiveData<Boolean> getIsCookingMode() {
        return isCookingMode;
    }
    
    public LiveData<Integer> getRemainingTimeSeconds() {
        return remainingTimeSeconds;
    }
    
    public LiveData<Boolean> getIsTimerRunning() {
        return isTimerRunning;
    }
    
    public void loadSteps(long recipeId) {
        viewModelScope.launch(() -> {
            List<Step> stepList = repository.getStepsByRecipeId(recipeId);
            steps.postValue(stepList);
            return null;
        });
    }
    
    public void startCookingMode() {
        List<Step> stepList = steps.getValue();
        if (stepList != null && !stepList.isEmpty()) {
            isCookingMode.setValue(true);
            currentStepIndex.setValue(0);
            startTimerForCurrentStep();
        }
    }
    
    public void stopCookingMode() {
        isCookingMode.setValue(false);
        isTimerRunning.setValue(false);
        currentStepIndex.setValue(0);
        remainingTimeSeconds.setValue(0);
    }
    
    public Step getCurrentStep() {
        List<Step> stepList = steps.getValue();
        Integer index = currentStepIndex.getValue();
        if (stepList != null && index != null && index >= 0 && index < stepList.size()) {
            return stepList.get(index);
        }
        return null;
    }
    
    public void moveToNextStep() {
        List<Step> stepList = steps.getValue();
        Integer index = currentStepIndex.getValue();
        if (stepList != null && index != null && index < stepList.size() - 1) {
            currentStepIndex.setValue(index + 1);
            startTimerForCurrentStep();
        }
    }
    
    public boolean isLastStep() {
        List<Step> stepList = steps.getValue();
        Integer index = currentStepIndex.getValue();
        return stepList != null && index != null && index >= stepList.size() - 1;
    }
    
    private void startTimerForCurrentStep() {
        Step currentStep = getCurrentStep();
        if (currentStep != null) {
            int seconds = parseDurationToSeconds(currentStep.duration);
            remainingTimeSeconds.setValue(seconds);
            isTimerRunning.setValue(true);
        }
    }
    
    public void updateTimer(int seconds) {
        remainingTimeSeconds.setValue(seconds);
        Boolean running = isTimerRunning.getValue();
        if (seconds <= 0 && running != null && running) {
            isTimerRunning.setValue(false);
            if (!isLastStep()) {
                moveToNextStep();
            }
        }
    }
    
    public void pauseTimer() {
        isTimerRunning.setValue(false);
    }
    
    public void resumeTimer() {
        Integer remaining = remainingTimeSeconds.getValue();
        if (remaining != null && remaining > 0) {
            isTimerRunning.setValue(true);
        }
    }
    
    private int parseDurationToSeconds(String duration) {
        if (duration == null) return 0;
        String lower = duration.toLowerCase().trim();
        
        if (lower.contains("minute")) {
            String numStr = lower.replaceAll("[^0-9]", "");
            try {
                int minutes = Integer.parseInt(numStr.isEmpty() ? "0" : numStr);
                return minutes * 60;
            } catch (NumberFormatException e) {
                return 0;
            }
        } else if (lower.contains("second")) {
            String numStr = lower.replaceAll("[^0-9]", "");
            try {
                return Integer.parseInt(numStr.isEmpty() ? "0" : numStr);
            } catch (NumberFormatException e) {
                return 0;
            }
        } else if (lower.contains("hour")) {
            String numStr = lower.replaceAll("[^0-9]", "");
            try {
                int hours = Integer.parseInt(numStr.isEmpty() ? "0" : numStr);
                return hours * 3600;
            } catch (NumberFormatException e) {
                return 0;
            }
        } else {
            // Try to extract number and assume minutes
            String numStr = lower.replaceAll("[^0-9]", "");
            try {
                int num = Integer.parseInt(numStr.isEmpty() ? "0" : numStr);
                return num * 60;
            } catch (NumberFormatException e) {
                return 0;
            }
        }
    }
}


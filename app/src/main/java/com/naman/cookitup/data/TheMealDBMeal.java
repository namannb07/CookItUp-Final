package com.naman.cookitup.data;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class TheMealDBMeal {
    @SerializedName("idMeal")
    public String idMeal;
    
    @SerializedName("strMeal")
    public String strMeal;
    
    @SerializedName("strCategory")
    public String strCategory;
    
    @SerializedName("strArea")
    public String strArea;
    
    @SerializedName("strInstructions")
    public String strInstructions;
    
    @SerializedName("strMealThumb")
    public String strMealThumb;
    
    @SerializedName("strIngredient1")
    public String strIngredient1;
    @SerializedName("strIngredient2")
    public String strIngredient2;
    @SerializedName("strIngredient3")
    public String strIngredient3;
    @SerializedName("strIngredient4")
    public String strIngredient4;
    @SerializedName("strIngredient5")
    public String strIngredient5;
    @SerializedName("strIngredient6")
    public String strIngredient6;
    @SerializedName("strIngredient7")
    public String strIngredient7;
    @SerializedName("strIngredient8")
    public String strIngredient8;
    @SerializedName("strIngredient9")
    public String strIngredient9;
    @SerializedName("strIngredient10")
    public String strIngredient10;
    @SerializedName("strIngredient11")
    public String strIngredient11;
    @SerializedName("strIngredient12")
    public String strIngredient12;
    @SerializedName("strIngredient13")
    public String strIngredient13;
    @SerializedName("strIngredient14")
    public String strIngredient14;
    @SerializedName("strIngredient15")
    public String strIngredient15;
    @SerializedName("strIngredient16")
    public String strIngredient16;
    @SerializedName("strIngredient17")
    public String strIngredient17;
    @SerializedName("strIngredient18")
    public String strIngredient18;
    @SerializedName("strIngredient19")
    public String strIngredient19;
    @SerializedName("strIngredient20")
    public String strIngredient20;
    
    @SerializedName("strMeasure1")
    public String strMeasure1;
    @SerializedName("strMeasure2")
    public String strMeasure2;
    @SerializedName("strMeasure3")
    public String strMeasure3;
    @SerializedName("strMeasure4")
    public String strMeasure4;
    @SerializedName("strMeasure5")
    public String strMeasure5;
    @SerializedName("strMeasure6")
    public String strMeasure6;
    @SerializedName("strMeasure7")
    public String strMeasure7;
    @SerializedName("strMeasure8")
    public String strMeasure8;
    @SerializedName("strMeasure9")
    public String strMeasure9;
    @SerializedName("strMeasure10")
    public String strMeasure10;
    @SerializedName("strMeasure11")
    public String strMeasure11;
    @SerializedName("strMeasure12")
    public String strMeasure12;
    @SerializedName("strMeasure13")
    public String strMeasure13;
    @SerializedName("strMeasure14")
    public String strMeasure14;
    @SerializedName("strMeasure15")
    public String strMeasure15;
    @SerializedName("strMeasure16")
    public String strMeasure16;
    @SerializedName("strMeasure17")
    public String strMeasure17;
    @SerializedName("strMeasure18")
    public String strMeasure18;
    @SerializedName("strMeasure19")
    public String strMeasure19;
    @SerializedName("strMeasure20")
    public String strMeasure20;
    
    public String getIngredientsList() {
        List<String> ingredients = new ArrayList<>();
        String[] ingredientFields = {
            strIngredient1, strIngredient2, strIngredient3, strIngredient4, strIngredient5,
            strIngredient6, strIngredient7, strIngredient8, strIngredient9, strIngredient10,
            strIngredient11, strIngredient12, strIngredient13, strIngredient14, strIngredient15,
            strIngredient16, strIngredient17, strIngredient18, strIngredient19, strIngredient20
        };
        String[] measureFields = {
            strMeasure1, strMeasure2, strMeasure3, strMeasure4, strMeasure5,
            strMeasure6, strMeasure7, strMeasure8, strMeasure9, strMeasure10,
            strMeasure11, strMeasure12, strMeasure13, strMeasure14, strMeasure15,
            strMeasure16, strMeasure17, strMeasure18, strMeasure19, strMeasure20
        };
        
        for (int i = 0; i < ingredientFields.length; i++) {
            String ingredient = ingredientFields[i];
            if (ingredient != null && !ingredient.trim().isEmpty()) {
                String measure = (i < measureFields.length && measureFields[i] != null) ? 
                    measureFields[i].trim() : "";
                String ingredientText = (!measure.isEmpty()) ? 
                    measure + " " + ingredient : ingredient;
                ingredients.add(ingredientText.trim());
            }
        }
        
        return String.join("\n", ingredients);
    }
    
    public List<String> getInstructionsAsSteps() {
        if (strInstructions == null || strInstructions.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String[] lines = strInstructions.split("\n");
        List<String> filteredLines = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                filteredLines.add(trimmed);
            }
        }
        
        if (filteredLines.size() > 1) {
            return filteredLines;
        }
        
        String text = strInstructions.trim();
        
        // Try numbered steps
        Pattern numberedPattern = Pattern.compile("\\d+[.)]\\s*");
        if (numberedPattern.matcher(text).find()) {
            String[] parts = numberedPattern.split(text);
            List<String> result = new ArrayList<>();
            for (String part : parts) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty()) {
                    result.add(trimmed);
                }
            }
            if (result.size() > 1) {
                return result;
            }
        }
        
        // Try period split
        Pattern periodPattern = Pattern.compile("\\.\\s+(?=[A-Z])");
        String[] periodSplit = periodPattern.split(text);
        if (periodSplit.length > 1) {
            List<String> result = new ArrayList<>();
            for (String part : periodSplit) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty()) {
                    result.add(trimmed + ".");
                }
            }
            if (!result.isEmpty()) {
                return result;
            }
        }
        
        // Last resort
        List<String> result = new ArrayList<>();
        result.add(text);
        return result;
    }
}


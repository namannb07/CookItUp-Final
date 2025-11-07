package com.naman.cookitup.data;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class TheMealDBResponse {
    @SerializedName("meals")
    public List<TheMealDBMeal> meals;
    
    public TheMealDBResponse() {}
}


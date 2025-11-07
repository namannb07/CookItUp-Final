package com.naman.cookitup.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Recipe.class, Step.class}, version = 2, exportSchema = false)
public abstract class RecipeDatabase extends RoomDatabase {
    
    public abstract RecipeDao recipeDao();
    
    private static volatile RecipeDatabase INSTANCE;
    
    public static RecipeDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (RecipeDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        RecipeDatabase.class,
                        "recipe_database"
                    )
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}


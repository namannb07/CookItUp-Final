# Database Connectivity - Teacher Explanation Guide

## 🎯 **Main Point: Database Layer is 100% Java**

---

## 📁 **4 Core Database Files (ALL JAVA)**

### **1. Recipe.java**
**Location:** `app/src/main/java/com/naman/cookitup/data/Recipe.java`

```java
@Entity(tableName = "recipes")
public class Recipe {
    @PrimaryKey(autoGenerate = true)
    public long id = 0;
    public String recipeName;
    public String ingredients;
}
```

**What it does:** Defines the `recipes` table structure

---

### **2. Step.java**
**Location:** `app/src/main/java/com/naman/cookitup/data/Step.java`

```java
@Entity(tableName = "steps")
@ForeignKey(entity = Recipe.class, ...)
public class Step {
    public long recipeId;  // Links to Recipe
    public int stepNumber;
    public String description;
    public String duration;
}
```

**What it does:** Defines the `steps` table with foreign key relationship

---

### **3. RecipeDao.java**
**Location:** `app/src/main/java/com/naman/cookitup/data/RecipeDao.java`

```java
@Dao
public interface RecipeDao {
    @Query("SELECT * FROM recipes")
    Flow<List<Recipe>> getAllRecipes();
    
    @Insert
    long insertRecipe(Recipe recipe);
    
    @Query("DELETE FROM recipes WHERE id = :id")
    void deleteRecipe(long id);
}
```

**What it does:** Contains all database operations (SQL queries)

---

### **4. RecipeDatabase.java**
**Location:** `app/src/main/java/com/naman/cookitup/data/RecipeDatabase.java`

```java
@Database(entities = {Recipe.class, Step.class}, version = 2)
public abstract class RecipeDatabase extends RoomDatabase {
    public abstract RecipeDao recipeDao();
    
    public static RecipeDatabase getDatabase(Context context) {
        // Singleton pattern - one database instance
    }
}
```

**What it does:** Creates and manages the database connection

---

## 🔄 **How It Works - Simple Flow**

```
1. MainActivity calls RecipeDatabase.getDatabase()
   ↓
2. Creates database instance (Singleton)
   ↓
3. Gets RecipeDao interface
   ↓
4. Creates RecipeRepository with DAO
   ↓
5. ViewModels use Repository to access database
```

---

## 📊 **Database Structure**

**recipes table:**
- `id` (Primary Key, Auto-increment)
- `recipeName` (Text)
- `ingredients` (Text)

**steps table:**
- `id` (Primary Key, Auto-increment)  
- `recipeId` (Foreign Key → recipes.id)
- `stepNumber` (Integer)
- `description` (Text)
- `duration` (Text)

**Relationship:** One Recipe has Many Steps (1:N)

---

## 💬 **30-Second Explanation Script**

> "Our app uses Room Database for local storage. The database layer is written entirely in Java with 4 main files:
> 
> 1. **Recipe.java** - Defines the recipes table structure
> 2. **Step.java** - Defines the steps table with a foreign key linking to recipes
> 3. **RecipeDao.java** - Contains all database operations like insert, delete, and query
> 4. **RecipeDatabase.java** - Creates the database connection using Singleton pattern
> 
> When the app starts, MainActivity initializes the database, and the app can save and retrieve recipes."

---

## ✅ **Key Points to Emphasize**

1. ✅ **All database files are in Java**
2. ✅ **Room Database** = Android's SQLite wrapper
3. ✅ **Repository Pattern** = Clean architecture
4. ✅ **Singleton Pattern** = One database instance
5. ✅ **Foreign Keys** = Table relationships

---

## 📍 **File Locations to Show**

Open these files in your IDE:
- `app/src/main/java/com/naman/cookitup/data/Recipe.java`
- `app/src/main/java/com/naman/cookitup/data/Step.java`
- `app/src/main/java/com/naman/cookitup/data/RecipeDao.java`
- `app/src/main/java/com/naman/cookitup/data/RecipeDatabase.java`

**That's all you need to show!** 🎯


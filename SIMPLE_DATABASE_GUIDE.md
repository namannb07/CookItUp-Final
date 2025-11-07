# Simple Database Connectivity Guide

## 🎯 **For Your Teacher Presentation**

### **Only 4 Files to Explain:**

| File | Purpose | What It Does |
|------|---------|--------------|
| **Recipe.java** | Table Definition | Defines recipes table structure |
| **Step.java** | Table Definition | Defines steps table with foreign key |
| **RecipeDao.java** | Database Operations | All SQL queries (SELECT, INSERT, DELETE) |
| **RecipeDatabase.java** | Database Connection | Creates and manages database |

---

## 📍 **File Locations**

```
app/src/main/java/com/naman/cookitup/
├── data/
│   ├── Recipe.java          ← Recipe table
│   ├── Step.java            ← Steps table  
│   ├── RecipeDao.java       ← Database operations
│   └── RecipeDatabase.java  ← Database manager
└── repository/
    └── RecipeRepository.java ← Wrapper (optional to explain)
```

---

## 🔍 **What Each File Contains**

### **1. Recipe.java**
```java
@Entity(tableName = "recipes")
public class Recipe {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String recipeName;
    public String ingredients;
}
```
**Shows:** Table structure with primary key

### **2. Step.java**
```java
@Entity(tableName = "steps")
@ForeignKey(entity = Recipe.class, ...)
public class Step {
    public long recipeId;  // Links to Recipe
    public int stepNumber;
    public String description;
}
```
**Shows:** Foreign key relationship

### **3. RecipeDao.java**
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
**Shows:** All database operations

### **4. RecipeDatabase.java**
```java
@Database(entities = {Recipe.class, Step.class}, version = 2)
public abstract class RecipeDatabase extends RoomDatabase {
    public abstract RecipeDao recipeDao();
    
    public static RecipeDatabase getDatabase(Context context) {
        // Creates database instance
    }
}
```
**Shows:** Database creation (Singleton pattern)

---

## 💬 **30-Second Explanation**

> "We use Room Database with 4 Java files:
> 
> 1. **Recipe.java** and **Step.java** define our tables
> 2. **RecipeDao.java** has all database operations  
> 3. **RecipeDatabase.java** creates the database connection
> 
> MainActivity initializes it, and the app can save/retrieve recipes."

---

## 🔄 **Data Flow**

```
MainActivity
    ↓
RecipeDatabase.getDatabase()
    ↓  
database.recipeDao()
    ↓
RecipeRepository(dao)
    ↓
ViewModels → UI
```

---

## ✅ **Key Concepts**

- **@Entity** = Marks class as database table
- **@PrimaryKey** = Unique identifier
- **@ForeignKey** = Links tables together
- **@Dao** = Database operations interface
- **@Query** = SQL SELECT/DELETE
- **@Insert** = SQL INSERT
- **@Database** = Database configuration
- **Singleton** = One database instance

---

## 📝 **Quick Reference**

**Technology:** Room Database (SQLite wrapper)  
**Language:** Java  
**Pattern:** Repository Pattern  
**Database:** SQLite (local file storage)


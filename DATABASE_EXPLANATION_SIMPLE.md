# Database Connectivity - Simple Explanation

## 📁 **4 Main Files for Database**

### **1. Recipe.java** - Recipe Table
**Location:** `app/src/main/java/com/naman/cookitup/data/Recipe.java`
- Defines the `recipes` table structure
- Fields: `id`, `recipeName`, `ingredients`
- Uses `@Entity` annotation to mark as database table

### **2. Step.java** - Steps Table  
**Location:** `app/src/main/java/com/naman/cookitup/data/Step.java`
- Defines the `steps` table structure
- Fields: `id`, `recipeId`, `stepNumber`, `description`, `duration`
- Uses `@ForeignKey` to link with Recipe table

### **3. RecipeDao.java** - Database Operations
**Location:** `app/src/main/java/com/naman/cookitup/data/RecipeDao.java`
- Interface that defines all database queries
- Contains methods: `getAllRecipes()`, `insertRecipe()`, `deleteRecipe()`, etc.
- Uses `@Query` for SELECT/DELETE, `@Insert` for INSERT operations

### **4. RecipeDatabase.java** - Database Manager
**Location:** `app/src/main/java/com/naman/cookitup/data/RecipeDatabase.java`
- Creates and manages the database connection
- Uses Singleton pattern (one database instance)
- Provides access to DAO

---

## 🔄 **How It Works**

```
1. RecipeDatabase.getDatabase() → Creates database
2. database.recipeDao() → Gets operations interface  
3. RecipeRepository(dao) → Wraps operations
4. ViewModel uses Repository → Performs operations
```

---

## 📊 **Database Structure**

```
recipes table:
├── id (Primary Key)
├── recipeName
└── ingredients

steps table:
├── id (Primary Key)
├── recipeId (Foreign Key → recipes.id)
├── stepNumber
├── description
└── duration
```

**Relationship:** One Recipe has Many Steps

---

## 💡 **Key Points to Explain**

1. **Recipe.java & Step.java** = Table definitions (Entities)
2. **RecipeDao.java** = All database operations (SQL queries)
3. **RecipeDatabase.java** = Database creation and connection
4. **RecipeRepository.java** = Clean interface for app to use

**Initialization:** Done in `MainActivity.java` (lines 40-41)

**Technology:** Room Database (Android's SQLite wrapper)

---

## 🎯 **Simple Explanation Script**

> "Our app uses Room Database for storing recipes locally. We have 4 main Java files:
> 
> 1. **Recipe.java** - Defines the recipes table with columns: id, recipeName, ingredients
> 
> 2. **Step.java** - Defines the steps table with a foreign key linking to recipes
> 
> 3. **RecipeDao.java** - Contains all database operations like insert, delete, and query methods
> 
> 4. **RecipeDatabase.java** - Creates the database connection using Singleton pattern
> 
> When the app starts, MainActivity creates the database, gets the DAO, and the app can then save and retrieve recipes."


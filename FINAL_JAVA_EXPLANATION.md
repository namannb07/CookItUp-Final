# Final Java Structure - Database Connectivity

## ✅ **Core Database Files - ALL IN JAVA**

### **4 Main Files (100% Java):**

1. **`Recipe.java`** 
   - Location: `app/src/main/java/com/naman/cookitup/data/Recipe.java`
   - Purpose: Defines recipes table structure
   - Key: `@Entity` annotation, `@PrimaryKey`

2. **`Step.java`**
   - Location: `app/src/main/java/com/naman/cookitup/data/Step.java`
   - Purpose: Defines steps table with foreign key
   - Key: `@Entity`, `@ForeignKey` relationship

3. **`RecipeDao.java`**
   - Location: `app/src/main/java/com/naman/cookitup/data/RecipeDao.java`
   - Purpose: All database operations (SQL queries)
   - Key: `@Dao` interface, `@Query`, `@Insert`

4. **`RecipeDatabase.java`**
   - Location: `app/src/main/java/com/naman/cookitup/data/RecipeDatabase.java`
   - Purpose: Creates and manages database connection
   - Key: `@Database`, Singleton pattern

### **Bonus File:**
5. **`RecipeRepository.java`**
   - Location: `app/src/main/java/com/naman/cookitup/repository/RecipeRepository.java`
   - Purpose: Clean interface layer (Repository Pattern)

---

## 📋 **Simple Explanation for Teacher**

> **"Our database connectivity uses 4 Java files:**
> 
> 1. **Recipe.java** - Defines the recipes table
> 2. **Step.java** - Defines the steps table (linked to recipes)
> 3. **RecipeDao.java** - Contains all database operations
> 4. **RecipeDatabase.java** - Creates the database connection
> 
> All database code is written in **Java** using **Room Database**."

---

## 🗂️ **File Structure**

```
app/src/main/java/com/naman/cookitup/
│
├── data/                          ← DATABASE LAYER (ALL JAVA)
│   ├── Recipe.java               ✅ Java
│   ├── Step.java                  ✅ Java
│   ├── RecipeDao.java             ✅ Java
│   └── RecipeDatabase.java        ✅ Java
│
└── repository/
    └── RecipeRepository.java      ✅ Java
```

---

## 🔄 **How Database Works**

```
1. RecipeDatabase.getDatabase() 
   → Creates database instance (Singleton)

2. database.recipeDao() 
   → Gets operations interface

3. RecipeRepository(dao) 
   → Wraps operations

4. ViewModel uses Repository 
   → Performs database operations
```

---

## 📊 **Database Schema**

**recipes table:**
- id (Primary Key, Auto-increment)
- recipeName (Text)
- ingredients (Text)

**steps table:**
- id (Primary Key, Auto-increment)
- recipeId (Foreign Key → recipes.id)
- stepNumber (Integer)
- description (Text)
- duration (Text)

**Relationship:** One Recipe → Many Steps

---

## ✅ **Key Points**

- ✅ All database files are in **Java**
- ✅ Uses **Room Database** (Android SQLite wrapper)
- ✅ **Repository Pattern** for clean architecture
- ✅ **Singleton Pattern** for database instance
- ✅ **Foreign Keys** for table relationships

---

## 🎯 **What to Show Your Teacher**

**Open these 4 files:**
1. `data/Recipe.java`
2. `data/Step.java`
3. `data/RecipeDao.java`
4. `data/RecipeDatabase.java`

**Explain:**
- Recipe.java = Table definition
- Step.java = Table with foreign key
- RecipeDao.java = All SQL operations
- RecipeDatabase.java = Database connection manager

**That's it! Simple and clear!** 🎉


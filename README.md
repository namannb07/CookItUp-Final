# CookItUp - Recipe Management Android App

A modern Android application for searching, saving, and managing recipes. Built with Jetpack Compose, Room Database, and TheMealDB API.

---

## 📱 What is CookItUp?

CookItUp is a recipe management app that allows users to:
- **Search** for recipes from TheMealDB (a free recipe database)
- **Save** favorite recipes to their local device
- **View** saved recipes offline
- **Add** custom recipes manually
- **Delete** recipes they no longer need

All saved recipes are stored locally on your device, so you can access them even without internet connection!

---

## ✨ Features

### 1. **Search Recipes**
- Search for recipes using TheMealDB API
- View recipe details including ingredients and instructions
- Add searched recipes to your collection with one tap

### 2. **Add Custom Recipes**
- Manually add your own recipes
- Add multiple cooking steps with durations
- Organize ingredients and instructions

### 3. **My Recipes**
- View all your saved recipes in one place
- Access recipes offline
- Delete recipes you no longer need
- Tap any recipe to view full details

### 4. **Recipe Details**
- View complete recipe information
- See all ingredients and measurements
- Follow step-by-step cooking instructions
- Cooking mode with timer for each step

---

## 📂 Complete Project Structure

```
CookItUp_Android-main/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/naman/cookitup/
│   │   │   │   │
│   │   │   │   ├── 📁 data/                          # Database Layer (Java)
│   │   │   │   │   ├── Recipe.java                   # Recipe table definition
│   │   │   │   │   ├── Step.java                     # Steps table definition
│   │   │   │   │   ├── RecipeDao.java                # Database operations interface
│   │   │   │   │   ├── RecipeDatabase.java           # Database manager
│   │   │   │   │   ├── TheMealDBResponse.java        # API response model
│   │   │   │   │   └── TheMealDBMeal.java            # Meal data model
│   │   │   │   │
│   │   │   │   ├── 📁 repository/                    # Data Access Layer (Java)
│   │   │   │   │   └── RecipeRepository.java         # Repository pattern implementation
│   │   │   │   │
│   │   │   │   ├── 📁 viewmodel/                     # Business Logic (Java)
│   │   │   │   │   ├── MyRecipesViewModel.java       # Manages saved recipes
│   │   │   │   │   ├── AddRecipeViewModel.java       # Manages recipe creation
│   │   │   │   │   ├── RecipeDetailViewModel.java   # Manages recipe details
│   │   │   │   │   └── SearchRecipeViewModel.java    # Manages recipe search
│   │   │   │   │
│   │   │   │   ├── 📁 api/                           # API Integration (Kotlin)
│   │   │   │   │   ├── RetrofitClient.kt             # HTTP client setup
│   │   │   │   │   ├── TheMealDBApiService.kt        # TheMealDB API interface
│   │   │   │   │   └── GeminiApiService.kt           # Gemini API interface (optional)
│   │   │   │   │
│   │   │   │   ├── 📁 ui/                            # User Interface (Kotlin)
│   │   │   │   │   ├── screens/
│   │   │   │   │   │   ├── SearchRecipeScreen.kt     # Search recipes screen
│   │   │   │   │   │   ├── AddRecipeScreen.kt        # Add recipe screen
│   │   │   │   │   │   ├── MyRecipesScreen.kt        # Saved recipes screen
│   │   │   │   │   │   └── RecipeDetailScreen.kt     # Recipe details screen
│   │   │   │   │   └── theme/
│   │   │   │   │       ├── Color.kt                  # App color scheme
│   │   │   │   │       ├── Theme.kt                  # App theme
│   │   │   │   │       └── Type.kt                   # Typography
│   │   │   │   │
│   │   │   │   └── MainActivity.kt                   # Main activity & navigation
│   │   │   │
│   │   │   ├── res/                                  # Resources
│   │   │   │   ├── values/                           # Strings, colors, etc.
│   │   │   │   └── mipmap/                           # App icons
│   │   │   │
│   │   │   └── AndroidManifest.xml                   # App configuration
│   │   │
│   │   └── build.gradle.kts                          # Build configuration
│   │
│   └── build.gradle.kts                              # Project build config
│
└── README.md                                         # This file
```

---

## 🏗️ How the Project Works

### **Architecture Overview**

The app follows the **MVVM (Model-View-ViewModel)** architecture pattern:

```
UI (Compose Screens)
    ↓
ViewModels (Java)
    ↓
Repository (Java)
    ↓
Database (Room) / API (Retrofit)
```

### **Step-by-Step Flow**

#### **1. App Startup**
```
MainActivity.kt
    ↓
Creates RecipeDatabase instance
    ↓
Gets RecipeDao from database
    ↓
Creates RecipeRepository with DAO
    ↓
Passes repository to ViewModels
    ↓
Sets up navigation and UI
```

#### **2. Searching for Recipes**
```
User types recipe name
    ↓
SearchRecipeViewModel.searchRecipes()
    ↓
Calls RetrofitClient → TheMealDB API
    ↓
API returns recipe data
    ↓
ViewModel updates LiveData
    ↓
UI automatically updates (observes LiveData)
    ↓
User sees search results
```

#### **3. Saving a Recipe**
```
User clicks "Add to My Recipes"
    ↓
SearchRecipeViewModel.saveRecipe()
    ↓
Creates Recipe object
    ↓
Repository.insertRecipe() → RecipeDao.insertRecipe()
    ↓
Room Database saves to SQLite
    ↓
Recipe ID returned
    ↓
Creates Step objects from instructions
    ↓
Repository.insertSteps() → RecipeDao.insertSteps()
    ↓
Steps saved to database
    ↓
Success message shown
```

#### **4. Viewing Saved Recipes**
```
MyRecipesScreen loads
    ↓
MyRecipesViewModel.getAllRecipes()
    ↓
Repository.getAllRecipes() → RecipeDao.getAllRecipes()
    ↓
Room returns Flow<List<Recipe>>
    ↓
ViewModel converts Flow to LiveData
    ↓
UI observes LiveData
    ↓
Recipes displayed in list
```

#### **5. Deleting a Recipe**
```
User clicks delete button
    ↓
Confirmation dialog appears
    ↓
User confirms deletion
    ↓
MyRecipesViewModel.deleteRecipe()
    ↓
Repository.deleteRecipe()
    ↓
First deletes all steps (RecipeDao.deleteStepsByRecipeId())
    ↓
Then deletes recipe (RecipeDao.deleteRecipe())
    ↓
Database updated
    ↓
UI automatically refreshes (LiveData updates)
```

---

## 💾 How the Database Works

### **What is Room Database?**

Room is Android's database library that makes it easy to work with SQLite. It provides:
- **Type-safe queries** (no SQL errors)
- **Automatic schema management**
- **Reactive data** (UI updates automatically)
- **Thread-safe operations**

### **Database Structure**

The app uses **two tables** with a relationship:

#### **Table 1: `recipes`**
| Column | Type | Description |
|--------|------|-------------|
| `id` | INTEGER | Primary Key (Auto-increment) |
| `recipeName` | TEXT | Name of the recipe |
| `ingredients` | TEXT | List of ingredients |

#### **Table 2: `steps`**
| Column | Type | Description |
|--------|------|-------------|
| `id` | INTEGER | Primary Key (Auto-increment) |
| `recipeId` | INTEGER | Foreign Key → recipes.id |
| `stepNumber` | INTEGER | Step order (1, 2, 3...) |
| `description` | TEXT | Step instructions |
| `duration` | TEXT | Step duration (e.g., "5 minutes") |

**Relationship:** One Recipe has Many Steps (1:N)

### **Database Files Explained**

#### **1. Recipe.java** - Recipe Table Definition
```java
@Entity(tableName = "recipes")
public class Recipe {
    @PrimaryKey(autoGenerate = true)
    public long id = 0;
    public String recipeName;
    public String ingredients;
}
```
- `@Entity` tells Room this is a database table
- `@PrimaryKey` marks the unique identifier
- Auto-generates ID for each recipe

#### **2. Step.java** - Steps Table Definition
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
- `@ForeignKey` creates relationship with Recipe table
- `onDelete = CASCADE` means deleting a recipe also deletes its steps

#### **3. RecipeDao.java** - Database Operations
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
- `@Dao` marks this as Data Access Object
- `@Query` for SELECT/DELETE operations
- `@Insert` for INSERT operations
- Returns `Flow` for reactive updates

#### **4. RecipeDatabase.java** - Database Manager
```java
@Database(entities = {Recipe.class, Step.class}, version = 2)
public abstract class RecipeDatabase extends RoomDatabase {
    public abstract RecipeDao recipeDao();
    
    public static RecipeDatabase getDatabase(Context context) {
        // Singleton pattern - one database instance
    }
}
```
- `@Database` defines which tables exist
- `version = 2` for database migrations
- Singleton pattern ensures only one database connection

#### **5. RecipeRepository.java** - Data Access Layer
```java
public class RecipeRepository {
    private RecipeDao recipeDao;
    
    public void deleteRecipe(long id) {
        recipeDao.deleteStepsByRecipeId(id);  // Delete steps first
        recipeDao.deleteRecipe(id);           // Then delete recipe
    }
}
```
- Wraps DAO operations
- Adds business logic (e.g., cascading deletes)
- Provides clean interface for ViewModels

### **Database Operations Flow**

#### **Inserting a Recipe:**
```
1. Create Recipe object
2. Call repository.insertRecipe(recipe)
3. Repository calls recipeDao.insertRecipe(recipe)
4. Room executes SQL: INSERT INTO recipes ...
5. Returns generated ID
6. Use ID to insert related steps
```

#### **Reading Recipes:**
```
1. Call repository.getAllRecipes()
2. Returns Flow<List<Recipe>>
3. Flow automatically emits data when database changes
4. ViewModel converts to LiveData
5. UI observes LiveData and updates
```

#### **Deleting a Recipe:**
```
1. Call repository.deleteRecipe(id)
2. First deletes all steps: DELETE FROM steps WHERE recipeId = ?
3. Then deletes recipe: DELETE FROM recipes WHERE id = ?
4. Database automatically updates
5. Flow emits new data
6. UI automatically refreshes
```

---

## 🌐 How the API Works

### **What is TheMealDB?**

TheMealDB is a free, open recipe database API. No API key required!

**Base URL:** `https://www.themealdb.com/api/json/v1/1/`

### **API Endpoints Used**

#### **1. Search Recipes**
```
GET /search.php?s={recipeName}

Example: GET /search.php?s=chicken

Response:
{
  "meals": [
    {
      "idMeal": "12345",
      "strMeal": "Chicken Curry",
      "strCategory": "Chicken",
      "strArea": "Indian",
      "strInstructions": "Step 1... Step 2...",
      "strIngredient1": "Chicken",
      "strMeasure1": "500g",
      ...
    }
  ]
}
```

### **API Integration Files**

#### **1. TheMealDBApiService.kt** - API Interface
```kotlin
interface TheMealDBApiService {
    @GET("search.php")
    suspend fun searchMeals(@Query("s") mealName: String): Response<TheMealDBResponse>
}
```
- Defines API endpoints
- Uses Retrofit annotations
- `@GET` specifies HTTP method
- `@Query` adds query parameters

#### **2. RetrofitClient.kt** - HTTP Client Setup
```kotlin
object RetrofitClient {
    private const val THEMEALDB_BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
    
    private val retrofit = Retrofit.Builder()
        .baseUrl(THEMEALDB_BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    val theMealDBApiService = retrofit.create(TheMealDBApiService::class.java)
}
```
- Creates Retrofit instance
- Sets base URL
- Adds Gson converter (JSON → Java objects)
- Creates API service

#### **3. TheMealDBResponse.java** - Response Model
```java
public class TheMealDBResponse {
    @SerializedName("meals")
    public List<TheMealDBMeal> meals;
}
```
- Maps JSON response to Java objects
- `@SerializedName` matches JSON field names

#### **4. TheMealDBMeal.java** - Meal Data Model
```java
public class TheMealDBMeal {
    public String strMeal;
    public String strInstructions;
    public String strIngredient1;
    public String strMeasure1;
    // ... up to ingredient20
    
    public String getIngredientsList() {
        // Combines all ingredients with measures
    }
    
    public List<String> getInstructionsAsSteps() {
        // Splits instructions into steps
    }
}
```

### **API Call Flow**

```
1. User enters recipe name
    ↓
2. SearchRecipeViewModel.searchRecipes()
    ↓
3. Calls RetrofitClient.theMealDBApiService.searchMeals(query)
    ↓
4. Retrofit makes HTTP GET request:
   https://www.themealdb.com/api/json/v1/1/search.php?s=chicken
    ↓
5. TheMealDB API processes request
    ↓
6. API returns JSON response
    ↓
7. Gson converter converts JSON → TheMealDBResponse object
    ↓
8. ViewModel receives response
    ↓
9. Extracts meal data
    ↓
10. Updates LiveData with results
    ↓
11. UI observes LiveData and displays results
```

### **Error Handling**

The app handles various API errors:
- **No internet connection** → Shows error message
- **No results found** → Shows "No recipes found" message
- **API failure** → Shows "Failed to search" message
- **Network timeout** → Shows timeout error

---

## 🛠️ Technologies Used

### **Core Technologies**
- **Kotlin** - Primary programming language
- **Java** - Database layer and ViewModels
- **Android SDK** - Android platform

### **UI Framework**
- **Jetpack Compose** - Modern declarative UI toolkit
- **Material 3** - Material Design components
- **Navigation Compose** - Screen navigation

### **Database**
- **Room Database** - SQLite abstraction layer
- **SQLite** - Local database storage

### **Networking**
- **Retrofit** - HTTP client for API calls
- **OkHttp** - HTTP client library
- **Gson** - JSON parsing

### **Architecture**
- **MVVM** - Model-View-ViewModel pattern
- **Repository Pattern** - Data access abstraction
- **LiveData** - Observable data holder
- **Coroutines** - Asynchronous programming

---

## 🚀 Setup Instructions

### **Prerequisites**
- Android Studio (latest version)
- JDK 11 or higher
- Android device or emulator (API 24+)

### **Step 1: Clone the Project**
```bash
git clone <repository-url>
cd CookItUp_Android-main
```

### **Step 2: Open in Android Studio**
1. Open Android Studio
2. Click "Open" and select the project folder
3. Wait for Gradle sync to complete

### **Step 3: Sync Dependencies**
- Android Studio will automatically sync Gradle
- If not, click "Sync Now" when prompted

### **Step 4: Build the Project**
1. Click "Build" → "Make Project"
2. Wait for build to complete
3. Fix any errors if they appear

### **Step 5: Run the App**
1. Connect an Android device or start an emulator
2. Click "Run" button (green play icon)
3. Select your device/emulator
4. App will install and launch

---

## 📱 App Permissions

The app requires these permissions (already configured):

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

- **INTERNET** - Required to call TheMealDB API
- **ACCESS_NETWORK_STATE** - Check if device has internet connection

---

## 🎯 Key Features Explained

### **1. Offline Support**
- All saved recipes are stored locally
- No internet needed to view saved recipes
- Database uses SQLite (file-based storage)

### **2. Real-time Updates**
- Uses LiveData for reactive UI updates
- When you add/delete a recipe, list updates automatically
- No manual refresh needed

### **3. Data Persistence**
- Recipes persist even after app restart
- Data stored in device's internal storage
- Survives app updates

### **4. Clean Architecture**
- Separation of concerns
- Easy to test and maintain
- Scalable structure

---

## 🔍 Code Examples

### **Adding a Recipe to Database**
```java
// In ViewModel
Recipe recipe = new Recipe("Chicken Curry", "Chicken, Spices, Onion");
long recipeId = repository.insertRecipe(recipe);

Step step1 = new Step(recipeId, 1, "Heat oil in pan", "2 minutes");
Step step2 = new Step(recipeId, 2, "Add chicken", "5 minutes");
repository.insertSteps(Arrays.asList(step1, step2));
```

### **Searching Recipes**
```java
// In ViewModel
Response<TheMealDBResponse> response = 
    RetrofitClient.INSTANCE.getTheMealDBApiService().searchMeals("chicken");

if (response.isSuccessful()) {
    List<TheMealDBMeal> meals = response.body().meals;
    searchResults.postValue(meals);
}
```

### **Observing Data in UI**
```kotlin
// In Compose Screen
val recipes by viewModel.allRecipes.observeAsState(emptyList())

LazyColumn {
    items(recipes) { recipe ->
        RecipeCard(recipe = recipe)
    }
}
```

---

## 📊 Database Schema Diagram

```
┌─────────────────┐
│   recipes       │
├─────────────────┤
│ id (PK)         │◄────┐
│ recipeName      │     │
│ ingredients     │     │
└─────────────────┘     │
                        │ Foreign Key
┌─────────────────┐     │
│     steps       │     │
├─────────────────┤     │
│ id (PK)         │     │
│ recipeId (FK)   │─────┘
│ stepNumber      │
│ description     │
│ duration        │
└─────────────────┘
```

**Relationship:** One Recipe → Many Steps

---

## 🐛 Troubleshooting

### **Build Errors**
- **Gradle sync failed**: Click "File" → "Sync Project with Gradle Files"
- **Missing dependencies**: Check internet connection and retry sync
- **JDK not found**: Set JDK path in Android Studio settings

### **Runtime Errors**
- **App crashes on startup**: Check logcat for error messages
- **Database errors**: Clear app data and reinstall
- **API not working**: Check internet connection

### **Common Issues**
- **Recipes not saving**: Check database permissions
- **Search not working**: Verify internet connection
- **UI not updating**: Ensure LiveData is being observed

---

## 📝 Notes

- **No API Key Required**: TheMealDB is free and open
- **Offline First**: Saved recipes work without internet
- **Local Storage**: All data stored on device
- **No Cloud Sync**: Recipes are device-specific

---

## 🎓 Learning Resources

- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Jetpack Compose Tutorial](https://developer.android.com/jetpack/compose)
- [TheMealDB API](https://www.themealdb.com/api.php)

---

## 📄 License

This project is for educational purposes.

---

## 👨‍💻 Author

**Naman** - CookItUp Android App

---

## 🙏 Acknowledgments

- **TheMealDB** - Free recipe API
- **Android Jetpack** - Modern Android development tools
- **Jetpack Compose** - Modern UI toolkit

---

**Happy Cooking! 🍳👨‍🍳**

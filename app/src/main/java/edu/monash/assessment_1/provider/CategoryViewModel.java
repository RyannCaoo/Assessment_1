package edu.monash.assessment_1.provider;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import java.util.List;

public class CategoryViewModel extends AndroidViewModel {
    private AppRepository repository;
    private LiveData<List<CategoryObjects>> allCategoriesLiveData;

    public CategoryViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
        allCategoriesLiveData = repository.getAllCategories();
    }

    public LiveData<List<CategoryObjects>> getAllCategories() {
        return allCategoriesLiveData;
    }

    public void insertCategory(CategoryObjects category) {
        repository.insertCategory(category);
    }

    public void deleteCategory(String name) {
        repository.deleteCategory(name);
    }

    public void deleteAllCategories() {
        repository.deleteAllCategories();
    }
}

package edu.monash.assessment_1.provider;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CategoryDAO {
    @Query("select * from category")
    LiveData<List<CategoryObjects>> getAllCategories();

    @Insert
    void addCategory(CategoryObjects category);

    @Query("delete from category where categoryName=:name")
    void deleteCategory(String name);

    @Query("delete from category")
    void deleteAllCategories();
}

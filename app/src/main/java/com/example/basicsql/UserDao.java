package com.example.basicsql;

import androidx.room.Dao;
import androidx.room.Index;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    long insert(User user);
    @Query("select * from mytable")
    List<User> getAll();

    @Query("delete from mytable")
    int clearAll();

    @Query("delete from sqlite_sequence where name = 'mytable'")
    void resetTable();
}

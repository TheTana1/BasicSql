package com.example.basicsql;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "mytable")
public class User
{
    @PrimaryKey(autoGenerate = true)
    int id;
    String name;
    String city;
    String other;
    String email;

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", other='" + other + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

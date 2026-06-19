package com.example.basicsql;

import static com.example.basicsql.AppDatabase.MIGRATION_1_2;
import static com.example.basicsql.AppDatabase.MIGRATION_2_3;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Button add;
    Button read;
    Button clear;
    EditText etName;
    EditText etCity;
    EditText etOther;
    EditText etEmail;
    AppDatabase db;
    ListView listView;
    UserDao userDao;
    ArrayAdapter<Object> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        add = findViewById(R.id.btnAdd);
        read = findViewById(R.id.btnRead);
        clear = findViewById(R.id.btnClear);
        etName = findViewById(R.id.etName);
        etCity = findViewById(R.id.etCity);
        etOther = findViewById(R.id.etOther);
        etEmail = findViewById(R.id.etEmail);
        listView = findViewById(R.id.listView);



        //лучше использовать getApplicationContext вместо MainActivity.this
        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "myDB")
                .addMigrations(MIGRATION_1_2)
                .addMigrations(MIGRATION_2_3)
                .allowMainThreadQueries().build();
        userDao = db.userDao();
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String city = etCity.getText().toString();
                String other = etOther.getText().toString();
                String email = etEmail.getText().toString();

                name = name.trim();
                city = city.trim();
                other = other.trim();
                email = email.trim();

                if(name.isEmpty()||city.isEmpty()||other.isEmpty()||email.isEmpty()) return;
                User user = new User();
                user.name = name;
                user.city = city;
                user.other= other;
                user.email = email;

                long id = userDao.insert(user);
                Log.d("SQLITE","Добавлен user "+id);
                etName.setText("");
                etCity.setText("");
                etOther.setText("");
                etEmail.setText("");
            }
        });

        read.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<User> users = userDao.getAll();
                if(users.isEmpty()) return;
                if(users.size()==0){
                    Log.d("SQLITE", "NULL");
                 return;
                }
                adapter = new ArrayAdapter<>(MainActivity.this,
                        android.R.layout.simple_list_item_1,
                        users.toArray());
                listView.setAdapter(adapter);
                for (User user: users){
                    Log.d("SQLITE","ID: "+user.id+", Name: "+user.name + ",City: "+user.city+", Other: "+user.other+", Email: "+user.email);
                }
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int count =userDao.clearAll();
                if(count == 0) {
                    return;
                }

                userDao.resetTable();
                Log.d("SQLITE","Удалено "+count+ " user");
            }
        });
    }
}
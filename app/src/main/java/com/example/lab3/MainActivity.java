package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note note1 = new Note();
        Note note2 = new Note();
        User user1 = new User();
        User user2 = new User();

        note1.title = "Lab3" ;
        note1.content = "design diagram , create class and object" ;
        note1.createdDate="3 july 2026" ;
        note1.getSummary();

        note2.title = " githup ";
        note2.content = " shere to githup ";
        note2.createdDate = "15 july 2026";
        note2.getSummary();


        user1.username = " supawita " ;
        user1.age = "19";
        user1.email  = " supawita.b68@psru.ac.th ";
        user1.login();

        user2.username = " Kam ";
        user2.age = "19";
        user2.email = "supawita.b68@psru.ac.th";
        user2.login();







    }
}



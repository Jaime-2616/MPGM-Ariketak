package com.example.ejercicio5;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        RecyclerView list = findViewById(R.id.recycler_view_projects);

        Project[] projects = {
                new Project("Getting started","Primer project",R.drawable.disney1),
                new Project("Hola started","Primer project",R.drawable.disney1),
                new Project("Hola started","Primer project",R.drawable.disney1),
                new Project("Feo started","Primer project",R.drawable.disney1),
                new Project("Unai started","Primer project",R.drawable.disney1),
                new Project("Gay started","Primer project",R.drawable.disney1)
        };








    }
}
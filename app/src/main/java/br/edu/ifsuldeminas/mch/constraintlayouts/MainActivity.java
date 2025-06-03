package br.edu.ifsuldeminas.mch.constraintlayouts;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import br.edu.ifsuldeminas.mch.constraintlayouts.R;

public class MainActivity extends AppCompatActivity {

    private Button buttonBlogPost;
    private Button buttonSerie;
    private Button buttonConcurso;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonBlogPost = findViewById(R.id.buttonCL1);
        buttonBlogPost.setOnClickListener(v -> {
            Intent intentBlogPost = new Intent(getApplicationContext(),
                    BlogPostActivity.class);
            
            startActivity(intentBlogPost);
        });

        buttonSerie = findViewById(R.id.button3);
        buttonSerie.setOnClickListener(v -> {
            Intent intentBlogPost = new Intent(getApplicationContext(),
                    SerieActivity.class);

            startActivity(intentBlogPost);
        });

        buttonConcurso = findViewById(R.id.button4);
        buttonConcurso.setOnClickListener(v -> {
            Intent intentBlogPost = new Intent(getApplicationContext(),
                    ConcursoActivity.class);

            startActivity(intentBlogPost);
        });
    }

}
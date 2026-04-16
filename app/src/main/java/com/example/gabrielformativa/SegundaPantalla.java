package com.example.gabrielformativa;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SegundaPantalla extends AppCompatActivity {

    public static final  String dataUserCache = "";
    private static final int modo_private = Context.MODE_PRIVATE;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_segunda_pantalla);
        btnRegresar = findViewById(R.id.btnRegresar);
        sharedPreferences =getSharedPreferences(dataUserCache,modo_private);
        editor = sharedPreferences.edit();

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cerrarsesion();

            }
        });
    }

    private void cerrarsesion() {
        editor.clear();
        editor.commit();
        Intent i = new Intent(SegundaPantalla.this,MainActivity.class);
        startActivity(i);
        finish();
    }
}
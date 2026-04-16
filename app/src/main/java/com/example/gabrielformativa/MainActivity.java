package com.example.gabrielformativa;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String dataUsercache = "dataUser";
    private static final int modo_private = Context.MODE_PRIVATE;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    EditText edtNombre;
    EditText edtEdad;
    Spinner spinner_categoria;
    Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        btnEnviar = findViewById(R.id.btnEnviar);
        edtNombre = findViewById(R.id.edtNombre);
        edtEdad = findViewById(R.id.edtEdad);
        spinner_categoria = findViewById(R.id.spinner_categoria);

        sharedPreferences = getSharedPreferences(dataUsercache,modo_private);
        editor = sharedPreferences.edit();

        validarenvio();

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombre.getText().toString();
                if (nombre.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Los campos deben estar llenos", Toast.LENGTH_LONG).show();
                } else {
                    editor.putString("user", nombre);
                    editor.apply();
                    Intent i = new Intent(MainActivity.this, SegundaPantalla.class);
                    startActivity(i);
                    finish();
                }
            }
        });
    }
    private void validarenvio() {

        String user = this.getSharedPreferences(dataUsercache,modo_private).getString("user","0");

        if (user.equalsIgnoreCase("0")){
            Intent i = new Intent(MainActivity.this, SegundaPantalla.class);
            startActivity(i);
            finish();
        }

    }
}
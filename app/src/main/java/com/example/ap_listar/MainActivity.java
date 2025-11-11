package com.example.ap_listar;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtDescripcion;
    Button btnGuardar;
    DbHelper db;
    ListView lvRoles;
    ArrayAdapter<Rol> adapter;
    ArrayList<Rol> listaRoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.etNombre);
        txtDescripcion = findViewById(R.id.etDescripcion);
        btnGuardar = findViewById(R.id.btnAgregarRol);
        lvRoles = findViewById(R.id.lvRoles);

        db = new DbHelper(this);
        cargarRoles();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = txtNombre.getText().toString().trim();
                String descripcion = txtDescripcion.getText().toString().trim();

                if (nombre.isEmpty()){
                    Toast.makeText(MainActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean exito = db.insertarRol(nombre, descripcion);

                if (exito){
                    Toast.makeText(MainActivity.this, "Rol guardado", Toast.LENGTH_SHORT).show();
                    txtNombre.setText("");
                    txtDescripcion.setText("");
                    cargarRoles();
                } else {
                    Toast.makeText(MainActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, listaRoles);
        lvRoles.setAdapter(adapter);
    }
}



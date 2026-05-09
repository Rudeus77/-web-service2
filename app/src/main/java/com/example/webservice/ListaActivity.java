package com.example.webservice;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;

public class ListaActivity extends AppCompatActivity {

    private ListView lista_usuarios;
    private UsuarioAdapter adapter;
    private ArrayList<usuario> lista;
    private RequestQueue requestQueue;
    private Button btn_volver;                          // ← 1. Declarar botón
    private String URL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        lista_usuarios = findViewById(R.id.lista_usuarios);
        btn_volver     = findViewById(R.id.btn_volver);  // ← 2. Vincular botón
        URL = "http://192.168.0.20:8080/api/";
        requestQueue = Volley.newRequestQueue(this);

        lista   = new ArrayList<usuario>();
        adapter = new UsuarioAdapter(this, lista);
        lista_usuarios.setAdapter(adapter);

        getData();

        // ← 3. Acción del botón — finish() cierra esta Activity
        //       y regresa a MainActivity con los campos ya limpios
        btn_volver.setOnClickListener(v -> finish());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.lista_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void getData() {
        lista.clear();
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject ujson = response.getJSONObject(i);

                            usuario u = new usuario();
                            u.setName(ujson.getString("nombre"));
                            u.setAge(Integer.parseInt(ujson.getString("edad")));
                            u.setSexo(ujson.getString("sexo"));
                            u.setCorreo(ujson.getString("correo"));
                            u.setTelefono(ujson.getString("telefono"));
                            u.setDui(ujson.getString("dui"));
                            lista.add(u);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    adapter.notifyDataSetChanged();
                },
                volleyError -> {
                    Toast.makeText(this, "Error al obtener datos",
                            Toast.LENGTH_SHORT).show();
                }
        );
        requestQueue.add(jsonArrayRequest);
    }
}
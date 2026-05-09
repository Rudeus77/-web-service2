package com.example.webservice;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private EditText txt_name, txt_age, txt_correo, txt_telefono, txt_dui;
    private Spinner spinner_sexo;
    private Button btn_enviar, btn_ver_lista;
    private RequestQueue requestQueue;
    private String URL;

    private boolean isEditingTelefono = false;
    private boolean isEditingDui      = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ── Vincular vistas ────────────────────────────────────────────────
        txt_name     = findViewById(R.id.txt_name);
        txt_age      = findViewById(R.id.txt_age);
        txt_correo   = findViewById(R.id.txt_correo);
        txt_telefono = findViewById(R.id.txt_telefono);
        txt_dui      = findViewById(R.id.txt_dui);
        spinner_sexo = findViewById(R.id.spinner_sexo);
        btn_enviar   = findViewById(R.id.btn_enviar);
        btn_ver_lista = findViewById(R.id.btn_ver_lista);

        URL = "http://192.168.0.20:8080/api/";
        requestQueue = Volley.newRequestQueue(this);

        // ── Spinner de sexo ────────────────────────────────────────────────
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Masculino", "Femenino", "Otro"}
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner_sexo.setAdapter(spinnerAdapter);

        // ── TextWatcher — Teléfono (####-####) ────────────────────────────
        txt_telefono.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditingTelefono) return;
                isEditingTelefono = true;

                String digits = s.toString().replaceAll("[^\\d]", "");

                if (digits.length() > 8) {
                    digits = digits.substring(0, 8);
                }

                String formatted;
                if (digits.length() > 4) {
                    formatted = digits.substring(0, 4) + "-" + digits.substring(4);
                } else {
                    formatted = digits;
                }

                txt_telefono.setText(formatted);
                txt_telefono.setSelection(formatted.length());

                isEditingTelefono = false;
            }
        });

        // ── TextWatcher — DUI (########-#) ────────────────────────────────
        txt_dui.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditingDui) return;
                isEditingDui = true;

                String digits = s.toString().replaceAll("[^\\d]", "");

                if (digits.length() > 9) {
                    digits = digits.substring(0, 9);
                }

                String formatted;
                if (digits.length() > 8) {
                    formatted = digits.substring(0, 8) + "-" + digits.substring(8);
                } else {
                    formatted = digits;
                }

                txt_dui.setText(formatted);
                txt_dui.setSelection(formatted.length());

                isEditingDui = false;
            }
        });

        // ── Botón Enviar ───────────────────────────────────────────────────
        btn_enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name     = txt_name.getText().toString();
                String age      = txt_age.getText().toString();
                String sexo     = spinner_sexo.getSelectedItem().toString();
                String correo   = txt_correo.getText().toString();
                String telefono = txt_telefono.getText().toString();
                String dui      = txt_dui.getText().toString();

                if (!name.isEmpty() && !age.isEmpty() && !correo.isEmpty()
                        && !telefono.isEmpty() && !dui.isEmpty()) {
                    setDataToServer(name, age, sexo, correo, telefono, dui);
                } else {
                    Toast.makeText(MainActivity.this,
                            "Por favor, completa todos los campos",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // ── Botón Ver Lista ────────────────────────────────────────────────
        btn_ver_lista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ListaActivity.class);
                startActivity(intent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // ── onResume: se ejecuta al volver de ListaActivity ───────────────────
    @Override
    protected void onResume() {
        super.onResume();
        cleanForm();
    }

    // ── Enviar datos al servidor ───────────────────────────────────────────
    private void setDataToServer(String name, String age, String sexo,
                                 String correo, String telefono, String dui) {
        setLoadingRequest(btn_enviar, false);

        JSONObject json = new JSONObject();
        try {
            json.put("name",     name);
            json.put("age",      age);
            json.put("sexo",     sexo);
            json.put("correo",   correo);
            json.put("telefono", telefono);
            json.put("dui",      dui);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                URL,
                json,
                response -> {
                    try {
                        String message = response.getString("message");
                        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    setLoadingRequest(btn_enviar, true);
                    cleanForm();
                },
                volleyError -> {
                    Toast.makeText(this, "Error al enviar datos",
                            Toast.LENGTH_SHORT).show();
                    setLoadingRequest(btn_enviar, true);
                }
        );

        requestQueue.add(jsonObjectRequest);
    }

    // ── Helpers ────────────────────────────────────────────────────────────
    private void setLoadingRequest(Button button, boolean status) {
        button.setText(status ? "Enviar" : "Cargando...");
        button.setEnabled(status);
    }

    private void cleanForm() {
        txt_name.setText("");
        txt_age.setText("");
        txt_correo.setText("");
        txt_telefono.setText("");
        txt_dui.setText("");
        spinner_sexo.setSelection(0);
    }
}
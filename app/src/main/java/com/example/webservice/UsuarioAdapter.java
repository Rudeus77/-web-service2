package com.example.webservice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class UsuarioAdapter extends ArrayAdapter<usuario> {

    private Context context;
    private ArrayList<usuario> lista;

    public UsuarioAdapter(Context context, ArrayList<usuario> lista) {
        super(context, R.layout.item_usuario, lista);
        this.context = context;
        this.lista   = lista;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // Reutilizar vista si ya existe, sino inflar el layout
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_usuario, parent, false);
        }

        // Obtener el usuario en esta posición de la lista
        usuario u = lista.get(position);

        // Vincular cada TextView con su dato
        TextView tvNombre   = convertView.findViewById(R.id.item_nombre);
        TextView tvEdad     = convertView.findViewById(R.id.item_edad);
        TextView tvSexo     = convertView.findViewById(R.id.item_sexo);
        TextView tvCorreo   = convertView.findViewById(R.id.item_correo);
        TextView tvTelefono = convertView.findViewById(R.id.item_telefono);
        TextView tvDui      = convertView.findViewById(R.id.item_dui);

        // Asignar los valores, con validación por si el campo viene vacío
        tvNombre.setText(u.getName() != null ? u.getName() : "Sin nombre");
        tvEdad.setText("Edad: " + u.getAge());
        tvSexo.setText(u.getSexo() != null ? u.getSexo() : "No especificado");
        tvCorreo.setText("✉ " + (u.getCorreo() != null ? u.getCorreo() : "Sin correo"));
        tvTelefono.setText("☎ " + (u.getTelefono() != null ? u.getTelefono() : "Sin teléfono"));
        tvDui.setText("DUI: " + (u.getDui() != null ? u.getDui() : "Sin DUI"));

        return convertView;
    }
}
package com.example.webservice;

public class usuario {
    private String name;
    private int    age;
    private String sexo;
    private String correo;
    private String telefono;
    private String dui;

    public usuario() {}

    public usuario(String name, int age, String sexo,
                   String correo, String telefono, String dui) {
        this.name     = name;
        this.age      = age;
        this.sexo     = sexo;
        this.correo   = correo;
        this.telefono = telefono;
        this.dui      = dui;
    }

    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }

    public int getAge()                 { return age; }
    public void setAge(int age)         { this.age = age; }

    public String getSexo()             { return sexo; }
    public void setSexo(String sexo)    { this.sexo = sexo; }

    public String getCorreo()              { return correo; }
    public void setCorreo(String correo)   { this.correo = correo; }

    public String getTelefono()                { return telefono; }
    public void setTelefono(String telefono)   { this.telefono = telefono; }

    public String getDui()             { return dui; }
    public void setDui(String dui)     { this.dui = dui; }

    @Override
    public String toString() {
        // Esto es lo que se muestra en cada fila del ListView
        return name + " | DUI: " + dui + " | " + correo;
    }
}
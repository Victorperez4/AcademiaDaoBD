package com.ejemplodao.models;

public class Estudiante {

    private String dni;
    private String nombre;
    private String apellido;
    private String direccion;
    private String fecha_nacimiento;
    private int cp;
    private int telefono;

    public Estudiante() {
    }

    public Estudiante(String dni, String nombre, String apellido, String direccion, String fecha_nacimiento, int cp, int telefono) {
    this.dni = dni;
    this.nombre = nombre;
    this.apellido = apellido;
    this.direccion = direccion;
    this.fecha_nacimiento = fecha_nacimiento;
    this.cp = cp;
    this.telefono = telefono;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

        public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

        public String getFechaNacimiento() {
        return fecha_nacimiento;
    }

    public void setFechaNacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public int getCp() {
        return cp;
    }

    public void setCp(int cp) {
        this.cp = cp;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Estudiante{" + "DNI=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", fecha nacimiento=" + fecha_nacimiento + ", CP=" + cp + ", telefono=" + telefono + "}";
    }

    
}

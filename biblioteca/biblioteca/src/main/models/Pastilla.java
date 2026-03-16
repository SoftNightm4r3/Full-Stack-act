package com.biblioteca.biblioteca;

public class Pastilla {
    private int id;
    private String nombre;
    private int precio;
    private String dosis;

    public Pastilla () {

    }

    public Pastilla (int id, String nombre, int precio, String dosis){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.dosis = dosis;
    }

    Pastilla pastilla1 = new Pastilla(1, "Paracetamol", 4000, "50(mg)");

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getPrecio(){
        return precio;
    }

    public void setPrecio(int precio){
        this.precio = precio;
    }

    public String getDosis(){
        return dosis;
    }

    public void setDosis(String dosis){
        this.dosis = dosis;
    }
}
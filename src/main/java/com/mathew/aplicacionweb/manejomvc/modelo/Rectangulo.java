package com.mathew.aplicacionweb.manejomvc.modelo;

/*
 * Author: Mathew Lara
 * Fecha y version: 25/11/2025 version: 1.0
 * Descripcion: Esta clase modela la entidad Rectangulo.
 * Funciona como un JavaBean con atributos privados, constructores
 * y metodos getters/setters. Ademas incluye la logica para calcular su area.
 */
public class Rectangulo {
    // Atributos privados que definen las dimensiones del rectangulo
    private int base;
    private int altura;

    // Constructor vacio requerido por la especificacion de JavaBeans
    public Rectangulo() {
    }

    // Constructor con parametros para inicializar el objeto facilmente
    public Rectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    // Metodo para obtener el valor de la base
    public int getBase() {
        return base;
    }

    // Metodo para establecer un nuevo valor a la base
    public void setBase(int base) {
        this.base = base;
    }

    // Metodo para obtener el valor de la altura
    public int getAltura() {
        return altura;
    }

    // Metodo para establecer un nuevo valor a la altura
    public void setAltura(int altura) {
        this.altura = altura;
    }

    // Metodo propio del negocio que calcula el area (base * altura)
    public double getArea(){
        double area = this.base*this.altura;
        return area;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */
public class Opcion {
    // Atributos de la clase
    private String descripcion;
    private int idDestino;

    // Metodo constructor
    public Opcion(String descripcion, int idDestino) {
        this.descripcion = descripcion;
        this.idDestino = idDestino;
    }

    // Getters de los atributos
    public String getDescripcion() {
        return descripcion;
    }

    public int getIdDestino() {
        return idDestino;
    }
}

    


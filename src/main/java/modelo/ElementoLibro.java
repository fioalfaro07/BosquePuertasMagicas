/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */
public class ElementoLibro {

    //crear atributos de la clase
    private int id;
    private String titulo;
    
    //metodo constructor
    public ElementoLibro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    //getters de los atributos
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

}



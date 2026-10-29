/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */
public abstract class Pagina extends ElementoLibro {

    // Atributos de la clase
    private String contenido;

    // Metodo constructor
    public Pagina(int id, String titulo, String contenido) {
        super(id, titulo);
        this.contenido = contenido;
    }

    // Getter del atributo
    public String getContenido() {
        return contenido;
    }

    // Metodo abstracto
    public abstract String obtenerContenido();
}

    


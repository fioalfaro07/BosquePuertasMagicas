/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */
public class PaginaFinal extends Pagina {

    // Moraleja que deja el final de la historia
    private String moraleja;

    // Constructor
    public PaginaFinal(int id, String titulo,
            String contenido, String moraleja) {

        super(id, titulo, contenido);
        this.moraleja = moraleja;
    }

    // Devuelve la moraleja
    public String getMoraleja() {
        return moraleja;
    }

    // Devuelve el contenido de la pagina
    @Override
    public String obtenerContenido() {
        return getContenido();
    }
}

    


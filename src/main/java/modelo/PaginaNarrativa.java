/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */

public class PaginaNarrativa extends Pagina {

    // Atributo de la clase
    private int idSiguientePagina;

    // Metodo constructor
    public PaginaNarrativa(int id, String titulo,
            String contenido, int idSiguientePagina) {

        super(id, titulo, contenido);
        this.idSiguientePagina = idSiguientePagina;
    }

    // Getter del atributo
    public int getIdSiguientePagina() {
        return idSiguientePagina;
    }

    // Implementacion del metodo abstracto
    @Override
    public String obtenerContenido() {
        return getContenido();
    }
}

    


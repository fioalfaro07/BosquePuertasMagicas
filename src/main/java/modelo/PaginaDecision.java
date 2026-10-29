/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author fioal
 */

public class PaginaDecision extends Pagina implements Interactuable {
    // Lista de opciones disponibles
    private ArrayList<Opcion> opciones;

    // Constructor
    public PaginaDecision(int id, String titulo, String contenido) {
        super(id, titulo, contenido);
        this.opciones = new ArrayList<>();
    }

    // Agrega una opcion a la pagina
    public void agregarOpcion(Opcion opcion) {
        opciones.add(opcion);
    }

    // Devuelve las opciones disponibles
    public ArrayList<Opcion> getOpciones() {
        return opciones;
    }

    // Devuelve el destino de la opcion elegida
    @Override
    public int elegirOpcion(int indice) {
        if (indice >= 0 && indice < opciones.size()) {
            return opciones.get(indice).getIdDestino();
        }

        return -1;
    }

    // Obtiene el contenido de la pagina
    @Override
    public String obtenerContenido() {
        return getContenido();
    }
}

    


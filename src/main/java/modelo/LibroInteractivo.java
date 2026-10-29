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
public class LibroInteractivo {

    // Lista que almacena las paginas del libro
    private ArrayList<Pagina> paginas;

    // Constructor
    public LibroInteractivo() {
        this.paginas = new ArrayList<>();
    }

    // Agrega una pagina al libro
    public void agregarPagina(Pagina pagina) {
        paginas.add(pagina);
    }

    // Busca una pagina por su identificador
    public Pagina buscarPagina(int id) {

        for (Pagina pagina : paginas) {
            if (pagina.getId() == id) {
                return pagina;
            }
        }

        return null;
    }

    // Devuelve la lista de paginas
    public ArrayList<Pagina> getPaginas() {
        return paginas;
    }
}

    


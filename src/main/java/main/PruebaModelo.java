/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import modelo.LibroInteractivo;

import modelo.Pagina;

import modelo.PaginaNarrativa;
/**
 *
 * @author fioal
 */
public class PruebaModelo {

    public static void main(String[] args) {

        LibroInteractivo libro = new LibroInteractivo();

        PaginaNarrativa pagina1 = new PaginaNarrativa(
                1,
                "Inicio",
                "Lila entra a un bosque magico.",
                2
        );

        libro.agregarPagina(pagina1);

        Pagina paginaEncontrada = libro.buscarPagina(1);

        System.out.println(paginaEncontrada.getTitulo());
        System.out.println(paginaEncontrada.obtenerContenido());

    }
}

    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */
public class Capitulo {
    
    private int numero;
    private String titulo;
    private String objetivo;
    private String explicacion;

    public Capitulo(int numero, String titulo,
            String objetivo, String explicacion) {

        this.numero = numero;
        this.titulo = titulo;
        this.objetivo = objetivo;
        this.explicacion = explicacion;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public String getExplicacion() {
        return explicacion;
    }
   
}

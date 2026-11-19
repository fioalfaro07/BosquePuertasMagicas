/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fioal
 */
public class Pregunta {

    private int capitulo;
    private String enunciado;
    private String[] opciones;
    private int respuestaCorrecta;
    private String explicacion;

    public Pregunta(int capitulo, String enunciado,
            String[] opciones, int respuestaCorrecta,
            String explicacion) {

        this.capitulo = capitulo;
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
        this.explicacion = explicacion;
    }

    public int getCapitulo() {
        return capitulo;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public String getExplicacion() {
        return explicacion;
    }

    public boolean verificarRespuesta(int respuesta) {
        return respuesta == respuestaCorrecta;
    }
}

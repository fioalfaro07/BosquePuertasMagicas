/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author fioal
 */
import javax.swing.JOptionPane;
import modelo.Capitulo;
import modelo.LibroInteractivo;
import modelo.Pregunta;
import modelo.Pagina;
import modelo.PaginaNarrativa;
import modelo.Interactuable;
import vista.PanelLectura;
import vista.VistaPrincipal;
import vista.vistaActividades;
import vista.vistaResultados;

public class ControladorLibro {

    private LibroInteractivo libro;
    private VistaPrincipal vista;

    private PanelLectura panelL;
    private vistaActividades panelActi;

    private int preguntaActual = 0;
    private int paginaActual = 1;

    public ControladorLibro() {
        libro = new LibroInteractivo();
    }

    public void iniciar() {
        vista = new VistaPrincipal();
        vista.setControlador(this);
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);

    }

    public void empezarHistoria() {

        panelL = new PanelLectura();//el new PanelLectura hace que se inicie el panel de lectura, o sea las imagenes
        panelL.setControlador(this);

        vista.setContentPane(panelL); //cambia la portada por un panel nuevo y así se va cambiando las páginas.
        vista.revalidate();
        //y estos dos terminan actualizando cada interfaz.
        vista.repaint();

    }

    private int obtenerDestino(int idPagina, int opcion) {

        Pagina pagina = libro.buscarPagina(idPagina);

        if (pagina instanceof Interactuable) {

            Interactuable decision = (Interactuable) pagina;

            return decision.elegirOpcion(opcion);
        }

        return -1;
    }

    private void mostrarPagina(int idPagina) {

        Pagina pagina = libro.buscarPagina(idPagina);

        if (pagina == null) {
            return;
        }

        // Uso del polimorfismo
        System.out.println(pagina.obtenerContenido());

        String imagen = "";

        switch (idPagina) {

            case 1:
                imagen = "Escena1.png";
                break;

            case 2:
                imagen = "Escena2.png";
                break;

            case 3:
            case 4:
                imagen = "Escena3.png";
                break;

            case 5:
            case 6:
                imagen = "Escena4.png";
                break;

            case 7:
                imagen = "Escena5.png";
                break;

            case 8:
                imagen = "Escena6.png";
                break;

            case 9:
                imagen = "Escena7.png";
                break;

            case 10:
                imagen = "Escena8.png";
                break;

            default:
                return;
        }

        panelL.cambiarEscena(imagen);
    }

    public void avanzarEscena() {

        Pagina pagina = libro.buscarPagina(paginaActual);

        if (pagina instanceof PaginaNarrativa) {

            PaginaNarrativa narrativa = (PaginaNarrativa) pagina;

            paginaActual = narrativa.getIdSiguientePagina();

            mostrarPagina(paginaActual);
        }
    }

    public void elegirPuertaAzul() {

        int destino = obtenerDestino(2, 1);

        mostrarPagina(destino);
    }

    public void elegirPuertaAmarilla() {

        int destino = obtenerDestino(2, 0);

        mostrarPagina(destino);
    }

    public void ayudarConejo() {

        int destino = obtenerDestino(4, 0);

        mostrarPagina(destino);
    }

    public void dejarConejo() {

        int destino = obtenerDestino(4, 1);

        mostrarPagina(destino);
    }

    public void esperarPuente() {

        int destino = obtenerDestino(6, 0);

        mostrarPagina(destino);
    }

    public void cruzarPuente() {

        int destino = obtenerDestino(6, 1);

        mostrarPagina(destino);
    }

    public void iniciarActividades() {

        panelActi = new vistaActividades();
        panelActi.setControlador(this);

        cargarPreguntaActual();

        panelActi.iniciarTemporizador();

        vista.setContentPane(panelActi);
        vista.pack();
        vista.revalidate();
        vista.repaint();
    }

    private void mostrarInformacionCapitulo(Capitulo capitulo) {

        JOptionPane.showMessageDialog(
                vista,
                "Capítulo " + capitulo.getNumero()
                + ": " + capitulo.getTitulo()
                + "\n\nObjetivo de aprendizaje:\n"
                + capitulo.getObjetivo()
                + "\n\nExplicación:\n"
                + capitulo.getExplicacion(),
                "Información del capítulo",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    //este metodo hace que se vaya sumando las preguntas hasta llegar a la 15
    public void cargarPreguntaActual() {

        Pregunta pregunta = libro.getPreguntas().get(preguntaActual);

        String[] opciones = pregunta.getOpciones();

        Capitulo capitulo = libro.buscarCapitulo(
                pregunta.getCapitulo()
        );

        if (preguntaActual % 5 == 0) {
            mostrarInformacionCapitulo(capitulo);
        }

        panelActi.mostrarPregunta(
                pregunta.getEnunciado(),
                opciones[0],
                opciones[1],
                opciones[2]
        );

        panelActi.actualizarProgreso(
                preguntaActual + 1,
                libro.getPreguntas().size(),
                capitulo.getNumero(),
                capitulo.getTitulo()
        );
    }

    //simplemente envia un mensaje si la pregunta es valida
    public void responderPregunta(int respuesta) {

        Pregunta pregunta = libro.getPreguntas().get(preguntaActual);

        libro.registrarRespuesta(preguntaActual, respuesta);

        boolean correcta = pregunta.verificarRespuesta(respuesta);

        if (correcta) {
            panelActi.mostrarRetroalimentacion(
                    "<html>¡Respuesta correcta!<br>"
                    + pregunta.getExplicacion() + "</html>"
            );
        } else {
            panelActi.mostrarRetroalimentacion(
                    "<html>¡Respuesta incorrecta!<br>"
                    + pregunta.getExplicacion() + "</html>"
            );
        }
    }

    public void siguientePregunta() {
        preguntaActual++;

        if (preguntaActual < libro.getPreguntas().size()) {
            cargarPreguntaActual();
        } else {
            panelActi.detenerTemporizador();
            mostrarResultados();

        }
    }

    public void mostrarResultados() {
        vistaResultados panelR = new vistaResultados();
        panelR.setControlador(this);

        panelR.mostrarResultados(
                libro.getCorrectas(),
                libro.getIncorrectas(),
                libro.getPreguntas().size(),
                libro.getPorcentaje(),
                panelActi.getSegundos()
        );

        vista.setContentPane(panelR);
        vista.revalidate();
        vista.repaint();
    }

    //al tocar volver a jugar el juego inicia de cero   
    public void reiniciarLibro() {

        libro.reiniciarResultados();

        preguntaActual = 0;
        paginaActual = 1;

        vista.dispose();
        iniciar();
    }
}

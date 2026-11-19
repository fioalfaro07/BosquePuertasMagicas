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
    //lista que almacena las preguntas
    private ArrayList<Pregunta> preguntas = new ArrayList<>();
    // Lista que almacena los capitulos
    private ArrayList<Capitulo> capitulos = new ArrayList<>();

    // Contadores de resultados
    private int correctas;
    private int incorrectas;

    // Guarda las respuestas del usuario
    private int[] respuestasUsuario = new int[15];

    // Matriz de resultados por capitulo
    // Columna 0: correctas, columna 1: incorrectas
    private int[][] resultadosCapitulos = new int[3][2];

    // Constructor
    public LibroInteractivo() {
        this.paginas = new ArrayList<>();
        this.correctas = 0;
        this.incorrectas = 0;

        for (int i = 0; i < respuestasUsuario.length; i++) {
            respuestasUsuario[i] = -1;

        }
        cargarHistoria();
        cargarPreguntas();
        cargarCapitulos();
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

    //agrega la pregunta
    public void agregarPregunta(Pregunta pregunta) {
        preguntas.add(pregunta);
    }

    //devuelve la lista de preguntas 
    public ArrayList<Pregunta> getPreguntas() {
        return preguntas;
    }

    public void agregarCapitulo(Capitulo capitulo) {
        capitulos.add(capitulo);
    }

    public ArrayList<Capitulo> getCapitulos() {
        return capitulos;
    }

    public Capitulo buscarCapitulo(int numero) {

        for (int i = 0; i < capitulos.size(); i++) {

            if (capitulos.get(i).getNumero() == numero) {
                return capitulos.get(i);
            }
        }

        return null;
    }

    public void registrarRespuesta(int numeroPregunta, int respuesta) {

        if (numeroPregunta < 0 || numeroPregunta >= preguntas.size()
                || numeroPregunta >= respuestasUsuario.length) {
            return;
        }

        Pregunta pregunta = preguntas.get(numeroPregunta);

        if (respuesta < 0 || respuesta >= pregunta.getOpciones().length) {
            return;
        }

        // Evita registrar dos veces la misma pregunta
        if (respuestasUsuario[numeroPregunta] != -1) {
            return;
        }

        respuestasUsuario[numeroPregunta] = respuesta;

        int capitulo = pregunta.getCapitulo() - 1;

        if (pregunta.verificarRespuesta(respuesta)) {
            correctas++;
            resultadosCapitulos[capitulo][0]++;
        } else {
            incorrectas++;
            resultadosCapitulos[capitulo][1]++;
        }
    }

    public int getCorrectas() {
        return correctas;
    }

    public int getIncorrectas() {
        return incorrectas;
    }

    public int getTotalRespondidas() {
        return correctas + incorrectas;
    }

    public double getPorcentaje() {

        if (getTotalRespondidas() == 0) {
            return 0;
        }

        return (correctas * 100.0) / getTotalRespondidas();
    }

    public int getCorrectasCapitulo(int capitulo) {
        if (capitulo < 1 || capitulo > 3) {
            return 0;
        }

        return resultadosCapitulos[capitulo - 1][0];
    }

    public int getIncorrectasCapitulo(int capitulo) {
        if (capitulo < 1 || capitulo > 3) {
            return 0;
        }

        return resultadosCapitulos[capitulo - 1][1];
    }

    public void reiniciarResultados() {

        correctas = 0;
        incorrectas = 0;

        for (int i = 0; i < respuestasUsuario.length; i++) {
            respuestasUsuario[i] = -1;
        }
    }

    public void cargarCapitulos() {

        agregarCapitulo(new Capitulo(
                1,
                "El bosque magico",
                "Conocer a Lila, Tito y las puertas magicas.",
                "Lila entra en un bosque donde conoce a Tito, "
                + "un buho que le muestra dos puertas. "
                + "Cada puerta conduce a una aventura diferente."));

        agregarCapitulo(new Capitulo(
                2,
                "Las decisiones",
                "Comprender la importancia de tomar buenas decisiones.",
                "Durante su aventura, Lila encuentra un conejito "
                + "que necesita ayuda y un puente de estrellas. "
                + "Sus decisiones pueden cambiar el final de la historia."));

        agregarCapitulo(new Capitulo(
                3,
                "Las consecuencias",
                "Reconocer valores como la bondad, la empatia "
                + "y la paciencia.",
                "Cada decision tiene consecuencias. "
                + "Lila aprende que ayudar a los demas, "
                + "tener paciencia y reconocer los errores "
                + "nos permite ser mejores personas."));
    }

    public void cargarHistoria() {

        //intro de la historia
        agregarPagina(new PaginaNarrativa(
                1, "El bosque magico",
                "Lila se perdió en un bosque mágico. "
                + "Un buho llamado Tito le mostró dos puertas. ", 2));

        //primera decision
        PaginaDecision puertas = new PaginaDecision(
                2,
                "Las puertas mágicas",
                "Lila debe elegir una puerta para continuar."
        );

        puertas.agregarOpcion(
                new Opcion("Puerta amarilla", 3));

        puertas.agregarOpcion(
                new Opcion("Puerta azul", 5));

        agregarPagina(puertas);

        // Camino amarillo
        agregarPagina(new PaginaNarrativa(
                3,
                "El jardín de flores",
                "Lila encontró un conejito que necesitaba ayuda.",
                4));

        PaginaDecision conejo = new PaginaDecision(
                4,
                "Ayudar al conejito",
                "¿Qué debería hacer Lila?");

        conejo.agregarOpcion(
                new Opcion("Ayudar al conejito", 7));

        conejo.agregarOpcion(
                new Opcion("Continuar caminando", 8));

        agregarPagina(conejo);

        // Camino azul
        agregarPagina(new PaginaNarrativa(
                5,
                "El puente de estrellas",
                "Lila encontró un río y una tortuga. "
                + "El puente todavía no estaba iluminado.",
                6));

        PaginaDecision puente = new PaginaDecision(
                6,
                "Cruzar el puente",
                "¿Qué debería hacer Lila?");

        puente.agregarOpcion(
                new Opcion("Esperar al puente", 9));

        puente.agregarOpcion(
                new Opcion("Cruzar inmediatamente", 10));

        agregarPagina(puente);

        // Cuatro finales
        agregarPagina(new PaginaFinal(
                7,
                "Final de la bondad",
                "Lila ayudó al conejito y encontró el camino a casa.",
                "Ayudar a los demás es importante."));

        agregarPagina(new PaginaFinal(
                8,
                "Final de la empatía",
                "Lila siguió caminando y después reflexionó "
                + "sobre el conejito que había dejado atrás.",
                "Debemos pensar en los sentimientos de los demás."));

        agregarPagina(new PaginaFinal(
                9,
                "Final de la paciencia",
                "Lila esperó y logró cruzar el puente con seguridad.",
                "La paciencia nos ayuda a tomar buenas decisiones."));

        agregarPagina(new PaginaFinal(
                10,
                "Final del aprendizaje",
                "Lila intentó cruzar antes de tiempo, "
                + "pero regresó y decidió esperar.",
                "Podemos aprender de nuestros errores."));

    }

    public void cargarPreguntas() {

        // CAPITULO 1: EL BOSQUE MAGICO
        agregarPregunta(new Pregunta(
                1,
                "¿Como se llama la protagonista?",
                new String[]{"Lila", "Ana", "Sofia"},
                0,
                "Lila es la niña que explora el bosque magico."));

        agregarPregunta(new Pregunta(
                1,
                "¿Que animal acompaña a Lila?",
                new String[]{"Conejo", "Buho", "Tortuga"},
                1,
                "Tito es el buho que ayuda a Lila."));

        agregarPregunta(new Pregunta(
                1,
                "¿Cuantas puertas encuentra Lila?",
                new String[]{"Una", "Dos", "Tres"},
                1,
                "Lila encuentra una puerta amarilla y otra azul."));

        agregarPregunta(new Pregunta(
                1,
                "¿De que color es la puerta del jardin?",
                new String[]{"Azul", "Roja", "Amarilla"},
                2,
                "La puerta amarilla conduce al jardin de flores."));

        agregarPregunta(new Pregunta(
                1,
                "¿Que encuentra Lila en el bosque?",
                new String[]{"Puertas magicas", "Un castillo", "Un carro"},
                0,
                "Lila descubre dos puertas magicas en el bosque."));

        // CAPITULO 2: LAS DECISIONES
        agregarPregunta(new Pregunta(
                2,
                "¿Que animal encuentra Lila en el jardin?",
                new String[]{"Un conejo", "Un perro", "Un gato"},
                0,
                "Lila encuentra un conejito que necesita ayuda."));

        agregarPregunta(new Pregunta(
                2,
                "¿Que puede hacer Lila con el conejito?",
                new String[]{"Ignorarlo", "Ayudarlo", "Asustarlo"},
                1,
                "Ayudar al conejito demuestra bondad."));

        agregarPregunta(new Pregunta(
                2,
                "¿Que encuentra Lila despues de la puerta azul?",
                new String[]{"Una montaña", "Un rio", "Una casa"},
                1,
                "La puerta azul lleva a Lila hasta un rio."));

        agregarPregunta(new Pregunta(
                2,
                "¿Que animal encuentra Lila cerca del rio?",
                new String[]{"Una tortuga", "Un leon", "Un pajaro"},
                0,
                "Lila encuentra una tortuga cerca del puente."));

        agregarPregunta(new Pregunta(
                2,
                "¿Que debe hacer Lila antes de cruzar el puente?",
                new String[]{"Correr", "Saltar", "Esperar"},
                2,
                "Esperar a que el puente se ilumine es mas seguro."));

        // CAPITULO 3: LAS CONSECUENCIAS
        agregarPregunta(new Pregunta(
                3,
                "¿Que valor demuestra Lila al ayudar al conejito?",
                new String[]{"Bondad", "Egoismo", "Enojo"},
                0,
                "La bondad consiste en ayudar a los demas."));

        agregarPregunta(new Pregunta(
                3,
                "¿Que significa tener empatia?",
                new String[]{"Ignorar a otros",
                    "Comprender sus sentimientos",
                    "Reirse de otros"},
                1,
                "La empatia nos ayuda a comprender a los demas."));

        agregarPregunta(new Pregunta(
                3,
                "¿Que aprende Lila al esperar el puente?",
                new String[]{"Paciencia", "Desobediencia", "Egoismo"},
                0,
                "La paciencia permite tomar mejores decisiones."));

        agregarPregunta(new Pregunta(
                3,
                "¿Que podemos hacer cuando cometemos un error?",
                new String[]{"Rendirnos", "Aprender", "Enojarnos"},
                1,
                "Los errores nos permiten aprender y mejorar."));

        agregarPregunta(new Pregunta(
                3,
                "¿Que enseñanza nos deja la historia de Lila?",
                new String[]{"Tomar decisiones sin pensar",
                    "No ayudar a nadie",
                    "Ser amables y pensar antes de actuar"},
                2,
                "La historia enseña bondad, empatia y paciencia."));

    }

}

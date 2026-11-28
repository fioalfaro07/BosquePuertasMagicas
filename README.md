# Bosque de Puertas Mágicas

Libro interactivo educativo desarrollado en Java para el curso TM-2100 — Fundamentos de programación, Universidad de Costa Rica, Sede Regional del Pacífico, II semestre de 2026.

## Descripción y público meta

Dirigido al público infantil, el libro presenta la aventura de Lila y Tito en un bosque mágico. Las decisiones del lector conducen a diferentes finales y fomentan la bondad, la empatía, la paciencia y el aprendizaje a partir de las consecuencias de sus acciones.

## Integrantes

- Fiorella Alfaro
- Josiney Guzmán

## Funcionalidades

- Historia ilustrada con dos rutas y cuatro finales.
- Tres capítulos: El bosque mágico, Las decisiones y Las consecuencias.
- Presentación de objetivos y explicaciones de cada capítulo.
- Quince preguntas evaluables con retroalimentación educativa inmediata.
- Registro de aciertos y errores, porcentaje de desempeño y temporizador.
- Pantalla de resultados y opción de volver a jugar.
- Manejo de errores de carga de escenas.

## Requisitos

- JDK 26 (versión observada en la compilación del proyecto).
- Apache NetBeans con soporte Maven.
- Maven y conexión a Internet para descargar dependencias cuando sea necesario.
- Dependencia `org.netbeans.external:AbsoluteLayout:RELEASE220`, gestionada mediante Maven.

## Instalación y ejecución

1. Clonar el repositorio o descargarlo desde GitHub mediante **Code > Download ZIP**.

   ```bash
   git clone https://github.com/fioalfaro07/BosquePuertasMagicas.git
   ```

2. Si se descargó un ZIP, descomprimirlo.
3. En NetBeans, seleccionar **File > Open Project** y abrir la carpeta que contiene `pom.xml`.
4. Configurar el JDK compatible con el proyecto.
5. Ejecutar **Clean and Build**.
6. Ejecutar **Run Project (F6)**. La clase principal es `main.Main`.

## Estructura general

```text
BosquePuertasMagicas/
├── pom.xml
├── README.md
├── src/main/
│   ├── java/
│   │   ├── modelo/
│   │   ├── vista/
│   │   ├── controlador/
│   │   └── main/
│   └── resources/images/
└── docs/
```

El proyecto utiliza el patrón MVC: el modelo administra páginas, preguntas, capítulos y resultados; la vista presenta los componentes Swing; el controlador coordina las acciones del usuario y la comunicación entre ambos. Se aplican encapsulamiento, herencia, abstracción, polimorfismo, la interfaz `Interactuable`, arreglos unidimensionales y bidimensionales, `ArrayList` y un temporizador `javax.swing.Timer`.

## Documentación

- [Manual de usuario](docs/Manual_de_Usuario_Bosque_Puertas_Magicas.docx)
- [Documentación técnica](docs/Documentacion_Tecnica_Bosque_Puertas_Magicas.docx)
- [Matriz de casos de prueba](docs/Matriz_Casos_de_Prueba_Bosque_Puertas_Magicas.docx)
- [Diagrama UML final](docs/UML_Bosque_Puertas_Magicas.png)
- [Fuente editable del UML](docs/UML_Bosque_Puertas_Magicas.dot)

## Limitaciones actuales

La lectura avanza según las decisiones del usuario. No dispone de navegación hacia atrás ni de regreso directo al menú durante la lectura; se puede reiniciar al finalizar la evaluación. Los capítulos se recorren secuencialmente. El temporizador continúa durante los diálogos de los capítulos 2 y 3.

## Repositorio

[GitHub — BosquePuertasMagicas](https://github.com/fioalfaro07/BosquePuertasMagicas) · Rama `main`.

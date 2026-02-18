# **App de Descarga Simulada Android**

Este proyecto consiste en una aplicación de Android desarrollada en Kotlin que simula la descarga de un archivo de **5,0 MB**. El objetivo principal es demostrar el manejo de tareas en segundo plano (Programación Asíncrona) para mantener una interfaz de usuario fluida.

## **Funcionalidades**

    Simulación de Descarga: Ejecución de procesos en segundo plano utilizando Thread para no bloquear el hilo principal (UI).


    Control de Estados: Implementación de funciones para Iniciar, Pausar y Detener/Cancelar la descarga.


    Feedback en Tiempo Real: Visualización del progreso mediante una barra horizontal, una barra circular animada y el cálculo dinámico de Megabytes descargados.


    Comunicación entre Hilos: Uso de Handler para actualizar los elementos visuales desde el hilo secundario.


    Interfaz Dinámica: Al completar el 100%, se habilita un botón de "Abrir" y se muestra una imagen de confirmación visual.


## **Tecnologías y Herramientas**


    IDE: Android Studio 


    Lenguaje: Kotlin


    Conceptos clave: Programación asíncrona, Threads, Handlers y Material Design.

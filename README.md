# 🐍 Juego de la Serpiente (Snake Game en Java)

Implementación clásica del juego de la serpiente desarrollada en **Java** utilizando la librería **Lanterna** para el renderizado en consola y ventana gráfica. El proyecto está adaptado para ejecutarse de forma multiplataforma tanto en **Windows** como en **Linux** (con o sin entorno gráfico).

---

## ✨ Características

- **Compatibilidad multiplataforma:** Detecta automáticamente si el entorno dispone de interfaz gráfica (`SwingTerminalFrame`) o si se ejecuta en modo consola/headless (`DefaultTerminalFactory`), funcionando sin errores en Windows, Linux Desktop y servidores/terminales Linux.
- **Controles fluidos:** Soporte tanto para teclas `W`, `A`, `S`, `D` como para las flechas de dirección del teclado, evitando giros imposibles de 180 grados.
- **Sistema de puntuación:** Crecimiento dinámico de la serpiente al recoger comida (`$`) y contador de puntos al finalizar la partida.
- **Menú interactivo:** Acceso rápido a la partida, instrucciones de juego y salida limpia del programa.

---

## ⚙️ Archivos de configuración JSON (`.vscode/`)

El repositorio incluye dos archivos en formato JSON dentro de la carpeta `.vscode/` para que cualquier persona que abra el proyecto en **Visual Studio Code** pueda ejecutarlo directamente pulsando `F5` sin configurar nada a mano:

- **`.vscode/settings.json`:** Vincula automáticamente la librería `lanterna-3.1.5.jar` al *classpath* del proyecto Java (`java.project.referencedLibraries`). Esto evita errores de compilación al importar las clases de Lanterna tanto en Windows como en Linux.
- **`.vscode/launch.json`:** Define el perfil de ejecución de la clase principal (`Serpiente`) forzando el uso de la terminal integrada (`"console": "integratedTerminal"`). Esto es imprescindible para que la lectura de teclas y el renderizado en modo texto de Lanterna funcionen correctamente en entornos sin interfaz gráfica.

---

## 🛠️ Requisitos

- **Java JDK 17** o superior (probado en Java 21 / 25).
- Librería **Lanterna 3.1.5** (incluida en el repositorio como `lanterna-3.1.5.jar`).

---

## 🚀 Instalación y Ejecución

### 1. Clonar el repositorio
```bash
git clone [https://github.com/seiroro24-gif/Snake-Game-Java.git](https://github.com/seiroro24-gif/Snake-Game-Java.git)
cd Snake-Game-Java
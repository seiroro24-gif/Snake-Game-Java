# 🐍 Juego de la serpiente

Juego clásico de **Snake** desarrollado en Java y ejecutado desde una terminal. Utiliza [Lanterna](https://github.com/mabe02/lanterna) para dibujar el tablero, leer las teclas y mostrar el juego en una ventana o terminal.

## Características

- Tablero de 20 filas y 40 columnas.
- Movimiento con `W`, `A`, `S`, `D` o las flechas del teclado.
- Prevención de giros de 180 grados.
- Crecimiento de la serpiente al recoger la comida (`$`).
- Puntuación basada en la longitud conseguida.
- Menú con opciones para jugar, consultar las instrucciones y salir.
- Compatibilidad con entornos con interfaz gráfica y terminales sin interfaz gráfica.

## Requisitos

- Java JDK 17 o superior.
- Visual Studio Code con la extensión **Extension Pack for Java**.
- Lanterna 3.1.5, incluida en el repositorio como `lanterna-3.1.5.jar`.

## Ejecución

### Visual Studio Code

1. Abre la carpeta del proyecto.
2. Abre `Serpiente.java`.
3. Ejecuta el proyecto con `F5` o selecciona **Run Java**.

La configuración incluida en `.vscode/launch.json` permite usar el terminal integrado de VS Code.

### Terminal

Desde la carpeta del proyecto, primero compila:

```bash
javac -cp "lanterna-3.1.5.jar" -d out Serpiente.java
```

Después ejecuta el programa.

En Linux o macOS:

```bash
java -cp "out:lanterna-3.1.5.jar" Serpiente
```

En Windows:

```powershell
java -cp "out;lanterna-3.1.5.jar" Serpiente
```

## Controles

| Tecla | Acción |
|---|---|
| `W` o flecha arriba | Mover hacia arriba |
| `A` o flecha izquierda | Mover hacia la izquierda |
| `S` o flecha abajo | Mover hacia abajo |
| `D` o flecha derecha | Mover hacia la derecha |
| `3` | Finalizar el programa |
| `Enter` | Confirmar opciones del menú |

En el menú, selecciona `1` para jugar o `2` para consultar las instrucciones.

## Archivos del proyecto

```text
Snake-Game-Java/
├── .vscode/
│   ├── launch.json
│   └── settings.json
├── Serpiente.java
├── lanterna-3.1.5.jar
└── README.md
```

## Uso de Lanterna

Lanterna permite representar caracteres en una terminal y procesar pulsaciones del teclado sin utilizar una interfaz gráfica tradicional.

- `TerminalScreen` crea y controla la pantalla.
- `TextGraphics` dibuja los caracteres del tablero.
- `pollInput()` obtiene las teclas pulsadas.
- `SwingTerminalFrame` permite abrir una ventana cuando se dispone de entorno gráfico.
- `DefaultTerminalFactory` permite utilizar una terminal convencional en sistemas sin interfaz gráfica.

## Pasos seguidos durante el desarrollo

1. Creación de la matriz que representa el tablero.
2. Generación aleatoria de la posición inicial y de la comida.
3. Implementación de las teclas y direcciones válidas.
4. Implementación del movimiento y crecimiento de la serpiente.
5. Comprobación de colisiones con muros y con el propio cuerpo.
6. Añadida una pantalla de fin de partida y contador de puntuación.
7. Incorporación de soporte para terminal y ventana Swing.
8. Configuración de VS Code y de la dependencia Lanterna.

## Posibles mejoras futuras

- Refactorizar la representación de la serpiente para separar los segmentos como objetos.
- Añadir niveles de velocidad.
- Guardar y mostrar la puntuación máxima.
- Mostrar el tablero completo en una sola clase auxiliar.
- Añadir pruebas unitarias para movimiento y colisiones.
- Evitar el uso de `e.printStackTrace()` en el flujo normal de ejecución.

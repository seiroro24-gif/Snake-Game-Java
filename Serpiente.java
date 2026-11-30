import java.awt.GraphicsEnvironment;
import java.io.IOException;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFrame;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Serpiente {
    static Scanner tecl = new Scanner(System.in);

    public static void main(String[] args) {
        while (ejecutarMenu()) {
            Screen screen = null;
            Terminal terminal = null;
            try {
                // 1. Crear terminal según el sistema (Windows/Linux con GUI vs Linux sin GUI)
                if (GraphicsEnvironment.isHeadless()) {
                    DefaultTerminalFactory factory = new DefaultTerminalFactory();
                    factory.setPreferTerminalEmulator(false);
                    terminal = factory.createTerminal();
                } else {
                    SwingTerminalFrame swingTerminal = new SwingTerminalFrame("Serpiente");
                    swingTerminal.setVisible(true);
                    swingTerminal.toFront();
                    swingTerminal.requestFocus();
                    if (swingTerminal.getContentPane().getComponentCount() > 0) {
                        swingTerminal.getContentPane().getComponent(0).requestFocusInWindow();
                    }
                    terminal = swingTerminal;
                }

                screen = new TerminalScreen(terminal);
                screen.startScreen();
                screen.setCursorPosition(null);

                // 2. Inicialización del estado del juego
                int[][] tablero = new int[20][40];
                crearTablero(tablero);
                
                List<Integer> serpiente = new ArrayList<>();
                serpiente.add(1);
                
                generarComida(tablero);

                boolean jugando = true;
                char direccionActual = 'd';

                // 3. Bucle principal de la partida
                while (jugando) {
                    imprimirTablero(screen, tablero, direccionActual);

                    // Leer tecla si se ha pulsado alguna
                    char teclaPulsada = pedirTecla(screen);
                    if (teclaPulsada != 'x' && esGiroValido(direccionActual, teclaPulsada)) {
                        direccionActual = teclaPulsada;
                    }

                    // Mover serpiente y comprobar colisiones
                    jugando = procesarTurno(serpiente, tablero, direccionActual);

                    Thread.sleep(180);
                }

                // Cartel de Game Over
                TextGraphics tg = screen.newTextGraphics();
                tg.putString(11, 9, "=== GAME OVER ===");
                tg.putString(13, 11, "Puntuacion: " + (serpiente.size() - 1));
                screen.refresh();
                Thread.sleep(2000);

                screen.stopScreen();
                cerrarTerminal(terminal);

            } catch (Exception e) {
                if (screen != null) {
                    try {
                        screen.stopScreen();
                    } catch (IOException ignored) {}
                }
                cerrarTerminal(terminal);
                e.printStackTrace();
                System.out.println("ERROR: " + e.getMessage());
                System.out.println("Pulsa ENTER para volver al menú...");
                tecl.nextLine();
            }
        }
        
        System.out.println("Saliendo del programa...");
    }

    private static void cerrarTerminal(Terminal terminal) {
        if (terminal == null) return;
        try {
            if (terminal instanceof SwingTerminalFrame) {
                ((SwingTerminalFrame) terminal).dispose();
            } else {
                terminal.close();
            }
        } catch (IOException ignored) {}
    }

    public static boolean ejecutarMenu() {
        int opcion = 0;
        boolean jugar = true;
        while (opcion != 3 && opcion != 1) {
            opcion = imprimirMenu();
            switch (opcion) {
                case 1 -> jugar = true;
                case 2 -> {
                    imprimirInstrucciones();
                    tecl.nextLine();
                }
                case 3 -> jugar = false;
                default -> System.out.println("Opción no válida, pruebe de nuevo.");
            }
        }   
        return jugar;
    }

    public static boolean esGiroValido(char teclaActual, char teclaNueva) {
        List<Character> teclas = new ArrayList<>();
        teclas.add('w');
        teclas.add('a');
        teclas.add('s');
        teclas.add('d');

        return (teclas.indexOf(teclaActual) % 2 == 0 && teclas.indexOf(teclaNueva) % 2 != 0) || 
               (teclas.indexOf(teclaActual) % 2 != 0 && teclas.indexOf(teclaNueva) % 2 == 0);
    }

    public static void imprimirTablero(Screen screen, int[][] tablero, char direccionActual) throws IOException {
        TextGraphics graphics = screen.newTextGraphics();
        
        for (int y = 0; y < tablero.length; y++) {
            for (int x = 0; x < tablero[0].length; x++) {
                int valorTablero = tablero[y][x];
                char caracter = switch (valorTablero) {
                    case -3 -> '|';
                    case -2 -> '-';
                    case -1 -> '$';
                    case 0  -> ' ';
                    case 1 -> switch (direccionActual) {
                        case 'd' -> '>';
                        case 'w' -> '^';
                        case 'a' -> '<';
                        default -> 'v';
                    };
                    default -> '#';
                };
                graphics.setCharacter(x, y, caracter);
            }
        }
        screen.refresh();
    }

    public static int imprimirMenu() {
        System.out.printf("%n1. Empezar/seguir%n" +
            "2. Instrucciones%n" +
            "3. Finalizar%n"
        );
        
        String entrada = tecl.nextLine();
        try {
            int opcion = Integer.parseInt(entrada.trim());
            return (opcion >= 1 && opcion <= 3) ? opcion : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void imprimirInstrucciones() {
        System.out.printf("%n========= MENU =========%n" +
            "- Para moverse se usan las teclas:%n" +
            "   · W / Flecha arriba: ir arriba%n" +
            "   · A / Flecha izquierda: ir a la izquierda%n" +
            "   · S / Flecha abajo: ir abajo%n" +
            "   · D / Flecha derecha: ir a la derecha%n" +
            "- Pulse ENTER para volver al menú%n"
        );
    }

    public static char pedirTecla(Screen screen) throws IOException {
        KeyStroke teclaPulsada = screen.pollInput();
        
        if (teclaPulsada == null) {
            return 'x';
        }
        
        if (teclaPulsada.getKeyType() == KeyType.Character) {
            char caracter = teclaPulsada.getCharacter();
            return switch (Character.toLowerCase(caracter)) {
                case 'w', 'a', 's', 'd' -> Character.toLowerCase(caracter);
                default -> 'x';
            };
        }

        return switch (teclaPulsada.getKeyType()) {
            case ArrowUp -> 'w';
            case ArrowLeft -> 'a';
            case ArrowDown -> 's';
            case ArrowRight -> 'd';
            default -> 'x';
        };
    }

    public static int encontrarNumeroTablero(int[][] tablero, int numero, char opcion) {
        for (int y = 0; y < tablero.length; y++) {
            for (int x = 0; x < tablero[0].length; x++) {
                if (tablero[y][x] == numero) {
                    return opcion == 'x' ? x : y;
                }
            }
        }
        return 0;
    }
    
    public static int numAleatorio(int minimo, int maximo) {
        return (int) (Math.random() * (maximo - minimo + 1)) + minimo;
    }

    public static void crearTablero(int[][] tablero) {
        int aleatorioX = numAleatorio(5, 15);
        int aleatorioY = numAleatorio(5, 15);
        for (int y = 0; y < tablero.length; y++) {
            for (int x = 0; x < tablero[0].length; x++) {
                if (y == 0 || y == tablero.length - 1) {
                    tablero[y][x] = -2;
                } else if (x == 0 || x == tablero[0].length - 1) {
                    tablero[y][x] = -3;
                } else if (x == aleatorioX && y == aleatorioY) {
                    tablero[y][x] = 1;
                } else {
                    tablero[y][x] = 0;
                }
            }
        }
    }
        
    public static void generarComida(int[][] tablero) {
        boolean condicion = true;
        while (condicion) {
            int aleatorioX = numAleatorio(1, tablero[0].length - 2);
            int aleatorioY = numAleatorio(1, tablero.length - 2);
            if (tablero[aleatorioY][aleatorioX] == 0) {
                tablero[aleatorioY][aleatorioX] = -1;
                condicion = false;
            }
        }
    }

    public static boolean procesarTurno(List<Integer> serpiente, int[][] tablero, char tecla) {
        int[][] nuevoTablero = new int[tablero.length][tablero[0].length];
        duplicarTablero(tablero, nuevoTablero);
        nuevoTablero = moverSerpiente(serpiente, nuevoTablero, tecla);
        int casillaDestino = tablero[encontrarNumeroTablero(nuevoTablero, 1, 'y')][encontrarNumeroTablero(nuevoTablero, 1, 'x')];
        
        if (casillaDestino == -3 || casillaDestino == -2 || buscarEnSerpiente(serpiente, casillaDestino)) {
            return false;
        } else if (casillaDestino == -1) {
            tamanyoSerpiente(serpiente, tablero, nuevoTablero, true);
            generarComida(nuevoTablero);
            duplicarTablero(nuevoTablero, tablero);
            return true;
        } else {
            tamanyoSerpiente(serpiente, tablero, nuevoTablero, false);
            duplicarTablero(nuevoTablero, tablero);
            return true;
        }
    }

    public static boolean buscarEnSerpiente(List<Integer> serpiente, int numeroBuscar) {
        for (int numero : serpiente) {
            if (numero == numeroBuscar) {
                return true;
            }
        }
        return false;
    }

    public static void duplicarTablero(int[][] tablero, int[][] nuevoTablero) {
        for (int y = 0; y < tablero.length; y++) {
            for (int x = 0; x < tablero[0].length; x++) {
                nuevoTablero[y][x] = tablero[y][x];
            }
        }
    }

    public static void agrandarSerpiente(List<Integer> serpiente) {
        serpiente.add(serpiente.size() + 1);
    }

    public static void tamanyoSerpiente(List<Integer> serpiente, int[][] tablero, int[][] nuevoTablero, boolean agrandarSerpiente) {
        int colaX = encontrarNumeroTablero(tablero, serpiente.get(serpiente.size() - 1), 'x');
        int colaY = encontrarNumeroTablero(tablero, serpiente.get(serpiente.size() - 1), 'y');
        if (agrandarSerpiente) {
            agrandarSerpiente(serpiente);
            nuevoTablero[colaY][colaX] = serpiente.size();
        } else {
            nuevoTablero[colaY][colaX] = 0;
        }
    }

    public static int[][] moverSerpiente(List<Integer> serpiente, int[][] tablero, char tecla) {
        int cabezaX = encontrarNumeroTablero(tablero, 1, 'x');
        int cabezaY = encontrarNumeroTablero(tablero, 1, 'y');

        int[][] nuevoTablero = new int[tablero.length][tablero[0].length];
        duplicarTablero(tablero, nuevoTablero);

        // Borrar la posición anterior de la cabeza antes de moverla
        nuevoTablero[cabezaY][cabezaX] = 0;
        
        switch (tecla) {
            case 'w' -> nuevoTablero[cabezaY - 1][cabezaX] = 1;
            case 'a' -> nuevoTablero[cabezaY][cabezaX - 1] = 1;
            case 's' -> nuevoTablero[cabezaY + 1][cabezaX] = 1;
            default  -> nuevoTablero[cabezaY][cabezaX + 1] = 1;
        };
        
        for (int numero : serpiente) {
            if (numero != 1) {
                int cuerpoX = encontrarNumeroTablero(tablero, numero - 1, 'x');
                int cuerpoY = encontrarNumeroTablero(tablero, numero - 1, 'y');
                nuevoTablero[cuerpoY][cuerpoX] = numero;
            }
        }
      
        return nuevoTablero;
    }
}
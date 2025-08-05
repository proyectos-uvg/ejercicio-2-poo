import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private int rondasGanadasEntrenador1;
    private int rondasGanadasEntrenador2;
    private int rondaActual;
    
    public static void main(String[] args) {
        Main juego = new Main();
        juego.iniciarJuego();
    }
    
    public void iniciarJuego() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SIMULADOR DE BATALLAS POKÉMON ===");

        System.out.print("Nombre del Entrenador 1: ");
        String nombre1 = scanner.nextLine();
        entrenador1 = new Entrenador(nombre1);
        
        System.out.print("Nombre del Entrenador 2: ");
        String nombre2 = scanner.nextLine();
        entrenador2 = new Entrenador(nombre2);
        
        equiposIniciales();
        
        rondasGanadasEntrenador1 = 0;
        rondasGanadasEntrenador2 = 0;
        
        for (rondaActual = 1; rondaActual <= 4; rondaActual++) {
            jugarRonda(rondaActual);
        }
        
        determinarGanador();
        mostrarResultado();
    }
    
    public void jugarRonda(int numeroRonda) {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("RONDA " + numeroRonda);
        System.out.println("=".repeat(30));
        
        System.out.println("\n" + entrenador1.getNombre() + ", selecciona tu Pokémon:");
        ArrayList<Pokemon> disponibles1 = entrenador1.getPokemonDisponibles();
        for (int i = 0; i < disponibles1.size(); i++) {
            Pokemon p = disponibles1.get(i);
            System.out.println((i + 1) + ". " + p.getNombre() + " (Tipo: " + p.getTipo() + 
                             ", Ataque: " + p.getAtaque() + ", Defensa: " + p.getDefensa() + ")");
        }
        Pokemon pokemon1 = entrenador1.seleccionarPokemon();
        
        System.out.println("\n" + entrenador2.getNombre() + ", selecciona tu Pokémon:");
        ArrayList<Pokemon> disponibles2 = entrenador2.getPokemonDisponibles();
        for (int i = 0; i < disponibles2.size(); i++) {
            Pokemon p = disponibles2.get(i);
            System.out.println((i + 1) + ". " + p.getNombre() + " (Tipo: " + p.getTipo() + 
                             ", Ataque: " + p.getAtaque() + ", Defensa: " + p.getDefensa() + ")");
        }
        Pokemon pokemon2 = entrenador2.seleccionarPokemon();
        
        System.out.println("\n" + entrenador1.getNombre() + ", elige tu acción:");
        System.out.println("1. Atacar");
        System.out.println("2. Usar Habilidad Especial (" + pokemon1.getHabilidadEspecial().getNombre() + 
                         " - " + HabilidadEspecial.getProbabilidadMaxima() + "% probabilidad)");
        String accion1 = entrenador1.elegirAccion();
        
        System.out.println("\n" + entrenador2.getNombre() + ", elige tu acción:");
        System.out.println("1. Atacar");
        System.out.println("2. Usar Habilidad Especial (" + pokemon2.getHabilidadEspecial().getNombre() + 
                         " - " + HabilidadEspecial.getProbabilidadMaxima() + "% probabilidad)");
        String accion2 = entrenador2.elegirAccion();
        
        Ronda ronda = new Ronda(pokemon1, pokemon2, accion1, accion2);
        
        System.out.println("\n--- BATALLA ---");
        System.out.println(pokemon1.getNombre() + " VS " + pokemon2.getNombre());
        
        if (accion1.equals("HABILIDAD")) {
            if (pokemon1.usarHabilidadEspecial()) {
                System.out.println(pokemon1.getNombre() + " usa " + pokemon1.getHabilidadEspecial().getNombre() + "!");
                if (pokemon1.getHabilidadEspecial().getEfecto().equals("DANO_DIRECTO")) {
                    System.out.println("¡Causa daño directo de " + pokemon1.getHabilidadEspecial().getValor() + "!");
                } else if (pokemon1.getHabilidadEspecial().getEfecto().equals("AUMENTO_ATAQUE")) {
                    System.out.println("¡Aumenta su ataque en " + pokemon1.getHabilidadEspecial().getValor() + "!");
                } else if (pokemon1.getHabilidadEspecial().getEfecto().equals("AUMENTO_DEFENSA")) {
                    System.out.println("¡Aumenta su defensa en " + pokemon1.getHabilidadEspecial().getValor() + "!");
                }
            } else {
                System.out.println(pokemon1.getNombre() + " intenta usar " + 
                                 pokemon1.getHabilidadEspecial().getNombre() + " pero falla!");
            }
        }
        
        if (accion2.equals("HABILIDAD")) {
            if (pokemon2.usarHabilidadEspecial()) {
                System.out.println(pokemon2.getNombre() + " usa " + pokemon2.getHabilidadEspecial().getNombre() + "!");
                if (pokemon2.getHabilidadEspecial().getEfecto().equals("DANO_DIRECTO")) {
                    System.out.println("¡Causa daño directo de " + pokemon2.getHabilidadEspecial().getValor() + "!");
                } else if (pokemon2.getHabilidadEspecial().getEfecto().equals("AUMENTO_ATAQUE")) {
                    System.out.println("¡Aumenta su ataque en " + pokemon2.getHabilidadEspecial().getValor() + "!");
                } else if (pokemon2.getHabilidadEspecial().getEfecto().equals("AUMENTO_DEFENSA")) {
                    System.out.println("¡Aumenta su defensa en " + pokemon2.getHabilidadEspecial().getValor() + "!");
                }
            } else {
                System.out.println(pokemon2.getNombre() + " intenta usar " + 
                                 pokemon2.getHabilidadEspecial().getNombre() + " pero falla!");
            }
        }
        
        int ataque1 = pokemon1.calcularAtaqueTotal(pokemon2);
        int ataque2 = pokemon2.calcularAtaqueTotal(pokemon1);
        
        System.out.println("\nAtaque total de " + pokemon1.getNombre() + ": " + ataque1);
        System.out.println("Ataque total de " + pokemon2.getNombre() + ": " + ataque2);
        
        String ganador = ronda.calcularResultado(ataque1, ataque2);
        ronda.mostrarResultadoRonda();
        
        if (ganador.equals(pokemon1.getNombre())) {
            rondasGanadasEntrenador1++;
            System.out.println("¡" + entrenador1.getNombre() + " gana la ronda " + numeroRonda + "!");
        } else if (ganador.equals(pokemon2.getNombre())) {
            rondasGanadasEntrenador2++;
            System.out.println("¡" + entrenador2.getNombre() + " gana la ronda " + numeroRonda + "!");
        } else {
            System.out.println("¡La ronda " + numeroRonda + " termina en empate!");
        }
    }
    
    public void determinarGanador() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("RESULTADO FINAL");
        System.out.println("=".repeat(40));
        
        if (rondasGanadasEntrenador1 > rondasGanadasEntrenador2) {
            System.out.println("¡" + entrenador1.getNombre() + " GANA EL TORNEO!");
        } else if (rondasGanadasEntrenador2 > rondasGanadasEntrenador1) {
            System.out.println("¡" + entrenador2.getNombre() + " GANA EL TORNEO!");
        } else {
            System.out.println("¡EL TORNEO TERMINA EN EMPATE!");
        }
    }
    
    public void mostrarResultado() {
        System.out.println("\nEstadísticas finales:");
        System.out.println(entrenador1.getNombre() + ": " + rondasGanadasEntrenador1 + " rondas ganadas");
        System.out.println(entrenador2.getNombre() + ": " + rondasGanadasEntrenador2 + " rondas ganadas");
        System.out.println("\n¡Gracias por jugar!");
    }
    
    private void equiposIniciales() {
        entrenador1.agregarPokemon(new Pokemon("Pikachu", TipoPokemon.ELECTRICO, 95, 85, 
            new HabilidadEspecial("Impactrueno", "AUMENTO_ATAQUE", 10)));
        entrenador1.agregarPokemon(new Pokemon("Charizard", TipoPokemon.FUEGO, 100, 80, 
            new HabilidadEspecial("Llama Final", "AUMENTO_ATAQUE", 10)));
        entrenador1.agregarPokemon(new Pokemon("Blastoise", TipoPokemon.AGUA, 90, 80, 
            new HabilidadEspecial("Hidrobomba", "DANO_DIRECTO", 10)));
        entrenador1.agregarPokemon(new Pokemon("Venusaur", TipoPokemon.PLANTA, 85, 90, 
            new HabilidadEspecial("Escudo Natural", "AUMENTO_DEFENSA", 10)));
        
        entrenador2.agregarPokemon(new Pokemon("Raichu", TipoPokemon.ELECTRICO, 85, 90, 
            new HabilidadEspecial("Rayo Fulminante", "DANO_DIRECTO", 10)));
        entrenador2.agregarPokemon(new Pokemon("Arcanine", TipoPokemon.FUEGO, 90, 80, 
            new HabilidadEspecial("Colmillo Igneo", "AUMENTO_ATAQUE", 10)));
        entrenador2.agregarPokemon(new Pokemon("Gyarados", TipoPokemon.AGUA, 100, 80, 
            new HabilidadEspecial("Furia Dragon", "AUMENTO_ATAQUE", 10)));
        entrenador2.agregarPokemon(new Pokemon("Exeggutor", TipoPokemon.PLANTA, 95, 85, 
            new HabilidadEspecial("Barrera Verde", "AUMENTO_DEFENSA", 10)));
    }
}
import java.util.ArrayList;
import java.util.Scanner;

public class Entrenador {
    private String nombre;
    private ArrayList<Pokemon> equipo;
    
    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.equipo = new ArrayList<>();
    }
    
    public Pokemon seleccionarPokemon() {
        Scanner scanner = new Scanner(System.in);
        int opcion = scanner.nextInt();
        Pokemon seleccionado = equipo.get(opcion - 1);
        marcarPokemonUsado(seleccionado);
        return seleccionado;
    }

    public void agregarPokemon(Pokemon pokemon) {
        equipo.add(pokemon);
    }
    
    public String elegirAccion() {
        Scanner scanner = new Scanner(System.in);
        int opcion = scanner.nextInt();
        return (opcion == 1) ? "ATACAR" : "HABILIDAD";
    }
    
    public void marcarPokemonUsado(Pokemon pokemon) {
        equipo.remove(pokemon);
    }
    
    public boolean tienePokemonDisponibles() {
        return equipo.size() > 0;
    }
    
    public String getNombre() {
      return nombre;
    }

    public ArrayList<Pokemon> getEquipo() {
      return equipo;
    }

    public ArrayList<Pokemon> getPokemonDisponibles() {
      return equipo;
    }
}

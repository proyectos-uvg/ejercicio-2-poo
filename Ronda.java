public class Ronda {
    private final Pokemon pokemon1;
    private final Pokemon pokemon2;
    private final String accionEntrenador1;
    private final String accionEntrenador2;
    
    public Ronda(Pokemon pokemon1, Pokemon pokemon2, String accionEntrenador1, String accionEntrenador2) {
        this.pokemon1 = pokemon1;
        this.pokemon2 = pokemon2;
        this.accionEntrenador1 = accionEntrenador1;
        this.accionEntrenador2 = accionEntrenador2;
    }
    
    public String ejecutarRonda() {
        int ataque1 = ejecutarAccion(pokemon1, pokemon2, accionEntrenador1);
        int ataque2 = ejecutarAccion(pokemon2, pokemon1, accionEntrenador2);
        
        return calcularResultado(ataque1, ataque2);
    }
    
    private int ejecutarAccion(Pokemon atacante, Pokemon defensor, String accion) {
        if (accion.equals("HABILIDAD")) {
            if (atacante.usarHabilidadEspecial()) {
                if (atacante.getHabilidadEspecial().getEfecto().equals("DANO_DIRECTO")) {
                    atacante.getHabilidadEspecial().aplicarDanoDirecto(defensor);
                }
            }
        }
        
        return atacante.calcularAtaqueTotal(defensor);
    }
    
    public String calcularResultado(int ataque1, int ataque2) {
        int ataqueTotal1 = ataque1;
        int ataqueTotal2 = ataque2;
        
        if (accionEntrenador1.equals("HABILIDAD") && 
            pokemon1.getHabilidadEspecial().getEfecto().equals("DANO_DIRECTO") &&
            pokemon1.getTurnosEfectoRestante() > 0) {
            ataqueTotal2 -= pokemon1.getHabilidadEspecial().getValor();
        }
        
        if (accionEntrenador2.equals("HABILIDAD") && 
            pokemon2.getHabilidadEspecial().getEfecto().equals("DANO_DIRECTO") &&
            pokemon2.getTurnosEfectoRestante() > 0) {
            ataqueTotal1 -= pokemon2.getHabilidadEspecial().getValor();
        }
        
        if (ataqueTotal1 > ataqueTotal2) {
            return pokemon1.getNombre();
        } else if (ataqueTotal2 > ataqueTotal1) {
            return pokemon2.getNombre();
        } else {
            return "EMPATE";
        }
    }
    
    public void mostrarResultadoRonda() {
        pokemon1.actualizarEfectos();
        pokemon2.actualizarEfectos();
    }
    
    public Pokemon getPokemon1() {
      return pokemon1;
    }
    public Pokemon getPokemon2() {
      return pokemon2;
    }
    public String getAccionEntrenador1() {
      return accionEntrenador1;
    }
    public String getAccionEntrenador2() {
      return accionEntrenador2;
    }
}

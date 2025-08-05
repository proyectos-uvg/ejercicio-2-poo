public class Pokemon {

  private String nombre;
  private TipoPokemon tipo;
  private int ataque;
  private int defensa;
  private HabilidadEspecial habilidadEspecial;
  private int turnosEfectoRestante;

  public Pokemon(String nombre, TipoPokemon tipo, int ataque, int defensa, HabilidadEspecial habilidadEspecial) {
    this.nombre = nombre;
    this.tipo = tipo;
    this.ataque = ataque;
    this.defensa = defensa;
    this.habilidadEspecial = habilidadEspecial;
    this.turnosEfectoRestante = 0;
  }

  public Boolean usarHabilidadEspecial() {
    if (!habilidadEspecial.activarHabilidad()) {
      return false;
    }
    if (!habilidadEspecial.getEfecto().equals("AUMENTO_ATAQUE") && !habilidadEspecial.getEfecto().equals("AUMENTO_DEFENSA")) {
      return false;
    }

    turnosEfectoRestante = 2;
    return true;
  }

  public void recibirDano(int dano) {
    defensa -= dano;
  }

  public int calcularAtaqueTotal(Pokemon pokemon) {
    int efectividad = tipo.analisisTipo(pokemon.getTipo());

    if (turnosEfectoRestante > 0 && habilidadEspecial.getEfecto().equals("AUMENTO_ATAQUE")) {
      return ataque + habilidadEspecial.getValor() + efectividad;
    } 
    return ataque + efectividad;
  }

  public Boolean estaVivo() {
      return defensa > 0;
  }

  public void actualizarEfectos() {
      if (turnosEfectoRestante > 0) {
          turnosEfectoRestante--;
      }
  }

  public String getNombre() {
      return nombre;
  }

  public TipoPokemon getTipo() {
      return tipo;
  }

  public int getAtaque() {
      return ataque;
  }

  public int getDefensa() {
      return defensa;
  }

  public void setTipo(TipoPokemon tipo) {
      this.tipo = tipo;
  }

  public HabilidadEspecial getHabilidadEspecial() {
      return habilidadEspecial;
  }

  public void setHabilidadEspecial(HabilidadEspecial habilidadEspecial) {
      this.habilidadEspecial = habilidadEspecial;
  }

  public int getTurnosEfectoRestante() {
      return turnosEfectoRestante;
  }

}
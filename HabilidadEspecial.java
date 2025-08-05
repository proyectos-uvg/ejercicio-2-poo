public class HabilidadEspecial {

  private final String nombre;
  private final String efecto;
  private final int valor;
  private static final int PROBABILIDAD_MAXIMA = 30;

  public HabilidadEspecial(String nombre, String efecto, int valor) {
    this.nombre = nombre;
    this.efecto = efecto;
    this.valor = valor;
  }

  public Boolean activarHabilidad() {
    return (Math.random() * 100 <= PROBABILIDAD_MAXIMA);
  }

  public void aplicarDanoDirecto(Pokemon pokemon) {
    if (efecto.equals("DANO_DIRECTO")) {
      pokemon.recibirDano(valor);
    }
  }

  public String getNombre() {
    return nombre;
  }

  public String getEfecto() {
    return efecto;
  }

  public int getValor() {
    return valor;
  }

  public static int getProbabilidadMaxima() {
    return PROBABILIDAD_MAXIMA;
  }

}

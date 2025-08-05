public enum TipoPokemon {

  FUEGO,
  AGUA,
  PLANTA,
  ELECTRICO;

  public Boolean esFuerteContra(TipoPokemon pokemon) {
    switch (this) {
      case FUEGO:
        return pokemon == PLANTA;
      case AGUA:
        return pokemon == FUEGO;
      case PLANTA:
        return pokemon == AGUA;
      case ELECTRICO:
        return pokemon == AGUA;
      default:
        return false;
    }
  }

  public Boolean esDebilContra(TipoPokemon pokemon){
    switch (this) {
      case FUEGO:
        return pokemon == AGUA;
      case AGUA:
        return pokemon == PLANTA;
      case PLANTA:
        return pokemon == FUEGO;
      case ELECTRICO:
        return pokemon == PLANTA;
      default:
        return false;
    }
  }

  public int analisisTipo(TipoPokemon pokemon) {
    if (this.esFuerteContra(pokemon)) {
      return 5;
    } else if (this.esDebilContra(pokemon)) {
      return -5;
    } else {
      return 0;
    }
  }

}

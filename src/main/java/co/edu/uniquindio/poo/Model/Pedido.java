package co.edu.uniquindio.poo.Model;

public class Pedido {
  private String platoPrincipal;
  private String entrada;
  private String postre;
  private String bebida;
  private String observaciones;

  public Pedido(Builder builder) {
      this.platoPrincipal = builder.platoPrincipal;
      this.entrada = builder.entrada;
      this.postre = builder.postre;
      this.bebida = builder.bebida;
      this.observaciones = builder.observaciones;

  }
    public String toString(){
      return "Plato Principal: " + this.platoPrincipal +
              "\nEntrada: " + this.entrada+
              "\nPostre: "+this.postre+
              "\nBebida: "+this.bebida+
              "\nObservaciones: "+this.observaciones;
    }
    public static class Builder {
        private String platoPrincipal;
        private String entrada;
        private String postre;
        private String bebida;
        private String observaciones;
        public Builder conPlatoPrincipal(String v) {
            this.platoPrincipal = v;
            return this;
        }
        public Builder conEntrada(String v) {
            this.entrada = v;
            return this;
        }

        public Builder conPostre(String v) {
            this.postre = v;
            return this;
        }

        public Builder conBebida(String v) {
            this.bebida = v;
            return this;
        }
        public Builder conObservaciones(String v) {
            this.observaciones = v;
            return this;
        }

        public Pedido build () {
            if (platoPrincipal != null && !platoPrincipal.isEmpty()) {
                return new Pedido(this);
            } else {
                throw new IllegalArgumentException("este campo no puede estar vacio");
            }
        }
    }
}


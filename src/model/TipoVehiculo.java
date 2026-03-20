package model;

public enum TipoVehiculo {
    CARRO(120){
        public String tipo(){
            return "Rapido";
        }
    },
    MOTO(180){
        public String tipo(){
            return "Rapido";
        }
    },
    BICICLETA(40){
        public String tipo(){
            return "Lento";
        }
    },
    CAMION(90){
        public String tipo(){
            return "Medio";
        }
    },
    BUS(100){
        public String tipo(){
            return "Medio";
        }
    };

    private final int velocidadMaxima;

    TipoVehiculo(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }
    public int getVelocidadMaxima(){
        return velocidadMaxima;
    }
    public abstract String tipo();
}

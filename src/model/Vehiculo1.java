package model;
import java.util.Arrays;
import java.util.Comparator;

public enum Vehiculo1 {
    CARRO(Tipo.RAPIDO,120),
    MOTO(Tipo.RAPIDO,180),
    BICICLETA(Tipo.LENTO,40),
    CAMION(Tipo.MEDIO,90),
    BUS(Tipo.MEDIO,80);

    private final int velocidad;
    private final Tipo tipo;

    Vehiculo1(Tipo tipo, int velocidad){
        this.tipo = tipo;
        this.velocidad = velocidad;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String descripcion(){
        switch(tipo){
            case RAPIDO:
                return "El vehiculo es rapido";
            case MEDIO:
                return "El vehiculo es medio";
            default: return  "El vehiculo es lento";
        }
    }
    public static Vehiculo1 masRapido (){
        return Arrays.stream(values())
                .max(Comparator.comparing(Vehiculo1::getVelocidad))
                .orElse(null);
    }

    public static Vehiculo1 masLento (){
        return Arrays.stream(values())
                .min(Comparator.comparing(Vehiculo1::getVelocidad))
                .orElse(null);
    }
    @Override
    public String toString(){
        return name()+ " "+tipo+" "+velocidad+ " Km/h";
    }
}

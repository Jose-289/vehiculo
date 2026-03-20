package model;

import java.util.Arrays;
import java.util.Comparator;

public enum Vehiculo {
    CARRO(120),
    MOTO(180),
    BICICLETA(40),
    CAMION(90),
    BUS(80);

    private final int velocidad;

    Vehiculo (int velocidad){
        this.velocidad = velocidad;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public String queTipoEs(){
        if (velocidad >= 120 ){
            return "El vehiculo es rapido";
        }else if(velocidad > 60  ){
            return "El vehiculo es de velocidad media";
        }
        return "El vehiculo es lento";
    }

    public static Vehiculo masRapido(){
        return Arrays.stream(values())
                .max(Comparator.comparing(Vehiculo::getVelocidad))
                .orElse(null);
    }

    public static Vehiculo masLento(){
        Vehiculo v = values()[0];
        for(Vehiculo vehiculo: Vehiculo.values()){
            if(vehiculo.getVelocidad() < v.getVelocidad()){
                v = vehiculo;
            }
        }
        return  v;
    }

    @Override
    public String toString(){
        return name() + " velocidad: "+velocidad+" Km h";
    }
}

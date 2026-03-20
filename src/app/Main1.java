package app;

import model.TipoVehiculo;
import model.Vehiculo;

import javax.swing.*;

public class Main1 {
    public static void main (String [] args){
        Vehiculo v = (Vehiculo) JOptionPane.showInputDialog(null,
                "Vehiculos",
                "Elija un vehiculo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Vehiculo.values(),
                Vehiculo.values()[0]);
        if (v != null){
            System.out.println(v+ " " +v.queTipoEs());
        }else{
            System.out.println("No ha elegido nada");
        }
        System.out.println("El vehiculo mas rapido es: "+Vehiculo.masRapido());
        System.out.println("El vehiculo mas lentoe es: "+Vehiculo.masLento());
    }
}

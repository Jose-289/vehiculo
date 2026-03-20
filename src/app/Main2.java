package app;

import model.Vehiculo;
import model.Vehiculo1;

import javax.swing.*;

public class Main2 {
    public static  void main(String[] args){
        Vehiculo1 v = (Vehiculo1) JOptionPane.showInputDialog(null,
                "Vehiculos",
                "Elija un vehiculo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Vehiculo1.values(),
                Vehiculo1.values()[0]);
        System.out.println("Vehiculo: "+v);
        System.out.println("Tipo: "+v.getTipo());
        System.out.println("Velocidad maxima: "+ v.getVelocidad()+" km/h");
        System.out.println(v.descripcion());
        System.out.println("El vehiculo mas lento es: "+ Vehiculo1.masRapido());
        System.out.println("El vehiculo mas lento es: "+ Vehiculo1.masLento());
    }
}

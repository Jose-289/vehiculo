package app;

import model.TipoVehiculo;

import javax.swing.*;

public class Main {
    public static void main (String [] args){
        TipoVehiculo vehiculo = (TipoVehiculo) JOptionPane.showInputDialog(null,
                "Vehiculos",
                "vehiculos disponibles",
                JOptionPane.QUESTION_MESSAGE,
                null,
                TipoVehiculo.values(),
                TipoVehiculo.values()[0]);
        System.out.println("Vehiculo: "+vehiculo+" "+vehiculo.getVelocidadMaxima()+" Km "+vehiculo.tipo());

    }
}

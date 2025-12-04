/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casopractico2;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        // Matrices de los asientos
        String[][] codigo = {
            {"1A","1B","1C","1D"},
            {"2A","2B","2C","2D"},
            {"3A","3B","3C","3D"},
            {"4A","4B","4C","4D"},
            {"5A","5B","5C","5D"}
        };

        String[][] clase = {
            {"Primera","Primera","Primera","Primera"},
            {"Business","Business","Business","Business"},
            {"Economica","Economica","Economica","Economica"},
            {"Economica","Economica","Economica","Economica"},
            {"Business","Business","Business","Business"}
        };

        int[][] precio = {
            {500,500,500,500},
            {300,300,300,300},
            {100,100,100,100},
            {100,100,100,100},
            {300,300,300,300}
        };

        String[][] estado = new String[5][4];
        String[][] Nombre = new String[5][4];
        String[][] Pasaporte = new String[5][4];
        String[][] Nacionalidad = new String[5][4];
        double[][] PrecioFinal = new double[5][4];

        // Iniciar con el estado de todos los asientos libres.
        for (int i = 0; i < estado.length; i++) {
            for (int j = 0; j < estado[0].length; j++) {
                estado[i][j] = "Libre";
            }
        }

        int opcion = 0;
        // Aqui hacemos el menu principal que tiene las opciones disponibles. 
        do {
            String menu = "*** MENU PRINCIPAL ***\n"
                    + "1. Ver mapa del avion\n"
                    + "2. Reservar asiento\n"
                    + "3. Reservar con descuento (cliente frecuente)\n"
                    + "4. Consultar pasajero por asiento\n"
                    + "5. Ver resumen del vuelo\n"
                    + "6. Salir\n\n"
                    + "Digite una opcion:";

            String opStr = JOptionPane.showInputDialog(null, menu, "Sistema de Reservas", JOptionPane.QUESTION_MESSAGE);

            if (opStr == null) {   // si la ventana se cierra, salimos :)
                opcion = 6;
            } else {
                try {
                    opcion = Integer.parseInt(opStr);
                } catch (Exception e) {
                    opcion = 0;
                }
            }

            switch (opcion) {
                case 1:
                    Funciones.verMapa(codigo, estado, clase, precio);
                    break;
                case 2:
                    Funciones.reservar(estado, clase, precio,
                            Nombre, Pasaporte, Nacionalidad, PrecioFinal);
                    break;
                case 3:
                    Funciones.reservarConDescuento(estado, clase, precio,
                            Nombre, Pasaporte, Nacionalidad, PrecioFinal);
                    break;
                case 4:
                    Funciones.consultarPasajero(estado, Nombre, Pasaporte,
                            Nacionalidad, PrecioFinal);
                    break;
                case 5:
                    Funciones.resumenVuelo(estado, PrecioFinal);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "Saliendo... :( ");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida, seriedad por favor.");
                    break;
            }

        } while (opcion != 6);
    }
}

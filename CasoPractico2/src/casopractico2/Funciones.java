/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casopractico2;

/**
 *
 * @author melvi
 */
import javax.swing.JOptionPane;

public class Funciones {

    public static void verMapa(String[][] codigo, String[][] estado,
                               String[][] clase, int[][] precio) {

        String mapa = "VUELO CR-909 - MAPA DE ASIENTOS\n";

        for (int i = 0; i < codigo.length; i++) {
            mapa += "\nFila " + (i + 1) + "\n";
            for (int j = 0; j < codigo[0].length; j++) {
                mapa += codigo[i][j]
                        + " | " + estado[i][j]
                        + " | " + clase[i][j]
                        + " | $" + precio[i][j] + "\n";
            }
        }

        JOptionPane.showMessageDialog(null, mapa, "Mapa del avion", JOptionPane.INFORMATION_MESSAGE);
    }

    // Aqui se hacen las reservas pero sin descuento
    public static void reservar(String[][] estado, String[][] clase, int[][] precio,
                                String[][] pasNombre, String[][] pasPasaporte,
                                String[][] pasNacional, double[][] pasPrecioFinal) {

        int fila = pedirFila();
        if (fila == -1) {
            return;
        }

        int col = pedirColumna();
        if (col == -1) {
            return;
        }

        if (!estado[fila][col].equals("Libre")) {
            JOptionPane.showMessageDialog(null, "Ese asiento no esta libre.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre completo del pasajero:");
        if (nombre == null) return;
        String pas = JOptionPane.showInputDialog("Numero de pasaporte:");
        if (pas == null) return;
        String nac = JOptionPane.showInputDialog("Nacionalidad:");
        if (nac == null) return;

        pasNombre[fila][col] = nombre;
        pasPasaporte[fila][col] = pas;
        pasNacional[fila][col] = nac;

        estado[fila][col] = "Ocupado";
        pasPrecioFinal[fila][col] = precio[fila][col];

        JOptionPane.showMessageDialog(null,
                "Reserva realizada.\nClase: " + clase[fila][col]
                        + "\nPrecio: $" + pasPrecioFinal[fila][col]);
    }

    // Aqui se hacen las reservas pero con el descuento de cliente frecuente
    public static void reservarConDescuento(String[][] estado, String[][] clase, int[][] precio,
                                            String[][] pasNombre, String[][] pasPasaporte,
                                            String[][] pasNacional, double[][] pasPrecioFinal) {

        int fila = pedirFila();
        if (fila == -1) {
            return;
        }

        int col = pedirColumna();
        if (col == -1) {
            return;
        }

        if (!estado[fila][col].equals("Libre")) {
            JOptionPane.showMessageDialog(null, "Ese asiento no esta libre.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre completo del pasajero:");
        if (nombre == null) return;
        String pas = JOptionPane.showInputDialog("Numero de pasaporte:");
        if (pas == null) return;
        String nac = JOptionPane.showInputDialog("Nacionalidad:");
        if (nac == null) return;

        pasNombre[fila][col] = nombre;
        pasPasaporte[fila][col] = pas;
        pasNacional[fila][col] = nac;

        double descuento = 0;

        if (clase[fila][col].equals("Economica")) {
            descuento = 0.10;
        } else if (clase[fila][col].equals("Business")) {
            descuento = 0.15;
        } else if (clase[fila][col].equals("Primera")) {
            descuento = 0.18;
        }

        double precioBase = precio[fila][col];
        double precioFinal = precioBase - (precioBase * descuento);

        estado[fila][col] = "Ocupado";
        pasPrecioFinal[fila][col] = precioFinal;

        JOptionPane.showMessageDialog(null,
                "Reserva (cliente frecuente) realizada.\nClase: " + clase[fila][col]
                        + "\nPrecio base: $" + precioBase
                        + "\nDescuento: " + (descuento * 100) + "%"
                        + "\nPrecio final: $" + precioFinal);
    }

    // Aqui es el menu para las consultas por pasajero 
    public static void consultarPasajero(String[][] estado, String[][] pasNombre,
                                         String[][] pasPasaporte, String[][] pasNacional,
                                         double[][] pasPrecioFinal) {

        int fila = pedirFila();
        if (fila == -1) {
            return;
        }

        int col = pedirColumna();
        if (col == -1) {
            return;
        }

        if (estado[fila][col].equals("Ocupado")) {
            String info = "Datos del pasajero:\n"
                    + "Nombre: " + pasNombre[fila][col] + "\n"
                    + "Pasaporte: " + pasPasaporte[fila][col] + "\n"
                    + "Nacionalidad: " + pasNacional[fila][col] + "\n"
                    + "Monto pagado: $" + pasPrecioFinal[fila][col];

            JOptionPane.showMessageDialog(null, info);
        } else {
            JOptionPane.showMessageDialog(null, "El asiento esta libre, no hay pasajero asignado.");
        }
    }

    // Aqui hacemos lo del resumen del vuelo 
    public static void resumenVuelo(String[][] estado, double[][] pasPrecioFinal) {

        double total = 0;
        int libres = 0;
        int ocupados = 0;

        for (int i = 0; i < estado.length; i++) {
            for (int j = 0; j < estado[0].length; j++) {
                if (estado[i][j].equals("Ocupado")) {
                    total += pasPrecioFinal[i][j];
                    ocupados++;
                } else if (estado[i][j].equals("Libre")) {
                    libres++;
                }
            }
        }

        int totalAsientos = estado.length * estado[0].length;
        double porcentaje = (ocupados * 100.0) / totalAsientos;

        String resumen = "RESUMEN DEL VUELO\n"
                + "Total recaudado: $" + total + "\n"
                + "Asientos ocupados: " + ocupados + "\n"
                + "Asientos libres: " + libres + "\n"
                + "Porcentaje de ocupacion: " + porcentaje + " %";

        JOptionPane.showMessageDialog(null, resumen, "Resumen", JOptionPane.INFORMATION_MESSAGE);
    }

    // ===== Métodos auxiliares para pedir fila/columna =====

    private static int pedirFila() {
        String filaStr = JOptionPane.showInputDialog("Digite la fila (1-5):");
        if (filaStr == null) {
            return -1;
        }
        try {
            int fila = Integer.parseInt(filaStr) - 1;
            if (fila < 0 || fila > 4) {
                JOptionPane.showMessageDialog(null, "Fila fuera de rango.");
                return -1;
            }
            return fila;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Dato invalido.");
            return -1;
        }
    }

    private static int pedirColumna() {
        String letraStr = JOptionPane.showInputDialog("Digite la letra del asiento (A-D):");
        if (letraStr == null || letraStr.equals("")) {
            return -1;
        }
        char letra = Character.toUpperCase(letraStr.charAt(0));
        int col = -1;

        if (letra == 'A') col = 0;
        else if (letra == 'B') col = 1;
        else if (letra == 'C') col = 2;
        else if (letra == 'D') col = 3;

        if (col == -1) {
            JOptionPane.showMessageDialog(null, "Letra invalida.");
        }
        return col;
    }
}

package app;

import model.Reserva;
import service.SistemaReservas;

public class Main {

    public static void main(String[] args) {

        SistemaReservas sistema = new SistemaReservas();

        Reserva r1 = new Reserva(1, "Germán Cruz", "2025-12-09", 2);
        Reserva r2 = new Reserva(2, "Sandra Otero", "2025-12-12", 3);
        Reserva r3 = new Reserva(3, "Darío Rubio", "2025-12-10", 4);
        Reserva r4 = new Reserva(4, "Bibiana Torres", "2025-12-11", 5);

        sistema.agregarReserva(r1);
        sistema.agregarReserva(r2);
        sistema.agregarReserva(r3);
        sistema.agregarReserva(r4);

        sistema.listarReservas();

        System.out.println("Información de reservas: " + sistema.contarReservas());

        r1.setCliente("Germán Gallego - Actualizado");

        sistema.listarReservas();

        System.out.println("Total de reservas: " + sistema.contarReservas());

        try {
            System.out.println("Intentando eliminar reserva con ID 1...");
            sistema.eliminarReserva(1);
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }

        try {
            System.out.println("Intentando eliminar reserva con ID 5...");
            sistema.eliminarReserva(5);
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }

        sistema.listarReservas();

        System.out.println("Total final de reservas: " + sistema.contarReservas());
    }
}

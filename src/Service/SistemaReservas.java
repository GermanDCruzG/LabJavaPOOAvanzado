package service;

import model.Reserva;
import java.util.ArrayList;

public class SistemaReservas {

    private ArrayList<Reserva> reservas = new ArrayList<>();

    public void agregarReserva(Reserva r) {
        reservas.add(r);
        System.out.println("Reserva agregada correctamente.");
    }

    public void eliminarReserva(int id) throws Exception {
        boolean encontrada = false;
        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).getId() == id) {
                reservas.remove(i);
                System.out.println("Reserva con ID " + id + " eliminada.");
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            throw new Exception("No existe una reserva con ese ID.");
        }
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
        } else {
            System.out.println("* Lista de reservas *");
            for (Reserva r : reservas) {
                r.mostrarInfo();
            }
        }
    }

    public int contarReservas() {
        return reservas.size();
    }
}

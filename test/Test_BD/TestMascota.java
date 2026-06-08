/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Test_BD;

import DAO.MascotaDaoIMPL;
import MODEL.Mascota;
import java.util.List;

/**
 *
 * @author James Rios
 */
public class TestMascota {

    MascotaDaoIMPL dao = new MascotaDaoIMPL();

    public static void main(String[] args) {
        TestMascota tm = new TestMascota();
        //tm.insertar();
         //tm.listarTodo();
        tm.buscarPorId();
    }

    // INSERTAR DATOS - MASCOTA
    public void insertar() {
        Mascota m = new Mascota();
        m.setNombre("Doki");
        m.setEspecie("Perro");
        m.setEdad(2);
        m.setNombreDueno("Pierina Chiroque");
        m.setFechaRegistro("04-03-2026");

        boolean result = dao.insertar(m);
        if (result) {
            System.out.println("MASCOTA  ||  REGISTRADA");
            System.out.println("Nombre: " + m.getNombre());
            System.out.println("Especie: " + m.getEspecie());
            System.out.println("Dueño: " + m.getNombreDueno());
            System.out.println("Fecha: " + m.getFechaRegistro());
        } else {
            System.out.println("|ERROR| No se logró registrar la mascota");
        }
    }

    // LISTAR TODAS LAS MASCOTAS
    public void listarTodo() {
        List<Mascota> lista = dao.listarTodo();
        System.out.println("\n--- LISTA DE MASCOTAS ---");
        for (Mascota m : lista) {
            System.out.println("ID: " + m.getIdMascota()
                    + " |< Nombre: " + m.getNombre()
                    + " |< Especie: " + m.getEspecie()
                    + " |< Edad: " + m.getEdad()
                    + " |< Dueño: " + m.getNombreDueno());
        }
    }

    // BUSCADOR POR ID - CASE PETS
    public void buscarPorId() {
        Mascota m = dao.buscarPorId(1);
        System.out.println("\n--- BUSCAR POR ID ---");
        if (m != null) {
            System.out.println("Mascota encontrada: " + m.getNombre());
        } else {
            System.out.println("   |ERROR| No se encontró ninguna mascota con ese ID");
        }
    }
}

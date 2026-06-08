/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import INTERFACE.IMascotas;
import MODEL.Mascota;
import Utils.ConexionSingleton1;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.*;
import java.util.ArrayList;
import java.sql.PreparedStatement;

/**
 *
 * @author James Rios
 */
public class MascotaDaoIMPL implements IMascotas {

    private Connection con;

    // INSERTAR DATOS MASCOTA
    @Override
    public boolean insertar(Mascota m) {
        boolean flag = false;
        PreparedStatement st;
        String query = null;

        try {
            query = "INSERT INTO mascotas(nombre, especie, edad, nombre_dueno)"
                    + " VALUES(?, ?, ?, ?)";
            con = ConexionSingleton1.getConnection();
            st = con.prepareStatement(query);
            st.setString(1, m.getNombre());
            st.setString(2, m.getEspecie());
            st.setInt(3, m.getEdad());
            st.setString(4, m.getNombreDueno());
            st.executeUpdate();
            flag = true;

        } catch (Exception e) {
            System.out.println(" |ERROR| Al insertar los datos de la mascota" + e.getMessage());
            try {
                con.rollback();
            } catch (Exception ex) {
            }
            flag = false;
            System.out.println(" |ERROR| No se logró insertar al registro a la mascota" + e.getMessage());
        } finally {
            if (con != null) {
                try {
                } catch (Exception ex) {
                }
            }
        }
        return flag;
    }

    // ListarTODO - MASCOTAS
    @Override
    public List<Mascota> listarTodo() {
        List<Mascota> lista = null;
        Mascota m;
        PreparedStatement st;
        ResultSet rs;
        String query = null;

        try {
            query = "SELECT id_mascota, nombre, especie, edad, nombre_dueno, fecha_registro"
                    + " FROM mascotas";

            lista = new ArrayList<>();
            con = ConexionSingleton1.getConnection();
            st = con.prepareStatement(query);
            rs = st.executeQuery();
            while (rs.next()) {
                m = new Mascota();
                m.setIdMascota(rs.getInt("id_mascota"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("especie"));
                m.setEdad(rs.getInt("edad"));
                m.setNombreDueno(rs.getString("nombre_dueno"));
                m.setFechaRegistro(rs.getString("fecha_registro"));
                lista.add(m);
            }

        } catch (Exception e) {
            System.out.println(" ERROR EN EL LISTADO: " + e.getMessage());
            try {
                con.rollback();
            } catch (Exception ex) {
            }
            System.out.println(" |ERROR| No se logró listar las mascotas");
        } finally {
            if (con != null) {
                try {
                } catch (Exception ex) {
                }
            }
        }
        return lista;
    }

    // BUSCADOR POR ID - MASCOTA
    @Override
    public Mascota buscarPorId(int id) {
        Mascota m = null;
        PreparedStatement st;
        ResultSet rs;
        String query = null;

        try {
            query = "SELECT * FROM mascotas WHERE id_mascota = ?";
            con = ConexionSingleton1.getConnection();
            st = con.prepareStatement(query);
            st.setInt(1, id);
            rs = st.executeQuery();
            while (rs.next()) {
                m = new Mascota();
                m.setIdMascota(rs.getInt("id_mascota"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("especie"));
                m.setEdad(rs.getInt("edad"));
                m.setNombreDueno(rs.getString("nombre_dueno"));
                m.setFechaRegistro(rs.getString("fecha_registro"));
            }

        } catch (Exception e) {
            System.out.println(" |ERROR| Al buscar la mascota por ID: " + e.getMessage());
            try {
                con.rollback();
            } catch (Exception ex) {
            }
            System.out.println(" |ERROR| No se logró buscar por el ID");
        } finally {
            if (con != null) {
                try {
                } catch (Exception ex) {
                }
            }
        }
        return m;
    }
}


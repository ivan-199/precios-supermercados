/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package preciossupermercados.persistencia;

import java.sql.*;
import preciossupermercados.modelo.Supermercado;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author IVAN
 */
public class SupermercadoDAO {

    public void insertar(Supermercado s) {
        String sql = "INSERT INTO supermercado (nombre, localidad, zona) VALUES(?,?,?)";
        try (Connection conexionBD = ConexionBD.conectar(); PreparedStatement ps = conexionBD.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s.getNombre());
            ps.setString(2, s.getLocalidad());
            ps.setString(3, s.getZona());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    s.setId(rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public List<Supermercado> listarTodos() {

        List<Supermercado> supermercados = new ArrayList<>();
        String sql = "SELECT * FROM supermercado";

        try (Connection conexionBD = ConexionBD.conectar(); PreparedStatement ps = conexionBD.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Supermercado s = new Supermercado(
                        rs.getString("nombre"),
                        rs.getString("localidad"),
                        rs.getString("zona"));

                s.setId(rs.getInt("id"));

                supermercados.add(s);

            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return supermercados;

    }

    public Supermercado buscarPorId(int id) {
        String sql = "SELECT * FROM supermercado WHERE id = ?";
        
        try (Connection conexionBD = ConexionBD.conectar();
                PreparedStatement ps = conexionBD.prepareStatement(sql)){
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                Supermercado s = new Supermercado(
                rs.getString("nombre"),
                rs.getNString("localidad"),
                rs.getNString("zona"));
                
                s.setId(rs.getInt("id"));
                return s;
            }
            
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return null;
    }
    public boolean actualizar(Supermercado s) {

    String sql = "UPDATE supermercado SET nombre = ?, "
            + "localidad = ?, zona = ? WHERE id = ?";

    try (Connection conexionBD = ConexionBD.conectar();
         PreparedStatement ps = conexionBD.prepareStatement(sql)) {

        ps.setString(1, s.getNombre());
        ps.setString(2, s.getLocalidad());
        ps.setString(3, s.getZona());
        ps.setInt(4, s.getId());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("ERROR: " + e.getMessage());
    }

    return false;
}
    public boolean eliminar (int id){
        String sql = "DELETE FROM supermercado WHERE id = ?";
        
        try(Connection conexionBD = ConexionBD.conectar();
                PreparedStatement ps = conexionBD.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() >0;
            
            
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return false;
    }
    
    public int buscarExistente(Supermercado s) {

    for (Supermercado existente : listarTodos()) {

        if (existente.getNombre().equalsIgnoreCase(s.getNombre())
                && existente.getLocalidad().equalsIgnoreCase(s.getLocalidad())
                && java.util.Objects.equals(existente.getZona(), s.getZona())) {

            return existente.getId();
        }
    }

    return 0;
}
}

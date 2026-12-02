/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package preciossupermercados.persistencia;
import java.sql.*;
import preciossupermercados.modelo.Supermercado;
/**
 *
 * @author IVAN
 */
public class SupermercadoDAO {
    public void insertar(Supermercado s){
        String sql = "INSERT INTO supermercado (nombre, localidad, zona) VALUES(?,?,?)";
        try(Connection conexionBD = ConexionBD.conectar();
        PreparedStatement ps = conexionBD.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getLocalidad());
            ps.setString(3, s.getZona());
            
            ps.executeUpdate();
            
            
        }catch(SQLException e){
            System.out.println("ERROR: "+ e.getMessage());
        }
    }
}

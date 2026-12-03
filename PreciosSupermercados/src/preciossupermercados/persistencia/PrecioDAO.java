/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package preciossupermercados.persistencia;

import java.sql.*;
import preciossupermercados.modelo.Precio;

/**
 *
 * @author IVAN
 */
public class PrecioDAO {

    private final ProductoDAO pDao = new ProductoDAO();
    private final SupermercadoDAO sDao = new SupermercadoDAO();

    public void insertar(Precio p) {
        // Crear validacion para no repetir existencias
        if (p.getProducto().getId() == 0) {
            pDao.insertar(p.getProducto());
        }
        if (p.getSupermercado().getId() == 0) {
            sDao.insertar(p.getSupermercado());
        }

        String sql = "INSERT INTO precio (id_producto, id_supermercado, importe, fecha, en_oferta) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conexionBD = ConexionBD.conectar(); 
             PreparedStatement ps = conexionBD.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setInt(1, p.getProducto().getId());
            ps.setInt(2, p.getSupermercado().getId());
            ps.setDouble(3, p.getImporte());
            ps.setDate(4, Date.valueOf(p.getFecha()));
            ps.setBoolean(5, p.isEnOferta());
            
            ps.execute();
            
            ResultSet rs = ps.getGeneratedKeys();
            
            if(rs.next()){
                p.setId(rs.getInt(1));
            }
                 
             
                    
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        
        
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package preciossupermercados.persistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import preciossupermercados.modelo.Precio;
import preciossupermercados.modelo.Producto;
import preciossupermercados.modelo.Supermercado;

/**
 *
 * @author IVAN
 */
public class PrecioDAO {

    private final ProductoDAO pDao = new ProductoDAO();
    private final SupermercadoDAO sDao = new SupermercadoDAO();

    public void insertar(Precio p) {
        
        if (p.getProducto().getId() == 0){
            
            for (Producto existente : pDao.listarTodos()){
                
                if(existente.getNombre().equalsIgnoreCase(p.getProducto().getNombre()) 
                        && existente.getMarca().equalsIgnoreCase(p.getProducto().getMarca())){
                    
                    p.getProducto().setId(existente.getId());
                }
            }
        }
        
        if (p.getProducto().getId() == 0) {
            pDao.insertar(p.getProducto());
        }
        
        if (p.getSupermercado().getId() == 0){
            
            for (Supermercado existente : sDao.listarTodos()){
                
                if(existente.getNombre().equalsIgnoreCase(p.getSupermercado().getNombre()) 
                        && existente.getLocalidad().equalsIgnoreCase(p.getSupermercado().getLocalidad())
                        && existente.getZona().equalsIgnoreCase(p.getSupermercado().getZona())){
                    
                    p.getSupermercado().setId(existente.getId());
                    
                }
            }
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
public List<Precio> listarTodos() {
    List<Precio> precios =  new ArrayList<>();
    String sql = "SELECT * FROM precio";
    
    
    
    try(Connection conexionBD = ConexionBD.conectar();
            Statement st = conexionBD.createStatement()){
        
        ResultSet rs = st.executeQuery(sql);
        
        while (rs.next()) {
            Producto producto = pDao.buscarPorId(rs.getInt("id_producto"));
            Supermercado supermercado = sDao.buscarPorId(rs.getInt("id_supermercado"));
            
            Precio p = new Precio (producto, supermercado, 
                    rs.getDouble("importe"),
                    rs.getDate("fecha").toLocalDate(),
                    rs.getBoolean("en_oferta"));
            
            p.setId(rs.getInt("id_precio"));
            
            precios.add(p);
        }
        
        
    }catch (SQLException e) {
        System.out.println("ERROR: " + e.getMessage());
    }
        
           return precios;
}
public List<Precio> buscarPorProducto(int productoid){
    List<Precio> precios =  new ArrayList<>();
    
    String sql = "SELECT * FROM precio WHERE id_producto = ? ";
    
    try(Connection conexionBD = ConexionBD.conectar();
            PreparedStatement ps = conexionBD.prepareStatement(sql)){
        
        ps.setInt(1, productoid);
        
        ResultSet rs =  ps.executeQuery();
        
        while (rs.next()){
            Producto producto = pDao.buscarPorId(rs.getInt("id_producto"));
            Supermercado supermercado = sDao.buscarPorId(rs.getInt("id_producto"));
            
            Precio p = new Precio(producto, supermercado,
            rs.getDouble("importe"),
            rs.getDate("fecha").toLocalDate(),
            rs.getBoolean("en_oferta"));
            
            p.setId(rs.getInt("id_precio"));
            
            precios.add(p);
        }
    } catch(SQLException e){
        System.out.println("ERROR: " + e.getMessage() );
    }
    return precios;
}
public Precio buscar(int id){
    String sql = "SELECT * FROM precio WHERE id_precio = ?";
    
    try (Connection conexionBD = ConexionBD.conectar();
            PreparedStatement ps = conexionBD.prepareStatement(sql)){
        
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()){
            
            Producto producto = pDao.buscarPorId(
            rs.getInt("id_producto"));
            
            Supermercado supermercado = sDao.buscarPorId(
            rs.getInt("id_supermercado"));
            
            Precio p = new Precio(producto, supermercado,
            rs.getDouble("importe"),
            rs.getDate("fecha").toLocalDate(),
            rs.getBoolean("en_oferta"));
            
            p.setId(rs.getInt("id_precio"));
            
            return p;
            
            
        }
        
    }catch(SQLException e){
        System.out.println("ERROR: " + e.getMessage());
    }
    return null;
}
}

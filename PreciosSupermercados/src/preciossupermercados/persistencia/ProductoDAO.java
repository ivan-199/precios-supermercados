/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package preciossupermercados.persistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import preciossupermercados.modelo.Producto;
import preciossupermercados.modelo.ProductoAlimentario;
import preciossupermercados.modelo.ProductoLimpieza;

/**
 *
 * @author IVAN
 */
public class ProductoDAO {

    public void insertar(Producto p) {

        String sql = "INSERT INTO producto "
                + "(nombre, tipo,marca, categoria, cantidad, unidad, ecologico, usos, ambito)"
                + "values(?,?,?,?,?,?,?,?,?)";

        try (
                Connection conexionBD = ConexionBD.conectar(); PreparedStatement ps = conexionBD.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getCategoria());
            ps.setDouble(5, p.getCantidad());
            ps.setString(6, p.getUnidad());

            if (p instanceof ProductoAlimentario) {
                ProductoAlimentario pa = (ProductoAlimentario) p;

                ps.setBoolean(7, pa.isEcologico());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);

            } else {
                ProductoLimpieza pl = (ProductoLimpieza) p;
                ps.setNull(7, Types.BOOLEAN);
                ps.setInt(8, pl.getUsos());
                ps.setString(9, pl.getAmbito());

            }

            ps.execute();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

    }

    public List<Producto> listarTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto";

        try (
                Connection conexionBD = ConexionBD.conectar(); Statement st = conexionBD.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String tipo = rs.getString("tipo");
                Producto p;

                if (ProductoAlimentario.TIPO.equals(tipo)) {
                    p = new ProductoAlimentario(
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getString("categoria"),
                            rs.getDouble("cantidad"),
                            rs.getString("unidad"),
                            rs.getBoolean("ecologico"));
                } else {
                    p = new ProductoLimpieza(
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getString("categoria"),
                            rs.getDouble("cantidad"),
                            rs.getString("unidad"),
                            rs.getInt("usos"),
                            rs.getString("ambito"));

                }
                p.setId(rs.getInt("id"));
                productos.add(p);

            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return productos;
    }

    public Producto buscarPorId(int id) {
        String sql = "SELECT * from producto WHERE id = ?";

        try (
                Connection conexionBD = ConexionBD.conectar(); PreparedStatement ps = conexionBD.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String tipo = rs.getString("tipo");
                Producto p;

                if (ProductoAlimentario.TIPO.equals(tipo)) {
                    p = new ProductoAlimentario(
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getString("categoria"),
                            rs.getDouble("cantidad"),
                            rs.getString("unidad"),
                            rs.getBoolean("ecologico"));

                } else {
                    p = new ProductoLimpieza(
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getString("categoria"),
                            rs.getDouble("cantidad"),
                            rs.getString("unidad"),
                            rs.getInt("usos"),
                            rs.getString("ambito"));
                }
                p.setId(rs.getInt("id"));
                return p;
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Producto p) {
        String sql = "UPDATE producto SET nombre = ?,"
                + "tipo = ?, marca = ?, categoria = ?,"
                + "cantidad = ?, unidad = ?, ecologico = ?,"
                + "usos = ?, ambito = ? WHERE id = ?";
        try (Connection conexionBD = ConexionBD.conectar(); PreparedStatement ps = conexionBD.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getCategoria());
            ps.setDouble(5, p.getCantidad());
            ps.setString(6, p.getUnidad());

            if (p instanceof ProductoAlimentario) {
                ProductoAlimentario pa = (ProductoAlimentario) p;

                ps.setBoolean(7, pa.isEcologico());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);

            } else {
                ProductoLimpieza pl = (ProductoLimpieza) p;

                ps.setNull(7, Types.BOOLEAN);
                ps.setInt(8, pl.getUsos());
                ps.setString(9, pl.getAmbito());
            }

            ps.setInt(10, p.getId());

            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return false;
    }

    public int buscarExistente(Producto p) {
        String sql = "SELECT id FROM producto where nombre =  ? "
                + "AND tipo = ? AND marca = ? AND categoria = ? "
                + "AND cantidad = ? ANd unidad = ? ";

        try (Connection conexionBD = ConexionBD.conectar(); PreparedStatement ps = conexionBD.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getCategoria());
            ps.setDouble(5, p.getCantidad());
            ps.setString(6, p.getUnidad());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return 0;
    }
    
    
    public boolean eliminar(int id) {

    String sql = "DELETE FROM producto WHERE id = ?";

    try (Connection conexionBD = ConexionBD.conectar();
         PreparedStatement ps = conexionBD.prepareStatement(sql)) {

        ps.setInt(1, id);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("ERROR: " + e.getMessage());
    }

    return false;
}
}

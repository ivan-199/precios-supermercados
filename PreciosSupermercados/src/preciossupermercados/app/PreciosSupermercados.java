/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package preciossupermercados.app;

import java.awt.BorderLayout;
import preciossupermercados.persistencia.ConexionBD;
import preciossupermercados.modelo.Producto;
import preciossupermercados.modelo.ProductoAlimentario;
import preciossupermercados.modelo.ProductoLimpieza;
import preciossupermercados.modelo.Supermercado;
import preciossupermercados.modelo.Precio;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.ArrayList;
import preciossupermercados.persistencia.ProductoDAO;
import preciossupermercados.persistencia.SupermercadoDAO;
import java.sql.*;
import preciossupermercados.persistencia.PrecioDAO;
import java.util.Map;
import java.util.HashMap;

/**
 *
 * @author IVAN
 */
public class PreciosSupermercados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {/*
        System.out.println("COMPARADOR DE PRECIOS");
        System.out.println("Bienvenidos al comparador de supermercados.");

        try {
            ConexionBD.conectar();
            System.out.println("La conexion fue exitosa.");

        } catch (Exception e) {
            System.out.println("ERROR al establecer la conexion. " + e.getMessage());

        }

        //PRUEBA
        Producto leche = new ProductoAlimentario("Leche", "Pascual", "Lacteos", 1, "l", false);
        Producto arroz = new ProductoAlimentario("Arroz", "SOS", "Cereales", 500, "g", false);
        Producto detergente = new ProductoLimpieza("Detergente", "Ariel", "Ropa", 2, "1", 40, "Ropa");

        //MUESTRTA DE LA PRUEBA
        System.out.println("\n PRODUCTOS DE PRUEBA");
        System.out.println(leche);
        System.out.println(arroz);
        System.out.println(detergente);

        // PRUEBA DE PRECIOS UNITARIOS
        System.out.println("\nPRECIOS UNITARIOS");
        System.out.println("Leche: " + leche.getPrecioUnitario(0.85) + " euros/" + leche.getUnidadReferencia());
        System.out.println("Arroz: " + arroz.getPrecioUnitario(1.20) + " euros/" + arroz.getUnidadReferencia());
        System.out.println("Detergente: " + detergente.getPrecioUnitario(8.00) + " euros/" + detergente.getUnidadReferencia());

        // PROBAR conversiones
        Producto pasta = new ProductoAlimentario("Pasta", "Gallo", "Pasta", 500, "g", false);
        Producto zumo = new ProductoAlimentario("Zumo", "Don Simon", "Bebidas", 500, "ml", false);
        Producto huevos = new ProductoAlimentario("Huevos", "Coren", "Huevos", 12, "ud", true);

        //PRUEBA De conversiones
        System.out.println("Pasta: " + pasta.getPrecioUnitario(0.60) + " euros/" + pasta.getUnidadReferencia());
        System.out.println("zumo: " + zumo.getPrecioUnitario(0.90) + " euros/" + zumo.getUnidadReferencia());
        System.out.println("Huevos: " + huevos.getPrecioUnitario(2.40) + " euros/" + huevos.getUnidadReferencia());

        // Prueba de validaciones
        System.out.println("\nPRUEBA DE VALIDACIONES");

        try {
            Producto incorrecto = new ProductoAlimentario("Pasta", "Gallo", "Pasta", 500, "metros", false);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            Producto incorrecto = new ProductoLimpieza("Detergente", "Ariel", "Ropa", 2, "1", 0, "ROPA");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nPRUEBA DE EXPORTACION");

        System.out.println(leche.toLineaExportar());
        System.out.println(arroz.toLineaExportar());
        System.out.println(detergente.toLineaExportar());
        System.out.println(huevos.toLineaExportar());

        //PRUEBA DE SUPERMERCADOS
        System.out.println("\nPRUEBA DE SUPERMECADOS");

        Supermercado mercadona = new Supermercado("Mercadona", "Caceres", "Centro");
        Supermercado lidl = new Supermercado("Lidl", "Caceres", "Norte");

        System.out.println(mercadona);
        System.out.println(lidl);

        //PRUEBA DE PRECIOS
        System.out.println("\nPrueba de precios");

        Precio precio1 = new Precio(leche, mercadona, 0.85, LocalDate.of(2026, 11, 30), false);
        Precio precio2 = new Precio(arroz, lidl, 0.60, LocalDate.of(2026, 11, 30), false);
        Precio precio3 = new Precio(huevos, mercadona, 2.40, LocalDate.of(2026, 11, 30), false);
        Precio precio4 = new Precio(detergente, lidl, 8.00, LocalDate.of(2026, 11, 30), false);

        List<Precio> precios = new ArrayList<>();
        precios.add(precio1);
        precios.add(precio2);
        precios.add(precio3);
        precios.add(precio4);

        for (Precio p : precios) {
            System.out.println(p);
        }

        //CAPTURA DE EXCEPCIONES
        try {
            Precio incorrecto = new Precio(leche, mercadona, -0.85, LocalDate.of(2026, 11, 30), false);
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());

        }

        try {
            Precio incorrecto = new Precio(leche, mercadona, 0, LocalDate.of(2026, 11, 30), false);

        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        
        try{
            Producto incorrecto = new ProductoAlimentario("Arroz", "SOS", "Cereales", 0, "g", false);
        } catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
        
        try{
            Producto incorrecto = new ProductoLimpieza("Detergente", "Ariel", "Ropa", 2.0, "1", 0, "Ropa");
                
        } catch (IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
         */
        //ProductoDAO pDao = new ProductoDAO();
        /*try {
            Producto arroz = new ProductoAlimentario("Arroz", "SOS", "Cereales", 500, "g", false);
            Producto detergente = new ProductoLimpieza("Detergente", "Ariel", "Ropa", 2, "1", 40, "Ropa");
            
            
            System.out.println("Id del arroz antes: " + arroz.getId());
            pDao.insertar(arroz);
            System.out.println("Id del detergente antes: " + detergente.getId());
            pDao.insertar(detergente);
            System.out.println("Id del arroz despues: " + arroz.getId());
            System.out.println("Id del detergente despues: " + detergente.getId());
            
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }*/
 /*List<Producto> productos = pDao.listarTodos();
        for ( Producto p : productos){
               
            System.out.println(p);
        }*/

        //Producto encontrado = pDao.buscarPorId(4);
        //System.out.println(encontrado);

        /* SupermercadoDAO sDao = new SupermercadoDAO();
        Supermercado supermercado = new Supermercado("Lidl", "Caceres", "Centro");
        
        System.out.println("ID antes: " + supermercado.getId());
        sDao.insertar(supermercado);
        System.out.println("ID despues: " + supermercado.getId());
        
       List<Supermercado> supermercados = sDao.listarTodos();
       for (Supermercado s : supermercados){
           System.out.println(s);
       }*/
        //Supermercado encontrado = sDao.buscarPorId(1);
        //System.out.println(encontrado);
        /*Producto arroz = new ProductoAlimentario("Arroz", "SOS", "Cereales", 500, "g", false);
       Producto detergente = new ProductoLimpieza("Detergente", "Ariel", "Ropa", 2, "1", 40, "Ropa");
       Supermercado lidl = new Supermercado("Lidl", "Caceres", "Centro");
       Supermercado mercadona = new Supermercado("mercadona", "Caceres", "Centro");
       
       Precio precio1 = new Precio(detergente, mercadona, 8.00, LocalDate.of(2026, 11, 30), false);
       Precio precio2 = new Precio(arroz, lidl, 0.60, LocalDate.of(2026, 11, 30), false);*/
        //PrecioDAO precioDao = new PrecioDAO();
        /* try {
            System.out.println("ID precio 1 " + precio1.getId());
            precioDao.insertar(precio1);
            System.out.println("ID precio 2 " + precio2.getId());
            precioDao.insertar(precio2);
            
            System.out.println("\nID precio 1 " + precio1.getId());
            System.out.println("ID precio 2 " + precio2.getId());
            
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }*/
 /* Precio encontrado = precioDao.buscar(9999);
       
       if (encontrado == null){
           System.out.println("Precio no encontrado");
       } else {
           System.out.println(encontrado);
       }
       
       List<Precio> precios = precioDao.buscar("arroz");
       
       for (Precio p : precios){
           System.out.println(p);
       }
       
        System.out.println("\nBusqueda por rango de importe: ");
        
        List<Precio> preciosRango = precioDao.buscar(0.50, 2.00);
        
        for (Precio p : preciosRango){
            System.out.println(p);
        }*/
        PrecioDAO precioDao = new PrecioDAO();
        ProductoDAO pDao = new ProductoDAO();

        SupermercadoDAO sDao = new SupermercadoDAO();

        Producto productoPrueba = new ProductoAlimentario("Producto prueba", "prueba ", "Cereales", 500, "g", false);
        pDao.insertar(productoPrueba);

        System.out.println("ID generado: " + productoPrueba);

        if (productoPrueba.getId() > 0) {
            boolean eliminado = pDao.eliminar(productoPrueba.getId());
            System.out.println("Eliminado: " + eliminado);
            System.out.println(pDao.buscarPorId(productoPrueba.getId()));
        }
        List<Producto> productos = pDao.listarTodos();
        List<Precio> precios = precioDao.listarTodos();
        List<Supermercado> supermercados = sDao.listarTodos();

        Map<Integer, Producto> mapaProductos = new HashMap<>();

        for (Producto p : productos) {
            mapaProductos.put(p.getId(), p);

        }
        System.out.println(mapaProductos.get(3));

        System.out.println("\nProductos:");

        for (Producto p : productos) {
            System.out.println(p);

        }
        System.out.println("\nSupermercados:");

        for (Supermercado s : supermercados) {
            System.out.println(s);

        }
        System.out.println("\nPrecios:");
        for (Precio p : precios) {
            System.out.println(p);
        }
        Precio precioPrueba = precioDao.buscar(2);
        if (precioPrueba != null){
            System.out.println("Antes: " + precioPrueba);
            precioPrueba.setImporte(0.60);
            boolean actualizado = precioDao.actualizar(precioPrueba);
            System.out.println("Actualizado: " + actualizado);
            System.out.println("Despues: " + precioDao.buscar(2));
        }

        
    }

}

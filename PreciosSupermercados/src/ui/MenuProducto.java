/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import com.sun.source.tree.TryTree;
import java.util.Scanner;
import java.util.List;
import preciossupermercados.modelo.Producto;
import preciossupermercados.modelo.ProductoAlimentario;
import preciossupermercados.modelo.ProductoLimpieza;
import preciossupermercados.modelo.Supermercado;
import preciossupermercados.persistencia.ProductoDAO;

/**
 *
 * @author IVAN
 */
public class MenuProducto {

    private final Scanner usuario;
    private final ProductoDAO pDao = new ProductoDAO();

    

    public MenuProducto(Scanner usuario) {
        this.usuario = usuario;

    }

    public void mostrar() {
        int opcion = -1;

        do {
            System.out.println("\n==========================");
            System.out.println("GESTION DE PRODUCTOS");
            System.out.println("==========================");
            System.out.println("1. Añadir producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Volver");

            System.out.println("Selecciona una opcion: ");

            try {
                opcion = Integer.parseInt(usuario.nextLine());

                switch (opcion) {

                    case 1:
                        añadir();
                        break;

                    case 2:
                        listar();
                        break;

                    case 3:
                        buscar();
                        break;

                    case 4:
                        actualizar();
                        break;

                    case 5:
                        eliminar();
                        break;

                    case 0:
                        System.out.println("Volviendo al menu");
                        break;

                    default:
                        System.out.println("Opcion no valida");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido");
            }

        } while (opcion != 0);
    }

    private void añadir() {

        try {
            System.out.println("======= Añadir producto =======");

            System.out.println("1. Producto alimentario");
            System.out.println("2. Producto limpieza");

            System.out.println("Introduce el tipo: ");
            int tipo = Integer.parseInt(usuario.nextLine());

            if (tipo != 1 && tipo != 2) {
                System.out.println("Tipo no valido");
                return;
            }

            System.out.println("Introduce el nombre: ");
            String nombre = usuario.nextLine();

            System.out.println("Introduce la marca:");
            String marca = usuario.nextLine();

            System.out.println("Introduce la categoria: ");
            String categoria = usuario.nextLine();

            System.out.println("Introduce la cantidad: ");
            double cantidad = Double.parseDouble(usuario.nextLine());

            System.out.println("Introduce la unidad: ");
            String unidad = usuario.nextLine();

            Producto p;

            if (tipo == 1) {
                System.out.println("¿Es ecologico? (s/n): ");
                boolean ecologico = usuario.nextLine().equalsIgnoreCase("s");

                p = new ProductoAlimentario(nombre, marca, categoria, cantidad, unidad, ecologico);

            } else {
                System.out.println("Introduce el numero de usos: ");
                int usos = Integer.parseInt(usuario.nextLine());

                System.out.println("Introduce el ambito: ");
                String ambito = usuario.nextLine();

                p = new ProductoLimpieza(nombre, marca, categoria, cantidad, unidad, usos, ambito);

            }
            
            // REVISAR
            int idExistente = pDao.buscarExistente(p);
            
            if(idExistente > 0){
                System.out.println("El producto ya existe");
                return;
            }
            pDao.insertar(p);

            if (p.getId() > 0) {
                System.out.println("Producto añadido correctamente.");
            } else {
                System.out.println("No se ha podido añadir.");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

    }

    public void listar() {

        try {
            System.out.println("========= Listar productos ========");

            List<Producto> productos = pDao.listarTodos();

            for (Producto p : productos) {
                System.out.println(p);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void buscar() {
        try {
            System.out.println("======== Buscar producto");

            listar();

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Producto p = pDao.buscarPorId(id);

            if (p != null) {
                System.out.println(p);
            } else {
                System.out.println("Producto no encontrado");
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void actualizar() {

        try {
            System.out.println("===== Actualizar producto =====");

            listar();

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Producto p = pDao.buscarPorId(id);

            if (p != null) {

                System.out.println("Introduce el nuevo nombre: "
                        + "(Enter para mantener: " + p.getNombre() + ")");

                String nombre = usuario.nextLine();

                if (!nombre.isEmpty()) {
                    p.setNombre(nombre);
                }

                System.out.println("Introduce la nueva marca: "
                        + "(Enter para mantener: " + p.getMarca() + ")");

                String marca = usuario.nextLine();

                if (!marca.isEmpty()) {
                    p.setMarca(marca);
                }

                System.out.println("Introduce la nueva categoria: "
                        + "(Enter para mantener: " + p.getCategoria() + ")");

                String categoria = usuario.nextLine();

                if (!categoria.isEmpty()) {
                    p.setCategoria(categoria);
                }

                System.out.println("Introduce la nueva cantidad: "
                        + "(Enter para mantener: " + p.getCantidad() + ")");

                String cantidad = usuario.nextLine();

                if (!cantidad.isEmpty()) {
                    p.setCantidad(Double.parseDouble(cantidad));
                }

                System.out.println("Introduce la nueva unidad: "
                        + "(Enter para mantener: " + p.getUnidad() + ")");

                String unidad = usuario.nextLine();

                if (!unidad.isEmpty()) {
                    p.setUnidad(unidad);
                }

                if (p instanceof ProductoAlimentario) {

                    ProductoAlimentario pa = (ProductoAlimentario) p;

                    System.out.println("¿Es ecologico? (s/n) "
                            + "(Enter para mantener: " + pa.isEcologico() + ")");

                    String ecologico = usuario.nextLine();

                    if (!ecologico.isEmpty()) {
                        pa.setEcologico(ecologico.equalsIgnoreCase("s"));
                    }

                } else if (p instanceof ProductoLimpieza) {

                    ProductoLimpieza pl = (ProductoLimpieza) p;

                    System.out.println("Introduce el numero de usos: "
                            + "(Enter para mantener: " + pl.getUsos() + ")");

                    String usos = usuario.nextLine();

                    if (!usos.isEmpty()) {
                        pl.setUsos(Integer.parseInt(usos));
                    }

                    System.out.println("Introduce el nuevo ambito: "
                            + "(Enter para mantener: " + pl.getAmbito() + ")");

                    String ambito = usuario.nextLine();

                    if (!ambito.isEmpty()) {
                        pl.setAmbito(ambito);
                    }
                }

                boolean actualizado = pDao.actualizar(p);

                if (actualizado) {
                    System.out.println("Producto actualizado correctamente");
                } else {
                    System.out.println("No se ha podido actualizar");
                }

            } else {
                System.out.println("Producto no encontrado");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void eliminar() {

        try {
            System.out.println("===== Eliminar producto =====");

            listar();

            System.out.println("Introduce el ID:");
            int id = Integer.parseInt(usuario.nextLine());

            Producto p = pDao.buscarPorId(id);

            if (p != null) {

                System.out.println(p);
                System.out.println("¿Deseas eliminarlo? (s/n):");
                String respuesta = usuario.nextLine();

                if (respuesta.equalsIgnoreCase("s")) {

                    boolean eliminado = pDao.eliminar(id);

                    if (eliminado) {
                        System.out.println("Producto eliminado correctamente");
                    } else {
                        System.out.println("No se ha podido eliminar");
                    }

                } else {
                    System.out.println("Eliminacion cancelada");
                }

            } else {
                System.out.println("Producto no encontrado");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}

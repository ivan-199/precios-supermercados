/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import preciossupermercados.modelo.Precio;
import preciossupermercados.modelo.Producto;
import preciossupermercados.modelo.Supermercado;
import preciossupermercados.persistencia.PrecioDAO;
import preciossupermercados.persistencia.ProductoDAO;
import preciossupermercados.persistencia.SupermercadoDAO;

/**
 *
 * @author IVAN
 */
public class MenuPrecio {

    private final Scanner usuario;
    private final PrecioDAO precioDao = new PrecioDAO();
    private final ProductoDAO pDao = new ProductoDAO();
    private final SupermercadoDAO sDao = new SupermercadoDAO();

    public MenuPrecio(Scanner usuario) {
        this.usuario = usuario;
    }

    public void mostrar() {

        int opcion = -1;

        do {
            System.out.println("\n==========================");
            System.out.println("GESTION DE PRECIOS");
            System.out.println("==========================");
            System.out.println("1. Añadir precio");
            System.out.println("2. Listar precios");
            System.out.println("3. Buscar precio");
            System.out.println("4. Actualizar precio");
            System.out.println("5. Eliminar precio");
            System.out.println("6. Buscar por nombre");
            System.out.println("7. buscar por rango");
            System.out.println("0. Volver");

            System.out.println("Seleccione una opcion:");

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

                    case 6:
                        buscarPorNombre();
                        break;

                    case 7:
                        buscarPorRango();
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
            System.out.println("===== Añadir precio =====");

            new MenuProducto(usuario).listar();

            System.out.println("Introduce el ID del producto: ");
            int idProducto = Integer.parseInt(usuario.nextLine());

            Producto p = pDao.buscarPorId(idProducto);

            if (p == null) {
                System.out.println("Producto no encontrado");
                return;
            }

            new MenuSupermercado(usuario).listar();

            System.out.println("Introduce el ID del supermercado: ");
            int idSupermercado = Integer.parseInt(usuario.nextLine());

            Supermercado s = sDao.buscarPorId(idSupermercado);

            if (s == null) {
                System.out.println("Supermercado no encontrado");
                return;
            }

            System.out.println("Introduce el importe: ");
            double importe = Double.parseDouble(usuario.nextLine());

            LocalDate fecha = LocalDate.now();

            System.out.println("¿Esta en oferta? (s/n): ");
            boolean oferta = usuario.nextLine().equalsIgnoreCase("s");

            Precio precio = new Precio(p, s, importe, fecha, oferta);

            precioDao.insertar(precio);

            if (precio.getId() > 0) {
                System.out.println("Precio añadido correctamente");
                System.out.println("ID generado: " + precio.getId());
            } else {
                System.out.println("No se ha podido añadir el precio");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public void listar() {

        try {
            System.out.println("===== Listar precios =====");

            List<Precio> precios = precioDao.listarTodos();

            if (precios.isEmpty()) {
                System.out.println("No hay precios registrados");
            } else {

                for (Precio p : precios) {
                    System.out.println("ID: " + p.getId());
                    System.out.println(p);
                    System.out.println("Fecha: " + p.getFecha());
                    System.out.println("En oferta: " + p.isEnOferta());
                    System.out.println("--------------------------");
                }
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void buscar() {

        try {
            System.out.println("===== Buscar precio por ID =====");

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Precio p = precioDao.buscar(id);

            if (p != null) {
                System.out.println(p);
            } else {
                System.out.println("Precio no encontrado");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void actualizar() {

        try {
            System.out.println("===== Actualizar precio =====");

            listar();

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Precio p = precioDao.buscar(id);

            if (p != null) {

                System.out.println("Introduce el nuevo importe: "
                        + "(Enter para mantener: "
                        + p.getImporte() + ")");

                String importe = usuario.nextLine();

                if (!importe.isEmpty()) {
                    p.setImporte(Double.parseDouble(importe));
                }

                System.out.println("Introduce la nueva fecha (AAAA-MM-DD): "
                        + "(Enter para mantener: "
                        + p.getFecha() + ")");

                String fecha = usuario.nextLine();

                if (!fecha.isEmpty()) {
                    p.setFecha(LocalDate.parse(fecha));
                }

                System.out.println("¿Esta en oferta? (s/n): "
                        + "(Enter para mantener: "
                        + p.isEnOferta() + ")");

                String oferta = usuario.nextLine();

                if (!oferta.isEmpty()) {

                    if (oferta.equalsIgnoreCase("s")) {
                        p.setEnOferta(true);

                    } else if (oferta.equalsIgnoreCase("n")) {
                        p.setEnOferta(false);

                    } else {
                        System.out.println("Respuesta no valida");
                        return;
                    }
                }

                boolean actualizado = precioDao.actualizar(p);

                if (actualizado) {
                    System.out.println("Precio actualizado correctamente");
                } else {
                    System.out.println("No se ha podido actualizar");
                }

            } else {
                System.out.println("Precio no encontrado");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void eliminar() {

        try {
            System.out.println("===== Eliminar precio =====");

            listar();

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Precio p = precioDao.buscar(id);

            if (p != null) {

                System.out.println(p);

                System.out.println("¿Deseas eliminarlo? (s/n): ");
                String respuesta = usuario.nextLine();

                if (respuesta.equalsIgnoreCase("s")) {

                    boolean eliminado = precioDao.eliminar(id);

                    if (eliminado) {
                        System.out.println("Precio eliminado correctamente");
                    } else {
                        System.out.println("No se ha podido eliminar");
                    }

                } else {
                    System.out.println("Eliminacion cancelada");
                }

            } else {
                System.out.println("Precio no encontrado");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void buscarPorNombre() {

        try {
            System.out.println("===== Buscar por nombre =====");

            System.out.println("Introduce el nombre del producto: ");
            String nombre = usuario.nextLine();

            List<Precio> precios = precioDao.buscar(nombre);

            if (precios.isEmpty()) {
                System.out.println("No se han encontrado precios");
            } else {

                for (Precio p : precios) {
                    System.out.println(p);
                }
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void buscarPorRango() {

        try {
            System.out.println("===== Buscar por rango de importe =====");

            System.out.println("Introduce el importe minimo: ");
            double min = Double.parseDouble(usuario.nextLine());

            System.out.println("Introduce el importe maximo: ");
            double max = Double.parseDouble(usuario.nextLine());

            if (min < 0 || max < min) {
                System.out.println("Rango de importe no valido");
                return;
            }

            List<Precio> precios = precioDao.buscar(min, max);

            if (precios.isEmpty()) {
                System.out.println("No hay precios dentro de ese rango");
            } else {

                for (Precio p : precios) {
                    System.out.println(p);
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Introduce un importe valido con punto decimal");

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public void comparar() {
        try {
            System.out.println("========== Comparar precios ===========");

            new MenuProducto(usuario).listar();

            System.out.println("Introduce el ID del producto: ");
            int id = Integer.parseInt(usuario.nextLine());

            Producto producto = pDao.buscarPorId(id);

            if (producto == null) {
                System.out.println("Producto no encontrado");
                return;
            }

            List<Precio> precios = precioDao.buscarPorProducto(id);

            if (precios.isEmpty()) {
                System.out.println("este producto no tiene precios registrados");
                return;
            }

            Precio masBarato = precios.get(0);

            for (Precio p : precios) {
                System.out.println("Supermercado: " + p.getSupermercado().getNombre());
                System.out.println("Importe: " + p.getImporte());

                System.out.println("Precio unitario: " + p.getPrecioUnitario());

                if (p.getPrecioUnitario() < masBarato.getPrecioUnitario()) {
                    masBarato = p;
                }
            }

            System.out.println("====== Mejor precio registrado ======");
            System.out.println(masBarato);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

    }
}

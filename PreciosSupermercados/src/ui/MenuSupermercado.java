/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.List;
import java.util.Scanner;
import preciossupermercados.modelo.Supermercado;
import preciossupermercados.persistencia.SupermercadoDAO;

/**
 *
 * @author IVAN
 */
public class MenuSupermercado {

    private final Scanner usuario;
    private final SupermercadoDAO sDao = new SupermercadoDAO();

    public MenuSupermercado(Scanner usuario) {
        this.usuario = usuario;
    }

    public void mostrar() {
        int opcion = -1;

        do {
            System.out.println("\n==========================");
            System.out.println("GESTION DE SUPERMERCADOS");
            System.out.println("============================");
            System.out.println("1. Añadir supermercado");
            System.out.println("2. Listar supermercado");
            System.out.println("3. Buscar supermercado");
            System.out.println("4. Actualizar supermercado");
            System.out.println("5. Eliminar supermercado");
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
                System.out.println("Introduce un numero valido ");
            }
        } while (opcion != 0);

    }

    private void añadir() {

        try {
            System.out.println("=======Añadir supermercado========");
            System.out.println("Introduce el nombre: ");
            String nombre = usuario.nextLine();

            System.out.println("Introduce la localidad: ");
            String localidad = usuario.nextLine();

            System.out.println("Introduce la zona: ");
            String zona = usuario.nextLine();

            Supermercado s = new Supermercado(nombre, localidad, zona);
            
            int idExistente = sDao.buscarExistente(s);
            
            if(idExistente > 0){
                
                System.out.println("El supermercado ya existe");
                return;
            }
            sDao.insertar(s);

            if (s.getId() > 0) {
                System.out.println("Supermercado añadido correctamente");
            } else {
                System.out.println("No se ha podido añadir");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void listar() {

        try {
            List<Supermercado> supermercados = sDao.listarTodos();

            for (Supermercado s : supermercados) {
                System.out.println(s);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private void buscar() {

        try {
            listar();
            System.out.println("=======Buscar supermercado========");

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Supermercado s = sDao.buscarPorId(id);

            if (s != null) {
                System.out.println(s);
            } else {
                System.out.println("Supermercado no encontrado");
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void actualizar() {

        try {
            listar();
            System.out.println("======== Actualizar supermercado ========");

            System.out.println("Introduce el ID: ");
            int id = Integer.parseInt(usuario.nextLine());

            Supermercado s = sDao.buscarPorId(id);

            if (s != null) {
                System.out.println("Introduce el nuevo nombre: (Pulsa enter para mantener este nombre: " + s.getNombre() + ")");
                String nombre = usuario.nextLine();

                if (!nombre.isEmpty()) {
                    s.setNombre(nombre);
                }

                System.out.println("Introduce la nueva localidad: (Pulsa enter para mantener esta localidad: " + s.getLocalidad() + ")");
                String localidad = usuario.nextLine();

                if (!localidad.isEmpty()) {
                    s.setLocalidad(localidad);
                }
                
                System.out.println("Introduce la nueva zona: (Pulsa enter para mantener esta zona: " + s.getZona()+ ")");
                String zona = usuario.nextLine();

                if (!zona.isEmpty()) {
                    s.setZona(zona);
                }
                
                boolean actualizado = sDao.actualizar(s);
                
                if (actualizado){
                    System.out.println("supermercado actualizado con exito");
                } else {
                    System.out.println("No se ha podido actualizar");
                }
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
        private void eliminar(){
            
            try {
                listar();
                System.out.println("======= Eliminar supermercado =======");
                
                
                System.out.println("Introduce el ID: ");
                int id = Integer.parseInt(usuario.nextLine());
                
                Supermercado s = sDao.buscarPorId(id);
                
                if(s != null){
                    System.out.println("¿Desea eliminarlo? (s/n): ");
                    String respuesta = usuario.nextLine();
                    
                    if (respuesta.equalsIgnoreCase("s")){
                        boolean eliminado = sDao.eliminar(id);
                        if(eliminado){
                            System.out.println("Supermercado eliminado correctamente.");
                            
                        } else{
                            System.out.println("No se ha podido eliminar");
                        }
                    }else if(respuesta.equalsIgnoreCase("n")) {
                        System.out.println("Nose ha eliminado finalmente el supermercado");
                    } else{
                        System.out.println("La opcion introducida no es valida❌");
                    }
                }
                
            } catch (Exception e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
    }


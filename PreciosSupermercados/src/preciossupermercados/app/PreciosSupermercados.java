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
import java.util.Scanner;
import ui.MenuPrecio;
import ui.MenuPrincipal;

/**
 *
 * @author IVAN
 */
public class PreciosSupermercados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       MenuPrincipal menu = new MenuPrincipal();
       menu.iniciarMenu();
       /*Scanner usuario = new Scanner(System.in);
       MenuPrecio menuPrecio = new MenuPrecio(usuario);
       
       menuPrecio.comparar();*/
}
}


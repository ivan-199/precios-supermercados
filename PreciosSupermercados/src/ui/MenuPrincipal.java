/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import java.util.Scanner;
/**
 *
 * @author IVAN
 */
public class MenuPrincipal {
    private final Scanner usuario = new Scanner(System.in);
    
    private final MenuProducto mp = new MenuProducto(usuario);
    private final MenuSupermercado ms = new MenuSupermercado(usuario);
    private final MenuPrecio mpre = new MenuPrecio(usuario);
    
    public void iniciarMenu(){
        int opcion = -1;
        do{
            System.out.println("\n==========================");
            System.out.println("COMPARADOR DE PRECIOS.");
            System.out.println("============================");
            System.out.println("1. Gestionar productos");
            System.out.println("2. Gestionar supermercados");
            System.out.println("3. Gestionar precio");
            System.out.println("4. Comparar precios");
            System.out.println("0. Salir");
            
            System.out.println("Seleccione una opcion: ");
            
            try{ 
                opcion = Integer.parseInt(usuario.nextLine());
                
                switch (opcion){
                    case 1:
                      mp.mostrar();  ;
                        break;
                    case 2:
                        ms.mostrar();
                        break;
                    case 3:
                        mpre.mostrar();
                        break;
                    case 4:
                        mpre.comparar();
                        break;
                    case 0:
                        System.out.println("Saliendo del programa.");
                        break;
                    default:
                        System.out.println("Opcion no valida");
                        break;
       
                }
            }catch(NumberFormatException e){
                System.out.println("Introduce un numero valido");
            }
            
        }while (opcion != 0);
        
    }
}

package com.mycompany.tienda;
import java.util.*;

/**
 *
 * @author Steph
 */
public class Tienda {

    public static void main(String[] args) {
        Map<String, String> productos = new HashMap<>();
        productos.put("Sofa cama", "Muebles"); 
        productos.put("Aspiradora", "Electrodomesticos"); 
        productos.put("Alfombra", "Decoracion"); 
        productos.put("Mesita de noche", "Muebles");
        
        System.out.println(productos);

	productos.remove("Sofa cama");
	System.out.println(productos);
    }
}

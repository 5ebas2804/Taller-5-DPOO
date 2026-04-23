package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {

    private Combo combo1;
    private ArrayList<ProductoMenu> items;

    @BeforeEach
    void setUp() throws Exception {
        items = new ArrayList<>(Arrays.asList(
            new ProductoMenu("Hamburguesa", 15000),
            new ProductoMenu("Papas", 5000),
            new ProductoMenu("Gaseosa", 4000)
        )); 
        combo1 = new Combo("Combo Especial", 0.1, items);
    }

    @Test
    void testGetNombre() {
        assertEquals("Combo Especial", combo1.getNombre(), "El nombre del combo no coincide.");
    }

    @Test
    void testGetPrecio() {
        int precioEsperado = 21600;
        assertEquals(precioEsperado, combo1.getPrecio(), "El cálculo del precio del combo con descuento es incorrecto.");
    }

    @Test
    void testGenerarTextoFactura() {
        String textoEsperado = 
            "Combo Combo Especial\n" +
            " Descuento: 0.1\n" +
            "            21600\n";
            
        String textoGenerado = combo1.generarTextoFactura();
        
        assertEquals(textoEsperado, textoGenerado, "El texto de la factura del combo tiene problemas de formato.");
    }
}
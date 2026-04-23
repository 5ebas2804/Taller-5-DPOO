package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	private ProductoMenu producto1;
	
    @BeforeEach
    void setUp() throws Exception {
        producto1 = new ProductoMenu("hamburguesa sencilla", 15000);
    }
    
    @Test
    void testGetNombre() {
        assertEquals("hamburguesa sencilla", producto1.getNombre(), "El nombre del producto no es el esperado.");
    }
    
    @Test
    void testGetPrecio() {
        assertEquals(15000, producto1.getPrecio(), "El precio base del producto no es el esperado.");
    }

    @Test
    void testGenerarTextoFactura() {
        String textoEsperado = "hamburguesa sencilla\n            15000\n";
        
        String textoGenerado = producto1.generarTextoFactura();
        
        assertEquals(textoEsperado, textoGenerado, "El texto de la factura no tiene el formato correcto o faltan espacios.");
    }

	
	


}

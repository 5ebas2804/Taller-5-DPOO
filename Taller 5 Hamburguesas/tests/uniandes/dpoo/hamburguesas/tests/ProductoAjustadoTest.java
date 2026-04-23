package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
public class ProductoAjustadoTest {
	
	private ProductoAjustado producto1;
	private ProductoMenu productoBase;
	
	@BeforeEach
	void setUp( ) throws Exception
	{
		productoBase = new ProductoMenu("Hamburguesa", 15000);		
		producto1 = new ProductoAjustado(productoBase);
		Ingrediente tomate = new Ingrediente("Tomate", 1000);
		Ingrediente lechuga = new Ingrediente("Lechuga", 1000);
		producto1.agregarIngrediente(tomate);
	    producto1.eliminarIngrediente(lechuga); 
	}

	@AfterEach
	void tearDown( ) throws Exception
	{
	}
	
	@Test
    void testGetNombre() {
        assertEquals("Hamburguesa", producto1.getNombre(), "El nombre del producto ajustado no coincide con el base.");
    }
	
	@Test
	void testGetPrecio() {
		assertEquals(16000, producto1.getPrecio(), "No es el precio esperado");
	}
	
	@Test
    void testGenerarTextoFactura() {
        
        String textoEsperado = 
            "Hamburguesa\n" +
            "            15000\n" +            
            "    +Tomate                1000\n" + 
            "    -Lechuga\n" +                   
            "            16000\n";               
            
        String textoGenerado = producto1.generarTextoFactura();
        
        assertEquals(textoEsperado, textoGenerado, "El texto de la factura generada tiene problemas de formato o calculo.");
    }
	
}

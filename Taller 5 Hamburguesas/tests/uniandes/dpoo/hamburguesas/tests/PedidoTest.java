package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.Producto;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest {
	private Pedido pedido1;

	@BeforeEach
	void setUp( ) throws Exception
	{
		pedido1 = new Pedido( "Raul", "Cra 71 bbis #12-30" );
	}

	@AfterEach
	void tearDown( ) throws Exception
	{
	}

	@Test
	void testGetIdPedido( )
	{
		Pedido pedido2 = new Pedido("Laura", "Cra 13-84-32 sur");
		int id1 = pedido1.getIdPedido();
		int id2 = pedido2.getIdPedido();
		assertEquals(id1 + 1, id2, "EL numero de id no se incrementa correctamente");
	}
	
	@Test
	void testGetNombreCliente( )
	{
		String nombre1 = pedido1.getNombreCliente();
		assertEquals("Raul", nombre1, "El nombre no coincide con el nombre del cliente");
	}
	
	@Test
	void TestAgregarProducto ()
	{
		ProductoMenu producto1 = new ProductoMenu("Papas", 10000);
		
		pedido1.agregarProducto(producto1);
		
		int precioEsperado = 11900;
		
		assertEquals(precioEsperado, pedido1.getPrecioTotalPedido(), "No se suma el precio del nuevo producto");
		
	}
	
	@Test
    void testGenerarTextoFactura() {
        ProductoMenu papas = new ProductoMenu("papas", 10000);
        pedido1.agregarProducto(papas);
        
        String textoEsperado = 
            "Cliente: Raul\n" +
            "Dirección: Cra 71 bbis #12-30\n" +
            "----------------\n" +
            "papas\n" +
            "            10000\n" + 
            "----------------\n" +
            "Precio Neto:  10000\n" +
            "IVA:          1900\n" +
            "Precio Total: 11900\n";

        String textoGenerado = pedido1.generarTextoFactura();

        assertEquals(textoEsperado, textoGenerado, "El formato de la factura no coincide o hay errores en los calculos.");
    }
	
	@Test
	void testGuardarFactura() throws Exception {
	    ProductoMenu papas = new ProductoMenu("papas", 10000);
	    pedido1.agregarProducto(papas);

	    File archivo = new File("factura_test.txt");

	    pedido1.guardarFactura(archivo);

	    assertTrue(archivo.exists(), "El archivo no fue creado");

	    Scanner sc = new Scanner(archivo);
	    String contenido = "";
	    while (sc.hasNextLine()) {
	        contenido += sc.nextLine() + "\n";
	    }
	    sc.close();

	    String esperado = pedido1.generarTextoFactura();
	    assertEquals(esperado, contenido, "El contenido de la factura no coincide");

	}
	
	
	
	


}

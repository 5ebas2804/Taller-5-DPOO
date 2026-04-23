package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoFaltanteException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import java.io.PrintWriter;
import uniandes.dpoo.hamburguesas.excepciones.IngredienteRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoRepetidoException;

public class RestauranteTest {

    private Restaurante restaurante;

    @BeforeEach
    void setUp() throws Exception {
        restaurante = new Restaurante();
    }

    //PRUEBAS DE ESTADO INICIAL

    @Test
    void testRestauranteInicialVacio() {
        assertNull(restaurante.getPedidoEnCurso(), "El restaurante no debería tener pedidos en curso al iniciar.");
        assertEquals(0, restaurante.getPedidos().size(), "La lista de pedidos históricos debería estar vacía.");
    }

    //PRUEBAS DE INICIAR PEDIDO 

    @Test
    void testIniciarPedidoExitoso() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Juan", "Calle 1");

        assertNotNull(restaurante.getPedidoEnCurso(), "El pedido en curso no se creó.");
        assertEquals("Juan", restaurante.getPedidoEnCurso().getNombreCliente(), "El cliente del pedido no coincide.");
    }

    @Test
    void testIniciarPedidoLanzaExcepcion() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Juan", "Calle 1");
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
            restaurante.iniciarPedido("Maria", "Carrera 2");
        }, "El sistema permitió abrir un segundo pedido sin cerrar el primero.");
    }

    //PRUEBAS DE CERRAR PEDIDO

    @Test
    void testCerrarYGuardarPedidoExitoso() throws Exception {
        restaurante.iniciarPedido("Juan", "Calle 1");
        restaurante.cerrarYGuardarPedido();
        assertNull(restaurante.getPedidoEnCurso(), "El pedido en curso no se borró después de cerrarlo.");
    }

    @Test
    void testCerrarPedidoLanzaExcepcion() {
        assertThrows(NoHayPedidoEnCursoException.class, () -> {
            restaurante.cerrarYGuardarPedido();
        }, "El sistema permitió cerrar un pedido cuando no había ninguno en curso.");
    }
    
 //PRUEBAS DE CARGA DE ARCHIVOS

    @Test
    void testCargarInformacionRestauranteExitoso() throws Exception {
        File archivoIngredientes = File.createTempFile("ingredientes", ".txt");
        archivoIngredientes.deleteOnExit(); 
        PrintWriter writerIng = new PrintWriter(archivoIngredientes);
        writerIng.println("tomate;1000"); 
        writerIng.println("cebolla;500");
        writerIng.close();

        File archivoMenu = File.createTempFile("menu", ".txt");
        archivoMenu.deleteOnExit();
        PrintWriter writerMenu = new PrintWriter(archivoMenu);
        writerMenu.println("corral;14000");
        writerMenu.println("papas medianas;5500");
        writerMenu.close();
        File archivoCombos = File.createTempFile("combos", ".txt");
        archivoCombos.deleteOnExit();
        PrintWriter writerCombos = new PrintWriter(archivoCombos);
        writerCombos.println("combo corral;10%;corral;papas medianas"); 
        writerCombos.close();
        restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);

        assertEquals(2, restaurante.getIngredientes().size(), "Debe haber 2 ingredientes cargados.");
        assertEquals("tomate", restaurante.getIngredientes().get(0).getNombre(), "El primer ingrediente debe ser tomate.");
        assertEquals(2, restaurante.getMenuBase().size(), "Debe haber 2 productos base cargados.");
        assertEquals(1, restaurante.getMenuCombos().size(), "Debe haber 1 combo cargado.");
    }
    @Test
    void testCargarIngredientesRepetidosLanzaExcepcion() throws Exception {
        File archivoIngredientesMalos = File.createTempFile("ingredientes_malos", ".txt");
        archivoIngredientesMalos.deleteOnExit();
        PrintWriter writerIng = new PrintWriter(archivoIngredientesMalos);
        writerIng.println("tomate;1000");
        writerIng.println("tomate;1500"); 
        writerIng.close();
        File archivoMenu = File.createTempFile("menu", ".txt"); 
        archivoMenu.deleteOnExit();
        File archivoCombos = File.createTempFile("combos", ".txt");
        archivoCombos.deleteOnExit();
        assertThrows(IngredienteRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientesMalos, archivoMenu, archivoCombos);
        }, "El sistema permitió cargar un archivo txt con ingredientes repetidos y no lanzó la excepción.");
    }


    @Test
    void testCargarMenuRepetidoLanzaExcepcion() throws Exception {
        File archivoIngredientes = File.createTempFile("ingredientes", ".txt");
        archivoIngredientes.deleteOnExit();
        File archivoCombos = File.createTempFile("combos", ".txt");
        archivoCombos.deleteOnExit();
        File archivoMenuMalo = File.createTempFile("menu_malo", ".txt");
        archivoMenuMalo.deleteOnExit();
        PrintWriter writerMenu = new PrintWriter(archivoMenuMalo);
        writerMenu.println("corral;14000");
        writerMenu.println("corral;15000"); 
        writerMenu.close();

        assertThrows(ProductoRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenuMalo, archivoCombos);
        }, "El sistema permitió cargar un menú con productos repetidos y no lanzó la excepción.");
    }

    @Test
    void testCargarComboConProductoFaltanteLanzaExcepcion() throws Exception {
        File archivoIngredientes = File.createTempFile("ingredientes", ".txt");
        archivoIngredientes.deleteOnExit();
        File archivoMenu = File.createTempFile("menu", ".txt");
        archivoMenu.deleteOnExit();
        PrintWriter writerMenu = new PrintWriter(archivoMenu);
        writerMenu.println("corral;14000");
        writerMenu.close();

        File archivoCombosMalos = File.createTempFile("combos_malos", ".txt");
        archivoCombosMalos.deleteOnExit();
        PrintWriter writerCombos = new PrintWriter(archivoCombosMalos);
        writerCombos.println("combo especial;10%;corral;papas fritas"); 
        writerCombos.close();
        assertThrows(ProductoFaltanteException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombosMalos);
        }, "El sistema permitió cargar un combo con productos fantasma y no lanzó la excepción.");
    }
}
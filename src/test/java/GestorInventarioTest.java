import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorInventarioTest {

    // PRUEBAS DEL CALCULO DEL PRECIO

    @Test
    void calcularPrecioConDescuento() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000, 20, false);

        // Assert
        assertEquals(800.0, resultado, 0.0001);
    }

    @Test
    void calcularPrecioClienteFrecuente() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000, 20, true);

        // Assert
        assertEquals(760.0, resultado, 0.0001);
    }

    @Test
    void calcularPrecioSinDescuento() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000, 0, false);

        // Assert
        assertEquals(1000.0, resultado, 0.0001);
    }

    @Test
    void calcularPrecioConDescuentoTotal() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000, 100, false);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void rechazarPrecioNegativo() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(-100, 20, false));
    }

    @Test
    void rechazarDescuentoNegativo() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(1000, -10, false));
    }

    @Test
    void rechazarDescuentoMayorACien() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(1000, 110, false));
    }

    // PRUEBAS DE EXISTENCIAS

    @Test
    void comprobarStockSuficiente() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(20, 10);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void comprobarStockInsuficiente() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(5, 10);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void comprobarStockExacto() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(10, 10);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void rechazarCantidadSolicitadaCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(10, 0);

        // Assert
        assertFalse(resultado);
    }

    // PRUEBAS DE CODIGOS DE LOTE

    @Test
    void generarCodigoLoteValido() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote(" alimentos ", 15);

        // Assert
        assertEquals("ALIMENTOS-15", resultado);
    }

    @Test
    void rechazarCategoriaNula() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote(null, 10);

        // Assert
        assertNull(resultado);
    }

    @Test
    void rechazarCategoriaVacia() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote("   ", 10);

        // Assert
        assertNull(resultado);
    }

    @Test
    void rechazarNumeroLoteNegativo() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("Alimentos", -5));
    }

    @Test
    void rechazarNumeroLoteCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("Alimentos", 0));
    }
}

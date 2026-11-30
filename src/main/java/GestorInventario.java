
/**
 * Gestiona operaciones basicas relacionadas con el inventario.
 *
 * Permite calcular precios con descuentos, comprobar la disponibilidad
 * de productos y generar codigos para identificar lotes.
 * Las validaciones permiten evitar operaciones con datos incorrectos.
 *
 * @author Cesar Adrian Dominguez Franco
 * @version 1.3
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando el descuento
     * solicitado y, cuando corresponde, un beneficio adicional
     * del 5% para clientes frecuentes.
     *
     * El descuento adicional se aplica sobre el precio obtenido
     * despues del descuento principal.
     *
     * @param precioBase precio original del producto, mayor o igual a cero.
     * @param porcentajeDescuento porcentaje de descuento entre 0 y 100.
     * @param esClienteFrecuente indica si el cliente recibe un descuento adicional.
     * @return precio final del producto despues de aplicar los descuentos.
     * @throws IllegalArgumentException si el precio es negativo o el
     * porcentaje de descuento se encuentra fuera del intervalo permitido.
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {

        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }

    /**
     * Determina si las existencias disponibles permiten atender
     * completamente una solicitud de productos.
     *
     * Una solicitud es valida cuando la cantidad solicitada es
     * positiva y el inventario dispone de suficientes unidades.
     * Se permite utilizar la totalidad de las existencias.
     *
     * @param stockActual cantidad de unidades disponibles en el inventario.
     * @param cantidadSolicitada cantidad de unidades requeridas.
     * @return true si existe stock suficiente; false si la cantidad
     * disponible es insuficiente o los datos recibidos son invalidos.
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {

        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un codigo de lote utilizando su categoria y un numero positivo.
     *
     * La categoria se convierte a mayusculas y se eliminan los espacios
     * de sus extremos para mantener un formato uniforme.
     * El formato resultante es CATEGORIA-NUMERO.
     *
     * @param categoria nombre de la categoria a la que pertenece el lote.
     * @param numero numero positivo que identifica al lote.
     * @return codigo del lote generado, o null si la categoria es nula
     * o se encuentra vacia.
     * @throws IllegalArgumentException si el numero del lote es menor
     * o igual a cero y la categoria es valida.
     */
    public String generarCodigoLote(String categoria, int numero) {

        if (categoria == null || categoria.isBlank()) {
            return null;
        }

        if (numero <= 0) {
            throw new IllegalArgumentException("El numero de lote debe ser mayor que cero");
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}

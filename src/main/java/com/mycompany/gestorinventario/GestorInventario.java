/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestorinventario;

/**
 *
 * @author paolabenitezmorales
 * @version 1.0
 */

public class GestorInventario {
    
    /**
     * Esta clase hace operaciones relacionadas con el inventario.
     */

    private static final double CLIENTE_FRECUENTE_DESCUENTO = 0.05;
    private static final double PORCENTAJE_MAXIMO = 100.0;
    
    

    /**
     * Metodo que calcula el precio final de un producto, dependiendo
     * si el cliente es frecuente, se le hace un descuento adicional del 5% 
     * 
     * @param precioBase precio original del producto
     * @param porcentajeDescuento porcentaje de descuento (de 0 a 100)
     * @param esClienteFrecuente para indicar si el cliente es frecuente
     * @return precio final
     * @throws IllegalArgumentException si el descuento no está en el rango
     * permitido (de 0 a 100) o si el precio es negativo.
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {

        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (porcentajeDescuento < 0 || porcentajeDescuento > PORCENTAJE_MAXIMO) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / PORCENTAJE_MAXIMO);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * CLIENTE_FRECUENTE_DESCUENTO);
        }

        return total;
    }
    
    /**
     * Verifica si cuentan con los productos suficientes para un pedido. 
     * El stock debe ser igual o mayor a lo requerido en el pedido.
     * 
     * @param stockActual la cantidad disponible de cierto producto.
     * @param cantidadSolicitada cantidad de productos solicitados.
     * @return false si no hay suficiente stock y true si sí hay el necesario.
     */

    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {

        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        return stockActual >= cantidadSolicitada;
    }
    
    /**
     * Genera un codigo de lote basandose en una categoria y un numero.
     * El numero debe ser positivo.
     * @param categoria categoria del producto
     * @param numero numero de lote
     * @return el codigo del lote o null si la categoria o el numero son invalidos.
     */

    public String generarCodigoLote(String categoria, int numero) {

        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}

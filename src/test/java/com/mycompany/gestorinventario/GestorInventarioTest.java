package com.mycompany.gestorinventario;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author paolabenitezmorales
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class GestorInventarioTest {

    @Test
    public void testPrecioConDescuento() {
        
        //arrange
        GestorInventario gestor = new GestorInventario();

        //act
        double resultado = gestor.calcularPrecioFinal(100, 20, false);

        //assert
        assertEquals(80.0, resultado, 0.001);
    }


    @Test
    public void testDescuentoNegativo() {
        // arrange
        GestorInventario gestor = new GestorInventario();

        // act y assert
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(100, -10, false));
    }


    @Test
    public void testStockExacto() {
        // arrange
        GestorInventario gestor = new GestorInventario();

        // act
        boolean resultado = gestor.hayStockSuficiente(10, 10);

        // assert
        assertTrue(resultado);
    }


    @Test
    public void testNumeroLoteNegativo() {
        // arrange
        GestorInventario gestor = new GestorInventario();

        // act
        String resultado = gestor.generarCodigoLote("Alimentos", -5);

        // assert
        assertNull(resultado);
    }
 
}

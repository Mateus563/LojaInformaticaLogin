/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mateu
 */
public class VendaTest {

    @Test
    public void testGetId() {
        Venda venda = new Venda(1, "27/11/2026", 250.00,
                "Dinheiro", 2, "Mouse - 2");
        assertEquals(1, venda.getId());
    }

    @Test
    public void testSetId() {
        Venda venda = new Venda();
        venda.setId(5);
        assertEquals(5, venda.getId());
    }

    @Test
    public void testGetDataVenda() {
        Venda venda = new Venda(1, "27/11/2026", 250.00,
                "Dinheiro", 2, "Mouse - 2");
        assertEquals("27/11/2026", venda.getDataVenda());
    }

    @Test
    public void testSetDataVenda() {
        Venda venda = new Venda();
        venda.setDataVenda("28/11/2026");
        assertEquals("28/11/2026", venda.getDataVenda());
    }

    @Test
    public void testGetValorTotal() {
        Venda venda = new Venda(1, "27/11/2026", 250.00,
                "Dinheiro", 2, "Mouse - 2");
        assertEquals(250.00, venda.getValorTotal(), 0.001);
    }

    @Test
    public void testSetValorTotal() {
        Venda venda = new Venda();
        venda.setValorTotal(399.90);
        assertEquals(399.90, venda.getValorTotal(), 0.001);
    }

    @Test
    public void testGetFormaPagamento() {
        Venda venda = new Venda(1, "27/11/2026", 250.00,
                "Dinheiro", 2, "Mouse - 2");
        assertEquals("Dinheiro", venda.getFormaPagamento());
    }

    @Test
    public void testSetFormaPagamento() {
        Venda venda = new Venda();
        venda.setFormaPagamento("Cartão");
        assertEquals("Cartão", venda.getFormaPagamento());
    }

    @Test
    public void testGetIdCliente() {
        Venda venda = new Venda(1, "27/11/2026", 250.00,
                "Dinheiro", 2, "Mouse - 2");
        assertEquals(2, venda.getIdCliente());
    }

    @Test
    public void testSetIdCliente() {
        Venda venda = new Venda();
        venda.setIdCliente(3);
        assertEquals(3, venda.getIdCliente());
    }

    @Test
    public void testGetProdutoQuant() {
        Venda venda = new Venda(1, "27/11/2026", 250.00,
                "Dinheiro", 2, "Mouse - 2");
        assertEquals("Mouse - 2", venda.getProdutoQuant());
    }

    @Test
    public void testSetProdutoQuant() {
        Venda venda = new Venda();
        venda.setProdutoQuant("Teclado - 1");
        assertEquals("Teclado - 1", venda.getProdutoQuant());
    }
}

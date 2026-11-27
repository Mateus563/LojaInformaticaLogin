/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mateu
 */

public class ProdutoTest {

    @Test
    public void testGetId() {
        Produto produto = new Produto(1, "Mouse", "Mouse USB", 50.0, 10, 2);
        assertEquals(1, produto.getId());
    }

    @Test
    public void testSetId() {
        Produto produto = new Produto();
        produto.setId(5);
        assertEquals(5, produto.getId());
    }

    @Test
    public void testGetNome() {
        Produto produto = new Produto(1, "Mouse", "Mouse USB", 50.0, 10, 2);
        assertEquals("Mouse", produto.getNome());
    }

    @Test
    public void testSetNome() {
        Produto produto = new Produto();
        produto.setNome("Teclado");
        assertEquals("Teclado", produto.getNome());
    }

    @Test
    public void testGetDescricao() {
        Produto produto = new Produto(1, "Mouse", "Mouse USB", 50.0, 10, 2);
        assertEquals("Mouse USB", produto.getDescricao());
    }

    @Test
    public void testSetDescricao() {
        Produto produto = new Produto();
        produto.setDescricao("Teclado mecânico");
        assertEquals("Teclado mecânico", produto.getDescricao());
    }

    @Test
    public void testGetPreco() {
        Produto produto = new Produto(1, "Mouse", "Mouse USB", 50.0, 10, 2);
        assertEquals(50.0, produto.getPreco(), 0.001);
    }

    @Test
    public void testSetPreco() {
        Produto produto = new Produto();
        produto.setPreco(99.90);
        assertEquals(99.90, produto.getPreco(), 0.001);
    }

    @Test
    public void testGetQuantidadeEstoque() {
        Produto produto = new Produto(1, "Mouse", "Mouse USB", 50.0, 10, 2);
        assertEquals(10, produto.getQuantidadeEstoque());
    }

    @Test
    public void testSetQuantidadeEstoque() {
        Produto produto = new Produto();
        produto.setQuantidadeEstoque(25);
        assertEquals(25, produto.getQuantidadeEstoque());
    }

    @Test
    public void testGetIdCategoria() {
        Produto produto = new Produto(1, "Mouse", "Mouse USB", 50.0, 10, 2);
        assertEquals(2, produto.getIdCategoria());
    }

    @Test
    public void testSetIdCategoria() {
        Produto produto = new Produto();
        produto.setIdCategoria(3);
        assertEquals(3, produto.getIdCategoria());
    }
}

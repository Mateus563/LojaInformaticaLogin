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
public class CategoriaTest {

    @Test
    public void testGetId() {
        Categoria categoria = new Categoria(1, "Informática", "Produtos");

        assertEquals(1, categoria.getId());
    }

    @Test
    public void testSetId() {
        Categoria categoria = new Categoria();

        categoria.setId(5);

        assertEquals(5, categoria.getId());
    }

    @Test
    public void testGetNome() {
        Categoria categoria = new Categoria(1, "Informática", "Produtos");

        assertEquals("Informática", categoria.getNome());
    }

    @Test
    public void testSetNome() {
        Categoria categoria = new Categoria();

        categoria.setNome("Periféricos");

        assertEquals("Periféricos", categoria.getNome());
    }

    @Test
    public void testGetDescricao() {
        Categoria categoria = new Categoria(1, "Informática", "Produtos");

        assertEquals("Produtos", categoria.getDescricao());
    }

    @Test
    public void testSetDescricao() {
        Categoria categoria = new Categoria();

        categoria.setDescricao("Acessórios para computadores");

        assertEquals("Acessórios para computadores", categoria.getDescricao());
    }
}
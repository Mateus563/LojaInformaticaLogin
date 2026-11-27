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

public class ClienteTest {

    @Test
    public void testGetId() {
        Cliente cliente = new Cliente(1, "João", "12345678901",
                "11987654321", "joao@email.com", "12345678");
        assertEquals(1, cliente.getId());
    }

    @Test
    public void testSetId() {
        Cliente cliente = new Cliente();
        cliente.setId(5);
        assertEquals(5, cliente.getId());
    }

    @Test
    public void testGetNome() {
        Cliente cliente = new Cliente(1, "João", "12345678901",
                "11987654321", "joao@email.com", "12345678");
        assertEquals("João", cliente.getNome());
    }

    @Test
    public void testSetNome() {
        Cliente cliente = new Cliente();
        cliente.setNome("Maria");
        assertEquals("Maria", cliente.getNome());
    }

    @Test
    public void testGetCpf() {
        Cliente cliente = new Cliente(1, "João", "12345678901",
                "11987654321", "joao@email.com", "12345678");
        assertEquals("12345678901", cliente.getCpf());
    }

    @Test
    public void testSetCpf() {
        Cliente cliente = new Cliente();
        cliente.setCpf("98765432100");
        assertEquals("98765432100", cliente.getCpf());
    }

    @Test
    public void testGetTelefone() {
        Cliente cliente = new Cliente(1, "João", "12345678901",
                "11987654321", "joao@email.com", "12345678");
        assertEquals("11987654321", cliente.getTelefone());
    }

    @Test
    public void testSetTelefone() {
        Cliente cliente = new Cliente();
        cliente.setTelefone("11999998888");
        assertEquals("11999998888", cliente.getTelefone());
    }

    @Test
    public void testGetEmail() {
        Cliente cliente = new Cliente(1, "João", "12345678901",
                "11987654321", "joao@email.com", "12345678");
        assertEquals("joao@email.com", cliente.getEmail());
    }

    @Test
    public void testSetEmail() {
        Cliente cliente = new Cliente();
        cliente.setEmail("maria@email.com");
        assertEquals("maria@email.com", cliente.getEmail());
    }

    @Test
    public void testGetCep() {
        Cliente cliente = new Cliente(1, "João", "12345678901",
                "11987654321", "joao@email.com", "12345678");
        assertEquals("12345678", cliente.getCep());
    }

    @Test
    public void testSetCep() {
        Cliente cliente = new Cliente();
        cliente.setCep("98765432");
        assertEquals("98765432", cliente.getCep());
    }
}
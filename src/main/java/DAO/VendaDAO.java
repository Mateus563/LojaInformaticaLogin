/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Venda;
import Conexao.ConexaoDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mateu
 */
public class VendaDAO {

    public boolean inserir(Venda venda) throws SQLException {
        String sql = "INSERT INTO venda (data_venda, valor_total, forma_pagamento, id_cliente, produto_quant) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoDAO.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setDate(1, java.sql.Date.valueOf(venda.getDataVenda()));
            comando.setDouble(2, venda.getValorTotal());
            comando.setString(3, venda.getFormaPagamento());
            comando.setInt(4, venda.getIdCliente());
            comando.setString(5, venda.getProdutoQuant());

            return comando.executeUpdate() > 0;
        }
    }

    public int inserirRetornandoId(Connection conexao, Venda venda) throws SQLException {

        String sql = "INSERT INTO venda (data_venda, valor_total, forma_pagamento, id_cliente, produto_quant) VALUES (?, ?, ?, ?, ?) RETURNING id";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setDate(1, java.sql.Date.valueOf(venda.getDataVenda()));
            comando.setDouble(2, venda.getValorTotal());
            comando.setString(3, venda.getFormaPagamento());
            comando.setInt(4, venda.getIdCliente());
            comando.setString(5, venda.getProdutoQuant());

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getInt("id");
                }
            }
        }

        return -1;
    }

    public List<Venda> listar() throws SQLException {
        List<Venda> vendas = new ArrayList<>();
        String sql = "SELECT id, data_venda, valor_total, forma_pagamento, id_cliente, produto_quant FROM venda ORDER BY id";

        try (Connection conexao = ConexaoDAO.conectar(); PreparedStatement comando = conexao.prepareStatement(sql); ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Venda venda = new Venda(
                        resultado.getInt("id"),
                        resultado.getDate("data_venda").toString(),
                        resultado.getDouble("valor_total"),
                        resultado.getString("forma_pagamento"),
                        resultado.getInt("id_cliente"),
                        resultado.getString("produto_quant")
                );

                vendas.add(venda);
            }
        }

        return vendas;
    }

    public boolean atualizar(Venda venda) throws SQLException {
        String sql = "UPDATE venda set data_venda = ?, valor_total = ?, forma_pagamento = ?, id_cliente = ?, produto_quant = ? WHERE id = ?";

        try (Connection conexao = ConexaoDAO.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setDate(1, java.sql.Date.valueOf(venda.getDataVenda()));
            comando.setDouble(2, venda.getValorTotal());
            comando.setString(3, venda.getFormaPagamento());
            comando.setInt(4, venda.getIdCliente());
            comando.setString(5, venda.getProdutoQuant());
            comando.setInt(6, venda.getId());

            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(Connection conexao, int id) throws SQLException {

        String sql = "DELETE FROM venda WHERE id = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            return comando.executeUpdate() > 0;
        }
    }
}

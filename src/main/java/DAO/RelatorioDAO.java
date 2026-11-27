/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Conexao.ConexaoDAO;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperReport;

/**
 *
 * @author mateu
 */
public class RelatorioDAO {

    public static void gerarRelatorioVendas() {

        try (Connection conexao = ConexaoDAO.conectar()) {

            InputStream arquivo = RelatorioDAO.class
                    .getResourceAsStream("/relatorios/vendas.jrxml");

            if (arquivo == null) {
                throw new Exception("Arquivo vendas.jrxml não encontrado!");
            }

            JasperReport relatorio
                    = JasperCompileManager.compileReport(arquivo);

            JasperPrint impressao
                    = JasperFillManager.fillReport(
                            relatorio,
                            new HashMap<>(),
                            conexao
                    );

            JasperExportManager.exportReportToPdfFile(
                    impressao,
                    "RelatorioVendas.pdf"
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Relatório gerado!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao gerar relatório: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}

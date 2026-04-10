package br.com.faeterj.alerta.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import br.com.faeterj.alerta.model.Ocorrencia;
import br.com.faeterj.alerta.util.Conexao;

public class OcorrenciaDAO {

    public void inserir(Ocorrencia o) {
        String sql = "INSERT INTO ocorrencia (tipo, descricao, localizacao) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, o.getTipo());
            stmt.setString(2, o.getDescricao());
            stmt.setString(3, o.getLocalizacao());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Ocorrencia> listarTodos() {
        List<Ocorrencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM ocorrencia ORDER BY data_hora DESC";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Ocorrencia o = new Ocorrencia();
                o.setId(rs.getInt("id"));
                o.setTipo(rs.getString("tipo"));
                o.setDescricao(rs.getString("descricao"));
                o.setLocalizacao(rs.getString("localizacao"));
                o.setDataHora(rs.getTimestamp("data_hora"));

                lista.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// Classe que abre a conexão com o banco.
// Os dados (url, usuário e senha) ficam no arquivo db.properties, na pasta do projeto.
public class ConexaoBD {

    private static String url;
    private static String usuario;
    private static String senha;

    private static void carregarPropriedades() throws SQLException {
        if (url != null) {
            return; // já carregou
        }
        Properties props = new Properties();
        try (FileInputStream arquivo = new FileInputStream("db.properties")) {
            props.load(arquivo);
        } catch (IOException e) {
            throw new SQLException("Não foi possível ler o arquivo db.properties: " + e.getMessage());
        }
        url = props.getProperty("url");
        usuario = props.getProperty("usuario");
        senha = props.getProperty("senha");
    }

    public static Connection getConexao() throws SQLException {
        carregarPropriedades();
        return DriverManager.getConnection(url, usuario, senha);
    }
}

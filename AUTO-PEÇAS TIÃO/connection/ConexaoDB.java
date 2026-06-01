package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConexaoDB {


    private static final String HOST    = "localhost";   
    private static final int    PORTA   = 3306;
    private static final String BANCO   = "AutoPeçasTiao";
    private static final String USUARIO = "root";       
    private static final String SENHA   = "123456";           


    private static final String URL =
        "jdbc:mysql://" + HOST + ":" + PORTA + "/" + BANCO
        + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8";

    private ConexaoDB() {}

    /**
     * Retorna uma conexão aberta com o banco.
     * Exemplo de uso:
     *   try (Connection conn = ConexaoDB.getConnection()) { ... }
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    public static boolean testar() {
        try (Connection conn = getConnection()) {
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        testar();
    }
}

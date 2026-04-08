

    import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoTeste {
    public static void main(String[] args) {
        // Configurações do seu banco (ajuste se necessário)
        String url = "jdbc:mysql://localhost:3306/"; // Conecta ao servidor local
        String usuario = "root";
        String senha = ""; // Se tiver senha no seu MySQL, coloque aqui

        System.out.println("Tentando conectar ao MySQL...");

        try {
            // Tenta carregar o driver na memória
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Tenta estabelecer a conexão
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            
            if (conexao != null) {
                System.out.println("✅ Sucesso! O VS Code encontrou o Driver e conectou ao banco.");
                conexao.close();
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Erro: O Driver MySQL não foi encontrado nas Referenced Libraries.");
        } catch (SQLException e) {
            System.out.println("❌ Erro: Não foi possível conectar ao servidor MySQL (verifique se o XAMPP/Wamp está ligado).");
            e.printStackTrace();
        }
    }
}


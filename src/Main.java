import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection conexao = null;
        ResultSet resultado = null;
        Scanner input = new Scanner(System.in);
        String emailPerfil;
        String idHistorico;
        int seletor;

        try {
            conexao = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1/StreamingBD", "root", "cadernoverde");
            Statement comando = conexao.createStatement();

            do {
                seletor = SelecaoMenu.selecionar();

                switch (seletor) {
                    case 1:
                        resultado = comando.executeQuery("SELECT * FROM conta WHERE email LIKE '%"
                                + Interacao.definir("email") + "%'");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("email"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("senha"));
                            System.out.println();
                        }
                        break;
                    case 2:
                        resultado = comando.executeQuery("SELECT * FROM perfil WHERE is_infantil = FALSE");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("email"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_usuario"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("id_perfil"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("is_infantil"));
                            System.out.println();
                        }
                        break;
                    case 220:
                        resultado = comando.executeQuery("SELECT * FROM perfil WHERE is_infantil = TRUE");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("email"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_usuario"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("id_perfil"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("is_infantil"));
                            System.out.println();
                        }
                        break;
                    case 3:
                        resultado = comando.executeQuery("SELECT * FROM historico INNER JOIN perfil ON historico.id_perfil " +
                                "= perfil.id_perfil AND perfil.nome_usuario LIKE '%" + Interacao.definir("nome") + "%'");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("id_historico"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("id_perfil"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("tempo_assistido"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("email"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_usuario"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("is_infantil"));
                            System.out.println();
                        }
                        break;
                    case 4:
                        resultado = comando.executeQuery("SELECT * FROM episodio INNER JOIN producao ON episodio.id_producao " +
                                "= producao.id_producao AND producao.nome_producao = '" + Interacao.definir("nome") + "'");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("id_episodio"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("id_producao"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("num_episodio"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("titulo_episodio"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("descricao_episodio"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("tempo_episodio"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_producao"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("qnt_episodios"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("sinopse"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("ano_lancamento"));
                            System.out.println();
                        }
                        break;
                    case 5:
                        resultado = comando.executeQuery("SELECT * FROM producao order by nome_producao");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("id_producao"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_producao"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("qnt_episodios"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("sinopse"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("ano_lancamento"));
                            System.out.println();
                        }
                        break;
                    case 550:
                        resultado = comando.executeQuery("SELECT * FROM producao order by ano_lancamento DESC");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("id_producao"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_producao"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("qnt_episodios"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("sinopse"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("ano_lancamento"));
                            System.out.println();
                        }
                        break;
                    case 6:
                        resultado = comando.executeQuery("SELECT * FROM genero");
                        while (resultado.next()) {
                            System.out.print(resultado.getString("id_genero"));
                            System.out.print(" | ");
                            System.out.print(resultado.getString("nome_genero"));
                            System.out.println();
                        }
                        break;
                    case 11:
                        comando.executeUpdate("DELETE FROM conta WHERE email = '" + Interacao.definir("email") + "'");
                        break;
                    case 12:
                        comando.executeUpdate("DELETE FROM perfil WHERE id_perfil LIKE '%" +
                                Interacao.definir("id_perfil") + "%'");
                        break;
                    case 13:
                        comando.executeUpdate("DELETE historico FROM historico INNER JOIN perfil ON historico.id_perfil " +
                                "= perfil.id_perfil AND perfil.id_perfil = " + Interacao.definir("id do perfil"));
                        break;
                    case 14:
                        comando.executeUpdate("DELETE episodio FROM episodio INNER JOIN producao ON episodio.id_producao " +
                                "= producao.id_producao AND episodio.num_episodio = " + Interacao.definir("numero do episdio") + " AND" +
                                " producao.id_producao = " + Interacao.definir("id do producao"));
                        break;
                    case 15:
                        comando.executeUpdate("DELETE FROM producao WHERE nome_producao = '" + Interacao.definir("nome") + "'" +
                                " AND ano_lancamento = " + Interacao.definir("ano"));
                        break;
                    case 16:
                        comando.executeUpdate("DELETE FROM genero WHERE nome_genero LIKE '%" +
                                Interacao.definir("nome") + "%'");
                        break;
                    case 17:
                        comando.executeUpdate("DELETE FROM avaliacao WHERE comentario LIKE '%" +
                                Interacao.definir("comentario") + "%'");
                        break;
                    case 21:
                        comando.executeUpdate("UPDATE conta " +
                                "SET senha = '" + Interacao.definir("nova senha") + "' " +
                                "WHERE email = '" + Interacao.definir("email") + "'");
                        break;
                    case 22:
                        comando.executeUpdate("UPDATE perfil " +
                                "SET `is_infantil` = NOT `is_infantil` WHERE id_perfil = " + Interacao.definir("id_perfil"));
                        break;
                    case 23:
                        comando.executeUpdate("UPDATE historico " +
                                "SET tempo_assistido = '" + Interacao.definir("tempo assistido") +
                                "' WHERE id_historico = " + Interacao.definir("id do historico"));
                        break;
                    case 24:
                        comando.executeUpdate("UPDATE episodio " +
                                "SET titulo_episodio = '" + Interacao.definir("novo titulo") + "' " +
                                "WHERE id_episodio = " + Interacao.definir("id do episodio"));
                        break;
                    case 25:
                        comando.executeUpdate("UPDATE producao " +
                                "SET sinopse = '" + Interacao.definir("nova sinopse") + "' " +
                                "WHERE nome_producao = '" + Interacao.definir("titulo") + "'");
                        break;
                    case 26:
                        comando.executeUpdate("UPDATE genero " +
                                "SET nome_genero = '" + Interacao.definir("novo nome") + "' " +
                                "WHERE nome_genero = '" + Interacao.definir("nome anterior") + "'");
                        break;
                    case 27:
                        comando.executeUpdate("UPDATE avaliacao " +
                                "SET nota = " + Interacao.definir("nota") +
                                " WHERE id_avaliacao = '" + Interacao.definir("id") + "'");
                        break;
                    case 31:
                        comando.executeUpdate("INSERT INTO conta VALUES ('" + Interacao.definir("email") +
                                "', '" + Interacao.definir("senha") + "')");
                        break;
                    case 32:
                        emailPerfil = Interacao.definir("email");
                        comando.executeUpdate("INSERT INTO perfil (email, id_perfil, nome_usuario, is_infantil) VALUES ('" + emailPerfil +
                                "', '" + Interacao.definir("id") + "', '"  + Interacao.definir("nome") +  "', '"  + 0 + "')");
                        break;
                    case 33:
                        idHistorico = Interacao.definir("id_historico");
                        comando.executeUpdate("INSERT INTO historico (id_historico, id_perfil, tempo_assistido) VALUES ('" +
                                idHistorico +
                                "', '" + Interacao.definir("id_perfil") + "', '" +
                                Time.valueOf(Interacao.definir("tempo").trim()) + "')");
                        comando.executeUpdate("INSERT INTO episodio_historico (id_episodio, id_historico) VALUES ('" +
                                Interacao.definir("id_episodio") + "', '" + idHistorico + "')");

                        break;

                    case 34:
                        comando.executeUpdate("INSERT INTO episodio (id_episodio, id_producao, tempo_episodio, num_episodio," +
                                " titulo_episodio" +
                                ") VALUES ('" +
                                Interacao.definir("id_episodio") +
                                "', '" + Interacao.definir("id_producao") + "', '" +
                                Time.valueOf(Interacao.definir("tempo").trim()) +"', '"
                                + Interacao.definir("numero") + "', '" + Interacao.definir("titulo") + "')");

                        break;
                    case 35:
                        comando.executeUpdate("INSERT INTO producao (id_producao, nome_producao, qnt_episodios," +
                                " sinopse, ano_lancamento) VALUES ('" +
                                Interacao.definir("id_producao") +
                                "', '" + Interacao.definir("nome_producao") + "', '" +
                                Interacao.definir("qnt_episodios") +"', '"
                                + Interacao.definir("sinopse") + "', '"
                                + Interacao.definir("ano_lancamento") + "')");

                        break;
                    case 36:
                        comando.executeUpdate("INSERT INTO genero (id_genero, nome_genero) VALUES ('" +
                                Interacao.definir("id_genero") +
                                "', '" + Interacao.definir("nome_genero") + "')");
                        break;
                    case 37:
                        comando.executeUpdate("INSERT INTO avaliacao (id_avaliacao, nota, comentario," +
                                " id_perfil, id_producao) VALUES ('" +
                                Interacao.definir("id_avaliacao") +
                                "', '" + Interacao.definir("nota") + "', '" +
                                Interacao.definir("comentario") +"', '"
                                + Interacao.definir("id_perfil") + "', '"
                                + Interacao.definir("id_producao") + "')");

                        break;






                }
            } while (seletor != 0);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            if (conexao != null) {
                conexao.close();
            }
        }
    }
}
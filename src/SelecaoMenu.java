import java.util.*;

public class SelecaoMenu {
    public static int selecionar() {
        Scanner input = new Scanner(System.in);
        int contador, seletor;
        int tabelaEscolhida = 0, comandoEscolhido = 0, somaSeletor = 0;
        String[] tabelas = {"sair", "usuario", "perfil", "historico", "episodio", "producao", "genero", "avaliacao"};
        String[] comandos = {"SELECT", "DELETE", "UPDATE", "INSERT"};

        System.out.println("qual tabela deseja interagir?");
        for (contador = 1; contador < tabelas.length; contador++) {
            System.out.print(
                    contador + ": " + tabelas[contador] + "\n"
            );
        }
        tabelaEscolhida = input.nextInt();

        System.out.println("qual comando deseja executar na tabela " + tabelas[tabelaEscolhida] + "?");
        for (contador = 0; contador < comandos.length; contador++) {
            System.out.print(
                    contador + ": " + comandos[contador] + "\n"
            );
        }
        comandoEscolhido = input.nextInt();
        somaSeletor = tabelaEscolhida + 10 * comandoEscolhido;

        switch (somaSeletor) {
            case 1:
                System.out.println("digite parte do email que deseja pesquisar");
                break;
            case 2:
                System.out.println("digite 1 para filtrar perfis infantis, ou 0 para adultos");
                input.nextLine();
                seletor = input.nextInt();
                input.nextLine();
                if(seletor == 1) {
                    somaSeletor = 220;
                }
                break;
            case 3:
                System.out.println("digite o nome de um perfil para descobrir seu historico");
                break;
            case 4:
                System.out.println("digite o nome da produção para descobrir seus episodios");
                break;
            case 5:
                System.out.println("digite 0 para listar por ordem alfabetica ou 1 para listar lançamentos recentes");
                input.nextLine();
                seletor = input.nextInt();
                input.nextLine();
                if(seletor == 1) {
                    somaSeletor = 550;
                }
                break;
            case 6:
                System.out.println("listando todos os gêneros:");
            case 11:
                System.out.println("digite o email exato a ser excluído");
                break;
            case 12:
                System.out.println("digite parte do id de perfil a ser deletado");
                break;
            case 13:
                System.out.println("escolha um id de perfil para limpar todo o seu historico");
                break;
            case 14:
                System.out.println("digite o numero do episodio e o id da producao para tirar do ar");
                break;
            case 15:
                System.out.println("insira o nome e o ano da produção para deletar");
                break;
            case 16:
                System.out.println("insira o nome do gênero a ser removido");
                break;
            case 17:
                System.out.println("digite trecho de uma avaliação para removê-la");
                break;
            case 21:
                System.out.println("digite um email para alterar a senha");
                break;
            case 22:
                System.out.println("digite o id de perfil para adicionar/remover da sessão infantil");
                break;
            case 23:
                System.out.println("insira o id do historico e o novo tempo assistido (hora:minuto:segundo)");
                break;
            case 24:
                System.out.println("digite o id de um episódio para alterar seu título");
                break;
            case 25:
                System.out.println("selecione o id de uma produção para alterar sua sinopse");
                break;
            case 26:
                System.out.println("digite o nome do gênero. em seguida, digite um novo nome");
                break;
                case 27:
                    System.out.println("digite o id de uma avaliação para alterar sua nota");

            //default:
              //  System.out.println("erro");
        }

        return somaSeletor;
    }
}



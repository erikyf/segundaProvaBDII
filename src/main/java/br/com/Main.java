package br.com;

import br.com.dao.FilmeDaoFactory;
import br.com.model.Filme;
import br.com.model.StatusFilme;
import br.com.service.FilmeService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.bson.internal.BsonUtil;

import java.util.Scanner;

import static br.com.model.StatusFilme.DISPONIVEL;

public class Main {
    public static void main(String[] args) throws JsonProcessingException {
        Scanner sc = new Scanner(System.in);

        FilmeService filmeService = new FilmeService(FilmeDaoFactory.getFilmeDao());
        System.out.println("---CADASTRO DE FILMES---" +
                "Esclha uma opção:" +
                "1 - Cadastrar filme\n" +
                "2 - Buscar filme por ID\n" +
                "3 - Listar filmes\n" +
                "4 - Atualizar status\n" +
                "5 - Excluir filme\n" +
                "0 - Sair\n");
        while (true) {

            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("---Cadastrando um novo filme---");
                    Object id = null;
                    System.out.println("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.println("Diretor: ");
                    String diretor = sc.nextLine();
                    System.out.println("Gênero: ");
                    String genero = sc.nextLine();
                    System.out.println("Ano de lançamento: ");
                    Integer anoLancamento = sc.nextInt();
                    System.out.println("Duração em minutos: ");
                    Integer duracaoMinutos = sc.nextInt();
                    System.out.println("Nota: ");
                    Double avaliacao = sc.nextDouble();
                    StatusFilme status = DISPONIVEL;
                    filmeService.salvar(new Filme(
                            id,
                            titulo,
                            diretor,
                            genero,
                            anoLancamento,
                            duracaoMinutos,
                            avaliacao,
                            status));
                    System.out.println("Filme salvo com sucesso!");
                    return;
                case 2:
                    System.out.println("Digite um ID do Filme para buscar: ");
                    filmeService.buscarPorId(String.valueOf(sc.nextInt()));
                    return;
                case 3:
                    System.out.println("---LISTA DE FILMES CADASTRADOS---");
                    System.out.println(filmeService.buscarTodos());
                    return;
                case 4:
                    System.out.println("Digite o nome de um filme para atualizar seu status: ");
                    Filme filmeEscolhido = filmeService.buscarPorId(String.valueOf(sc.nextInt()));
                    filmeService.atualizar(filmeEscolhido);
                    System.out.println(filmeEscolhido.getTitulo() + " atualizado com sucesso!");
                    return;
                case 5:
                    System.out.println("Digite o ID de um filme para excluí-lo: ");
                    filmeService.excluir(sc.nextLine());
                    return;
                case 0:
                    System.out.println("Saindo do sistema...");
                    System.exit(0);
                default:
                    System.out.println("Informação inválida");
                    break;
            }
        }

//        filmeService.salvar(new Filme(null,
//        "Tenet",
//        "Christopher Nolan",
//        "Ação",
//        2022,
//        160,
//        10.0,
//        DISPONIVEL));
    }
}

package br.com;

import br.com.dao.FilmeDaoFactory;
import br.com.model.Filme;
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
                    System.out.println("Cadastrando um novo filme");
                    filmeService.salvar(new Filme(

                            (Object) null,
                            sc.nextLine(),
                            sc.nextLine(),
                            sc.nextLine(),
                            sc.nextInt(),
                            sc.nextInt(),
                            sc.nextDouble(),
                            DISPONIVEL));
                    break;
                case 2:
                    System.out.println("Digite um ID do Filme para buscar: ");
                    filmeService.buscarPorId(String.valueOf(sc.nextInt()));
                    break;
                case 3:
                    System.out.println("---LISTA DE FILMES CADASTRADOS---");
                    filmeService.buscarTodos();
                    break;
                case 4:
                    System.out.println("Digite o nome de um filme para atualizar seu status: ");
                    Filme filmeEscolhido = filmeService.buscarPorId(String.valueOf(sc.nextInt()));
                    filmeService.atualizar(filmeEscolhido);
                    System.out.println(filmeEscolhido.getTitulo() + " atualizado com sucesso!");
                    break;
                case 5:
                    System.out.println("Digite o ID de um filme para excluí-lo: ");
                    filmeService.excluir(sc.nextLine());
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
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

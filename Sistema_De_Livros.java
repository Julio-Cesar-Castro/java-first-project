package Primeiro_Projeto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Sistema_De_Livros {
    public static void main(String[] args) {
        String nome;
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();


        boolean iniciando = true;

        System.out.println("Olá poderia me dizer qual seu nome?");
        nome = scanner.nextLine();

        System.out.println(" ");
        System.out.println(String.format("Seja bem-vindo ao sistema de livraria Sr(a) %s", nome));
        System.out.println(" ");

        System.out.println("Escolha a opção abaixo");
        System.out.println(" ");

        while(iniciando == true){
            Integer escolha = null;

            System.out.println("----------------------------------------------------------------");
            System.out.println(" ");
            System.out.println("Escolha uma das opções abaixo.");
            System.out.println(" ");
            System.out.println("1. Visualizar os livros disponíveis");
            System.out.println("2. Deseja pegar um livro emprestado");
            System.out.println("3. Visualizar os livros emprestados");
            System.out.println("4. Sair do sistema");
            System.out.println(" ");
            System.out.println("----------------------------------------------------------------");

            while(escolha == null){
                try {
                    escolha = scanner.nextInt();

                    if (escolha < 1 || escolha > 4) {
                        System.out.println("Escolha uma opção entre 1 e 3.");
                        escolha = null;
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Você precisa digitar um número.");
                    scanner.nextLine();
                }
            }


            switch (escolha) {
                case 1:
                    boolean alugar = true;
                    Integer resultado1;

                    for (Livro livros: biblioteca.getLivros()){
                        System.out.println(String.format("ID: %d | Livros: %s | Autor: %s | Disponibilidade: %s | Cadastrado em: %td/%<tm/%<tY |", livros.getId(),livros.getTitulo(), livros.getAutor().getNome(), livros.getDisponivel(), livros.getDataCadastro()));
                    }

                    System.out.println(" ");
                    System.out.println(" ");
                    System.out.println("Deseja alugar um livro?");

                    System.out.println(" ");
                    System.out.println(" ");

                    while(alugar){
                        System.out.println("1. Para escolher a opção para alugar");
                        System.out.println("2. Para voltar ao menu inicial");

                        try {
                            resultado1 = scanner.nextInt();

                           switch (resultado1){
                               case 1:
                                   Integer escolhaDeLivro;

                                   System.out.println("----------------------------------------------------------------");
                                   System.out.println(" ");
                                   System.out.println(" ");

                                   System.out.println("Escolha o livro pelo ID para alugar");
                                   System.out.println(" ");
                                   System.out.println(" ");

                                   for (Livro livros: biblioteca.getLivros()){
                                       System.out.println(String.format("ID: %d | Livros: %s | Autor: %s | Disponibilidade: %s | Cadastrado em: %td/%<tm/%<tY |", livros.getId(),livros.getTitulo(), livros.getAutor().getNome(), livros.getDisponivel(), livros.getDataCadastro()));
                                   }

                                   System.out.println(" ");
                                   System.out.println(" ");
                                   System.out.println("----------------------------------------------------------------");

                                   try{
                                       escolhaDeLivro = scanner.nextInt();
                                       Emprestimo emprestimo = new Emprestimo();

                                       boolean encontrado = false;

                                       for (Livro livro: biblioteca.getLivros()){
                                          if(livro.getId().equals(escolhaDeLivro)){
                                              encontrado = true;

                                              System.out.println("Perfeito, encontrei.");
                                              System.out.println(" ");
                                              System.out.println("Você selecionou o livro | " + livro.getTitulo() + " Ótima escolha!");
                                              System.out.println(" ");

                                              emprestimo.setNomeCliente(nome);
                                              emprestimo.setLivro(livro);
                                              emprestimo.setDataEmprestimo(LocalDate.now());
                                              emprestimo.setDataDevolucao(LocalDate.now().plusDays(5));
                                              emprestimo.livro.setDisponivel("NÂO");

                                              biblioteca.getEmprestimos().add(emprestimo);

                                              System.out.println("Você realizou o emprestimo com sucesso.");
                                              System.out.println(" ");
                                              DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                              System.out.println("Lembre-se que a data de devolução é em " + emprestimo.getDataDevolucao().format(formatter));
                                              System.out.println(" ");
                                              System.out.println("Voltando para o menu...");

                                              alugar = false;
                                              break;
                                          }
                                       }

                                       if(!encontrado){
                                           System.out.println("Esse ID de livro não existe.");
                                       }

                                   } catch (Exception e){
                                       System.out.println("Digite apenas números");
                                   }

                                   break;
                               case 2:
                                   System.out.println("Voltando para o menu...");
                                   alugar = false;
                                   break;
                               default:
                                   System.out.println("Nenhuma das opções foi selecionado, tente novamente.");
                           }

                        } catch (InputMismatchException e) {
                            System.out.println("Você precisa digitar um número.");
                            scanner.nextLine();
                        }
                    }

                    break;
                case 2:
                    boolean alugar2 = true;
                    Integer resultado2;

                    while(alugar2){

                        System.out.println("----------------------------------------------------------------");
                        System.out.println(" ");
                        System.out.println(" ");

                        System.out.println("Escolha o livro pelo ID para alugar");
                        System.out.println(" ");
                        System.out.println(" ");

                        for (Livro livros: biblioteca.getLivros()){
                            System.out.println(String.format("ID: %d | Livros: %s | Autor: %s | Disponibilidade: %s | Cadastrado em: %td/%<tm/%<tY |", livros.getId(),livros.getTitulo(), livros.getAutor().getNome(), livros.getDisponivel(), livros.getDataCadastro()));
                        }

                        System.out.println(" ");
                        System.out.println(" ");
                        System.out.println("----------------------------------------------------------------");

                        System.out.println("Escolha um livro para alugar");
                        System.out.println(" ");
                        Integer escolhaDeLivro;

                        System.out.println(" ");

                        escolhaDeLivro = scanner.nextInt();
                        Emprestimo emprestimo = new Emprestimo();

                        boolean encontrado = false;

                        for (Livro livro: biblioteca.getLivros()){
                            if(livro.getId().equals(escolhaDeLivro)){
                                encontrado = true;

                                System.out.println("Perfeito, encontrei.");
                                System.out.println(" ");
                                System.out.println("Você selecionou o livro | " + livro.getTitulo() + " Ótima escolha!");
                                System.out.println(" ");

                                emprestimo.setNomeCliente(nome);
                                emprestimo.setLivro(livro);
                                emprestimo.setDataEmprestimo(LocalDate.now());
                                emprestimo.setDataDevolucao(LocalDate.now().plusDays(5));
                                emprestimo.livro.setDisponivel("NÂO");

                                biblioteca.getEmprestimos().add(emprestimo);

                                System.out.println("Você realizou o emprestimo com sucesso.");
                                System.out.println(" ");
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                System.out.println("Lembre-se que a data de devolução é em " + emprestimo.getDataDevolucao().format(formatter));
                                System.out.println(" ");
                                System.out.println("Voltando para o menu...");

                                alugar2 = false;

                                break;
                            }
                        }

                        if(!encontrado){
                            System.out.println("Esse ID de livro não existe.");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Exibir livros emprestados");
                    for(Emprestimo emprestimo: biblioteca.getEmprestimos()){
                        System.out.println(
                            String.format("Livros emprestados: %s | Data Emprestimo: %td/%<tm/%<tY | Data Devolução: %td/%<tm/%<tY | Quem emprestou: %s ", emprestimo.getLivro().getTitulo(), emprestimo.getDataEmprestimo(), emprestimo.getDataDevolucao(), emprestimo.getNomeCliente()
                        ));
                    }

                    break;
                case 4:
                    System.out.println("Saindo do sistema... até a próxima.");
                    iniciando = false;
                    break;
                default:
                    System.out.println("Desculpe não existe essa opção tente novamente");
            }
        }
    }
}

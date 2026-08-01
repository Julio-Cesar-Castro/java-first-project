package Primeiro_Projeto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

     public Biblioteca() {
        Autor autor1 = new Autor();
        autor1.setNome("Luiza Mayer");
        autor1.setId(1);
        autor1.setDataNascimento(LocalDate.of(2006, 6, 06));

        Autor autor2 = new Autor();
        autor2.setNome("Erick Meneze");
        autor2.setId(2);
        autor2.setDataNascimento(LocalDate.of(2002, 5, 22));

        Autor autor3 = new Autor();
        autor3.setNome("Sarah Gaglik");
        autor3.setId(3);
        autor3.setDataNascimento(LocalDate.of(2006, 6, 15));

        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);

        Livro livro1 = new Livro();
        livro1.setTitulo("Eu nunca estive aqui");
        livro1.setId(1);
        livro1.setAutor(autor1);
        livro1.setDisponivel("SIM");
        livro1.setDataCadastro(LocalDate.now());

        Livro livro2 = new Livro();
        livro2.setTitulo("As longas tranças do rei careca");
        livro2.setId(2);
        livro2.setAutor(autor2);
        livro2.setDisponivel("SIM");
        livro2.setDataCadastro(LocalDate.now());

        Livro livro3 = new Livro();
        livro3.setTitulo("20 leis do poder");
        livro3.setId(3);
        livro3.setAutor(autor3);
        livro3.setDisponivel("SIM");
        livro3.setDataCadastro(LocalDate.now());

        livros.add(livro1);
        livros.add(livro2);
        livros.add(livro3);
    }


    public List<Livro> getLivros() {
        return livros.stream()
                .filter(livro -> livro.getDisponivel().equals("SIM"))
                .collect(Collectors.toList());
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }


    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

    public void setEmprestimos(List<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }
}

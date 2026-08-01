package Primeiro_Projeto;

import java.time.LocalDate;

public class Livro {

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public String getDisponivel() {
        return disponivel;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public LocalDate getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setId(Integer id) {
         this.id = id;
    }

    public void setTitulo(String titulo) {
         this.titulo = titulo;
    }

    public void setAutor(Autor autor) {
         this.autor = autor;
    }

    public void setDisponivel(String disponivel) {
         this.disponivel = disponivel;
    }

    public void setDataCadastro(LocalDate dataCastro) {
         this.dataCadastro = dataCastro;
    }

    public LocalDate setDataAtualizacao(LocalDate dataAtualizacao) {
        return this.dataAtualizacao = dataAtualizacao;
    }

    private Integer id;
    private String titulo;
    private Autor autor;
    private String disponivel;
    private LocalDate dataCadastro;
    private LocalDate dataAtualizacao;


}

package Primeiro_Projeto;

import java.time.LocalDate;

public class Autor {
     Integer id;
     String nome;
     LocalDate dataNascimento;


    public Integer getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public LocalDate getDataNascimento(){
        return dataNascimento;
    }

    public Integer setId(Integer id) {
        return this.id = id;
    }

    public String setNome(String nome) {
        return this.nome = nome;
    }

    public LocalDate setDataNascimento(LocalDate dataNascimento) {
        return this.dataNascimento = dataNascimento;
    }
}

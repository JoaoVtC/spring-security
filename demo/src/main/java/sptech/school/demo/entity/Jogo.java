package sptech.school.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
public class Jogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Builder.Default
    private Integer idJogo;
    private String dtLancamento;
    private String nome;
    private String publisher;
    private String developer;
    private Integer qtdVendas;
    private Double preco;

    public Jogo(String dtLancamento, String nome, String publisher, String developer, Integer qtdVendas, Double preco) {
        this.dtLancamento = dtLancamento;
        this.nome = nome;
        this.publisher = publisher;
        this.developer = developer;
        this.qtdVendas = qtdVendas;
        this.preco = preco;
    }

    public Jogo() {
    }

    public Integer getIdJogo() {
        return idJogo;
    }

    public String getDtLancamento() {
        return dtLancamento;
    }

    public void setDtLancamento(String dtLancamento) {
        this.dtLancamento = dtLancamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public Integer getQtdVendas() {
        return qtdVendas;
    }

    public void setQtdVendas(Integer qtdVendas) {
        this.qtdVendas = qtdVendas;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}

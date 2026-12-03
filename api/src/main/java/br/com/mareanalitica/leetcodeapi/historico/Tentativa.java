package br.com.mareanalitica.leetcodeapi.historico;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/** Uma chamada à API guardada no banco. Cada objeto vira uma linha da tabela {@code tentativa}. */
@Entity
public class Tentativa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String problema;

    @Column(nullable = false, length = 4000)
    private String entrada;

    private int alvo;

    @Column(nullable = false)
    private String resposta;

    @Column(nullable = false)
    private Instant criadaEm;

    /** O JPA precisa de um construtor sem argumentos para montar o objeto a partir da linha. */
    protected Tentativa() {
    }

    public Tentativa(String problema, String entrada, int alvo, String resposta, Instant criadaEm) {
        this.problema = problema;
        this.entrada = entrada;
        this.alvo = alvo;
        this.resposta = resposta;
        this.criadaEm = criadaEm;
    }

    public Long getId() {
        return id;
    }

    public String getProblema() {
        return problema;
    }

    public String getEntrada() {
        return entrada;
    }

    public int getAlvo() {
        return alvo;
    }

    public String getResposta() {
        return resposta;
    }

    public Instant getCriadaEm() {
        return criadaEm;
    }
}

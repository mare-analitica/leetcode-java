package br.com.mareanalitica.leetcodeapi.historico;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Só a interface: o Spring Data escreve a implementação. {@code save}, {@code findById} e {@code count} vêm de
 * {@link JpaRepository}; a consulta abaixo sai do nome do método.
 */
public interface TentativaRepository extends JpaRepository<Tentativa, Long> {

    /** As 10 tentativas mais recentes de um problema. */
    List<Tentativa> findTop10ByProblemaOrderByCriadaEmDesc(String problema);
}

package br.com.mareanalitica.leetcodeapi;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import br.com.mareanalitica.leetcodeapi.historico.Tentativa;
import br.com.mareanalitica.leetcodeapi.historico.TentativaRepository;

/** Sobe só a parte de banco: JPA, Hibernate, H2 e os repositórios. Cada teste é desfeito no fim. */
@DataJpaTest
class TentativaRepositoryTest {

    @Autowired
    TentativaRepository tentativas;

    @Test
    void devolveAsMaisRecentesPrimeiroESoDoProblemaPedido() {
        Instant agora = Instant.parse("2026-12-03T12:00:00Z");
        tentativas.save(new Tentativa("two-sum", "[1, 2]", 3, "[0, 1]", agora.minusSeconds(60)));
        tentativas.save(new Tentativa("two-sum", "[3, 3]", 6, "[0, 1]", agora));
        tentativas.save(new Tentativa("outro", "[9]", 9, "[]", agora.plusSeconds(60)));

        List<Tentativa> ultimas = tentativas.findTop10ByProblemaOrderByCriadaEmDesc("two-sum");

        assertThat(ultimas).extracting(Tentativa::getEntrada).containsExactly("[3, 3]", "[1, 2]");
    }

    @Test
    void oBancoGeraOId() {
        Tentativa salva = tentativas.save(new Tentativa("two-sum", "[1, 2]", 3, "[0, 1]", Instant.now()));

        assertThat(salva.getId()).isNotNull();
    }
}

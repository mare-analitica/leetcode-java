package br.com.mareanalitica.leetcodeapi;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import br.com.mareanalitica.leetcodeapi.historico.TentativaRepository;

/** Sobe a aplicação inteira, com o banco H2 em memória, e faz chamadas HTTP de mentira. */
@SpringBootTest
@AutoConfigureMockMvc
class TwoSumControllerTest {

    @Autowired
    MockMvcTester mvc;

    @Autowired
    TentativaRepository tentativas;

    @BeforeEach
    void limpaHistorico() {
        tentativas.deleteAll();
    }

    @Test
    void resolveOExemploDoEnunciado() {
        assertThat(mvc.post().uri("/problemas/two-sum")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"nums": [2, 7, 11, 15], "target": 9}
                        """))
                .hasStatusOk()
                .bodyJson().isEqualTo("""
                        {"indices": [0, 1]}
                        """);
    }

    @Test
    void semParDevolveListaVazia() {
        assertThat(mvc.post().uri("/problemas/two-sum")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"nums": [1, 2], "target": 7}
                        """))
                .hasStatusOk()
                .bodyJson().isEqualTo("""
                        {"indices": []}
                        """);
    }

    @Test
    void guardaCadaChamadaNoHistorico() {
        mvc.post().uri("/problemas/two-sum")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"nums": [3, 2, 4], "target": 6}
                        """)
                .exchange();

        assertThat(tentativas.count()).isEqualTo(1);
        assertThat(mvc.get().uri("/problemas/two-sum/tentativas"))
                .hasStatusOk()
                .bodyJson().extractingPath("$[0].resposta").isEqualTo("[1, 2]");
    }

    @Test
    void recusaPedidoSemNums() {
        assertThat(mvc.post().uri("/problemas/two-sum")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"target": 9}
                        """))
                .hasStatus(HttpStatus.BAD_REQUEST);
        assertThat(tentativas.count()).isZero();
    }

    @Test
    void recusaArrayComUmElemento() {
        assertThat(mvc.post().uri("/problemas/two-sum")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"nums": [5], "target": 5}
                        """))
                .hasStatus(HttpStatus.BAD_REQUEST);
    }
}

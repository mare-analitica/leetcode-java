package br.com.mareanalitica.leetcodeapi.web;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.mareanalitica.leetcodeapi.historico.Tentativa;
import br.com.mareanalitica.leetcodeapi.historico.TentativaRepository;
import br.com.mareanalitica.leetcodeapi.solucao.TwoSum;

@RestController
@RequestMapping("/problemas/two-sum")
public class TwoSumController {

    private static final String PROBLEMA = "two-sum";

    private final TwoSum solucao;
    private final TentativaRepository tentativas;

    /** O Spring vê os dois parâmetros e entrega os objetos que ele criou. */
    public TwoSumController(TwoSum solucao, TentativaRepository tentativas) {
        this.solucao = solucao;
        this.tentativas = tentativas;
    }

    public record Pedido(@NotNull @Size(min = 2, max = 10_000) int[] nums, @NotNull Integer target) {
    }

    public record Resposta(int[] indices) {
    }

    public record TentativaResumo(String entrada, int alvo, String resposta, Instant criadaEm) {
    }

    @PostMapping
    public Resposta resolver(@Valid @RequestBody Pedido pedido) {
        int[] indices = solucao.twoSum(pedido.nums(), pedido.target());
        tentativas.save(new Tentativa(PROBLEMA, Arrays.toString(pedido.nums()), pedido.target(),
                Arrays.toString(indices), Instant.now()));
        return new Resposta(indices);
    }

    @GetMapping("/tentativas")
    public List<TentativaResumo> ultimas() {
        return tentativas.findTop10ByProblemaOrderByCriadaEmDesc(PROBLEMA).stream()
                .map(t -> new TentativaResumo(t.getEntrada(), t.getAlvo(), t.getResposta(), t.getCriadaEm()))
                .toList();
    }
}

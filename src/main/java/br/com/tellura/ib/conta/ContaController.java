package br.com.tellura.ib.conta;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/** Saldo e extrato da conta corrente (fictício). */
@RestController
public class ContaController {

    private static final Logger LOG = LogManager.getLogger(ContaController.class);
    private final ExtratoService extratos;

    public ContaController(ExtratoService extratos) {
        this.extratos = extratos;
    }

    @GetMapping("/contas/{agencia}/{numero}/extrato")
    public Extrato extrato(@PathVariable String agencia, @PathVariable String numero) {
        LOG.info("extrato solicitado para a agência {}", agencia);
        return extratos.ultimos30Dias(agencia, numero);
    }
}

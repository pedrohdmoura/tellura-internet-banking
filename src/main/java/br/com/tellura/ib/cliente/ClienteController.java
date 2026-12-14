package br.com.tellura.ib.cliente;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Dados cadastrais do cliente (fictício).
 * ACHADO PLANTADO DE PROPÓSITO: endpoint sensível sem nenhuma verificação de autorização.
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @GetMapping("/{cpf}")
    public Cliente buscar(@PathVariable String cpf) {
        return new Cliente(cpf, "Cliente de demonstração", "0001", "12345-6");
    }

    public record Cliente(String cpf, String nome, String agencia, String conta) {}
}

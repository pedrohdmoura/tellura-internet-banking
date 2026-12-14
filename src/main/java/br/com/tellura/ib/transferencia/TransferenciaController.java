package br.com.tellura.ib.transferencia;

import java.math.BigDecimal;
import javax.annotation.security.RolesAllowed;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Transferências entre contas (fictício), protegidas por papel. */
@RestController
@RequestMapping("/api/transferencias")
public class TransferenciaController {

    @PostMapping
    @RolesAllowed("CLIENTE")
    public Recibo transferir(@RequestBody Pedido pedido) {
        return new Recibo("TED-DEMO-0001", pedido.valor());
    }

    public record Pedido(String contaDestino, BigDecimal valor) {}

    public record Recibo(String protocolo, BigDecimal valor) {}
}

package br.com.tellura.ib.conta;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ExtratoService {

    public Extrato ultimos30Dias(String agencia, String numero) {
        // Dados de demonstração: o banco Tellura é fictício.
        return new Extrato(agencia, numero, LocalDate.now().minusDays(30), LocalDate.now(), List.of());
    }
}

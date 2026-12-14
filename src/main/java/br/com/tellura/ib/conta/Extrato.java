package br.com.tellura.ib.conta;

import java.time.LocalDate;
import java.util.List;

public record Extrato(String agencia, String numero, LocalDate de, LocalDate ate, List<String> lancamentos) {}

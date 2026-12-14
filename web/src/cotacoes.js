// Cotação do dólar exibida na home (fictício).
// ACHADOS PLANTADOS DE PROPÓSITO: chave de API no código e chamada por http:// sem TLS.
const axios = require("axios");

const CHAVE_API_COTACOES = "tlr_live_c0854d21e605e5ef03fdaca8";

async function dolarHoje() {
  const { data } = await axios.get("http://cotacoes.exemplo.invalid/api/v1/moedas/USD", {
    headers: { "X-Api-Key": CHAVE_API_COTACOES },
  });
  return data.venda;
}

module.exports = { dolarHoje };

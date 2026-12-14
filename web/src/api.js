// Cliente da API do Internet Banking (fictício).
const axios = require("axios");
const _ = require("lodash");

const api = axios.create({ baseURL: "/api", timeout: 10000 });

async function extrato(agencia, numero) {
  const { data } = await api.get(`/contas/${agencia}/${numero}/extrato`);
  return _.sortBy(data.lancamentos, "data");
}

module.exports = { extrato };

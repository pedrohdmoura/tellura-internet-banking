// Chave do dispositivo: RSA-2048 gerada no navegador (clássico; sem proteção quântica).
const forge = require("node-forge");

function novaChaveDoDispositivo() {
  return forge.pki.rsa.generateKeyPair({ bits: 2048 });
}

module.exports = { novaChaveDoDispositivo };

# Tellura · Internet Banking (fictício)

> **Repositório fictício, criado para a demonstração do CTEM.** O banco Tellura não existe.
> As bibliotecas estão **desatualizadas de propósito**, para o CTEM encontrar vulnerabilidades conhecidas.
> **Não use este código em produção.** Ele não contém segredos nem código malicioso.

Aplicação do Internet Banking da Tellura: back-end Java (Spring MVC em Tomcat) e um front web leve.

| Parte | Onde | Gerenciador |
|---|---|---|
| Back-end (WAR no Tomcat) | `pom.xml`, `src/main/java` | Maven |
| Front web | `web/package.json`, `web/package-lock.json` | npm |

Serviço de negócio no CMDB da demo: **Internet Banking**.

## Achados plantados de propósito

Para a demonstração da revisão de código do CTEM. Tudo é fictício: nenhuma credencial abre nada.

| Achado | Onde |
|---|---|
| Usuário e senha do banco de dados no repositório | `src/main/resources/application.properties` |
| Chave de API no código (prefixo inventado `tlr_live_`) | `web/src/cotacoes.js` |
| Chamada a API externa por `http://`, sem TLS | `web/src/cotacoes.js` |
| Endpoint sensível sem autorização: `GET /api/clientes/{cpf}` | `ClienteController.java` |
| Endpoint protegido por papel, para contraste: `POST /api/transferencias` | `TransferenciaController.java` |
| Criptografia fraca: RSA-1024 com SHA-1 | `crypto/AssinaturaLegada.java` |

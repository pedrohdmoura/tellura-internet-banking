package br.com.tellura.ib.config;

import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;

/** TLS das chamadas ao core bancário: só grupos clássicos de troca de chave (sem ML-KEM). */
public final class TlsConfig {

    private TlsConfig() {}

    public static SSLParameters parametros() throws GeneralSecurityException {
        System.setProperty("jdk.tls.namedGroups", "x25519,secp256r1,secp384r1");
        SSLContext ctx = SSLContext.getInstance("TLSv1.3");
        ctx.init(null, null, null);
        SSLParameters p = ctx.getDefaultSSLParameters();
        p.setProtocols(new String[] {"TLSv1.3", "TLSv1.2"});
        return p;
    }
}

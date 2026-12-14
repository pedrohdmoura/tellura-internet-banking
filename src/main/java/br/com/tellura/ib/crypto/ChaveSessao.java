package br.com.tellura.ib.crypto;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;

/** Par RSA-2048 gerado por sessão do cliente (clássico; sem proteção quântica). */
public final class ChaveSessao {

    private ChaveSessao() {}

    public static KeyPair nova() throws GeneralSecurityException {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        return kpg.generateKeyPair();
    }
}

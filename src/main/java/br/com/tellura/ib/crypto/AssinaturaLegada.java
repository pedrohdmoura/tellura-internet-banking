package br.com.tellura.ib.crypto;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;

/**
 * Assinatura do comprovante antigo, mantida por compatibilidade com o app legado.
 * ACHADO PLANTADO DE PROPÓSITO: RSA-1024 e SHA-1, escolhas fracas mesmo antes do risco quântico.
 */
public final class AssinaturaLegada {

    public static byte[] assinarComprovante(String comprovante) throws GeneralSecurityException {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(1024);
        KeyPair chaves = kpg.generateKeyPair();
        Signature s = Signature.getInstance("SHA1withRSA");
        s.initSign(chaves.getPrivate());
        s.update(comprovante.getBytes(StandardCharsets.UTF_8));
        return s.sign();
    }

    private AssinaturaLegada() {}
}

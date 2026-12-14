package br.com.tellura.ib.crypto;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;

/**
 * Assina cada transferência com ECDSA P-256 (criptografia clássica,
 * vulnerável a computador quântico). Mantido assim para o inventário criptográfico da demo.
 */
public final class AssinaturaTransacao {

    private final KeyPair chaves;

    public AssinaturaTransacao() throws GeneralSecurityException {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("EC");
        kpg.initialize(new ECGenParameterSpec("secp256r1"));
        this.chaves = kpg.generateKeyPair();
    }

    public byte[] assinar(String transacao) throws GeneralSecurityException {
        Signature s = Signature.getInstance("SHA256withECDSA");
        s.initSign(chaves.getPrivate());
        s.update(transacao.getBytes(StandardCharsets.UTF_8));
        return s.sign();
    }
}

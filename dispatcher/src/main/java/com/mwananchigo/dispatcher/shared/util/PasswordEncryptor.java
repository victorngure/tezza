package com.mwananchigo.dispatcher.shared.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import java.io.InputStream;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;

@Component
public class PasswordEncryptor {
    private final Logger log = LoggerFactory.getLogger(PasswordEncryptor.class);

    @Value("${mpesa.environment}")
    private String environment;

    @Value("${mpesa.b2c.initiator.password}")
    private String initiatorPassword;

    @Value("${mpesa.c2b.passkey}")
    private String passkey;

    private static final String SANDBOX_CERT = "certs/SandboxCertificate.cer";
    private static final String PRODUCTION_CERT = "certs/ProductionCertificate.cer";


    public String encrypt() {
        log.info("Encrypting initiator password for environment: {}", environment);

        try {
            String certFile = environment.equalsIgnoreCase("production")
                    ? PRODUCTION_CERT
                    : SANDBOX_CERT;

            InputStream inputStream = getClass().getClassLoader().getResourceAsStream(certFile);
            if (inputStream == null) {
                throw new IllegalStateException("Certificate file not found: " + certFile);
            }

            CertificateFactory certFactory = CertificateFactory.getInstance("X.509");
            X509Certificate certificate = (X509Certificate) certFactory.generateCertificate(inputStream);
            PublicKey publicKey = certificate.getPublicKey();

            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] encryptedBytes = cipher.doFinal(initiatorPassword.getBytes("UTF-8"));

            return Base64.getEncoder().encodeToString(encryptedBytes);

        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt initiator password: " + e.getMessage(), e);
        }
    }

    public String generateC2BPassword(String shortCode, String timestamp) {
        String data = shortCode + passkey + timestamp;
        return Base64.getEncoder().encodeToString(data.getBytes());
    }
}

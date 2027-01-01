package com.google.api.client.json.webtoken;

import defpackage.d12;
import defpackage.ij6;
import defpackage.ju1;
import defpackage.ml5;
import defpackage.vj5;
import defpackage.wy9;
import defpackage.xz8;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class JsonWebSignature extends JsonWebToken {
    private final byte[] signatureBytes;
    private final byte[] signedContentBytes;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Parser {
        private final vj5 jsonFactory;
        private Class<? extends Header> headerClass = Header.class;
        private Class<? extends JsonWebToken.Payload> payloadClass = JsonWebToken.Payload.class;

        public Parser(vj5 vj5Var) {
            vj5Var.getClass();
            this.jsonFactory = vj5Var;
        }

        public Class<? extends Header> getHeaderClass() {
            return this.headerClass;
        }

        public vj5 getJsonFactory() {
            return this.jsonFactory;
        }

        public Class<? extends JsonWebToken.Payload> getPayloadClass() {
            return this.payloadClass;
        }

        public JsonWebSignature parse(String str) throws IOException {
            int iIndexOf = str.indexOf(46);
            xz8.i(iIndexOf != -1);
            byte[] bArrQ = d12.q(str.substring(0, iIndexOf));
            int i2 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(46, i2);
            xz8.i(iIndexOf2 != -1);
            int i3 = iIndexOf2 + 1;
            xz8.i(str.indexOf(46, i3) == -1);
            byte[] bArrQ2 = d12.q(str.substring(i2, iIndexOf2));
            byte[] bArrQ3 = d12.q(str.substring(i3));
            String strSubstring = str.substring(0, iIndexOf2);
            String str2 = wy9.a;
            byte[] bytes = strSubstring.getBytes(StandardCharsets.UTF_8);
            Header header = (Header) this.jsonFactory.fromInputStream(new ByteArrayInputStream(bArrQ), this.headerClass);
            xz8.i(header.getAlgorithm() != null);
            return new JsonWebSignature(header, (JsonWebToken.Payload) this.jsonFactory.fromInputStream(new ByteArrayInputStream(bArrQ2), this.payloadClass), bArrQ3, bytes);
        }

        public Parser setHeaderClass(Class<? extends Header> cls) {
            this.headerClass = cls;
            return this;
        }

        public Parser setPayloadClass(Class<? extends JsonWebToken.Payload> cls) {
            this.payloadClass = cls;
            return this;
        }
    }

    public JsonWebSignature(Header header, JsonWebToken.Payload payload, byte[] bArr, byte[] bArr2) {
        super(header, payload);
        bArr.getClass();
        this.signatureBytes = bArr;
        bArr2.getClass();
        this.signedContentBytes = bArr2;
    }

    private static X509TrustManager getDefaultX509TrustManager() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
        } catch (KeyStoreException | NoSuchAlgorithmException unused) {
        }
        return null;
    }

    public static JsonWebSignature parse(vj5 vj5Var, String str) throws IOException {
        return parser(vj5Var).parse(str);
    }

    public static Parser parser(vj5 vj5Var) {
        return new Parser(vj5Var);
    }

    public static String signUsingRsaSha256(PrivateKey privateKey, vj5 vj5Var, Header header, JsonWebToken.Payload payload) throws GeneralSecurityException, IOException {
        String str = d12.t(vj5Var.toByteArray(header)) + "." + d12.t(vj5Var.toByteArray(payload));
        String str2 = wy9.a;
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(privateKey);
        signature.update(bytes);
        byte[] bArrSign = signature.sign();
        StringBuilder sbS = ij6.s(str, ".");
        sbS.append(d12.t(bArrSign));
        return sbS.toString();
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken
    public Header getHeader() {
        return (Header) super.getHeader();
    }

    public final byte[] getSignatureBytes() {
        byte[] bArr = this.signatureBytes;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final byte[] getSignedContentBytes() {
        byte[] bArr = this.signedContentBytes;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final X509Certificate verifySignature(X509TrustManager x509TrustManager) throws GeneralSecurityException {
        List<String> x509Certificates = getHeader().getX509Certificates();
        if (x509Certificates != null && !x509Certificates.isEmpty()) {
            String algorithm = getHeader().getAlgorithm();
            if ("RS256".equals(algorithm)) {
                return ju1.b0(Signature.getInstance("SHA256withRSA"), x509TrustManager, x509Certificates, this.signatureBytes, this.signedContentBytes);
            }
            if ("ES256".equals(algorithm)) {
                return ju1.b0(Signature.getInstance("SHA256withECDSA"), x509TrustManager, x509Certificates, DerEncoder.encode(this.signatureBytes), this.signedContentBytes);
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Header extends JsonWebToken.Header {

        @ml5("alg")
        private String algorithm;

        @ml5("crit")
        private List<String> critical;

        @ml5("jwk")
        private String jwk;

        @ml5("jku")
        private String jwkUrl;

        @ml5("kid")
        private String keyId;

        @ml5("x5c")
        private ArrayList<String> x509Certificates;

        @ml5("x5t")
        private String x509Thumbprint;

        @ml5("x5u")
        private String x509Url;

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, defpackage.i74, defpackage.c74, java.util.AbstractMap
        public Header clone() {
            return (Header) super.clone();
        }

        public final String getAlgorithm() {
            return this.algorithm;
        }

        public final List<String> getCritical() {
            List<String> list = this.critical;
            if (list == null || list.isEmpty()) {
                return null;
            }
            return new ArrayList(this.critical);
        }

        public final String getJwk() {
            return this.jwk;
        }

        public final String getJwkUrl() {
            return this.jwkUrl;
        }

        public final String getKeyId() {
            return this.keyId;
        }

        public final List<String> getX509Certificates() {
            return new ArrayList(this.x509Certificates);
        }

        public final String getX509Thumbprint() {
            return this.x509Thumbprint;
        }

        public final String getX509Url() {
            return this.x509Url;
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, defpackage.i74, defpackage.c74
        public Header set(String str, Object obj) {
            return (Header) super.set(str, obj);
        }

        public Header setAlgorithm(String str) {
            this.algorithm = str;
            return this;
        }

        public Header setCritical(List<String> list) {
            this.critical = new ArrayList(list);
            return this;
        }

        public Header setJwk(String str) {
            this.jwk = str;
            return this;
        }

        public Header setJwkUrl(String str) {
            this.jwkUrl = str;
            return this;
        }

        public Header setKeyId(String str) {
            this.keyId = str;
            return this;
        }

        public Header setX509Certificates(List<String> list) {
            this.x509Certificates = new ArrayList<>(list);
            return this;
        }

        public Header setX509Thumbprint(String str) {
            this.x509Thumbprint = str;
            return this;
        }

        public Header setX509Url(String str) {
            this.x509Url = str;
            return this;
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header
        public Header setType(String str) {
            super.setType(str);
            return this;
        }
    }

    public final boolean verifySignature(PublicKey publicKey) throws GeneralSecurityException {
        String algorithm = getHeader().getAlgorithm();
        if ("RS256".equals(algorithm)) {
            Signature signature = Signature.getInstance("SHA256withRSA");
            byte[] bArr = this.signatureBytes;
            byte[] bArr2 = this.signedContentBytes;
            signature.initVerify(publicKey);
            signature.update(bArr2);
            try {
                return signature.verify(bArr);
            } catch (SignatureException unused) {
                return false;
            }
        }
        if ("ES256".equals(algorithm)) {
            Signature signature2 = Signature.getInstance("SHA256withECDSA");
            byte[] bArrEncode = DerEncoder.encode(this.signatureBytes);
            byte[] bArr3 = this.signedContentBytes;
            signature2.initVerify(publicKey);
            signature2.update(bArr3);
            try {
                return signature2.verify(bArrEncode);
            } catch (SignatureException unused2) {
            }
        }
        return false;
    }

    public final X509Certificate verifySignature() throws GeneralSecurityException {
        X509TrustManager defaultX509TrustManager = getDefaultX509TrustManager();
        if (defaultX509TrustManager == null) {
            return null;
        }
        return verifySignature(defaultX509TrustManager);
    }
}

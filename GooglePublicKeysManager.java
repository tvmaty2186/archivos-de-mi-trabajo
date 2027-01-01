package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.json.JsonToken;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import defpackage.dm4;
import defpackage.hk5;
import defpackage.jm4;
import defpackage.k74;
import defpackage.mk3;
import defpackage.om4;
import defpackage.sa1;
import defpackage.sm4;
import defpackage.vj5;
import defpackage.wy9;
import defpackage.xz8;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GooglePublicKeysManager {
    private static final Pattern MAX_AGE_PATTERN = Pattern.compile("\\s*max-age\\s*=\\s*(\\d+)\\s*");
    private static final long REFRESH_SKEW_MILLIS = 300000;
    private final sa1 clock;
    private long expirationTimeMilliseconds;
    private final vj5 jsonFactory;
    private final Lock lock;
    private final String publicCertsEncodedUrl;
    private List<PublicKey> publicKeys;
    private final sm4 transport;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        final vj5 jsonFactory;
        final sm4 transport;
        sa1 clock = sa1.X8;
        String publicCertsEncodedUrl = GoogleOAuthConstants.DEFAULT_PUBLIC_CERTS_ENCODED_URL;

        public Builder(sm4 sm4Var, vj5 vj5Var) {
            sm4Var.getClass();
            this.transport = sm4Var;
            vj5Var.getClass();
            this.jsonFactory = vj5Var;
        }

        public GooglePublicKeysManager build() {
            return new GooglePublicKeysManager(this);
        }

        public final sa1 getClock() {
            return this.clock;
        }

        public final vj5 getJsonFactory() {
            return this.jsonFactory;
        }

        public final String getPublicCertsEncodedUrl() {
            return this.publicCertsEncodedUrl;
        }

        public final sm4 getTransport() {
            return this.transport;
        }

        public Builder setClock(sa1 sa1Var) {
            sa1Var.getClass();
            this.clock = sa1Var;
            return this;
        }

        public Builder setPublicCertsEncodedUrl(String str) {
            str.getClass();
            this.publicCertsEncodedUrl = str;
            return this;
        }
    }

    public GooglePublicKeysManager(Builder builder) {
        this.lock = new ReentrantLock();
        this.transport = builder.transport;
        this.jsonFactory = builder.jsonFactory;
        this.clock = builder.clock;
        this.publicCertsEncodedUrl = builder.publicCertsEncodedUrl;
    }

    public long getCacheTimeInSec(dm4 dm4Var) {
        long jLongValue;
        if (dm4Var.i() == null) {
            jLongValue = 0;
            break;
        }
        String[] strArrSplit = dm4Var.i().split(",");
        int length = strArrSplit.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                jLongValue = 0;
                break;
            }
            Matcher matcher = MAX_AGE_PATTERN.matcher(strArrSplit[i2]);
            if (matcher.matches()) {
                jLongValue = Long.parseLong(matcher.group(1));
                break;
            }
            i2++;
        }
        if (dm4Var.c() != null) {
            jLongValue -= dm4Var.c().longValue();
        }
        return Math.max(0L, jLongValue);
    }

    public final sa1 getClock() {
        return this.clock;
    }

    public final long getExpirationTimeMilliseconds() {
        return this.expirationTimeMilliseconds;
    }

    public final vj5 getJsonFactory() {
        return this.jsonFactory;
    }

    public final String getPublicCertsEncodedUrl() {
        return this.publicCertsEncodedUrl;
    }

    public final List<PublicKey> getPublicKeys() throws GeneralSecurityException, IOException {
        this.lock.lock();
        try {
            if (this.publicKeys != null) {
                ((mk3) this.clock).getClass();
                if (System.currentTimeMillis() + REFRESH_SKEW_MILLIS > this.expirationTimeMilliseconds) {
                    refresh();
                }
            } else {
                refresh();
            }
            return this.publicKeys;
        } finally {
            this.lock.unlock();
        }
    }

    public final sm4 getTransport() {
        return this.transport;
    }

    public GooglePublicKeysManager refresh() throws GeneralSecurityException, IOException {
        this.lock.lock();
        try {
            this.publicKeys = new ArrayList();
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            sm4 sm4Var = this.transport;
            sm4Var.getClass();
            k74 k74Var = new k74(this.publicCertsEncodedUrl);
            jm4 jm4Var = new jm4(sm4Var);
            jm4Var.k = k74Var;
            jm4Var.d("GET");
            om4 om4VarB = jm4Var.b();
            ((mk3) this.clock).getClass();
            this.expirationTimeMilliseconds = (getCacheTimeInSec(om4VarB.f3821h.c) * 1000) + System.currentTimeMillis();
            hk5 hk5VarCreateJsonParser = this.jsonFactory.createJsonParser(om4VarB.a());
            JsonToken currentToken = hk5VarCreateJsonParser.getCurrentToken();
            if (currentToken == null) {
                currentToken = hk5VarCreateJsonParser.nextToken();
            }
            xz8.i(currentToken == JsonToken.START_OBJECT);
            while (hk5VarCreateJsonParser.nextToken() != JsonToken.END_OBJECT) {
                try {
                    hk5VarCreateJsonParser.nextToken();
                    String text = hk5VarCreateJsonParser.getText();
                    String str = wy9.a;
                    this.publicKeys.add(((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(text == null ? null : text.getBytes(StandardCharsets.UTF_8)))).getPublicKey());
                } catch (Throwable th) {
                    hk5VarCreateJsonParser.close();
                    throw th;
                }
            }
            this.publicKeys = Collections.unmodifiableList(this.publicKeys);
            hk5VarCreateJsonParser.close();
            this.lock.unlock();
            return this;
        } catch (Throwable th2) {
            this.lock.unlock();
            throw th2;
        }
    }

    public GooglePublicKeysManager(sm4 sm4Var, vj5 vj5Var) {
        this(new Builder(sm4Var, vj5Var));
    }
}

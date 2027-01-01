package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z61 {
    public static final fi4 b;
    public static final uo c;
    public static final LinkedHashMap d;
    public static final z61 e;
    public static final z61 f;
    public static final z61 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z61 f4699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z61 f4700i;
    public static final z61 j;
    public static final z61 k;
    public static final z61 l;
    public static final z61 m;
    public static final z61 n;
    public static final z61 o;
    public static final z61 p;
    public static final z61 q;
    public static final z61 r;
    public static final z61 s;
    public static final z61 t;
    public final String a;

    static {
        fi4 fi4Var = new fi4(15);
        b = fi4Var;
        c = new uo(8);
        d = new LinkedHashMap();
        fi4.s(fi4Var, "SSL_RSA_WITH_NULL_MD5");
        fi4.s(fi4Var, "SSL_RSA_WITH_NULL_SHA");
        fi4.s(fi4Var, "SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        fi4.s(fi4Var, "SSL_RSA_WITH_RC4_128_MD5");
        fi4.s(fi4Var, "SSL_RSA_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        fi4.s(fi4Var, "SSL_RSA_WITH_DES_CBC_SHA");
        e = fi4.s(fi4Var, "SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        fi4.s(fi4Var, "SSL_DHE_DSS_WITH_DES_CBC_SHA");
        fi4.s(fi4Var, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        fi4.s(fi4Var, "SSL_DHE_RSA_WITH_DES_CBC_SHA");
        fi4.s(fi4Var, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        fi4.s(fi4Var, "SSL_DH_anon_WITH_RC4_128_MD5");
        fi4.s(fi4Var, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        fi4.s(fi4Var, "SSL_DH_anon_WITH_DES_CBC_SHA");
        fi4.s(fi4Var, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_KRB5_WITH_DES_CBC_SHA");
        fi4.s(fi4Var, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_KRB5_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_KRB5_WITH_DES_CBC_MD5");
        fi4.s(fi4Var, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        fi4.s(fi4Var, "TLS_KRB5_WITH_RC4_128_MD5");
        fi4.s(fi4Var, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        fi4.s(fi4Var, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        fi4.s(fi4Var, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        fi4.s(fi4Var, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        f = fi4.s(fi4Var, "TLS_RSA_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_DH_anon_WITH_AES_128_CBC_SHA");
        g = fi4.s(fi4Var, "TLS_RSA_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_DH_anon_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_RSA_WITH_NULL_SHA256");
        fi4.s(fi4Var, "TLS_RSA_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_RSA_WITH_AES_256_CBC_SHA256");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        fi4.s(fi4Var, "TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        fi4.s(fi4Var, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_PSK_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_PSK_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_PSK_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_RSA_WITH_SEED_CBC_SHA");
        f4699h = fi4.s(fi4Var, "TLS_RSA_WITH_AES_128_GCM_SHA256");
        f4700i = fi4.s(fi4Var, "TLS_RSA_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        fi4.s(fi4Var, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        fi4.s(fi4Var, "TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        fi4.s(fi4Var, "TLS_FALLBACK_SCSV");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_NULL_SHA");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_NULL_SHA");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_NULL_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        j = fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        k = fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_anon_WITH_NULL_SHA");
        fi4.s(fi4Var, "TLS_ECDH_anon_WITH_RC4_128_SHA");
        fi4.s(fi4Var, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        l = fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        m = fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        fi4.s(fi4Var, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        n = fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        o = fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        fi4.s(fi4Var, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        fi4.s(fi4Var, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        fi4.s(fi4Var, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        p = fi4.s(fi4Var, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        q = fi4.s(fi4Var, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
        fi4.s(fi4Var, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        fi4.s(fi4Var, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
        r = fi4.s(fi4Var, "TLS_AES_128_GCM_SHA256");
        s = fi4.s(fi4Var, "TLS_AES_256_GCM_SHA384");
        t = fi4.s(fi4Var, "TLS_CHACHA20_POLY1305_SHA256");
        fi4.s(fi4Var, "TLS_AES_128_CCM_SHA256");
        fi4.s(fi4Var, "TLS_AES_128_CCM_8_SHA256");
    }

    public z61(String str) {
        this.a = str;
    }

    public final String toString() {
        return this.a;
    }
}

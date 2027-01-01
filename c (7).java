package okhttp3;

import defpackage.cea;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.z61;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class c {
    public static d a(SSLSession sSLSession) throws IOException {
        final List listImmutableListOf;
        sSLSession.getClass();
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            j2b.h("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            ho3.h("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        z61 z61VarT = z61.b.t(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            j2b.h("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            ho3.h("tlsVersion == NONE");
            return null;
        }
        TlsVersion.Companion.getClass();
        TlsVersion tlsVersionA = cea.a(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listImmutableListOf = peerCertificates != null ? Util.immutableListOf(Arrays.copyOf(peerCertificates, peerCertificates.length)) : EmptyList.INSTANCE;
        } catch (SSLPeerUnverifiedException unused) {
            listImmutableListOf = EmptyList.INSTANCE;
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new d(tlsVersionA, z61VarT, localCertificates != null ? Util.immutableListOf(Arrays.copyOf(localCertificates, localCertificates.length)) : EmptyList.INSTANCE, new Function0<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$handshake$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<Certificate> invoke() {
                return listImmutableListOf;
            }
        });
    }
}

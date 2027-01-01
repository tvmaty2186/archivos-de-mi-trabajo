package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jn1 {
    public static final jn1 e;
    public static final jn1 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        z61 z61Var = z61.r;
        z61 z61Var2 = z61.s;
        z61 z61Var3 = z61.t;
        z61 z61Var4 = z61.l;
        z61 z61Var5 = z61.n;
        z61 z61Var6 = z61.m;
        z61 z61Var7 = z61.o;
        z61 z61Var8 = z61.q;
        z61 z61Var9 = z61.p;
        z61[] z61VarArr = {z61Var, z61Var2, z61Var3, z61Var4, z61Var5, z61Var6, z61Var7, z61Var8, z61Var9};
        z61[] z61VarArr2 = {z61Var, z61Var2, z61Var3, z61Var4, z61Var5, z61Var6, z61Var7, z61Var8, z61Var9, z61.j, z61.k, z61.f4699h, z61.f4700i, z61.f, z61.g, z61.e};
        in1 in1Var = new in1();
        in1Var.b((z61[]) Arrays.copyOf(z61VarArr, 9));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        in1Var.g(tlsVersion, tlsVersion2);
        in1Var.b = true;
        in1Var.a();
        in1 in1Var2 = new in1();
        in1Var2.b((z61[]) Arrays.copyOf(z61VarArr2, 16));
        in1Var2.g(tlsVersion, tlsVersion2);
        in1Var2.b = true;
        e = in1Var2.a();
        in1 in1Var3 = new in1();
        in1Var3.b((z61[]) Arrays.copyOf(z61VarArr2, 16));
        in1Var3.g(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        in1Var3.b = true;
        in1Var3.a();
        f = new jn1(false, false, null, null);
    }

    public jn1(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void a(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        sSLSocket.getClass();
        String[] strArr = this.c;
        if (strArr != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            enabledCipherSuites2.getClass();
            enabledCipherSuites = Util.intersect(enabledCipherSuites2, strArr, z61.c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            ox6 ox6Var = ox6.a;
            ox6Var.getClass();
            enabledProtocols = Util.intersect(enabledProtocols2, strArr2, ox6Var);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        int iIndexOf = Util.indexOf(supportedCipherSuites, "TLS_FALLBACK_SCSV", z61.c);
        if (z && iIndexOf != -1) {
            enabledCipherSuites.getClass();
            String str = supportedCipherSuites[iIndexOf];
            str.getClass();
            enabledCipherSuites = Util.concat(enabledCipherSuites, str);
        }
        in1 in1Var = new in1();
        in1Var.a = this.a;
        in1Var.c = strArr;
        in1Var.d = strArr2;
        in1Var.b = this.b;
        enabledCipherSuites.getClass();
        in1Var.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        enabledProtocols.getClass();
        in1Var.f((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        jn1 jn1VarA = in1Var.a();
        if (jn1VarA.d() != null) {
            sSLSocket.setEnabledProtocols(jn1VarA.d);
        }
        if (jn1VarA.b() != null) {
            sSLSocket.setEnabledCipherSuites(jn1VarA.c);
        }
    }

    public final List b() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(z61.b.t(str));
        }
        return CollectionsKt.q0(arrayList);
    }

    public final boolean c(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            ox6 ox6Var = ox6.a;
            ox6Var.getClass();
            if (!Util.hasIntersection(strArr, enabledProtocols, ox6Var)) {
                return false;
            }
        }
        String[] strArr2 = this.c;
        return strArr2 == null || Util.hasIntersection(strArr2, sSLSocket.getEnabledCipherSuites(), z61.c);
    }

    public final List d() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            TlsVersion.Companion.getClass();
            arrayList.add(cea.a(str));
        }
        return CollectionsKt.q0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jn1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        jn1 jn1Var = (jn1) obj;
        boolean z = jn1Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, jn1Var.c) && Arrays.equals(this.d, jn1Var.d) && this.b == jn1Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(b(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(d(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return v10.k(sb, this.b, ')');
    }
}

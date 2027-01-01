package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.b;
import okhttp3.internal.Util;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gg {
    public final mx2 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final b e;
    public final y30 f;
    public final Proxy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ProxySelector f2862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vm4 f2863i;
    public final List j;
    public final List k;

    public gg(String str, int i2, mx2 mx2Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, b bVar, y30 y30Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        mx2Var.getClass();
        socketFactory.getClass();
        y30Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = mx2Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = bVar;
        this.f = y30Var;
        this.g = proxy;
        this.f2862h = proxySelector;
        um4 um4Var = new um4();
        String str2 = sSLSocketFactory != null ? "https" : HttpHost.DEFAULT_SCHEME_NAME;
        if (str2.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME)) {
            um4Var.a = HttpHost.DEFAULT_SCHEME_NAME;
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                zg0.p("unexpected scheme: ".concat(str2));
                throw null;
            }
            um4Var.a = "https";
        }
        um4Var.d(str);
        if (1 > i2 || i2 >= 65536) {
            gha.i(dv9.h("unexpected port: ", i2));
            throw null;
        }
        um4Var.e = i2;
        this.f2863i = um4Var.b();
        this.j = Util.toImmutableList(list);
        this.k = Util.toImmutableList(list2);
    }

    public final boolean a(gg ggVar) {
        ggVar.getClass();
        return Intrinsics.b(this.a, ggVar.a) && Intrinsics.b(this.f, ggVar.f) && Intrinsics.b(this.j, ggVar.j) && Intrinsics.b(this.k, ggVar.k) && Intrinsics.b(this.f2862h, ggVar.f2862h) && Intrinsics.b(this.g, ggVar.g) && Intrinsics.b(this.c, ggVar.c) && Intrinsics.b(this.d, ggVar.d) && Intrinsics.b(this.e, ggVar.e) && this.f2863i.e == ggVar.f2863i.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gg)) {
            return false;
        }
        gg ggVar = (gg) obj;
        return Intrinsics.b(this.f2863i, ggVar.f2863i) && a(ggVar);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.f2862h.hashCode() + dv9.a(dv9.a((this.f.hashCode() + ((this.a.hashCode() + y02.d(527, 31, this.f2863i.f4393i)) * 31)) * 31, 31, this.j), 31, this.k)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        vm4 vm4Var = this.f2863i;
        sb.append(vm4Var.d);
        sb.append(':');
        sb.append(vm4Var.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f2862h;
        }
        return ij6.i('}', str, sb);
    }
}

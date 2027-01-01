package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h19 {
    public final gg a;
    public final Proxy b;
    public final InetSocketAddress c;

    public h19(gg ggVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        ggVar.getClass();
        proxy.getClass();
        inetSocketAddress.getClass();
        this.a = ggVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h19)) {
            return false;
        }
        h19 h19Var = (h19) obj;
        return Intrinsics.b(h19Var.a, this.a) && Intrinsics.b(h19Var.b, this.b) && Intrinsics.b(h19Var.c, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}

package defpackage;

import com.th3rdwave.safeareacontext.SafeAreaViewEdgeModes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o39 {
    public final SafeAreaViewEdgeModes a;
    public final SafeAreaViewEdgeModes b;
    public final SafeAreaViewEdgeModes c;
    public final SafeAreaViewEdgeModes d;

    public o39(SafeAreaViewEdgeModes safeAreaViewEdgeModes, SafeAreaViewEdgeModes safeAreaViewEdgeModes2, SafeAreaViewEdgeModes safeAreaViewEdgeModes3, SafeAreaViewEdgeModes safeAreaViewEdgeModes4) {
        safeAreaViewEdgeModes.getClass();
        safeAreaViewEdgeModes2.getClass();
        safeAreaViewEdgeModes3.getClass();
        safeAreaViewEdgeModes4.getClass();
        this.a = safeAreaViewEdgeModes;
        this.b = safeAreaViewEdgeModes2;
        this.c = safeAreaViewEdgeModes3;
        this.d = safeAreaViewEdgeModes4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o39)) {
            return false;
        }
        o39 o39Var = (o39) obj;
        return this.a == o39Var.a && this.b == o39Var.b && this.c == o39Var.c && this.d == o39Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewEdges(top=" + this.a + ", right=" + this.b + ", bottom=" + this.c + ", left=" + this.d + ")";
    }
}

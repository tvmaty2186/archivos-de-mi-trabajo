package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sk7 {
    public final z8a a;
    public final m9a b;
    public final long c;
    public final aaa d;

    public sk7(z8a z8aVar, m9a m9aVar, long j, aaa aaaVar, d94 d94Var) {
        this.a = z8aVar;
        this.b = m9aVar;
        this.c = j;
        this.d = aaaVar;
        if (cba.a(j, cba.c) || cba.c(j) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + cba.c(j) + ')').toString());
    }

    public final sk7 a(sk7 sk7Var) {
        if (sk7Var == null) {
            return this;
        }
        long j = sk7Var.c;
        if (ju1.E(j)) {
            j = this.c;
        }
        long j2 = j;
        aaa aaaVar = sk7Var.d;
        if (aaaVar == null) {
            aaaVar = this.d;
        }
        aaa aaaVar2 = aaaVar;
        z8a z8aVar = sk7Var.a;
        if (z8aVar == null) {
            z8aVar = this.a;
        }
        z8a z8aVar2 = z8aVar;
        m9a m9aVar = sk7Var.b;
        if (m9aVar == null) {
            m9aVar = this.b;
        }
        return new sk7(z8aVar2, m9aVar, j2, aaaVar2, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk7)) {
            return false;
        }
        sk7 sk7Var = (sk7) obj;
        return Intrinsics.b(this.a, sk7Var.a) && Intrinsics.b(this.b, sk7Var.b) && cba.a(this.c, sk7Var.c) && Intrinsics.b(this.d, sk7Var.d) && Intrinsics.b(null, null);
    }

    public final int hashCode() {
        z8a z8aVar = this.a;
        int iHashCode = (z8aVar != null ? Integer.hashCode(z8aVar.a) : 0) * 31;
        m9a m9aVar = this.b;
        int iHashCode2 = (iHashCode + (m9aVar != null ? Integer.hashCode(m9aVar.a) : 0)) * 31;
        dba[] dbaVarArr = cba.b;
        int iC = y02.c(iHashCode2, 31, this.c);
        aaa aaaVar = this.d;
        return ((iC + (aaaVar != null ? aaaVar.hashCode() : 0)) * 961) + 0;
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + this.a + ", textDirection=" + this.b + ", lineHeight=" + ((Object) cba.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=null, lineHeightStyle=" + ((Object) null) + ')';
    }
}

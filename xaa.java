package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xaa {
    public static final xaa c = new xaa(0, 0, null, null, null, 0, null, null, 0, 262143);
    public final wq9 a;
    public final sk7 b;

    /* JADX WARN: Illegal instructions before constructor call */
    public xaa(long j, long j2, pv3 pv3Var, mv3 mv3Var, uu3 uu3Var, long j3, i9a i9aVar, z8a z8aVar, long j4, int i2) {
        long j5 = (i2 & 1) != 0 ? kd1.f3479i : j;
        long j6 = (i2 & 2) != 0 ? cba.c : j2;
        pv3 pv3Var2 = (i2 & 4) != 0 ? null : pv3Var;
        mv3 mv3Var2 = (i2 & 8) != 0 ? null : mv3Var;
        uu3 uu3Var2 = (i2 & 32) != 0 ? null : uu3Var;
        long j7 = (i2 & 128) != 0 ? cba.c : j3;
        long j8 = kd1.f3479i;
        this(new wq9(j5 != j8 ? new be1(j5) : o9a.a, j6, pv3Var2, mv3Var2, null, uu3Var2, null, j7, null, null, null, j8, (i2 & 4096) != 0 ? null : i9aVar, null), new sk7((i2 & 16384) == 0 ? z8aVar : null, null, (i2 & 65536) != 0 ? cba.c : j4, null, null), 0);
    }

    public final xaa a(xaa xaaVar) {
        return (xaaVar == null || xaaVar.equals(c)) ? this : new xaa(this.a.b(xaaVar.a), this.b.a(xaaVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xaa)) {
            return false;
        }
        xaa xaaVar = (xaa) obj;
        return Intrinsics.b(this.a, xaaVar.a) && Intrinsics.b(this.b, xaaVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        wq9 wq9Var = this.a;
        sb.append((Object) kd1.h(wq9Var.a.a()));
        sb.append(", brush=null, fontSize=");
        wq9Var.a.getClass();
        sb.append((Object) cba.d(wq9Var.b));
        sb.append(", fontWeight=");
        sb.append(wq9Var.c);
        sb.append(", fontStyle=");
        sb.append(wq9Var.d);
        sb.append(", fontSynthesis=");
        sb.append(wq9Var.e);
        sb.append(", fontFamily=");
        sb.append(wq9Var.f);
        sb.append(", fontFeatureSettings=");
        sb.append(wq9Var.g);
        sb.append(", letterSpacing=");
        sb.append((Object) cba.d(wq9Var.f4514h));
        sb.append(", baselineShift=");
        sb.append(wq9Var.f4515i);
        sb.append(", textGeometricTransform=");
        sb.append(wq9Var.j);
        sb.append(", localeList=");
        sb.append(wq9Var.k);
        sb.append(", background=");
        sb.append((Object) kd1.h(wq9Var.l));
        sb.append(", textDecoration=");
        sb.append(wq9Var.m);
        sb.append(", shadow=");
        sb.append(wq9Var.n);
        sb.append(", textAlign=");
        sk7 sk7Var = this.b;
        sb.append(sk7Var.a);
        sb.append(", textDirection=");
        sb.append(sk7Var.b);
        sb.append(", lineHeight=");
        sb.append((Object) cba.d(sk7Var.c));
        sb.append(", textIndent=");
        sb.append(sk7Var.d);
        sb.append(", platformStyle=nulllineHeightStyle=");
        sb.append((Object) null);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xaa(wq9 wq9Var, sk7 sk7Var) {
        this(wq9Var, sk7Var, 0);
        wq9Var.getClass();
    }

    public xaa(wq9 wq9Var, sk7 sk7Var, int i2) {
        wq9Var.getClass();
        this.a = wq9Var;
        this.b = sk7Var;
    }
}

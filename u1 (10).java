package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u1 {

    @NotNull
    public static final e1 Companion = new e1();
    public final c3 a;
    public final m0 b;
    public final t1 c;
    public n1 d;
    public q1 e;

    public /* synthetic */ u1(int i2, c3 c3Var, m0 m0Var, t1 t1Var, n1 n1Var, q1 q1Var) {
        if (1 != (i2 & 1)) {
            d94.R(i2, 1, r0.a.getDescriptor());
            throw null;
        }
        this.a = c3Var;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = m0Var;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = t1Var;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = n1Var;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = q1Var;
        }
    }

    public static final void a(u1 u1Var, kl1 kl1Var, j18 j18Var) {
        u1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.e(j18Var, 0, x2.a, u1Var.a);
        if (kl1Var.z(j18Var) || u1Var.b != null) {
            kl1Var.h(j18Var, 1, k0.a, u1Var.b);
        }
        if (kl1Var.z(j18Var) || u1Var.c != null) {
            kl1Var.h(j18Var, 2, r1.a, u1Var.c);
        }
        if (kl1Var.z(j18Var) || u1Var.d != null) {
            kl1Var.h(j18Var, 3, l1.a, u1Var.d);
        }
        if (!kl1Var.z(j18Var) && u1Var.e == null) {
            return;
        }
        kl1Var.h(j18Var, 4, o1.a, u1Var.e);
    }

    public final n1 b() {
        return this.d;
    }

    public final q1 c() {
        return this.e;
    }

    public final t1 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return Intrinsics.b(this.a, u1Var.a) && Intrinsics.b(this.b, u1Var.b) && Intrinsics.b(this.c, u1Var.c) && Intrinsics.b(this.d, u1Var.d) && Intrinsics.b(this.e, u1Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m0 m0Var = this.b;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        t1 t1Var = this.c;
        int iHashCode3 = (iHashCode2 + (t1Var == null ? 0 : t1Var.hashCode())) * 31;
        n1 n1Var = this.d;
        int iHashCode4 = (iHashCode3 + (n1Var == null ? 0 : n1Var.hashCode())) * 31;
        q1 q1Var = this.e;
        return iHashCode4 + (q1Var != null ? q1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CommonRequestBody(device=");
        sbA.append(this.a);
        sbA.append(", app=");
        sbA.append(this.b);
        sbA.append(", user=");
        sbA.append(this.c);
        sbA.append(", ext=");
        sbA.append(this.d);
        sbA.append(", request=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public u1(c3 c3Var, m0 m0Var, t1 t1Var, n1 n1Var, q1 q1Var) {
        c3Var.getClass();
        this.a = c3Var;
        this.b = m0Var;
        this.c = t1Var;
        this.d = n1Var;
        this.e = q1Var;
    }

    public /* synthetic */ u1(c3 c3Var, m0 m0Var, t1 t1Var) {
        this(c3Var, m0Var, t1Var, null, null);
    }

    public final c3 a() {
        return this.a;
    }

    public final void a(n1 n1Var) {
        this.d = n1Var;
    }

    public final void a(q1 q1Var) {
        this.e = q1Var;
    }
}

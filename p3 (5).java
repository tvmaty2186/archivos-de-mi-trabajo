package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.j18;
import defpackage.kl1;
import defpackage.v10;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p3 {

    @NotNull
    public static final o3 Companion = new o3();
    public final c3 a;
    public final t1 b;
    public final n1 c;
    public final m3 d;
    public final int e;

    public /* synthetic */ p3(int i2, c3 c3Var, t1 t1Var, n1 n1Var, m3 m3Var, int i3) {
        if (17 != (i2 & 17)) {
            d94.R(i2, 17, n3.a.getDescriptor());
            throw null;
        }
        this.a = c3Var;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = t1Var;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = n1Var;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = m3Var;
        }
        this.e = i3;
    }

    public static final void a(p3 p3Var, kl1 kl1Var, j18 j18Var) {
        p3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.e(j18Var, 0, x2.a, p3Var.a);
        if (kl1Var.z(j18Var) || p3Var.b != null) {
            kl1Var.h(j18Var, 1, r1.a, p3Var.b);
        }
        if (kl1Var.z(j18Var) || p3Var.c != null) {
            kl1Var.h(j18Var, 2, l1.a, p3Var.c);
        }
        if (kl1Var.z(j18Var) || p3Var.d != null) {
            kl1Var.h(j18Var, 3, k3.a, p3Var.d);
        }
        kl1Var.C(4, p3Var.e, j18Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return Intrinsics.b(this.a, p3Var.a) && Intrinsics.b(this.b, p3Var.b) && Intrinsics.b(this.c, p3Var.c) && Intrinsics.b(this.d, p3Var.d) && this.e == p3Var.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        t1 t1Var = this.b;
        int iHashCode2 = (iHashCode + (t1Var == null ? 0 : t1Var.hashCode())) * 31;
        n1 n1Var = this.c;
        int iHashCode3 = (iHashCode2 + (n1Var == null ? 0 : n1Var.hashCode())) * 31;
        m3 m3Var = this.d;
        return Integer.hashCode(this.e) + ((iHashCode3 + (m3Var != null ? m3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RtbToken(device=");
        sbA.append(this.a);
        sbA.append(", user=");
        sbA.append(this.b);
        sbA.append(", ext=");
        sbA.append(this.c);
        sbA.append(", request=");
        sbA.append(this.d);
        sbA.append(", ordinalView=");
        return v10.g(sbA, this.e, ')');
    }

    public p3(c3 c3Var, t1 t1Var, n1 n1Var, m3 m3Var, int i2) {
        c3Var.getClass();
        this.a = c3Var;
        this.b = t1Var;
        this.c = n1Var;
        this.d = m3Var;
        this.e = i2;
    }
}

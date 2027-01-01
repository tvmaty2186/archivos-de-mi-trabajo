package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.j18;
import defpackage.kl1;
import defpackage.v10;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u0 {

    @NotNull
    public static final t0 Companion = new t0();
    public final int a;
    public final int b;

    public /* synthetic */ u0(int i2, int i3, int i4) {
        if (3 != (i2 & 3)) {
            d94.R(i2, 3, s0.a.getDescriptor());
            throw null;
        }
        this.a = i3;
        this.b = i4;
    }

    public static final void a(u0 u0Var, kl1 kl1Var, j18 j18Var) {
        u0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.C(0, u0Var.a, j18Var);
        kl1Var.C(1, u0Var.b, j18Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.a == u0Var.a && this.b == u0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdSizeParam(width=");
        sbA.append(this.a);
        sbA.append(", height=");
        return v10.g(sbA, this.b, ')');
    }

    public u0(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }
}

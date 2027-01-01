package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.hq0;
import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a1 {

    @NotNull
    public static final z0 Companion = new z0();
    public final Boolean a;

    public /* synthetic */ a1(int i2, Boolean bool) {
        if (1 == (i2 & 1)) {
            this.a = bool;
        } else {
            d94.R(i2, 1, y0.a.getDescriptor());
            throw null;
        }
    }

    public static final void a(a1 a1Var, kl1 kl1Var, j18 j18Var) {
        a1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.h(j18Var, 0, hq0.a, a1Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && Intrinsics.b(this.a, ((a1) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("COPPA(isCoppa=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public a1(Boolean bool) {
        this.a = bool;
    }
}

package com.vungle.ads.internal.model;

import defpackage.hq0;
import defpackage.j18;
import defpackage.kl1;
import defpackage.v06;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y1 {

    @NotNull
    public static final x1 Companion = new x1();
    public final Boolean a;
    public final Long b;

    public /* synthetic */ y1(int i2, Boolean bool, Long l) {
        this.a = (i2 & 1) == 0 ? Boolean.FALSE : bool;
        if ((i2 & 2) == 0) {
            this.b = Long.MAX_VALUE;
        } else {
            this.b = l;
        }
    }

    public static final void a(y1 y1Var, kl1 kl1Var, j18 j18Var) {
        Long l;
        y1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || !Intrinsics.b(y1Var.a, Boolean.FALSE)) {
            kl1Var.h(j18Var, 0, hq0.a, y1Var.a);
        }
        if (kl1Var.z(j18Var) || (l = y1Var.b) == null || l.longValue() != Long.MAX_VALUE) {
            kl1Var.h(j18Var, 1, v06.a, y1Var.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return Intrinsics.b(this.a, y1Var.a) && Intrinsics.b(this.b, y1Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AutoRedirect(allowAutoRedirect=");
        sbA.append(this.a);
        sbA.append(", afterClickDuration=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}

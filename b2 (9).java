package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import defpackage.v06;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b2 {

    @NotNull
    public static final a2 Companion = new a2();
    public final Long a;
    public final Integer b;

    public /* synthetic */ b2(int i2, Long l, Integer num) {
        this.a = (i2 & 1) == 0 ? 1000L : l;
        if ((i2 & 2) == 0) {
            this.b = 3;
        } else {
            this.b = num;
        }
    }

    public static final void a(b2 b2Var, kl1 kl1Var, j18 j18Var) {
        Integer num;
        Long l;
        b2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || (l = b2Var.a) == null || l.longValue() != 1000) {
            kl1Var.h(j18Var, 0, v06.a, b2Var.a);
        }
        if (kl1Var.z(j18Var) || (num = b2Var.b) == null || num.intValue() != 3) {
            kl1Var.h(j18Var, 1, h05.a, b2Var.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Intrinsics.b(this.a, b2Var.a) && Intrinsics.b(this.b, b2Var.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CleverCache(diskSize=");
        sbA.append(this.a);
        sbA.append(", diskPercentage=");
        return qub.i(sbA, this.b, ')');
    }
}

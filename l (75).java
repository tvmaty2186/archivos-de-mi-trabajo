package com.vungle.ads.internal.model;

import defpackage.dy2;
import defpackage.j18;
import defpackage.jl5;
import defpackage.kl1;
import defpackage.ly;
import defpackage.uy9;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l {

    @NotNull
    public static final k Companion = new k();
    public final Double a;
    public final List b;
    public final List c;

    public /* synthetic */ l(int i2, Double d, List list, List list2) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = list2;
        }
    }

    public static final void a(l lVar, kl1 kl1Var, j18 j18Var) {
        lVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || lVar.a != null) {
            kl1Var.h(j18Var, 0, dy2.a, lVar.a);
        }
        if (kl1Var.z(j18Var) || lVar.b != null) {
            kl1Var.h(j18Var, 1, new ly(uy9.a, 0), lVar.b);
        }
        if (!kl1Var.z(j18Var) && lVar.c == null) {
            return;
        }
        kl1Var.h(j18Var, 2, new ly(uy9.a, 0), lVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.b(this.a, lVar.a) && Intrinsics.b(this.b, lVar.b) && Intrinsics.b(this.c, lVar.c);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CSBResponse(price=");
        sbA.append(this.a);
        sbA.append(", nurls=");
        sbA.append(this.b);
        sbA.append(", lurls=");
        return jl5.k(sbA, this.c, ')');
    }
}

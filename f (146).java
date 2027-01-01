package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f {

    @NotNull
    public static final e Companion = new e();
    public final Integer a;
    public final Integer b;

    public /* synthetic */ f(int i2, Integer num, Integer num2) {
        if ((i2 & 1) == 0) {
            this.a = 0;
        } else {
            this.a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = num2;
        }
    }

    public static final void a(f fVar, kl1 kl1Var, j18 j18Var) {
        Integer num;
        Integer num2;
        fVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || (num2 = fVar.a) == null || num2.intValue() != 0) {
            kl1Var.h(j18Var, 0, h05.a, fVar.a);
        }
        if (kl1Var.z(j18Var) || (num = fVar.b) == null || num.intValue() != 0) {
            kl1Var.h(j18Var, 1, h05.a, fVar.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.b(this.a, fVar.a) && Intrinsics.b(this.b, fVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdSizeInfo(width=");
        sbA.append(this.a);
        sbA.append(", height=");
        return qub.i(sbA, this.b, ')');
    }
}

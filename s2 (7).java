package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hq0;
import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s2 {

    @NotNull
    public static final r2 Companion = new r2();
    public final Integer a;
    public final Boolean b;

    public /* synthetic */ s2(int i2, Integer num, Boolean bool) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
    }

    public static final void a(s2 s2Var, kl1 kl1Var, j18 j18Var) {
        s2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || s2Var.a != null) {
            kl1Var.h(j18Var, 0, h05.a, s2Var.a);
        }
        if (!kl1Var.z(j18Var) && s2Var.b == null) {
            return;
        }
        kl1Var.h(j18Var, 1, hq0.a, s2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return Intrinsics.b(this.a, s2Var.a) && Intrinsics.b(this.b, s2Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("LogMetricsSettings(errorLogLevel=");
        sbA.append(this.a);
        sbA.append(", metricsEnabled=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}

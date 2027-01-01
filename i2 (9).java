package com.vungle.ads.internal.model;

import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i2 {

    @NotNull
    public static final h2 Companion = new h2();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ i2(int i2, String str, String str2, String str3, String str4, String str5) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
    }

    public static final void a(i2 i2Var, kl1 kl1Var, j18 j18Var) {
        i2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || i2Var.a != null) {
            kl1Var.h(j18Var, 0, uy9.a, i2Var.a);
        }
        if (kl1Var.z(j18Var) || i2Var.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, i2Var.b);
        }
        if (kl1Var.z(j18Var) || i2Var.c != null) {
            kl1Var.h(j18Var, 2, uy9.a, i2Var.c);
        }
        if (kl1Var.z(j18Var) || i2Var.d != null) {
            kl1Var.h(j18Var, 3, uy9.a, i2Var.d);
        }
        if (!kl1Var.z(j18Var) && i2Var.e == null) {
            return;
        }
        kl1Var.h(j18Var, 4, uy9.a, i2Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return Intrinsics.b(this.a, i2Var.a) && Intrinsics.b(this.b, i2Var.b) && Intrinsics.b(this.c, i2Var.c) && Intrinsics.b(this.d, i2Var.d) && Intrinsics.b(this.e, i2Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Endpoints(adsEndpoint=");
        sbA.append(this.a);
        sbA.append(", riEndpoint=");
        sbA.append(this.b);
        sbA.append(", errorLogsEndpoint=");
        sbA.append(this.c);
        sbA.append(", metricsEndpoint=");
        sbA.append(this.d);
        sbA.append(", csbEndpoint=");
        return ij6.i(')', this.e, sbA);
    }
}

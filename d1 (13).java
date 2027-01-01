package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import defpackage.uy9;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d1 {

    @NotNull
    public static final c1 Companion = new c1();
    public final double a;
    public final int b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ d1(int i2, double d, int i3, boolean z, String str, String str2, String str3, String str4) {
        if (63 != (i2 & 63)) {
            d94.R(i2, 63, b1.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = i3;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }

    public static final void a(d1 d1Var, kl1 kl1Var, j18 j18Var) {
        d1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.F(j18Var, 0, d1Var.a);
        kl1Var.C(1, d1Var.b, j18Var);
        kl1Var.n(j18Var, 2, d1Var.c);
        kl1Var.o(j18Var, 3, d1Var.d);
        kl1Var.o(j18Var, 4, d1Var.e);
        kl1Var.o(j18Var, 5, d1Var.f);
        if (!kl1Var.z(j18Var) && d1Var.g == null) {
            return;
        }
        kl1Var.h(j18Var, 6, uy9.a, d1Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return Double.valueOf(this.a).equals(Double.valueOf(d1Var.a)) && this.b == d1Var.b && this.c == d1Var.c && Intrinsics.b(this.d, d1Var.d) && Intrinsics.b(this.e, d1Var.e) && Intrinsics.b(this.f, d1Var.f) && Intrinsics.b(this.g, d1Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final int hashCode() {
        int iD = ij6.d(this.b, Double.hashCode(this.a) * 31, 31);
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iD2 = y02.d(y02.d(y02.d((iD + r2) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        return iD2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CSBParam(bidfloor=");
        sbA.append(this.a);
        sbA.append(", phase=");
        sbA.append(this.b);
        sbA.append(", isVXWinner=");
        sbA.append(this.c);
        sbA.append(", parentAuctionId=");
        sbA.append(this.d);
        sbA.append(", creativeId=");
        sbA.append(this.e);
        sbA.append(", adUnitId=");
        sbA.append(this.f);
        sbA.append(", ext=");
        return ij6.i(')', this.g, sbA);
    }

    public d1(double d, int i2, boolean z, String str, String str2, String str3, String str4) {
        qub.D(str, str2, str3);
        this.a = d;
        this.b = i2;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }
}

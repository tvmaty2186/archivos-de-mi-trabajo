package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j3 {

    @NotNull
    public static final i3 Companion = new i3();
    public final String a;
    public final boolean b;
    public final String c;

    public /* synthetic */ j3(int i2, String str, boolean z, String str2) {
        if (1 != (i2 & 1)) {
            d94.R(i2, 1, h3.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public static final void a(j3 j3Var, kl1 kl1Var, j18 j18Var) {
        j3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.o(j18Var, 0, j3Var.a);
        if (kl1Var.z(j18Var) || j3Var.b) {
            kl1Var.n(j18Var, 1, j3Var.b);
        }
        if (!kl1Var.z(j18Var) && j3Var.c == null) {
            return;
        }
        kl1Var.h(j18Var, 2, uy9.a, j3Var.c);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return Intrinsics.b(this.c, "appopen");
    }

    public final boolean e() {
        return Intrinsics.b(this.c, "banner");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return Intrinsics.b(this.a, j3Var.a) && this.b == j3Var.b && Intrinsics.b(this.c, j3Var.c);
    }

    public final boolean f() {
        return Intrinsics.b(this.c, "in_line");
    }

    public final boolean g() {
        return Intrinsics.b(this.c, "interstitial");
    }

    public final boolean h() {
        return Intrinsics.b(this.c, "mrec");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i2 = (iHashCode + r1) * 31;
        String str = this.c;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final boolean i() {
        return Intrinsics.b(this.c, "native");
    }

    public final boolean j() {
        return Intrinsics.b(this.c, "rewarded");
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Placement(referenceId=");
        sbA.append(this.a);
        sbA.append(", headerBidding=");
        sbA.append(this.b);
        sbA.append(", type=");
        return ij6.i(')', this.c, sbA);
    }

    public j3(String str, String str2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public /* synthetic */ j3(String str) {
        this(str, null, false);
    }

    public final boolean a() {
        return this.b;
    }
}

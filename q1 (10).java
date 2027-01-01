package com.vungle.ads.internal.model;

import defpackage.j18;
import defpackage.kl1;
import defpackage.ly;
import defpackage.uy9;
import defpackage.v06;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q1 {

    @NotNull
    public static final p1 Companion = new p1();
    public final List a;
    public u0 b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final d1 g;

    public /* synthetic */ q1(int i2, List list, u0 u0Var, Long l, String str, String str2, String str3, d1 d1Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = u0Var;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = d1Var;
        }
    }

    public static final void a(q1 q1Var, kl1 kl1Var, j18 j18Var) {
        q1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || q1Var.a != null) {
            kl1Var.h(j18Var, 0, new ly(uy9.a, 0), q1Var.a);
        }
        if (kl1Var.z(j18Var) || q1Var.b != null) {
            kl1Var.h(j18Var, 1, s0.a, q1Var.b);
        }
        if (kl1Var.z(j18Var) || q1Var.c != null) {
            kl1Var.h(j18Var, 2, v06.a, q1Var.c);
        }
        if (kl1Var.z(j18Var) || q1Var.d != null) {
            kl1Var.h(j18Var, 3, uy9.a, q1Var.d);
        }
        if (kl1Var.z(j18Var) || q1Var.e != null) {
            kl1Var.h(j18Var, 4, uy9.a, q1Var.e);
        }
        if (kl1Var.z(j18Var) || q1Var.f != null) {
            kl1Var.h(j18Var, 5, uy9.a, q1Var.f);
        }
        if (!kl1Var.z(j18Var) && q1Var.g == null) {
            return;
        }
        kl1Var.h(j18Var, 6, b1.a, q1Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return Intrinsics.b(this.a, q1Var.a) && Intrinsics.b(this.b, q1Var.b) && Intrinsics.b(this.c, q1Var.c) && Intrinsics.b(this.d, q1Var.d) && Intrinsics.b(this.e, q1Var.e) && Intrinsics.b(this.f, q1Var.f) && Intrinsics.b(this.g, q1Var.g);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        u0 u0Var = this.b;
        int iHashCode2 = (iHashCode + (u0Var == null ? 0 : u0Var.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        d1 d1Var = this.g;
        return iHashCode6 + (d1Var != null ? d1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RequestParam(placements=");
        sbA.append(this.a);
        sbA.append(", adSize=");
        sbA.append(this.b);
        sbA.append(", adStartTime=");
        sbA.append(this.c);
        sbA.append(", advAppId=");
        sbA.append(this.d);
        sbA.append(", placementReferenceId=");
        sbA.append(this.e);
        sbA.append(", user=");
        sbA.append(this.f);
        sbA.append(", csb=");
        sbA.append(this.g);
        sbA.append(')');
        return sbA.toString();
    }

    public q1(List list, u0 u0Var, Long l, String str, String str2, String str3, d1 d1Var) {
        this.a = list;
        this.b = u0Var;
        this.c = l;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = d1Var;
    }

    public /* synthetic */ q1(List list, Long l, String str, String str2, String str3, d1 d1Var, int i2) {
        this((i2 & 1) != 0 ? null : list, (u0) null, (i2 & 4) != 0 ? null : l, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : d1Var);
    }

    public final List a() {
        return this.a;
    }

    public final void a(u0 u0Var) {
        this.b = u0Var;
    }
}

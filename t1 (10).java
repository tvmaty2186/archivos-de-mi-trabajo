package com.vungle.ads.internal.model;

import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;
import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t1 {

    @NotNull
    public static final s1 Companion = new s1();
    public h1 a;
    public x0 b;
    public a1 c;
    public FirstPartyData d;
    public k1 e;

    public /* synthetic */ t1(int i2, h1 h1Var, x0 x0Var, a1 a1Var, FirstPartyData firstPartyData, k1 k1Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = h1Var;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = x0Var;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = a1Var;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = firstPartyData;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = k1Var;
        }
    }

    public static final void a(t1 t1Var, kl1 kl1Var, j18 j18Var) {
        t1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || t1Var.a != null) {
            kl1Var.h(j18Var, 0, f1.a, t1Var.a);
        }
        if (kl1Var.z(j18Var) || t1Var.b != null) {
            kl1Var.h(j18Var, 1, v0.a, t1Var.b);
        }
        if (kl1Var.z(j18Var) || t1Var.c != null) {
            kl1Var.h(j18Var, 2, y0.a, t1Var.c);
        }
        if (kl1Var.z(j18Var) || t1Var.d != null) {
            kl1Var.h(j18Var, 3, FirstPartyData$$serializer.INSTANCE, t1Var.d);
        }
        if (!kl1Var.z(j18Var) && t1Var.e == null) {
            return;
        }
        kl1Var.h(j18Var, 4, i1.a, t1Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return Intrinsics.b(this.a, t1Var.a) && Intrinsics.b(this.b, t1Var.b) && Intrinsics.b(this.c, t1Var.c) && Intrinsics.b(this.d, t1Var.d) && Intrinsics.b(this.e, t1Var.e);
    }

    public final int hashCode() {
        h1 h1Var = this.a;
        int iHashCode = (h1Var == null ? 0 : h1Var.hashCode()) * 31;
        x0 x0Var = this.b;
        int iHashCode2 = (iHashCode + (x0Var == null ? 0 : x0Var.a.hashCode())) * 31;
        a1 a1Var = this.c;
        int iHashCode3 = (iHashCode2 + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        FirstPartyData firstPartyData = this.d;
        int iHashCode4 = (iHashCode3 + (firstPartyData == null ? 0 : firstPartyData.hashCode())) * 31;
        k1 k1Var = this.e;
        return iHashCode4 + (k1Var != null ? k1Var.a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("User(gdpr=");
        sbA.append(this.a);
        sbA.append(", ccpa=");
        sbA.append(this.b);
        sbA.append(", coppa=");
        sbA.append(this.c);
        sbA.append(", fpd=");
        sbA.append(this.d);
        sbA.append(", iab=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public t1(h1 h1Var, x0 x0Var, a1 a1Var, FirstPartyData firstPartyData, k1 k1Var) {
        this.a = h1Var;
        this.b = x0Var;
        this.c = a1Var;
        this.d = firstPartyData;
        this.e = k1Var;
    }
}

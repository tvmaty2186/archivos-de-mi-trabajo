package com.vungle.ads.internal.model;

import defpackage.hq0;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l2 {

    @NotNull
    public static final k2 Companion = new k2();
    public final Boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ l2(int i2, Boolean bool, String str, String str2, String str3, String str4, String str5) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
    }

    public static final void a(l2 l2Var, kl1 kl1Var, j18 j18Var) {
        l2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || l2Var.a != null) {
            kl1Var.h(j18Var, 0, hq0.a, l2Var.a);
        }
        if (kl1Var.z(j18Var) || l2Var.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, l2Var.b);
        }
        if (kl1Var.z(j18Var) || l2Var.c != null) {
            kl1Var.h(j18Var, 2, uy9.a, l2Var.c);
        }
        if (kl1Var.z(j18Var) || l2Var.d != null) {
            kl1Var.h(j18Var, 3, uy9.a, l2Var.d);
        }
        if (kl1Var.z(j18Var) || l2Var.e != null) {
            kl1Var.h(j18Var, 4, uy9.a, l2Var.e);
        }
        if (!kl1Var.z(j18Var) && l2Var.f == null) {
            return;
        }
        kl1Var.h(j18Var, 5, uy9.a, l2Var.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return Intrinsics.b(this.a, l2Var.a) && Intrinsics.b(this.b, l2Var.b) && Intrinsics.b(this.c, l2Var.c) && Intrinsics.b(this.d, l2Var.d) && Intrinsics.b(this.e, l2Var.e) && Intrinsics.b(this.f, l2Var.f);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("GDPRSettings(isCountryDataProtected=");
        sbA.append(this.a);
        sbA.append(", consentTitle=");
        sbA.append(this.b);
        sbA.append(", consentMessage=");
        sbA.append(this.c);
        sbA.append(", consentMessageVersion=");
        sbA.append(this.d);
        sbA.append(", buttonAccept=");
        sbA.append(this.e);
        sbA.append(", buttonDeny=");
        return ij6.i(')', this.f, sbA);
    }
}

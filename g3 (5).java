package com.vungle.ads.internal.model;

import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g3 {

    @NotNull
    public static final f3 Companion = new f3();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ g3(int i2, String str, String str2, String str3) {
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
    }

    public static final void a(g3 g3Var, kl1 kl1Var, j18 j18Var) {
        g3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || g3Var.a != null) {
            kl1Var.h(j18Var, 0, uy9.a, g3Var.a);
        }
        if (kl1Var.z(j18Var) || g3Var.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, g3Var.b);
        }
        if (!kl1Var.z(j18Var) && g3Var.c == null) {
            return;
        }
        kl1Var.h(j18Var, 2, uy9.a, g3Var.c);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return Intrinsics.b(this.a, g3Var.a) && Intrinsics.b(this.b, g3Var.b) && Intrinsics.b(this.c, g3Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("OmSdkData(params=");
        sbA.append(this.a);
        sbA.append(", vendorKey=");
        sbA.append(this.b);
        sbA.append(", vendorURL=");
        return ij6.i(')', this.c, sbA);
    }

    public final String a() {
        return this.a;
    }
}

package com.vungle.ads.internal.model;

import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import defpackage.v06;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n1 {

    @NotNull
    public static final m1 Companion = new m1();
    public final String a;
    public String b;
    public final Long c;

    public /* synthetic */ n1(int i2, String str, String str2, Long l) {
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
            this.c = l;
        }
    }

    public static final void a(n1 n1Var, kl1 kl1Var, j18 j18Var) {
        n1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || n1Var.a != null) {
            kl1Var.h(j18Var, 0, uy9.a, n1Var.a);
        }
        if (kl1Var.z(j18Var) || n1Var.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, n1Var.b);
        }
        if (!kl1Var.z(j18Var) && n1Var.c == null) {
            return;
        }
        kl1Var.h(j18Var, 2, v06.a, n1Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Intrinsics.b(this.a, n1Var.a) && Intrinsics.b(this.b, n1Var.b) && Intrinsics.b(this.c, n1Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RequestExt(configExtension=");
        sbA.append(this.a);
        sbA.append(", signals=");
        sbA.append(this.b);
        sbA.append(", configLastValidatedTimestamp=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public n1(String str, String str2, Long l) {
        this.a = str;
        this.b = str2;
        this.c = l;
    }
}

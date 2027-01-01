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
public final class c0 {

    @NotNull
    public static final b0 Companion = new b0();
    public final Boolean a;
    public final String b;

    public /* synthetic */ c0(int i2, Boolean bool, String str) {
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
    }

    public static final void a(c0 c0Var, kl1 kl1Var, j18 j18Var) {
        c0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || c0Var.a != null) {
            kl1Var.h(j18Var, 0, hq0.a, c0Var.a);
        }
        if (!kl1Var.z(j18Var) && c0Var.b == null) {
            return;
        }
        kl1Var.h(j18Var, 1, uy9.a, c0Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.b(this.a, c0Var.a) && Intrinsics.b(this.b, c0Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ViewAbilityInfo(isEnabled=");
        sbA.append(this.a);
        sbA.append(", extraVast=");
        return ij6.i(')', this.b, sbA);
    }
}

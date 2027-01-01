package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hq0;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    @NotNull
    public static final e0 Companion = new e0();
    public final Boolean a;
    public final Boolean b;
    public final Integer c;

    public /* synthetic */ f0(int i2, Boolean bool, Boolean bool2, Integer num) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public static final void a(f0 f0Var, kl1 kl1Var, j18 j18Var) {
        f0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || f0Var.a != null) {
            kl1Var.h(j18Var, 0, hq0.a, f0Var.a);
        }
        if (kl1Var.z(j18Var) || f0Var.b != null) {
            kl1Var.h(j18Var, 1, hq0.a, f0Var.b);
        }
        if (!kl1Var.z(j18Var) && f0Var.c == null) {
            return;
        }
        kl1Var.h(j18Var, 2, h05.a, f0Var.c);
    }

    public final Boolean b() {
        return this.b;
    }

    public final Integer c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.b(this.a, f0Var.a) && Intrinsics.b(this.b, f0Var.b) && Intrinsics.b(this.c, f0Var.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("WebViewSettings(allowFileAccessFromFileUrls=");
        sbA.append(this.a);
        sbA.append(", allowUniversalAccessFromFileUrls=");
        sbA.append(this.b);
        sbA.append(", layerType=");
        return qub.i(sbA, this.c, ')');
    }

    public final Boolean a() {
        return this.a;
    }
}

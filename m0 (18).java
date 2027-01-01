package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    @NotNull
    public static final l0 Companion = new l0();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ m0(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            d94.R(i2, 7, k0.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static final void a(m0 m0Var, kl1 kl1Var, j18 j18Var) {
        m0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.o(j18Var, 0, m0Var.a);
        kl1Var.o(j18Var, 1, m0Var.b);
        kl1Var.o(j18Var, 2, m0Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.b(this.a, m0Var.a) && Intrinsics.b(this.b, m0Var.b) && Intrinsics.b(this.c, m0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AppNode(bundle=");
        sbA.append(this.a);
        sbA.append(", ver=");
        sbA.append(this.b);
        sbA.append(", appId=");
        return ij6.i(')', this.c, sbA);
    }

    public m0(String str, String str2, String str3) {
        qub.D(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}

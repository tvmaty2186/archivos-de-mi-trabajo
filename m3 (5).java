package com.vungle.ads.internal.model;

import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m3 {

    @NotNull
    public static final l3 Companion = new l3();
    public final String a;

    public /* synthetic */ m3(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public static final void a(m3 m3Var, kl1 kl1Var, j18 j18Var) {
        m3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (!kl1Var.z(j18Var) && m3Var.a == null) {
            return;
        }
        kl1Var.h(j18Var, 0, uy9.a, m3Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m3) && Intrinsics.b(this.a, ((m3) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return ij6.i(')', this.a, com.iab.omid.library.vungle.internal.l.a("RtbRequest(sdkUserAgent="));
    }

    public m3(String str) {
        this.a = str;
    }
}

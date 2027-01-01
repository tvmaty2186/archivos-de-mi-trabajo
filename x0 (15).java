package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x0 {

    @NotNull
    public static final w0 Companion = new w0();
    public final String a;

    public /* synthetic */ x0(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.a = str;
        } else {
            d94.R(i2, 1, v0.a.getDescriptor());
            throw null;
        }
    }

    public static final void a(x0 x0Var, kl1 kl1Var, j18 j18Var) {
        x0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.o(j18Var, 0, x0Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x0) && Intrinsics.b(this.a, ((x0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ij6.i(')', this.a, com.iab.omid.library.vungle.internal.l.a("CCPA(status="));
    }

    public x0(String str) {
        str.getClass();
        this.a = str;
    }
}

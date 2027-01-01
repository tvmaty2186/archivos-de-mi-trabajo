package com.vungle.ads.internal.model;

import defpackage.j18;
import defpackage.kl1;
import defpackage.v06;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f2 {

    @NotNull
    public static final e2 Companion = new e2();
    public final Long a;

    public /* synthetic */ f2(int i2, Long l) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
    }

    public static final void a(f2 f2Var, kl1 kl1Var, j18 j18Var) {
        f2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (!kl1Var.z(j18Var) && f2Var.a == null) {
            return;
        }
        kl1Var.h(j18Var, 0, v06.a, f2Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f2) && Intrinsics.b(this.a, ((f2) obj).a);
    }

    public final int hashCode() {
        Long l = this.a;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ConfigSettings(refreshTime=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public final Long a() {
        return this.a;
    }
}

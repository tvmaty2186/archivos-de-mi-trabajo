package com.vungle.ads.internal.model;

import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z {

    @NotNull
    public static final y Companion = new y();
    public final c0 a;

    public /* synthetic */ z(int i2, c0 c0Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = c0Var;
        }
    }

    public static final void a(z zVar, kl1 kl1Var, j18 j18Var) {
        zVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (!kl1Var.z(j18Var) && zVar.a == null) {
            return;
        }
        kl1Var.h(j18Var, 0, a0.a, zVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.b(this.a, ((z) obj).a);
    }

    public final int hashCode() {
        c0 c0Var = this.a;
        if (c0Var == null) {
            return 0;
        }
        return c0Var.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ViewAbility(om=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}

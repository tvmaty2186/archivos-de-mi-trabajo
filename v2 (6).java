package com.vungle.ads.internal.model;

import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v2 {

    @NotNull
    public static final u2 Companion = new u2();
    public final l2 a;
    public final p2 b;

    public /* synthetic */ v2(int i2, l2 l2Var, p2 p2Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = l2Var;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = p2Var;
        }
    }

    public static final void a(v2 v2Var, kl1 kl1Var, j18 j18Var) {
        v2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || v2Var.a != null) {
            kl1Var.h(j18Var, 0, j2.a, v2Var.a);
        }
        if (!kl1Var.z(j18Var) && v2Var.b == null) {
            return;
        }
        kl1Var.h(j18Var, 1, m2.a, v2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return Intrinsics.b(this.a, v2Var.a) && Intrinsics.b(this.b, v2Var.b);
    }

    public final int hashCode() {
        l2 l2Var = this.a;
        int iHashCode = (l2Var == null ? 0 : l2Var.hashCode()) * 31;
        p2 p2Var = this.b;
        return iHashCode + (p2Var != null ? p2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("UserPrivacy(gdpr=");
        sbA.append(this.a);
        sbA.append(", iab=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}

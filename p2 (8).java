package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p2 {

    @NotNull
    public static final n2 Companion = new n2();
    public final Integer a;

    public /* synthetic */ p2(int i2, Integer num) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
    }

    public static final void a(p2 p2Var, kl1 kl1Var, j18 j18Var) {
        p2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (!kl1Var.z(j18Var) && p2Var.a == null) {
            return;
        }
        kl1Var.h(j18Var, 0, h05.a, p2Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p2) && Intrinsics.b(this.a, ((p2) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return qub.i(com.iab.omid.library.vungle.internal.l.a("IABSettings(tcfStatus="), this.a, ')');
    }
}

package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d0 {
    public final v a;
    public final String b;
    public final a0 c;

    public d0(v vVar, String str, a0 a0Var) {
        vVar.getClass();
        str.getClass();
        this.a = vVar;
        this.b = str;
        this.c = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.a == d0Var.a && Intrinsics.b(this.b, d0Var.b) && Intrinsics.b(this.c, d0Var.c);
    }

    public final int hashCode() {
        int iD = y02.d(this.a.hashCode() * 31, 31, this.b);
        a0 a0Var = this.c;
        return iD + (a0Var == null ? 0 : a0Var.hashCode());
    }

    public final String toString() {
        return "Tracking(event=" + this.a + ", url=" + this.b + ", offset=" + this.c + ')';
    }
}

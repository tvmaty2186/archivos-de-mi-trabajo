package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n0 {
    public final Integer a;
    public final k0 b;
    public final i0 c;
    public final m0 d;

    public n0(Integer num, k0 k0Var, i0 i0Var, m0 m0Var) {
        this.a = num;
        this.b = k0Var;
        this.c = i0Var;
        this.d = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.b(this.a, n0Var.a) && Intrinsics.b(this.b, n0Var.b) && Intrinsics.b(this.c, n0Var.c) && Intrinsics.b(this.d, n0Var.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        k0 k0Var = this.b;
        int iHashCode2 = (iHashCode + (k0Var == null ? 0 : k0Var.hashCode())) * 31;
        i0 i0Var = this.c;
        int iHashCode3 = (iHashCode2 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        m0 m0Var = this.d;
        return iHashCode3 + (m0Var != null ? m0Var.hashCode() : 0);
    }

    public final String toString() {
        return "DECRenderingData(appNameFontSize=" + this.a + ", decCTA=" + this.b + ", decAppIcon=" + this.c + ", decRating=" + this.d + ')';
    }
}

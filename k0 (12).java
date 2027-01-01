package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class k0 {

    @NotNull
    public static final l.b Companion = new l.b();
    public final Float a;
    public final Long b;

    public /* synthetic */ k0(int i2, Float f, Long l) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = f;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.b(this.a, k0Var.a) && Intrinsics.b(this.b, k0Var.b);
    }

    public final int hashCode() {
        Float f = this.a;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "CreativeRenderingCheckConfig(opacityRate=" + this.a + ", captureDelayMillis=" + this.b + ')';
    }
}

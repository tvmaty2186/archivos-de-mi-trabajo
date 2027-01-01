package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class m0 {

    @NotNull
    public static final m.b Companion = new m.b();
    public final String a;
    public final k0 b;

    public /* synthetic */ m0(int i2, String str, k0 k0Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = k0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.b(this.a, m0Var.a) && Intrinsics.b(this.b, m0Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        k0 k0Var = this.b;
        return iHashCode + (k0Var != null ? k0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CreativeRenderingCheckEvent(eventLink=" + this.a + ", config=" + this.b + ')';
    }
}

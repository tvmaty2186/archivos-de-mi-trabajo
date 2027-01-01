package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.gc9;
import defpackage.ij6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class e1 {

    @NotNull
    public static final v.b Companion = new v.b();
    public final String a;

    public e1(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.a = str;
        } else {
            d94.R(i2, 1, d1.b);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && Intrinsics.b(this.a, ((e1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ij6.i(')', this.a, new StringBuilder("GradientColor(color="));
    }
}

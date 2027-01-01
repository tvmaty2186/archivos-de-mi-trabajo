package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.jl5;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j0 {
    public final Integer a;
    public final List b;

    public j0(Integer num, List list) {
        list.getClass();
        this.a = num;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.b(this.a, j0Var.a) && Intrinsics.b(this.b, j0Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.b.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DECBorder(borderWidth=");
        sb.append(this.a);
        sb.append(", gradient=");
        return jl5.k(sb, this.b, ')');
    }
}

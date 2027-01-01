package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import defpackage.jl5;
import defpackage.ly;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class u0 {

    @NotNull
    public static final q.b Companion = new q.b();
    public static final KSerializer[] c = {null, new ly(d1.a, 0)};
    public final Integer a;
    public final List b;

    public /* synthetic */ u0(int i2, Integer num, List list) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.b(this.a, u0Var.a) && Intrinsics.b(this.b, u0Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DECBorderSerializable(borderWidth=");
        sb.append(this.a);
        sb.append(", gradient=");
        return jl5.k(sb, this.b, ')');
    }
}

package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import defpackage.qub;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class s0 {

    @NotNull
    public static final p.b Companion = new p.b();
    public final String a;
    public final Integer b;

    public /* synthetic */ s0(int i2, String str, Integer num) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Intrinsics.b(this.a, s0Var.a) && Intrinsics.b(this.b, s0Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DECAppNameSerializable(text=");
        sb.append(this.a);
        sb.append(", fontSize=");
        return qub.i(sb, this.b, ')');
    }
}

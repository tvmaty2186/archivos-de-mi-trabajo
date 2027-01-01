package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m0 {
    public final Float a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public m0(Float f, String str, String str2, int i2, int i3) {
        this.a = f;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.b(this.a, m0Var.a) && this.b.equals(m0Var.b) && this.c.equals(m0Var.c) && this.d == m0Var.d && this.e == m0Var.e;
    }

    public final int hashCode() {
        Float f = this.a;
        return Integer.hashCode(this.e) + ij6.d(this.d, y02.d(y02.d((f == null ? 0 : f.hashCode()) * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DECRating(value=");
        sb.append(this.a);
        sb.append(", foregroundColor=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        sb.append(this.c);
        sb.append(", size=");
        sb.append(this.d);
        sb.append(", fontSize=");
        return v10.g(sb, this.e, ')');
    }
}

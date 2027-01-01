package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.internal.n0;
import defpackage.ij6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final n0 a;
    public final String b;

    public c(n0 n0Var, String str) {
        n0Var.getClass();
        this.a = n0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.b(this.a, cVar.a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FetchState(sdkInitResult=");
        sb.append(this.a);
        sb.append(", fetchType=");
        return ij6.i(')', this.b, sb);
    }
}

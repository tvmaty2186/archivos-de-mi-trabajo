package com.moloco.sdk.internal.services.init;

import defpackage.dv9;
import defpackage.ij6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final String a;

    public a(String str) {
        str.getClass();
        this.a = str;
    }

    public final String a() {
        return dv9.l(new StringBuilder(), this.a, "___v1");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.b(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ij6.i(')', this.a, new StringBuilder("CacheKey(appKey="));
    }
}

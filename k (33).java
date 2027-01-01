package com.moloco.sdk.acm;

import defpackage.jl5;
import defpackage.y02;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k {
    public final String a;
    public String b;
    public long c;
    public final Map d;

    public k(String str, String str2, long j, Map map) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.b(this.a, kVar.a) && Intrinsics.b(this.b, kVar.b) && this.c == kVar.c && this.d.equals(kVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ACMConfig(appId=");
        sb.append(this.a);
        sb.append(", postAnalyticsUrl=");
        sb.append(this.b);
        sb.append(", requestPeriodSeconds=");
        sb.append(this.c);
        sb.append(", clientOptions=");
        return jl5.l(sb, this.d, ')');
    }
}

package com.moloco.sdk.acm;

import android.content.Context;
import defpackage.jl5;
import defpackage.y02;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public final String a;
    public final String b;
    public final Context c;
    public final long d;
    public final Map e;

    public g(String str, String str2, Context context, long j, Map map) {
        str.getClass();
        str2.getClass();
        context.getClass();
        this.a = str;
        this.b = str2;
        this.c = context;
        this.d = j;
        this.e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.b(this.a, gVar.a) && Intrinsics.b(this.b, gVar.b) && Intrinsics.b(this.c, gVar.c) && this.d == gVar.d && this.e.equals(gVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + y02.c((this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitConfig(appId=");
        sb.append(this.a);
        sb.append(", postAnalyticsUrl=");
        sb.append(this.b);
        sb.append(", context=");
        sb.append(this.c);
        sb.append(", requestPeriodSeconds=");
        sb.append(this.d);
        sb.append(", clientOptions=");
        return jl5.l(sb, this.e, ')');
    }
}

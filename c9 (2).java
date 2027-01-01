package io.adjoe.core.net;

import defpackage.dv9;
import defpackage.ij6;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeParams;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c9 {
    public final String a;
    public final d9 b;
    public final Map c;
    public final Map d;
    public final PlaytimeParams e;
    public final String f;

    /* JADX WARN: Illegal instructions before constructor call */
    public c9(String str, d9 d9Var, Map map, HashMap map2, PlaytimeParams playtimeParams, int i2) {
        d9 d9Var2 = (i2 & 2) != 0 ? d9.USER : d9Var;
        Map mapD = (i2 & 4) != 0 ? kotlin.collections.b.d() : map;
        Map mapD2 = (i2 & 8) != 0 ? kotlin.collections.b.d() : map2;
        playtimeParams = (i2 & 16) != 0 ? null : playtimeParams;
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        this(str, d9Var2, mapD, mapD2, playtimeParams, io.adjoe.sdk.internal.o.a(System.currentTimeMillis()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) obj;
        return Intrinsics.b(this.a, c9Var.a) && this.b == c9Var.b && Intrinsics.b(this.c, c9Var.c) && Intrinsics.b(this.d, c9Var.d) && Intrinsics.b(this.e, c9Var.e) && Intrinsics.b(this.f, c9Var.f);
    }

    public final int hashCode() {
        int iB = dv9.b(this.d, dv9.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31);
        PlaytimeParams playtimeParams = this.e;
        int iHashCode = (iB + (playtimeParams == null ? 0 : playtimeParams.hashCode())) * 31;
        String str = this.f;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeEvent(name=");
        sb.append(this.a);
        sb.append(", channel=");
        sb.append(this.b);
        sb.append(", extras=");
        sb.append(this.c);
        sb.append(", contexts=");
        sb.append(this.d);
        sb.append(", params=");
        sb.append(this.e);
        sb.append(", timestamp=");
        return ij6.i(')', this.f, sb);
    }

    public c9(String str, d9 d9Var, Map map, Map map2, PlaytimeParams playtimeParams, String str2) {
        str.getClass();
        d9Var.getClass();
        map.getClass();
        map2.getClass();
        this.a = str;
        this.b = d9Var;
        this.c = map;
        this.d = map2;
        this.e = playtimeParams;
        this.f = str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c9(String str, d9 d9Var, HashMap map, HashMap map2, PlaytimeParams playtimeParams) {
        this(str, d9Var, map, map2, playtimeParams, io.adjoe.sdk.internal.o.a(System.currentTimeMillis()));
        str.getClass();
        d9Var.getClass();
        map.getClass();
        map2.getClass();
        LogTag logTag = io.adjoe.sdk.internal.o.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c9(String str, d9 d9Var) {
        this(str, d9Var, kotlin.collections.b.d(), (HashMap) null, (PlaytimeParams) null, 56);
        str.getClass();
        d9Var.getClass();
    }
}

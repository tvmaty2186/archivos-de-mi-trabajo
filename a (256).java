package com.moloco.sdk.acm.db;

import defpackage.jl5;
import defpackage.y02;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final long a;
    public final String b;
    public final long c;
    public final c d;
    public final Long e;
    public final List f;

    public a(long j, String str, long j2, c cVar, Long l, List list) {
        str.getClass();
        cVar.getClass();
        list.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = cVar;
        this.e = l;
        this.f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && Intrinsics.b(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && Intrinsics.b(this.e, aVar.e) && Intrinsics.b(this.f, aVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + y02.c(y02.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31;
        Long l = this.e;
        return this.f.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventEntity(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", timestamp=");
        sb.append(this.c);
        sb.append(", eventType=");
        sb.append(this.d);
        sb.append(", data=");
        sb.append(this.e);
        sb.append(", tags=");
        return jl5.k(sb, this.f, ')');
    }
}

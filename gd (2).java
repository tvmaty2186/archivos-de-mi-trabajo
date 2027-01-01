package io.adjoe.core.net;

import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gd extends i1 implements Comparable {
    public int a;
    public String b;
    public long c;
    public long d;
    public String e;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i2 = this.a;
        int i3 = ((gd) obj).a;
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gd.class != obj.getClass()) {
            return false;
        }
        gd gdVar = (gd) obj;
        if (this.a == gdVar.a && this.c == gdVar.c && this.d == gdVar.d && io.adjoe.sdk.internal.o.a(this.b, gdVar.b)) {
            return io.adjoe.sdk.internal.o.a(this.e, gdVar.e);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.a * 31;
        String str = this.b;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.c;
        int i3 = (((i2 + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i4 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.e;
        return i4 + (str2 != null ? str2.hashCode() : 0);
    }
}

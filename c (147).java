package com.moloco.sdk.internal.ilrd;

import defpackage.d94;
import defpackage.gc9;
import defpackage.ij6;
import defpackage.v10;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class c {

    @NotNull
    public static final a.b Companion = new a.b();
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public c(int i2, long j, int i3, int i4, int i5, int i6, int i7) {
        if (63 != (i2 & 63)) {
            d94.R(i2, 63, b.b);
            throw null;
        }
        this.a = j;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
    }

    public static c a(c cVar, long j, int i2, int i3, int i4, int i5, int i6, int i7) {
        if ((i7 & 2) != 0) {
            i2 = cVar.b;
        }
        int i8 = i2;
        if ((i7 & 4) != 0) {
            i3 = cVar.c;
        }
        int i9 = i3;
        if ((i7 & 8) != 0) {
            i4 = cVar.d;
        }
        return new c(i8, i9, i4, j, (i7 & 16) != 0 ? cVar.e : i5, (i7 & 32) != 0 ? cVar.f : i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImpressionCounts(lastEventReceivedTs=");
        sb.append(this.a);
        sb.append(", banner=");
        sb.append(this.b);
        sb.append(", mrec=");
        sb.append(this.c);
        sb.append(", native=");
        sb.append(this.d);
        sb.append(", interstitial=");
        sb.append(this.e);
        sb.append(", rewarded=");
        return v10.g(sb, this.f, ')');
    }

    public c(int i2, int i3, int i4, long j, int i5, int i6) {
        this.a = j;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}

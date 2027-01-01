package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c4a {
    public final int a;
    public final int b;
    public final String c;

    public c4a(int i2, int i3, String str) {
        str.getClass();
        this.a = i2;
        this.b = i3;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4a)) {
            return false;
        }
        c4a c4aVar = (c4a) obj;
        return this.a == c4aVar.a && this.b == c4aVar.b && Intrinsics.b(this.c, c4aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return dv9.l(jl5.m(this.a, this.b, "SynchronousEvent(surfaceId=", ", viewTag=", ", eventName="), this.c, ")");
    }
}

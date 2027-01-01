package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ro {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public ro(String str, int i2, int i3, Object obj) {
        str.getClass();
        this.a = obj;
        this.b = i2;
        this.c = i3;
        this.d = str;
        if (i2 <= i3) {
            return;
        }
        zg0.p("Reversed range is not supported");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ro)) {
            return false;
        }
        ro roVar = (ro) obj;
        return Intrinsics.b(this.a, roVar.a) && this.b == roVar.b && this.c == roVar.c && Intrinsics.b(this.d, roVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + ij6.d(this.c, ij6.d(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return ij6.i(')', this.d, sb);
    }

    public ro(Object obj, int i2, int i3) {
        this("", i2, i3, obj);
    }
}

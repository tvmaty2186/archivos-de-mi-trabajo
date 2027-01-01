package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class sr {
    public final int a;
    public final byte[] b;
    public final String c;

    public sr(int i2, String str, byte[] bArr) {
        str.getClass();
        this.a = i2;
        this.b = bArr;
        this.c = str;
    }

    public final byte[] a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr)) {
            return false;
        }
        sr srVar = (sr) obj;
        return this.a == srVar.a && this.b.equals(srVar.b) && Intrinsics.b(this.c, srVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((Arrays.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmHttpResponse(status=");
        sb.append(this.a);
        sb.append(", bytes=");
        sb.append(Arrays.toString(this.b));
        sb.append(", traceId=");
        return ij6.i(')', this.c, sb);
    }
}

package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f34 {
    public final Bitmap a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;

    public f34(Bitmap bitmap, int i2, int i3, long j, long j2) {
        bitmap.getClass();
        this.a = bitmap;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f34)) {
            return false;
        }
        f34 f34Var = (f34) obj;
        return Intrinsics.b(this.a, f34Var.a) && this.b == f34Var.b && this.c == f34Var.c && this.d == f34Var.d && this.e == f34Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + y02.c(ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameData(bitmap=");
        sb.append(this.a);
        sb.append(", frameId=");
        sb.append(this.b);
        sb.append(", threadId=");
        sb.append(this.c);
        sb.append(", beginTimestamp=");
        sb.append(this.d);
        return do3.l(sb, this.e, ", endTimestamp=", ")");
    }
}

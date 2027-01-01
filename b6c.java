package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b6c {
    public final Bitmap.Config a;
    public final int b;
    public final int c;
    public final a6c d;

    public b6c(int i2, int i3, a6c a6cVar) {
        Bitmap.Config config = Bitmap.Config.RGB_565;
        config.getClass();
        this.a = config;
        this.b = i2;
        this.c = i3;
        this.d = a6cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6c)) {
            return false;
        }
        b6c b6cVar = (b6c) obj;
        return this.a == b6cVar.a && this.b == b6cVar.b && this.c == b6cVar.c && Intrinsics.b(this.d, b6cVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Config(bitmapConfig=" + this.a + ", minDimensionPx=" + this.b + ", maxDimensionPx=" + this.c + ", scalingStrategy=" + this.d + ')';
    }
}

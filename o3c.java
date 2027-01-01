package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class o3c {
    public final Object a;
    public final Bitmap b;

    public /* synthetic */ o3c(Bitmap bitmap, int i2) {
        this((Object) null, (i2 & 2) != 0 ? null : bitmap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3c)) {
            return false;
        }
        o3c o3cVar = (o3c) obj;
        return Intrinsics.b(this.a, o3cVar.a) && Intrinsics.b(this.b, o3cVar.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Bitmap bitmap = this.b;
        return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        return "CollectResult(result=" + this.a + ", bitmapToRecycle=" + this.b + ')';
    }

    public o3c(Object obj, Bitmap bitmap) {
        this.a = obj;
        this.b = bitmap;
    }
}

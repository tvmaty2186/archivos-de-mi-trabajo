package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pb3 extends zt4 {
    public final Drawable a;
    public final vt4 b;
    public final Throwable c;

    public pb3(Drawable drawable, vt4 vt4Var, Throwable th) {
        this.a = drawable;
        this.b = vt4Var;
        this.c = th;
    }

    @Override // defpackage.zt4
    public final vt4 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb3)) {
            return false;
        }
        pb3 pb3Var = (pb3) obj;
        return Intrinsics.b(this.a, pb3Var.a) && Intrinsics.b(this.b, pb3Var.b) && this.c.equals(pb3Var.c);
    }

    public final int hashCode() {
        Drawable drawable = this.a;
        int iHashCode = drawable != null ? drawable.hashCode() : 0;
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }
}

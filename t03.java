package defpackage;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t03 extends ok3 {
    public final Drawable a;
    public final boolean b;
    public final DataSource c;

    public t03(Drawable drawable, boolean z, DataSource dataSource) {
        this.a = drawable;
        this.b = z;
        this.c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t03)) {
            return false;
        }
        t03 t03Var = (t03) obj;
        return Intrinsics.b(this.a, t03Var.a) && this.b == t03Var.b && this.c == t03Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + qub.a(this.a.hashCode() * 31, 31, this.b);
    }
}

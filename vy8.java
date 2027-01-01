package defpackage;

import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vy8 {
    public final String a;
    public final String b;
    public final String c;
    public of5 d;
    public final Matrix e = new Matrix();
    public int f;

    public vy8(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy8)) {
            return false;
        }
        vy8 vy8Var = (vy8) obj;
        return this.a.equals(vy8Var.a) && this.b.equals(vy8Var.b) && Intrinsics.b(this.c, vy8Var.c);
    }

    public final int hashCode() {
        int iD = y02.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return dv9.l(dv9.o("ItemData(title=", this.a, ", content=", this.b, ", price="), this.c, ")");
    }
}

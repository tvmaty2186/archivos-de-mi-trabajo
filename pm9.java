package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pm9 implements a38 {
    public final z26 a;
    public int b;
    public Bitmap.Config c;

    public pm9(z26 z26Var) {
        this.a = z26Var;
    }

    @Override // defpackage.a38
    public final void a() {
        this.a.v(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pm9) {
            pm9 pm9Var = (pm9) obj;
            if (this.b == pm9Var.b && hya.m(this.c, pm9Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b * 31;
        Bitmap.Config config = this.c;
        return i2 + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return qm9.c(this.b, this.c);
    }
}

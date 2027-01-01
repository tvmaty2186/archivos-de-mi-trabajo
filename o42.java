package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o42 {
    public final String a;
    public final ox3 b;
    public final ox3 c;
    public final int d;
    public final int e;

    public o42(String str, ox3 ox3Var, ox3 ox3Var2, int i2, int i3) {
        jna.d(i2 == 0 || i3 == 0);
        if (TextUtils.isEmpty(str)) {
            gx8.c();
            throw null;
        }
        this.a = str;
        ox3Var.getClass();
        this.b = ox3Var;
        ox3Var2.getClass();
        this.c = ox3Var2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o42.class == obj.getClass()) {
            o42 o42Var = (o42) obj;
            if (this.d == o42Var.d && this.e == o42Var.e && this.a.equals(o42Var.a) && this.b.equals(o42Var.b) && this.c.equals(o42Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + y02.d((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

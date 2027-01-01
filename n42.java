package defpackage;

import android.text.TextUtils;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n42 {
    public final String a;
    public final b b;
    public final b c;
    public final int d;
    public final int e;

    public n42(String str, b bVar, b bVar2, int i2, int i3) {
        bxb.h(i2 == 0 || i3 == 0);
        if (TextUtils.isEmpty(str)) {
            gx8.c();
            throw null;
        }
        this.a = str;
        bVar.getClass();
        this.b = bVar;
        bVar2.getClass();
        this.c = bVar2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n42.class == obj.getClass()) {
            n42 n42Var = (n42) obj;
            if (this.d == n42Var.d && this.e == n42Var.e && this.a.equals(n42Var.a) && this.b.equals(n42Var.b) && this.c.equals(n42Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + y02.d((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

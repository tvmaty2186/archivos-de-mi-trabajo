package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gc6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public gc6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == gc6.class) {
            gc6 gc6Var = (gc6) obj;
            if (TextUtils.equals(this.a, gc6Var.a) && this.b == gc6Var.b && this.c == gc6Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((y02.d(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}

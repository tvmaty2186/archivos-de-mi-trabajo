package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ju7 {
    public final yp3 a;

    static {
        new SparseBooleanArray();
        bxb.m(!false);
        jya.J(0);
    }

    public ju7(yp3 yp3Var) {
        this.a = yp3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ju7) {
            return this.a.equals(((ju7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

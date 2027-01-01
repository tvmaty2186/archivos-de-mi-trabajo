package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class iu7 implements ku0 {
    public final zp3 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        jna.h(!false);
        new zp3(sparseBooleanArray);
    }

    public iu7(zp3 zp3Var) {
        this.a = zp3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iu7) {
            return this.a.equals(((iu7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

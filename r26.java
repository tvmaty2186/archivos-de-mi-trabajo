package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r26 {
    public final v16 a;
    public final Throwable b;

    public r26(v16 v16Var) {
        this.a = v16Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r26)) {
            return false;
        }
        r26 r26Var = (r26) obj;
        v16 v16Var = this.a;
        if (v16Var != null && v16Var == r26Var.a) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || r26Var.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public r26(Throwable th) {
        this.b = th;
        this.a = null;
    }
}

package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gl0 extends rr4 {
    public final byte[] b;

    public gl0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gl0.class != obj.getClass()) {
            return false;
        }
        gl0 gl0Var = (gl0) obj;
        return this.a.equals(gl0Var.a) && Arrays.equals(this.b, gl0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + y02.d(527, 31, this.a);
    }
}

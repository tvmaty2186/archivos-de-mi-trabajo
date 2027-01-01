package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q83 {
    public final y83 a;
    public final byte[] b;

    public q83(y83 y83Var, byte[] bArr) {
        if (y83Var == null) {
            j2b.o("encoding is null");
            throw null;
        }
        if (bArr == null) {
            j2b.o("bytes is null");
            throw null;
        }
        this.a = y83Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q83)) {
            return false;
        }
        q83 q83Var = (q83) obj;
        if (this.a.equals(q83Var.a)) {
            return Arrays.equals(this.b, q83Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

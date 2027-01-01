package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b78 extends rr4 {
    public final String b;
    public final byte[] c;

    public b78(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b78.class != obj.getClass()) {
            return false;
        }
        b78 b78Var = (b78) obj;
        return this.b.equals(b78Var.b) && Arrays.equals(this.c, b78Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + y02.d(527, 31, this.b);
    }

    @Override // defpackage.rr4
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}

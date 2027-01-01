package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sp extends rr4 {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public sp(String str, String str2, int i2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = bArr;
    }

    @Override // defpackage.tj6
    public final void a(zd6 zd6Var) {
        zd6Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sp.class != obj.getClass()) {
            return false;
        }
        sp spVar = (sp) obj;
        return this.d == spVar.d && this.b.equals(spVar.b) && Objects.equals(this.c, spVar.c) && Arrays.equals(this.e, spVar.e);
    }

    public final int hashCode() {
        int iD = y02.d((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((iD + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.rr4
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}

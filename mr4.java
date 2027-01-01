package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mr4 implements tj6 {
    public final byte[] a;
    public final String b;
    public final String c;

    public mr4(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.tj6
    public final void a(zd6 zd6Var) {
        String str = this.b;
        if (str != null) {
            zd6Var.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mr4.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((mr4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return js1.k(dv9.o("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), "\"", this.a.length);
    }
}

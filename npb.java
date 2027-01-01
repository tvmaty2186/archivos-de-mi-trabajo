package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class npb {
    public final String a;
    public final int b;

    public npb(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.a = null;
        this.b = 1;
    }

    public final String a() {
        String str;
        int i2 = this.b;
        if (i2 == 0) {
            return this.a;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        if (i2 != 0) {
            str = i2 != 1 ? "Unknown" : "ArrayBuffer";
        } else {
            str = "String";
        }
        throw new IllegalStateException(ij6.q(sb, str, " expected, but got ", "String"));
    }

    public npb(String str) {
        this.a = str;
        this.b = 0;
    }
}

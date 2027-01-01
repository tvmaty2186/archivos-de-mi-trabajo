package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class aha {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public aha(int i2, byte[] bArr, int i3, int i4) {
        this.a = i2;
        this.b = bArr;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aha.class != obj.getClass()) {
            return false;
        }
        aha ahaVar = (aha) obj;
        return this.a == ahaVar.a && this.c == ahaVar.c && this.d == ahaVar.d && Arrays.equals(this.b, ahaVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}

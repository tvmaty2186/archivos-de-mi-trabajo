package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xha implements ku0 {
    public final int a;
    public final vga b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    public xha(vga vgaVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = vgaVar.a;
        this.a = i2;
        boolean z2 = false;
        jna.d(i2 == iArr.length && i2 == zArr.length);
        this.b = vgaVar;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xha.class == obj.getClass()) {
            xha xhaVar = (xha) obj;
            if (this.c == xhaVar.c && this.b.equals(xhaVar.b) && Arrays.equals(this.d, xhaVar.d) && Arrays.equals(this.e, xhaVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}

package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wha {
    public final int a;
    public final uga b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        jya.J(0);
        jya.J(1);
        jya.J(3);
        jya.J(4);
    }

    public wha(uga ugaVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = ugaVar.a;
        this.a = i2;
        boolean z2 = false;
        bxb.h(i2 == iArr.length && i2 == zArr.length);
        this.b = ugaVar;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean a(int i2) {
        return this.d[i2] == 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wha.class == obj.getClass()) {
            wha whaVar = (wha) obj;
            if (this.c == whaVar.c && this.b.equals(whaVar.b) && Arrays.equals(this.d, whaVar.d) && Arrays.equals(this.e, whaVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}

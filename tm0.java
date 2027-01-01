package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class tm0 implements Cloneable {
    public int b = 0;
    public int[] a = new int[1];

    public final void a(boolean z) {
        c(this.b + 1);
        if (z) {
            int[] iArr = this.a;
            int i2 = this.b;
            int i3 = i2 / 32;
            iArr[i3] = (1 << (i2 & 31)) | iArr[i3];
        }
        this.b++;
    }

    public final void b(int i2, int i3) {
        if (i3 < 0 || i3 > 32) {
            zg0.p("Num bits must be between 0 and 32");
            return;
        }
        c(this.b + i3);
        while (i3 > 0) {
            boolean z = true;
            if (((i2 >> (i3 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i3--;
        }
    }

    public final void c(int i2) {
        int[] iArr = this.a;
        if (i2 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i2 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.a = iArr2;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.a.clone();
        int i2 = this.b;
        tm0 tm0Var = new tm0();
        tm0Var.a = iArr;
        tm0Var.b = i2;
        return tm0Var;
    }

    public final boolean d(int i2) {
        return (this.a[i2 / 32] & (1 << (i2 & 31))) != 0;
    }

    public final int e() {
        return (this.b + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tm0)) {
            return false;
        }
        tm0 tm0Var = (tm0) obj;
        return this.b == tm0Var.b && Arrays.equals(this.a, tm0Var.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + (this.b * 31);
    }

    public final String toString() {
        int i2 = this.b;
        StringBuilder sb = new StringBuilder((i2 / 8) + i2 + 1);
        for (int i3 = 0; i3 < this.b; i3++) {
            if ((i3 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(d(i3) ? 'X' : '.');
        }
        return sb.toString();
    }
}

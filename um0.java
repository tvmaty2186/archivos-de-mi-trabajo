package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class um0 implements Cloneable {
    public final int a;
    public final int b;
    public final int c;
    public final int[] d;

    public um0(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            zg0.p("Both dimensions must be greater than 0");
            throw null;
        }
        this.a = i2;
        this.b = i3;
        int i4 = (i2 + 31) / 32;
        this.c = i4;
        this.d = new int[i4 * i3];
    }

    public final boolean a(int i2, int i3) {
        return ((this.d[(i2 / 32) + (i3 * this.c)] >>> (i2 & 31)) & 1) != 0;
    }

    public final void b(int i2, int i3) {
        int i4 = (i2 / 32) + (i3 * this.c);
        int[] iArr = this.d;
        iArr[i4] = (1 << (i2 & 31)) | iArr[i4];
    }

    public final void c(int i2, int i3, int i4, int i5) {
        if (i3 < 0 || i2 < 0) {
            zg0.p("Left and top must be nonnegative");
            return;
        }
        if (i5 <= 0 || i4 <= 0) {
            zg0.p("Height and width must be at least 1");
            return;
        }
        int i6 = i4 + i2;
        int i7 = i5 + i3;
        if (i7 > this.b || i6 > this.a) {
            zg0.p("The region must fit inside the matrix");
            return;
        }
        while (i3 < i7) {
            int i8 = this.c * i3;
            for (int i9 = i2; i9 < i6; i9++) {
                int i10 = (i9 / 32) + i8;
                int[] iArr = this.d;
                iArr[i10] = iArr[i10] | (1 << (i9 & 31));
            }
            i3++;
        }
    }

    public final Object clone() {
        return new um0((int[]) this.d.clone(), this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof um0)) {
            return false;
        }
        um0 um0Var = (um0) obj;
        return this.a == um0Var.a && this.b == um0Var.b && this.c == um0Var.c && Arrays.equals(this.d, um0Var.d);
    }

    public final int hashCode() {
        int i2 = this.a;
        return Arrays.hashCode(this.d) + ((((k5c.b(i2, 31, i2, 31) + this.b) * 31) + this.c) * 31);
    }

    public final String toString() {
        int i2 = this.a;
        int i3 = this.b;
        StringBuilder sb = new StringBuilder((i2 + 1) * i3);
        for (int i4 = 0; i4 < i3; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                sb.append(a(i5, i4) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public um0(int[] iArr, int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = iArr;
    }
}

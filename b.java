package defpackage;

import java.io.EOFException;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b {
    public static final byte[] a = c94.c("0123456789abcdef");

    public static final xs0 a(bt0 bt0Var, xs0 xs0Var) {
        bt0Var.getClass();
        xs0Var.getClass();
        xs0Var.getClass();
        if (xs0Var == rv.a) {
            xs0Var = new xs0();
        }
        if (xs0Var.a != null) {
            j2b.h("already attached to a buffer");
            return null;
        }
        xs0Var.a = bt0Var;
        xs0Var.b = true;
        return xs0Var;
    }

    public static final byte[] b() {
        return a;
    }

    public static final String c(bt0 bt0Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (bt0Var.r(j2) == 13) {
                String string = bt0Var.readString(j2, Charsets.UTF_8);
                bt0Var.skip(2L);
                return string;
            }
        }
        String string2 = bt0Var.readString(j, Charsets.UTF_8);
        bt0Var.skip(1L);
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    public static final int d(bt0 bt0Var, jh7 jh7Var, boolean z) {
        int i2;
        int i3;
        int i4;
        ba9 ba9Var;
        int i5;
        jh7Var.getClass();
        ba9 ba9Var2 = bt0Var.a;
        if (ba9Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = ba9Var2.a;
        int i6 = ba9Var2.b;
        int i7 = ba9Var2.c;
        int[] iArr = jh7Var.b;
        ba9 ba9Var3 = ba9Var2;
        int i8 = -1;
        int i9 = 0;
        loop0: while (true) {
            int i10 = i9 + 1;
            int i11 = iArr[i9];
            int i12 = i9 + 2;
            int i13 = iArr[i10];
            if (i13 != -1) {
                i8 = i13;
            }
            if (ba9Var3 == null) {
                break;
            }
            if (i11 >= 0) {
                int i14 = i6 + 1;
                int i15 = bArr[i6] & 255;
                int i16 = i12 + i11;
                while (i12 != i16) {
                    if (i15 == iArr[i12]) {
                        i2 = iArr[i12 + i11];
                        if (i14 == i7) {
                            ba9Var3 = ba9Var3.f;
                            ba9Var3.getClass();
                            int i17 = ba9Var3.b;
                            byte[] bArr2 = ba9Var3.a;
                            i3 = ba9Var3.c;
                            if (ba9Var3 == ba9Var2) {
                                i4 = i17;
                                bArr = bArr2;
                                ba9Var3 = null;
                            } else {
                                i4 = i17;
                                bArr = bArr2;
                            }
                        } else {
                            i3 = i7;
                            i4 = i14;
                        }
                        if (i2 >= 0) {
                            return i2;
                        }
                        int i18 = i3;
                        i9 = -i2;
                        i6 = i4;
                        i7 = i18;
                    } else {
                        i12++;
                    }
                }
                return i8;
            }
            int i19 = (i11 * (-1)) + i12;
            while (true) {
                int i20 = i6 + 1;
                int i21 = i12 + 1;
                if ((bArr[i6] & 255) == iArr[i12]) {
                    boolean z2 = i21 == i19;
                    if (i20 == i7) {
                        ba9Var3.getClass();
                        ba9 ba9Var4 = ba9Var3.f;
                        ba9Var4.getClass();
                        i4 = ba9Var4.b;
                        byte[] bArr3 = ba9Var4.a;
                        i5 = ba9Var4.c;
                        if (ba9Var4 != ba9Var2) {
                            ba9Var = ba9Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            ba9Var = null;
                        }
                    } else {
                        ba9Var = ba9Var3;
                        i5 = i7;
                        i4 = i20;
                    }
                    if (z2) {
                        i2 = iArr[i21];
                        int i22 = i5;
                        ba9Var3 = ba9Var;
                        i3 = i22;
                        break;
                    }
                    i6 = i4;
                    i7 = i5;
                    ba9Var3 = ba9Var;
                    i12 = i21;
                }
                return i8;
            }
            if (i2 >= 0) {
                return i2;
            }
            int i110 = i3;
            i9 = -i2;
            i6 = i4;
            i7 = i110;
        }
        if (z) {
            return -2;
        }
        return i8;
    }
}

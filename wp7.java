package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wp7 extends vl9 {
    public final hl7 m = new hl7();
    public final hl7 n = new hl7();
    public final vp7 o = new vp7(0);
    public Inflater p;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    @Override // defpackage.vl9
    public final l1a b(byte[] bArr, int i2, boolean z) {
        char c;
        bx1 bx1Var;
        int i3;
        int i4;
        int iQ;
        int i5;
        int i6;
        int iS;
        hl7 hl7Var = this.m;
        hl7Var.y(bArr, i2);
        char c2 = 255;
        if (hl7Var.a() > 0 && (hl7Var.a[hl7Var.b] & 255) == 120) {
            if (this.p == null) {
                this.p = new Inflater();
            }
            Inflater inflater = this.p;
            hl7 hl7Var2 = this.n;
            if (iya.v(hl7Var, hl7Var2, inflater)) {
                hl7Var.y(hl7Var2.a, hl7Var2.c);
            }
        }
        vp7 vp7Var = this.o;
        int i7 = 0;
        vp7Var.c = 0;
        int[] iArr = vp7Var.a;
        hl7 hl7Var3 = (hl7) vp7Var.f4401i;
        vp7Var.d = 0;
        vp7Var.e = 0;
        vp7Var.f = 0;
        vp7Var.g = 0;
        vp7Var.f4400h = 0;
        hl7Var3.x(0);
        vp7Var.b = false;
        ArrayList arrayList = new ArrayList();
        while (hl7Var.a() >= 3) {
            int i8 = hl7Var.c;
            int iQ2 = hl7Var.q();
            int iV = hl7Var.v();
            int i9 = hl7Var.b + iV;
            if (i9 > i8) {
                hl7Var.A(i8);
                i3 = i7;
                c = c2;
                bx1Var = null;
            } else {
                char c3 = 128;
                if (iQ2 != 128) {
                    switch (iQ2) {
                        case 20:
                            if (iV % 5 == 2) {
                                hl7Var.B(2);
                                Arrays.fill(iArr, i7);
                                int i10 = iV / 5;
                                int i11 = i7;
                                while (i11 < i10) {
                                    int iQ3 = hl7Var.q();
                                    char c4 = c3;
                                    double dQ = hl7Var.q();
                                    double dQ2 = hl7Var.q() - 128;
                                    double dQ3 = hl7Var.q() - 128;
                                    iArr[iQ3] = iya.h((int) ((dQ3 * 1.772d) + dQ), 0, 255) | (hl7Var.q() << 24) | (iya.h((int) ((1.402d * dQ2) + dQ), 0, 255) << 16) | (iya.h((int) ((dQ - (0.34414d * dQ3)) - (dQ2 * 0.71414d)), 0, 255) << 8);
                                    i11++;
                                    c2 = 255;
                                    c3 = c4;
                                }
                                c = c2;
                                vp7Var.b = true;
                            } else {
                                c = c2;
                            }
                            break;
                        case 21:
                            if (iV >= 4) {
                                hl7Var.B(3);
                                int i12 = iV - 4;
                                if (((128 & hl7Var.q()) != 0 ? 1 : i7) == 0) {
                                    i5 = hl7Var3.b;
                                    i6 = hl7Var3.c;
                                    if (i5 < i6 && i12 > 0) {
                                        int iMin = Math.min(i12, i6 - i5);
                                        hl7Var.c(hl7Var3.a, i5, iMin);
                                        hl7Var3.A(i5 + iMin);
                                    }
                                } else if (i12 >= 7 && (iS = hl7Var.s()) >= 4) {
                                    vp7Var.g = hl7Var.v();
                                    vp7Var.f4400h = hl7Var.v();
                                    hl7Var3.x(iS - 4);
                                    i12 = iV - 11;
                                    i5 = hl7Var3.b;
                                    i6 = hl7Var3.c;
                                    if (i5 < i6) {
                                        int iMin2 = Math.min(i12, i6 - i5);
                                        hl7Var.c(hl7Var3.a, i5, iMin2);
                                        hl7Var3.A(i5 + iMin2);
                                    }
                                }
                            }
                            c = c2;
                            break;
                        case 22:
                            if (iV >= 19) {
                                vp7Var.c = hl7Var.v();
                                vp7Var.d = hl7Var.v();
                                hl7Var.B(11);
                                vp7Var.e = hl7Var.v();
                                vp7Var.f = hl7Var.v();
                            }
                            c = c2;
                            break;
                        default:
                            c = c2;
                            break;
                    }
                    i3 = 0;
                    bx1Var = null;
                } else {
                    c = c2;
                    if (vp7Var.c == 0 || vp7Var.d == 0 || vp7Var.g == 0 || vp7Var.f4400h == 0 || (i4 = hl7Var3.c) == 0 || hl7Var3.b != i4 || !vp7Var.b) {
                        bx1Var = null;
                    } else {
                        hl7Var3.A(0);
                        int i13 = vp7Var.g * vp7Var.f4400h;
                        int[] iArr2 = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int iQ4 = hl7Var3.q();
                            if (iQ4 != 0) {
                                iQ = i14 + 1;
                                iArr2[i14] = iArr[iQ4];
                            } else {
                                int iQ5 = hl7Var3.q();
                                if (iQ5 != 0) {
                                    iQ = ((iQ5 & 64) == 0 ? iQ5 & 63 : ((iQ5 & 63) << 8) | hl7Var3.q()) + i14;
                                    Arrays.fill(iArr2, i14, iQ, (iQ5 & 128) == 0 ? 0 : iArr[hl7Var3.q()]);
                                }
                            }
                            i14 = iQ;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, vp7Var.g, vp7Var.f4400h, Bitmap.Config.ARGB_8888);
                        float f = vp7Var.e;
                        float f2 = vp7Var.c;
                        float f3 = f / f2;
                        float f4 = vp7Var.f;
                        float f5 = vp7Var.d;
                        bx1Var = new bx1(null, null, null, bitmapCreateBitmap, f4 / f5, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, vp7Var.g / f2, vp7Var.f4400h / f5, false, -16777216, Integer.MIN_VALUE, 0.0f);
                    }
                    i3 = 0;
                    vp7Var.c = 0;
                    vp7Var.d = 0;
                    vp7Var.e = 0;
                    vp7Var.f = 0;
                    vp7Var.g = 0;
                    vp7Var.f4400h = 0;
                    hl7Var3.x(0);
                    vp7Var.b = false;
                }
                hl7Var.A(i9);
            }
            if (bx1Var != null) {
                arrayList.add(bx1Var);
            }
            c2 = c;
            i7 = i3;
        }
        return new fo4(Collections.unmodifiableList(arrayList));
    }
}

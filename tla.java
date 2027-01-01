package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tla implements z1a {
    public final gl7 a = new gl7();
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final float f;
    public final int g;

    public tla(List list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.c = 0;
            this.d = -1;
            this.e = C.SANS_SERIF_NAME;
            this.b = false;
            this.f = 0.85f;
            this.g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.c = bArr[24];
        this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.e = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? C.SERIF_NAME : str;
        int i2 = bArr[25] * 20;
        this.g = i2;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = jya.g(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.0f, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            if (z) {
                if (z2) {
                    k5c.o(3, spannableStringBuilder, i4, i5, i7);
                } else {
                    k5c.o(1, spannableStringBuilder, i4, i5, i7);
                }
            } else if (z2) {
                k5c.o(2, spannableStringBuilder, i4, i5, i7);
            }
            boolean z3 = (i2 & 4) != 0;
            if (z3) {
                lhc.b(spannableStringBuilder, i4, i5, i7);
            }
            if (z3 || z || z2) {
                return;
            }
            k5c.o(0, spannableStringBuilder, i4, i5, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z1a
    public final void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        String strR;
        gl7 gl7Var = this.a;
        gl7Var.D(bArr, i2 + i3);
        gl7Var.F(i2);
        int i4 = 1;
        int i5 = 0;
        bxb.h(gl7Var.a() >= 2);
        int iZ = gl7Var.z();
        if (iZ == 0) {
            strR = "";
        } else {
            int i6 = gl7Var.b;
            Charset charsetB = gl7Var.B();
            int i7 = iZ - (gl7Var.b - i6);
            if (charsetB == null) {
                charsetB = StandardCharsets.UTF_8;
            }
            strR = gl7Var.r(i7, charsetB);
        }
        if (strR.isEmpty()) {
            xo1Var.accept(new gx1(ImmutableList.of(), C.TIME_UNSET, C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strR);
        b(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.e;
        if (str != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fG = this.f;
        while (gl7Var.a() >= 8) {
            int i8 = gl7Var.b;
            int iG = gl7Var.g();
            int iG2 = gl7Var.g();
            if (iG2 == 1937013100) {
                bxb.h(gl7Var.a() >= 2 ? i4 : i5);
                int iZ2 = gl7Var.z();
                int i9 = i5;
                while (i9 < iZ2) {
                    bxb.h(gl7Var.a() >= 12 ? i4 : i5);
                    int iZ3 = gl7Var.z();
                    int iZ4 = gl7Var.z();
                    gl7Var.G(2);
                    int i10 = i9;
                    int iT = gl7Var.t();
                    gl7Var.G(i4);
                    int iG3 = gl7Var.g();
                    if (iZ4 > spannableStringBuilder.length()) {
                        StringBuilder sbM = js1.m(iZ4, "Truncating styl end (", ") to cueText.length() (");
                        sbM.append(spannableStringBuilder.length());
                        sbM.append(").");
                        te6.J0(sbM.toString());
                        iZ4 = spannableStringBuilder.length();
                    }
                    if (iZ3 >= iZ4) {
                        te6.J0("Ignoring styl with start (" + iZ3 + ") >= end (" + iZ4 + ").");
                    } else {
                        int i11 = iZ4;
                        b(spannableStringBuilder, iT, this.c, iZ3, i11, 0);
                        a(spannableStringBuilder, iG3, this.d, iZ3, i11, 0);
                    }
                    i9 = i10 + 1;
                    i4 = 1;
                    i5 = 0;
                }
            } else if (iG2 == 1952608120 && this.b) {
                bxb.h(gl7Var.a() >= 2);
                fG = jya.g(gl7Var.z() / this.g, 0.0f, 0.95f);
            }
            gl7Var.F(i8 + iG);
            i4 = 1;
            i5 = 0;
        }
        xo1Var.accept(new gx1(ImmutableList.of(new ax1(spannableStringBuilder, null, null, null, fG, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f)), C.TIME_UNSET, C.TIME_UNSET));
    }

    @Override // defpackage.z1a
    public final int q() {
        return 2;
    }
}

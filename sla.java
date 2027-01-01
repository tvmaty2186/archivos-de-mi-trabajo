package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sla extends vl9 {
    public final hl7 m = new hl7();
    public final boolean n;
    public final int o;
    public final int p;
    public final String q;
    public final float r;
    public final int s;

    public sla(List list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.o = 0;
            this.p = -1;
            this.q = C.SANS_SERIF_NAME;
            this.n = false;
            this.r = 0.85f;
            this.s = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.o = bArr[24];
        this.p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.q = "Serif".equals(new String(bArr, 43, bArr.length - 43, w51.c)) ? C.SERIF_NAME : str;
        int i2 = bArr[25] * 20;
        this.s = i2;
        boolean z = (bArr[0] & 32) != 0;
        this.n = z;
        if (z) {
            this.r = iya.g(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.0f, 0.95f);
        } else {
            this.r = 0.85f;
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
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

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    @Override // defpackage.vl9
    public final l1a b(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        String strO;
        hl7 hl7Var = this.m;
        hl7Var.y(bArr, i2);
        if (hl7Var.a() < 2) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
        int iV = hl7Var.v();
        if (iV == 0) {
            strO = "";
        } else if (hl7Var.a() >= 2) {
            byte[] bArr2 = hl7Var.a;
            int i3 = hl7Var.b;
            char c = (char) ((bArr2[i3 + 1] & 255) | ((bArr2[i3] & 255) << 8));
            if (c == 65279 || c == 65534) {
                strO = hl7Var.o(iV, w51.d);
            } else {
                strO = hl7Var.o(iV, w51.c);
            }
        } else {
            strO = hl7Var.o(iV, w51.c);
        }
        if (strO.isEmpty()) {
            return ula.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strO);
        f(spannableStringBuilder, this.o, 0, 0, spannableStringBuilder.length(), 16711680);
        e(spannableStringBuilder, this.p, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.q;
        if (str != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fG = this.r;
        for (int i4 = 8; hl7Var.a() >= i4; i4 = 8) {
            int i5 = hl7Var.b;
            int iD = hl7Var.d();
            int iD2 = hl7Var.d();
            if (iD2 == 1937013100) {
                if (hl7Var.a() < 2) {
                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                }
                int iV2 = hl7Var.v();
                int i6 = 0;
                while (i6 < iV2) {
                    if (hl7Var.a() < 12) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    int iV3 = hl7Var.v();
                    int iV4 = hl7Var.v();
                    hl7Var.B(2);
                    int i7 = iV2;
                    int iQ = hl7Var.q();
                    hl7Var.B(1);
                    int iD3 = hl7Var.d();
                    if (iV4 > spannableStringBuilder.length()) {
                        spannableStringBuilder.length();
                        hw6.u0();
                        iV4 = spannableStringBuilder.length();
                    }
                    if (iV3 >= iV4) {
                        hw6.u0();
                    } else {
                        f(spannableStringBuilder, iQ, this.o, iV3, iV4, 0);
                        e(spannableStringBuilder, iD3, this.p, iV3, iV4, 0);
                    }
                    i6++;
                    iV2 = i7;
                }
            } else if (iD2 == 1952608120 && this.n) {
                if (hl7Var.a() < 2) {
                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                }
                fG = iya.g(hl7Var.v() / this.s, 0.0f, 0.95f);
            }
            hl7Var.A(i5 + iD);
        }
        return new ula(new bx1(spannableStringBuilder, null, null, null, fG, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f));
    }
}

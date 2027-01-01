package defpackage;

import com.google.common.io.BaseEncoding$DecodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class be0 extends ce0 {
    public be0(String str, String str2) {
        this(new zd0(str, str2.toCharArray()), (Character) '=');
    }

    @Override // defpackage.ce0
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceC = c(charSequence);
        int length = charSequenceC.length();
        zd0 zd0Var = this.a;
        if (!zd0Var.f4719h[length % zd0Var.e]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceC.length());
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < charSequenceC.length()) {
            int i4 = i2 + 2;
            int iA = (zd0Var.a(charSequenceC.charAt(i2 + 1)) << 12) | (zd0Var.a(charSequenceC.charAt(i2)) << 18);
            int i5 = i3 + 1;
            bArr[i3] = (byte) (iA >>> 16);
            if (i4 < charSequenceC.length()) {
                int i6 = i2 + 3;
                int iA2 = iA | (zd0Var.a(charSequenceC.charAt(i4)) << 6);
                int i7 = i3 + 2;
                bArr[i5] = (byte) ((iA2 >>> 8) & 255);
                if (i6 < charSequenceC.length()) {
                    i2 += 4;
                    i3 += 3;
                    bArr[i7] = (byte) ((iA2 | zd0Var.a(charSequenceC.charAt(i6))) & 255);
                } else {
                    i3 = i7;
                    i2 = i6;
                }
            } else {
                i3 = i5;
                i2 = i4;
            }
        }
        return i3;
    }

    public final void d(Appendable appendable, byte[] bArr, int i2) {
        zd0 zd0Var;
        int i3 = 0;
        xz8.q(0, i2, bArr.length);
        int i4 = i2;
        int i5 = 0;
        while (true) {
            zd0Var = this.a;
            if (i4 < 3) {
                break;
            }
            int i6 = i5 + 2;
            int i7 = ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5] & 255) << 16);
            i5 += 3;
            int i8 = i7 | (bArr[i6] & 255);
            char[] cArr = zd0Var.b;
            char[] cArr2 = zd0Var.b;
            char c = cArr[i8 >>> 18];
            StringBuilder sb = (StringBuilder) appendable;
            sb.append(c);
            sb.append(cArr2[(i8 >>> 12) & 63]);
            sb.append(cArr2[(i8 >>> 6) & 63]);
            sb.append(cArr2[i8 & 63]);
            i4 -= 3;
        }
        if (i5 < i2) {
            int i9 = i2 - i5;
            StringBuilder sb2 = (StringBuilder) appendable;
            xz8.q(i5, i5 + i9, bArr.length);
            int i10 = zd0Var.f;
            int i11 = zd0Var.d;
            xz8.i(i9 <= i10);
            long j = 0;
            for (int i12 = 0; i12 < i9; i12++) {
                j = (j | ((long) (bArr[i5 + i12] & 255))) << 8;
            }
            int i13 = ((i9 + 1) * 8) - i11;
            while (i3 < i9 * 8) {
                sb2.append(zd0Var.b[((int) (j >>> (i13 - i3))) & zd0Var.c]);
                i3 += i11;
            }
            Character ch = this.b;
            if (ch != null) {
                while (i3 < zd0Var.f * 8) {
                    sb2.append(ch.charValue());
                    i3 += i11;
                }
            }
        }
    }

    public be0(zd0 zd0Var, Character ch) {
        super(zd0Var, ch);
        xz8.i(zd0Var.b.length == 64);
    }
}

package defpackage;

import com.google.common.io.BaseEncoding$DecodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ae0 extends ce0 {
    public final char[] e;

    public ae0(zd0 zd0Var) {
        super(zd0Var, (Character) null);
        this.e = new char[512];
        char[] cArr = zd0Var.b;
        xz8.i(cArr.length == 16);
        for (int i2 = 0; i2 < 256; i2++) {
            char[] cArr2 = this.e;
            cArr2[i2] = cArr[i2 >>> 4];
            cArr2[i2 | 256] = cArr[i2 & 15];
        }
    }

    @Override // defpackage.ce0
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        if (charSequence.length() % 2 == 1) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequence.length());
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i2);
            zd0 zd0Var = this.a;
            bArr[i3] = (byte) ((zd0Var.a(cCharAt) << 4) | zd0Var.a(charSequence.charAt(i2 + 1)));
            i2 += 2;
            i3++;
        }
        return i3;
    }
}

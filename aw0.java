package defpackage;

import java.io.InputStream;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class aw0 {
    public static ByteString a(String str) {
        str.getClass();
        byte[] bArrA = a.a(str);
        if (bArrA != null) {
            return new ByteString(bArrA);
        }
        return null;
    }

    public static ByteString b(String str) {
        str.getClass();
        if (str.length() % 2 != 0) {
            gha.i("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (ki1.d(str.charAt(i3 + 1)) + (ki1.d(str.charAt(i3)) << 4));
        }
        return new ByteString(bArr);
    }

    public static ByteString c(String str) {
        str.getClass();
        ByteString byteString = new ByteString(c94.c(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    public static ByteString d(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i3 == -1234567890) {
            i3 = bArr.length;
        }
        rv.m(bArr.length, i2, i3);
        return new ByteString(lz.j(i2, i3 + i2, bArr));
    }

    public static ByteString e(InputStream inputStream, int i2) {
        inputStream.getClass();
        if (i2 < 0) {
            gha.i(dv9.h("byteCount < 0: ", i2));
            return null;
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                zg0.g();
                return null;
            }
            i3 += i4;
        }
        return new ByteString(bArr);
    }
}

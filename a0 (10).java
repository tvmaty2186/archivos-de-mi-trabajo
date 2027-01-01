package androidx.datastore.preferences.protobuf;

import defpackage.bwa;
import defpackage.gha;
import defpackage.ik;
import defpackage.l2c;
import defpackage.rv;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static final rv a;

    static {
        a = (bwa.e && bwa.d && !ik.a()) ? new z(1) : new z(0);
    }

    public static int a(int i2, int i3, byte[] bArr) {
        byte b = bArr[i2 - 1];
        int i4 = i3 - i2;
        if (i4 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i4 == 1) {
            return e(b, bArr[i2]);
        }
        if (i4 == 2) {
            return f(b, bArr[i2], bArr[i2 + 1]);
        }
        l2c.o();
        return 0;
    }

    public static int b(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        if (i4 == 0) {
            if (i2 > -12) {
                return -1;
            }
            return i2;
        }
        if (i4 == 1) {
            return e(i2, byteBuffer.get(i3));
        }
        if (i4 == 2) {
            return f(i2, byteBuffer.get(i3), byteBuffer.get(i3 + 1));
        }
        l2c.o();
        return 0;
    }

    public static String c(ByteBuffer byteBuffer, int i2, int i3) {
        rv rvVar = a;
        rvVar.getClass();
        if (byteBuffer.hasArray()) {
            return rvVar.t(byteBuffer.arrayOffset() + i2, i3, byteBuffer.array());
        }
        return byteBuffer.isDirect() ? rvVar.v(byteBuffer, i2, i3) : rv.u(byteBuffer, i2, i3);
    }

    public static int d(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                int i4 = 0;
                while (i2 < length2) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i4 += (127 - cCharAt2) >>> 31;
                    } else {
                        i4 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) < 65536) {
                                throw new Utf8$UnpairedSurrogateException(i2, length2);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i4;
                break;
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        gha.h(((long) i3) + 4294967296L, "UTF-8 length does not fit in int: ");
        return 0;
    }

    public static int e(int i2, int i3) {
        if (i2 > -12 || i3 > -65) {
            return -1;
        }
        return i2 ^ (i3 << 8);
    }

    public static int f(int i2, int i3, int i4) {
        if (i2 > -12 || i3 > -65 || i4 > -65) {
            return -1;
        }
        return (i2 ^ (i3 << 8)) ^ (i4 << 16);
    }
}

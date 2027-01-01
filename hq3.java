package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hq3 implements Comparable {
    public static final u57 a = new u57(10);
    public static final float b;

    static {
        a(1.0f);
        a(-1.0f);
        b = Float.intBitsToFloat(1056964608);
    }

    public static short a(float f) {
        int i2;
        a.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i3 = iFloatToRawIntBits >>> 31;
        int i4 = (iFloatToRawIntBits >>> 23) & 255;
        int i5 = 8388607 & iFloatToRawIntBits;
        int i6 = 31;
        int i7 = 0;
        if (i4 != 255) {
            int i8 = i4 - 112;
            if (i8 >= 31) {
                i6 = 49;
            } else {
                if (i8 > 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i2 = (((i8 << 10) | i7) + 1) | (i3 << 15);
                    } else {
                        i6 = i8;
                    }
                    return (short) i2;
                }
                if (i8 >= -10) {
                    int i9 = (8388608 | i5) >> (1 - i8);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i6 = 0;
                    i7 = i9 >> 13;
                } else {
                    i6 = 0;
                }
            }
        } else if (i5 != 0) {
            i7 = 512;
        }
        i2 = (i3 << 15) | (i6 << 10) | i7;
        return (short) i2;
    }

    public static final float b(short s) {
        int i2;
        int i3;
        int i4;
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - b;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }
}

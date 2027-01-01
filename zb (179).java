package com.bytedance.adsdk.ycx.zb.lud.ycx;

import defpackage.qub;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private static boolean ycx(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return j == ((long) number.intValue());
        }
        if (number instanceof Long) {
            return j == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) j) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) j) == number.doubleValue();
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return false;
    }

    private static boolean ycx(int i2, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return i2 == number.intValue();
        }
        if (number instanceof Long) {
            return ((long) i2) == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) i2) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) i2) == number.doubleValue();
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return false;
    }

    private static boolean ycx(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return f == ((float) number.intValue());
        }
        if (number instanceof Long) {
            return f == ((float) number.longValue());
        }
        if (number instanceof Float) {
            return f == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) f) == number.doubleValue();
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return false;
    }

    private static boolean ycx(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return d == ((double) number.intValue());
        }
        if (number instanceof Long) {
            return d == ((double) number.longValue());
        }
        if (number instanceof Float) {
            return d == ((double) number.floatValue());
        }
        if (number instanceof Double) {
            return d == number.doubleValue();
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return false;
    }

    public static boolean ycx(Number number, Number number2) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return ycx(number.longValue(), number2);
            }
            if (number instanceof Float) {
                return ycx(number.floatValue(), number2);
            }
            if (number instanceof Double) {
                return ycx(number.doubleValue(), number2);
            }
            zg0.v(qub.f("This type of addition operation is not supported", number));
            return false;
        }
        return ycx(number.intValue(), number2);
    }
}

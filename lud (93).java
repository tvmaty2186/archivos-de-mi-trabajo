package com.bytedance.adsdk.ycx.zb.lud.ycx;

import defpackage.qub;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud {
    private static Object ycx(int i2, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(i2 - number.intValue());
        }
        if (number instanceof Long) {
            return Long.valueOf(((long) i2) - number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(i2 - number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) i2) - number.doubleValue());
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return null;
    }

    private static Object ycx(long j, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Long.valueOf(j - number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(j - number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(j - number.doubleValue());
            }
            zg0.v(qub.f("This type of addition operation is not supported", number));
            return null;
        }
        return Long.valueOf(j - ((long) number.intValue()));
    }

    private static Object ycx(float f, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Float.valueOf(f - number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(f - number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(((double) f) - number.doubleValue());
            }
            zg0.v(qub.f("This type of addition operation is not supported", number));
            return null;
        }
        return Float.valueOf(f - number.intValue());
    }

    private static Object ycx(double d, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Double.valueOf(d - number.longValue());
            }
            if (number instanceof Float) {
                return Double.valueOf(d - ((double) number.floatValue()));
            }
            if (number instanceof Double) {
                return Double.valueOf(d - number.doubleValue());
            }
            zg0.v(qub.f("This type of addition operation is not supported", number));
            return null;
        }
        return Double.valueOf(d - ((double) number.intValue()));
    }

    public static Object ycx(Number number, Number number2) {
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
            return null;
        }
        return ycx(number.intValue(), number2);
    }
}

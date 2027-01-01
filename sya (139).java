package com.bytedance.adsdk.ycx.zb.lud.ycx;

import defpackage.qub;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    public static Object ycx(Object obj, Number number) {
        if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
            return ycx(((Number) obj).intValue(), number);
        }
        if (obj instanceof Long) {
            return ycx(((Long) obj).longValue(), number);
        }
        if (obj instanceof Float) {
            return ycx(((Float) obj).floatValue(), number);
        }
        if (obj instanceof Double) {
            return ycx(((Double) obj).doubleValue(), number);
        }
        if (!(obj instanceof String)) {
            zg0.v(obj.getClass().getName().concat("This type of addition operation is not supported"));
            return null;
        }
        try {
            return ycx(Float.parseFloat((String) obj), number);
        } catch (NumberFormatException unused) {
            zg0.v(obj.getClass().getName().concat("This type of addition operation is not supported"));
            return null;
        }
    }

    private static Object ycx(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(j > ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(j > number.longValue());
        }
        if (number instanceof Float) {
            return Boolean.valueOf(((float) j) > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) j) > number.doubleValue());
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return null;
    }

    private static Object ycx(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(f > ((float) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(f > ((float) number.longValue()));
        }
        if (number instanceof Float) {
            return Boolean.valueOf(f > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) f) > number.doubleValue());
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return null;
    }

    private static Object ycx(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(d > ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(d > ((double) number.longValue()));
        }
        if (number instanceof Float) {
            return Boolean.valueOf(d > ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Boolean.valueOf(d > number.doubleValue());
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return null;
    }

    private static Object ycx(int i2, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(i2 > number.intValue());
        }
        if (number instanceof Long) {
            return Boolean.valueOf(((long) i2) > number.longValue());
        }
        if (number instanceof Float) {
            return Boolean.valueOf(((float) i2) > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) i2) > number.doubleValue());
        }
        zg0.v(qub.f("This type of addition operation is not supported", number));
        return null;
    }
}

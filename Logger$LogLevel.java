package io.bidmachine.iab.utils;

import defpackage.wy5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated(since = "3.6.0")
public enum Logger$LogLevel {
    debug(1),
    info(2),
    warning(3),
    error(4),
    none(5);

    private final int a;

    Logger$LogLevel(int i2) {
        this.a = i2;
    }

    public static Logger$LogLevel fromLogLevel(int i2) {
        if (i2 == 3) {
            return debug;
        }
        if (i2 == 4) {
            return info;
        }
        if (i2 != 5) {
            return i2 != 6 ? none : error;
        }
        return warning;
    }

    public static int toLogLevel(Logger$LogLevel logger$LogLevel) {
        int i2 = wy5.a[logger$LogLevel.ordinal()];
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 != 3) {
            return i2 != 4 ? Integer.MAX_VALUE : 4;
        }
        return 5;
    }

    public int getValue() {
        return this.a;
    }
}

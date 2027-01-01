package defpackage;

import io.bidmachine.iab.utils.Logger$LogLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class wy5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Logger$LogLevel.values().length];
        a = iArr;
        try {
            iArr[Logger$LogLevel.debug.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Logger$LogLevel.error.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Logger$LogLevel.warning.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Logger$LogLevel.info.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

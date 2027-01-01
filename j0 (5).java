package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TJStatus.values().length];
        a = iArr;
        try {
            iArr[TJStatus.FALSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[TJStatus.TRUE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

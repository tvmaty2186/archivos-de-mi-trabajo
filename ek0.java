package defpackage;

import io.bidmachine.CreativeFormat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class ek0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CreativeFormat.values().length];
        a = iArr;
        try {
            iArr[CreativeFormat.Banner.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[CreativeFormat.Video.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[CreativeFormat.Native.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

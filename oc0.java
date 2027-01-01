package defpackage;

import io.bidmachine.banner.BannerSize;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class oc0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[BannerSize.values().length];
        a = iArr;
        try {
            iArr[BannerSize.Size_300x250.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[BannerSize.Size_728x90.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

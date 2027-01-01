package defpackage;

import com.facebook.drawee.controller.AbstractDraweeControllerBuilder$CacheLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class qq7 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AbstractDraweeControllerBuilder$CacheLevel.values().length];
        a = iArr;
        try {
            iArr[AbstractDraweeControllerBuilder$CacheLevel.FULL_FETCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[AbstractDraweeControllerBuilder$CacheLevel.DISK_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[AbstractDraweeControllerBuilder$CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

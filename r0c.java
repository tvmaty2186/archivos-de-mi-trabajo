package defpackage;

import io.bidmachine.rendering.model.CacheType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class r0c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CacheType.values().length];
        try {
            iArr[CacheType.FullLoad.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CacheType.PartialLoad.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CacheType.StreamLoad.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}

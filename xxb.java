package defpackage;

import io.bidmachine.rendering.model.MediaSource$DeliveryType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class xxb {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MediaSource$DeliveryType.values().length];
        try {
            iArr[MediaSource$DeliveryType.PRELOAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MediaSource$DeliveryType.STREAM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

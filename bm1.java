package defpackage;

import com.airbnb.lottie.model.layer.Layer$MatteType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class bm1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Layer$MatteType.values().length];
        a = iArr;
        try {
            iArr[Layer$MatteType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Layer$MatteType.INVERT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

package defpackage;

import io.bidmachine.rendering.model.BrokenCreativeAlgorithmType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class k0c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[BrokenCreativeAlgorithmType.values().length];
        try {
            iArr[BrokenCreativeAlgorithmType.ColorHistogram.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BrokenCreativeAlgorithmType.BrightnessVariance.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BrokenCreativeAlgorithmType.EdgeDetection.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}

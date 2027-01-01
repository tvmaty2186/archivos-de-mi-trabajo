package io.bidmachine;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class m {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ViewAdObject.MeasureMode.values().length];
        a = iArr;
        try {
            iArr[ViewAdObject.MeasureMode.Direct.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ViewAdObject.MeasureMode.Wrap.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

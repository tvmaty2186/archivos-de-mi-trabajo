package defpackage;

import io.bidmachine.rendering.model.ExecutionMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class n0c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ExecutionMode.values().length];
        try {
            iArr[ExecutionMode.Parallel.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ExecutionMode.Sequence.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

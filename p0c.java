package defpackage;

import io.bidmachine.rendering.internal.meanbackground.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class p0c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[b.EnumC0476b.values().length];
        try {
            iArr[b.EnumC0476b.TopLeft.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[b.EnumC0476b.TopRight.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[b.EnumC0476b.BottomLeft.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[b.EnumC0476b.BottomRight.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}

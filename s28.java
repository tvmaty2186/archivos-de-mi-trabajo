package defpackage;

import com.airbnb.lottie.model.content.PolystarShape$Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class s28 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[PolystarShape$Type.values().length];
        a = iArr;
        try {
            iArr[PolystarShape$Type.STAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[PolystarShape$Type.POLYGON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

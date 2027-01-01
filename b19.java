package defpackage;

import com.facebook.drawee.drawable.RoundedCornersDrawable$Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b19 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[RoundedCornersDrawable$Type.values().length];
        a = iArr;
        try {
            iArr[RoundedCornersDrawable$Type.CLIPPING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[RoundedCornersDrawable$Type.OVERLAY_COLOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

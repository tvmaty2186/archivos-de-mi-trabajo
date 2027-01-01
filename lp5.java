package defpackage;

import com.facebook.yoga.YogaUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class lp5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[YogaUnit.values().length];
        a = iArr;
        try {
            iArr[YogaUnit.POINT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[YogaUnit.UNDEFINED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[YogaUnit.AUTO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[YogaUnit.PERCENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

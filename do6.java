package defpackage;

import com.alexvasilkov.gestures.Settings$Bounds;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class do6 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Settings$Bounds.values().length];
        a = iArr;
        try {
            iArr[Settings$Bounds.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Settings$Bounds.INSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Settings$Bounds.OUTSIDE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Settings$Bounds.PIVOT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Settings$Bounds.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}

package defpackage;

import com.facebook.react.uimanager.style.Overflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class ik8 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Overflow.values().length];
        a = iArr;
        try {
            iArr[Overflow.HIDDEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Overflow.SCROLL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Overflow.VISIBLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

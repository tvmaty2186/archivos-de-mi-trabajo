package defpackage;

import com.facebook.common.util.TriState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class mka {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TriState.values().length];
        a = iArr;
        try {
            iArr[TriState.YES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[TriState.NO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[TriState.UNSET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

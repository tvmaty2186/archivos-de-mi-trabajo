package defpackage;

import com.google.android.gms.measurement.internal.zzjm;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class dhc {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[zzjm.values().length];
        a = iArr;
        try {
            iArr[zzjm.POLICY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[zzjm.GRANTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[zzjm.DENIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[zzjm.UNINITIALIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

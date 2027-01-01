package defpackage;

import com.liulishuo.okdownload.core.cause.EndCause;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class py2 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EndCause.values().length];
        a = iArr;
        try {
            iArr[EndCause.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[EndCause.CANCELED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[EndCause.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[EndCause.PRE_ALLOCATE_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[EndCause.FILE_BUSY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[EndCause.SAME_TASK_BUSY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}

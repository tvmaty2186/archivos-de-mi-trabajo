package defpackage;

import androidx.loader.content.ModernAsyncTask$Status;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class yl6 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ModernAsyncTask$Status.values().length];
        a = iArr;
        try {
            iArr[ModernAsyncTask$Status.RUNNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ModernAsyncTask$Status.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

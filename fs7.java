package defpackage;

import com.facebook.hermes.intl.IPlatformNumberFormatter$SignDisplay;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class fs7 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[IPlatformNumberFormatter$SignDisplay.values().length];
        a = iArr;
        try {
            iArr[IPlatformNumberFormatter$SignDisplay.NEVER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[IPlatformNumberFormatter$SignDisplay.ALWAYS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[IPlatformNumberFormatter$SignDisplay.EXCEPTZERO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

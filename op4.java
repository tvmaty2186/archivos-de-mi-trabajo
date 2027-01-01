package defpackage;

import com.facebook.hermes.intl.IPlatformCollator$CaseFirst;
import com.facebook.hermes.intl.IPlatformCollator$Sensitivity;
import com.facebook.hermes.intl.IPlatformCollator$Usage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class op4 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[IPlatformCollator$CaseFirst.values().length];
        c = iArr;
        try {
            iArr[IPlatformCollator$CaseFirst.UPPER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            c[IPlatformCollator$CaseFirst.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            c[IPlatformCollator$CaseFirst.FALSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[IPlatformCollator$Usage.values().length];
        b = iArr2;
        try {
            iArr2[IPlatformCollator$Usage.SORT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[IPlatformCollator$Usage.SEARCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr3 = new int[IPlatformCollator$Sensitivity.values().length];
        a = iArr3;
        try {
            iArr3[IPlatformCollator$Sensitivity.BASE.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[IPlatformCollator$Sensitivity.ACCENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[IPlatformCollator$Sensitivity.CASE.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[IPlatformCollator$Sensitivity.VARIANT.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[IPlatformCollator$Sensitivity.LOCALE.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
    }
}

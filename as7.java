package defpackage;

import com.facebook.hermes.intl.IPlatformCollator$CaseFirst;
import com.facebook.hermes.intl.IPlatformCollator$Sensitivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class as7 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[IPlatformCollator$CaseFirst.values().length];
        b = iArr;
        try {
            iArr[IPlatformCollator$CaseFirst.UPPER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[IPlatformCollator$CaseFirst.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[IPlatformCollator$CaseFirst.FALSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[IPlatformCollator$Sensitivity.values().length];
        a = iArr2;
        try {
            iArr2[IPlatformCollator$Sensitivity.BASE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[IPlatformCollator$Sensitivity.ACCENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[IPlatformCollator$Sensitivity.CASE.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[IPlatformCollator$Sensitivity.VARIANT.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
    }
}

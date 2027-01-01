package defpackage;

import io.bidmachine.internal.C;
import io.bidmachine.protobuf.sdk.RestrictionKind;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class vz1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[RestrictionKind.values().length];
        try {
            iArr[RestrictionKind.RESTRICTION_KIND_COPPA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestrictionKind.RESTRICTION_KIND_NON_PERSONALIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RestrictionKind.RESTRICTION_KIND_GDPR_NO_CONSENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RestrictionKind.RESTRICTION_KIND_CCPA_OPT_OUT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RestrictionKind.RESTRICTION_KIND_NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[C.values().length];
        try {
            iArr2[C.COPPA.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[C.NON_PERSONALIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[C.GDPR_NO_CONSENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[C.CCPA_OPT_OUT.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[C.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        a = iArr2;
    }
}

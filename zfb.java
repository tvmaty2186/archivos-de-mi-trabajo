package defpackage;

import io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$Scope;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class zfb {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ViewabilityVisibilityMetric$Scope.values().length];
        try {
            iArr[ViewabilityVisibilityMetric$Scope.PARENT_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ViewabilityVisibilityMetric$Scope.SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ViewabilityVisibilityMetric$Scope.SAFE_AREA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}

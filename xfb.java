package defpackage;

import io.bidmachine.util.viewabilitytracker.metric.ViewabilityOverlapMetric$Scope;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class xfb {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ViewabilityOverlapMetric$Scope.values().length];
        try {
            iArr[ViewabilityOverlapMetric$Scope.VIEW_SIBLINGS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ViewabilityOverlapMetric$Scope.ALL_VIEWS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ViewabilityOverlapMetric$Scope.WINDOWS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}

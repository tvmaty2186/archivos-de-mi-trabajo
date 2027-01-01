package defpackage;

import io.bidmachine.protobuf.sdk.LifecycleMetric;
import io.bidmachine.protobuf.sdk.OverlapMetric;
import io.bidmachine.protobuf.sdk.VisibilityMetric;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class eb8 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;
    public static final /* synthetic */ int[] $EnumSwitchMapping$2;

    static {
        int[] iArr = new int[VisibilityMetric.VisibilityScope.values().length];
        try {
            iArr[VisibilityMetric.VisibilityScope.PARENT_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VisibilityMetric.VisibilityScope.SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[VisibilityMetric.VisibilityScope.SAFE_AREA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[LifecycleMetric.LifecycleState.values().length];
        try {
            iArr2[LifecycleMetric.LifecycleState.HAS_WINDOW_FOCUS.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$1 = iArr2;
        int[] iArr3 = new int[OverlapMetric.OverlapScope.values().length];
        try {
            iArr3[OverlapMetric.OverlapScope.VIEW_SIBLINGS.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[OverlapMetric.OverlapScope.ALL_VIEWS.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[OverlapMetric.OverlapScope.WINDOWS.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        $EnumSwitchMapping$2 = iArr3;
    }
}

package defpackage;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class iu3 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[LayoutDirection.values().length];
        iArr[LayoutDirection.Rtl.ordinal()] = 1;
        iArr[LayoutDirection.Ltr.ordinal()] = 2;
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[FocusStateImpl.values().length];
        iArr2[FocusStateImpl.Active.ordinal()] = 1;
        iArr2[FocusStateImpl.Captured.ordinal()] = 2;
        iArr2[FocusStateImpl.ActiveParent.ordinal()] = 3;
        iArr2[FocusStateImpl.DeactivatedParent.ordinal()] = 4;
        iArr2[FocusStateImpl.Inactive.ordinal()] = 5;
        iArr2[FocusStateImpl.Deactivated.ordinal()] = 6;
        $EnumSwitchMapping$1 = iArr2;
    }
}

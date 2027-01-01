package defpackage;

import androidx.compose.ui.focus.FocusStateImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class fu3 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[FocusStateImpl.values().length];
        iArr[FocusStateImpl.Captured.ordinal()] = 1;
        iArr[FocusStateImpl.Active.ordinal()] = 2;
        iArr[FocusStateImpl.ActiveParent.ordinal()] = 3;
        iArr[FocusStateImpl.Deactivated.ordinal()] = 4;
        iArr[FocusStateImpl.DeactivatedParent.ordinal()] = 5;
        iArr[FocusStateImpl.Inactive.ordinal()] = 6;
        $EnumSwitchMapping$0 = iArr;
    }
}

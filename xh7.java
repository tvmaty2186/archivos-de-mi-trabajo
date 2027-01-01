package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.LayoutNode$UsageByParent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class xh7 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[LayoutNode$LayoutState.values().length];
        iArr[LayoutNode$LayoutState.Measuring.ordinal()] = 1;
        iArr[LayoutNode$LayoutState.LayingOut.ordinal()] = 2;
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[LayoutNode$UsageByParent.values().length];
        iArr2[LayoutNode$UsageByParent.InMeasureBlock.ordinal()] = 1;
        iArr2[LayoutNode$UsageByParent.InLayoutBlock.ordinal()] = 2;
        $EnumSwitchMapping$1 = iArr2;
    }
}

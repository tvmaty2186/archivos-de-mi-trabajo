package defpackage;

import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class rh6 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[MenuItemOption.values().length];
        iArr[MenuItemOption.Copy.ordinal()] = 1;
        iArr[MenuItemOption.Paste.ordinal()] = 2;
        iArr[MenuItemOption.Cut.ordinal()] = 3;
        iArr[MenuItemOption.SelectAll.ordinal()] = 4;
        $EnumSwitchMapping$0 = iArr;
    }
}

package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.NavigationMenuView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cy6 extends aq8 {
    public final /* synthetic */ fy6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy6(fy6 fy6Var, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.f = fy6Var;
    }

    @Override // defpackage.aq8, defpackage.r3
    public final void e(View view, l4 l4Var) {
        super.e(view, l4Var);
        fy6 fy6Var = this.f.e.l;
        int i2 = 0;
        for (int i3 = 0; i3 < fy6Var.e.f4600i.size(); i3++) {
            int itemViewType = fy6Var.e.getItemViewType(i3);
            if (itemViewType == 0 || itemViewType == 1) {
                i2++;
            }
        }
        l4Var.a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i2, 1, false));
    }
}

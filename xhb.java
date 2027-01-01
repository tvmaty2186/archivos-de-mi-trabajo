package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xhb extends rp8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipUpgradeDialog b;
    public final /* synthetic */ ti2 c;

    public /* synthetic */ xhb(VipUpgradeDialog vipUpgradeDialog, ti2 ti2Var, int i2) {
        this.a = i2;
        this.b = vipUpgradeDialog;
        this.c = ti2Var;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        int i3 = this.a;
        ti2 ti2Var = this.c;
        VipUpgradeDialog vipUpgradeDialog = this.b;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView = ti2Var.s;
                    maxHeightRecyclerView.getClass();
                    vipUpgradeDialog.A(maxHeightRecyclerView);
                }
                break;
            default:
                if (i2 == 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView2 = ti2Var.s;
                    maxHeightRecyclerView2.getClass();
                    vipUpgradeDialog.A(maxHeightRecyclerView2);
                }
                break;
        }
    }
}

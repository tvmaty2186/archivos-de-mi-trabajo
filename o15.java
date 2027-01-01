package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o15 extends rp8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewRechargeDialog b;
    public final /* synthetic */ bv7 c;

    public /* synthetic */ o15(InteractNewRechargeDialog interactNewRechargeDialog, bv7 bv7Var, int i2) {
        this.a = i2;
        this.b = interactNewRechargeDialog;
        this.c = bv7Var;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        int i3 = this.a;
        bv7 bv7Var = this.c;
        InteractNewRechargeDialog interactNewRechargeDialog = this.b;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
                    maxHeightRecyclerView.getClass();
                    interactNewRechargeDialog.L(maxHeightRecyclerView);
                }
                break;
            default:
                if (i2 == 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView2 = bv7Var.A;
                    maxHeightRecyclerView2.getClass();
                    interactNewRechargeDialog.L(maxHeightRecyclerView2);
                }
                break;
        }
    }
}

package defpackage;

import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewRechargeDialog b;
    public final /* synthetic */ bv7 c;

    public /* synthetic */ l15(InteractNewRechargeDialog interactNewRechargeDialog, bv7 bv7Var, int i2) {
        this.a = i2;
        this.b = interactNewRechargeDialog;
        this.c = bv7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        bv7 bv7Var = this.c;
        InteractNewRechargeDialog interactNewRechargeDialog = this.b;
        switch (i2) {
            case 0:
                InteractEntity interactEntity = interactNewRechargeDialog.B().s;
                if (interactEntity != null) {
                    a.w(interactNewRechargeDialog.B(), interactEntity.getBook_id(), true, new nd4(bv7Var, 13), 20);
                }
                break;
            case 1:
                MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
                maxHeightRecyclerView.getClass();
                interactNewRechargeDialog.L(maxHeightRecyclerView);
                break;
            case 2:
                interactNewRechargeDialog.K("vip_more_click");
                MaxHeightRecyclerView maxHeightRecyclerView2 = bv7Var.A;
                maxHeightRecyclerView2.getClass();
                interactNewRechargeDialog.L(maxHeightRecyclerView2);
                break;
            case 3:
                MaxHeightRecyclerView maxHeightRecyclerView3 = bv7Var.A;
                maxHeightRecyclerView3.getClass();
                interactNewRechargeDialog.L(maxHeightRecyclerView3);
                break;
            default:
                interactNewRechargeDialog.K("vip_more_click");
                MaxHeightRecyclerView maxHeightRecyclerView4 = bv7Var.A;
                maxHeightRecyclerView4.getClass();
                interactNewRechargeDialog.L(maxHeightRecyclerView4);
                break;
        }
        return Unit.a;
    }
}

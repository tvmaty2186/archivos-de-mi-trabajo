package defpackage;

import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qp0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BookRechargeDialog b;
    public final /* synthetic */ bv7 c;

    public /* synthetic */ qp0(BookRechargeDialog bookRechargeDialog, bv7 bv7Var, int i2) {
        this.a = i2;
        this.b = bookRechargeDialog;
        this.c = bv7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        bv7 bv7Var = this.c;
        BookRechargeDialog bookRechargeDialog = this.b;
        switch (i2) {
            case 0:
                MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
                maxHeightRecyclerView.getClass();
                bookRechargeDialog.L(maxHeightRecyclerView);
                break;
            case 1:
                MaxHeightRecyclerView maxHeightRecyclerView2 = bv7Var.A;
                maxHeightRecyclerView2.getClass();
                bookRechargeDialog.L(maxHeightRecyclerView2);
                bookRechargeDialog.K("iap_more_click");
                break;
            case 2:
                MaxHeightRecyclerView maxHeightRecyclerView3 = bv7Var.A;
                maxHeightRecyclerView3.getClass();
                bookRechargeDialog.L(maxHeightRecyclerView3);
                break;
            default:
                bookRechargeDialog.K("vip_more_click");
                MaxHeightRecyclerView maxHeightRecyclerView4 = bv7Var.A;
                maxHeightRecyclerView4.getClass();
                bookRechargeDialog.L(maxHeightRecyclerView4);
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.player.bean.UpgradeVipBean;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class whb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipUpgradeDialog b;

    public /* synthetic */ whb(VipUpgradeDialog vipUpgradeDialog, int i2) {
        this.a = i2;
        this.b = vipUpgradeDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String title;
        int i2 = this.a;
        VipUpgradeDialog vipUpgradeDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                Dialog dialog = vipUpgradeDialog.getDialog();
                if (dialog != null) {
                    FragmentActivity activity = vipUpgradeDialog.getActivity();
                    boolean z = activity != null && u8b.n(activity);
                    ti2 ti2Var = (ti2) z02.c(LayoutInflater.from(vipUpgradeDialog.requireContext()), R.layout.dialog_ad_vip_upgrade_layout, null, false);
                    ti2Var.s(vipUpgradeDialog.getViewLifecycleOwner());
                    View view = ti2Var.d;
                    dialog.setContentView(view);
                    vipUpgradeDialog.c = ti2Var;
                    vipUpgradeDialog.v(false);
                    if (!z) {
                        vipUpgradeDialog.w();
                    }
                    vipUpgradeDialog.B();
                    if (!z) {
                        vipUpgradeDialog.m(false);
                    }
                    ti2 ti2Var2 = (ti2) vipUpgradeDialog.c;
                    if (ti2Var2 != null) {
                        MaxHeightRecyclerView maxHeightRecyclerView = ti2Var2.s;
                        TextView textView = ti2Var2.u;
                        UpgradeVipBean upgradeVipBean = vipUpgradeDialog.y().m1;
                        if (upgradeVipBean == null || (title = upgradeVipBean.getTitle()) == null) {
                            title = "";
                        }
                        textView.setText(title);
                        vipUpgradeDialog.z();
                        goa.n(new vhb(vipUpgradeDialog, 3), ti2Var2.r);
                        maxHeightRecyclerView.addOnScrollListener(new xhb(vipUpgradeDialog, ti2Var2, 1));
                        maxHeightRecyclerView.post(new iw9(27, vipUpgradeDialog, ti2Var2));
                    }
                    BaseBottomDialog.t(vipUpgradeDialog, view, 6);
                }
                break;
            default:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                vipUpgradeDialog.k = false;
                if (vipUpgradeDialog.y().K() != null) {
                    vipUpgradeDialog.l = vipSkuDetail;
                    if (vipUpgradeDialog.y().K() != null) {
                        a aVar = a.l;
                        Context context = vipUpgradeDialog.getContext();
                        context.getClass();
                        aVar.h((AppCompatActivity) context, vipSkuDetail, vipUpgradeDialog.m, (yhb) vipUpgradeDialog.r.getValue());
                    }
                }
                break;
        }
        return Unit.a;
    }
}

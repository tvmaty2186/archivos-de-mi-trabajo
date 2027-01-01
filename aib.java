package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.report.PopPosition;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class aib extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VipUpgradeDialog a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aib(ds5 ds5Var, VipUpgradeDialog vipUpgradeDialog) {
        super(ds5Var, 0, R.layout.item_ad_vip_upgrade_option);
        this.a = vipUpgradeDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, fwa fwaVar) {
        holder.getClass();
        fwaVar.getClass();
        super.onBindViewHolder(holder, fwaVar);
        AppCompatTextView appCompatTextView = ((a65) holder.getDataBinding()).q;
        String str = fwaVar.a;
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
        NewVipListView newVipListView = ((a65) holder.getDataBinding()).r;
        List list = fwaVar.b;
        String value = PopPosition.UPGRADE_NOAD_VIP_PAY.getValue();
        VipUpgradeDialog vipUpgradeDialog = this.a;
        newVipListView.h(list, "chap_play_scene", "player", value, vipUpgradeDialog.y().l1.getPay_mode(), "upgrade_noad_vip_pay", false, new whb(vipUpgradeDialog, 1));
    }
}

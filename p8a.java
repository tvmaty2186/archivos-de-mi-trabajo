package defpackage;

import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.player.bean.CurrentVipInfo;
import com.newleaf.app.android.victor.player.bean.UpgradeVipBean;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class p8a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ TestDialogActivity b;

    public /* synthetic */ p8a(TestDialogActivity testDialogActivity, int i2) {
        this.a = i2;
        this.b = testDialogActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        TestDialogActivity testDialogActivity = this.b;
        switch (i2) {
            case 0:
                v8a v8aVar = (v8a) obj;
                int i3 = TestDialogActivity.O;
                v8aVar.getClass();
                testDialogActivity.W(v8aVar);
                break;
            default:
                int i4 = TestDialogActivity.O;
                CurrentVipInfo currentVipInfo = new CurrentVipInfo(10000, "超级VIP", 1, 1, "statusTitle");
                VipSkuDetail vipSkuDetail = new VipSkuDetail(1, System.currentTimeMillis(), null, 0, 0, null, null, 0, 0, 3);
                ArrayList arrayList = new ArrayList();
                arrayList.add(vipSkuDetail);
                arrayList.add(vipSkuDetail);
                arrayList.add(vipSkuDetail);
                arrayList.add(vipSkuDetail);
                testDialogActivity.R().m1 = new UpgradeVipBean("This is title", "currentVipTitle", currentVipInfo, "upgradeTitle", arrayList, "storeTips", null, 64, null);
                VipUpgradeDialog vipUpgradeDialog = new VipUpgradeDialog();
                vipUpgradeDialog.o = new s8a(15);
                vipUpgradeDialog.show(testDialogActivity.getSupportFragmentManager(), "VipUpgradeDialog");
                break;
        }
        return Unit.a;
    }
}

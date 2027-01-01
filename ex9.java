package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.util.g;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ex9 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StoreOldFragment b;

    public /* synthetic */ ex9(StoreOldFragment storeOldFragment, int i2) {
        this.a = i2;
        this.b = storeOldFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i2 = this.a;
        VipSkuDetail vipSkuDetail = null;
        Intent intent = null;
        Object obj4 = null;
        StoreOldFragment storeOldFragment = this.b;
        switch (i2) {
            case 0:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str = (String) obj2;
                ((zx9) storeOldFragment.l()).k(false);
                storeOldFragment.y(vipSkuDetail2, str != null ? str : "", PopPosition.VIP_DISCOUNT.getValue());
                break;
            case 1:
                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj;
                ((Boolean) obj2).getClass();
                if (vipSkuDetail3 != null) {
                    zx9 zx9Var = (zx9) storeOldFragment.l();
                    String product_id = vipSkuDetail3.getProduct_id();
                    try {
                        ObservableArrayList observableArrayList = zx9Var.g;
                        int size = observableArrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                obj3 = null;
                                break;
                            }
                            Object obj5 = observableArrayList.get(i3);
                            i3++;
                            if (obj5 instanceof StoreVipOption) {
                                obj3 = obj5;
                                break;
                            }
                        }
                        StoreVipOption storeVipOption = obj3 instanceof StoreVipOption ? (StoreVipOption) obj3 : null;
                        List<VipSkuDetail> vipList = storeVipOption != null ? storeVipOption.getVipList() : null;
                        if (vipList != null) {
                            for (Object obj6 : vipList) {
                                if (TextUtils.equals(product_id, ((VipSkuDetail) obj6).getProduct_id())) {
                                    obj4 = obj6;
                                    break;
                                }
                            }
                            vipSkuDetail = (VipSkuDetail) obj4;
                        }
                        if (vipSkuDetail == null || vipSkuDetail.getHasDiscount() == 0) {
                            zx9Var.k(false);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (storeOldFragment.g != 102) {
                    g gVar = g.a;
                    if (k.k.n(g.c0())) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG).post("top_up");
                    }
                } else {
                    LiveEventBus.get("recharge_success").post("");
                    FragmentActivity activity = storeOldFragment.getActivity();
                    if (activity != null) {
                        if (iIntValue == 1) {
                            intent = new Intent();
                            intent.putExtra("isLoginNewUser", zBooleanValue);
                        }
                        activity.setResult(101, intent);
                        activity.finish();
                    }
                }
                break;
            default:
                VipSkuDetail vipSkuDetail4 = (VipSkuDetail) obj;
                String str2 = (String) obj2;
                ((zx9) storeOldFragment.l()).k(false);
                storeOldFragment.y(vipSkuDetail4, str2 != null ? str2 : "", PopPosition.VIP_RETAIN.getValue());
                break;
        }
        return Unit.a;
    }
}

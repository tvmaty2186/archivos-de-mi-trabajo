package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.PaypalSwitch;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.marketing.a;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yx9 implements bx9 {
    public final /* synthetic */ zx9 a;

    public yx9(zx9 zx9Var) {
        this.a = zx9Var;
    }

    public final void a(StoreSkuInfo storeSkuInfo) {
        List<VipSkuDetail> vip_list;
        List<VipSkuDetail> adVipList;
        ArrayList arrayList;
        zx9 zx9Var = this.a;
        mr6 mr6Var = zx9Var.f4783h;
        if (storeSkuInfo != null) {
            a.a.d(storeSkuInfo.getPopupBundleSwitch(), "store");
            zx9Var.j = storeSkuInfo;
            zx9Var.A.setValue(Integer.valueOf(storeSkuInfo.getCoins()));
            l lVar = xxa.a;
            lVar.y0(storeSkuInfo.getCoins());
            zx9Var.B.setValue(Integer.valueOf(storeSkuInfo.getBonus()));
            lVar.x0(storeSkuInfo.getBonus());
            PaypalSwitch paypal_switch = storeSkuInfo.getPaypal_switch();
            if (paypal_switch != null) {
                boolean enable = paypal_switch.getEnable();
                UserInfo userInfoB = lVar.B();
                if (userInfoB != null) {
                    userInfoB.setPaypal_switch(enable);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            StoreSkuInfo storeSkuInfo2 = zx9Var.j;
            if (storeSkuInfo2 != null) {
                List<SkuDetail> list = storeSkuInfo2.getList();
                if (list != null) {
                    arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String report = ((SkuDetail) it.next()).getReport();
                        if (report != null) {
                            arrayList.add(report);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null && (!arrayList.isEmpty())) {
                    arrayList2.addAll(arrayList);
                }
            }
            if (!arrayList2.isEmpty()) {
                c.x0(lt8.a, "main_scene", "store", arrayList2, PopPosition.STORE.getValue(), -1, zx9Var.l, 128);
            }
            List<SkuDetail> list2 = storeSkuInfo.getList();
            if (list2 != null && !list2.isEmpty()) {
                mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
                zx9Var.f4784i.setValue(Boolean.TRUE);
                if (zx9Var.D) {
                    return;
                }
                c cVar = lt8.a;
                StoreSkuInfo storeSkuInfo3 = zx9Var.j;
                int defaultTab = 0;
                if (storeSkuInfo3 != null && (((vip_list = storeSkuInfo3.getVip_list()) != null && (!vip_list.isEmpty())) || ((adVipList = storeSkuInfo3.getAdVipList()) != null && (!adVipList.isEmpty())))) {
                    defaultTab = storeSkuInfo3.getDefaultTab();
                }
                c.u1(defaultTab, cVar, zx9Var.z);
                zx9Var.D = true;
                return;
            }
        }
        mr6Var.setValue(zx9Var.g.isEmpty() ? UIStatus.STATE_REQUEST_ERROR : UIStatus.STATE_HIDE_LOADING);
    }
}

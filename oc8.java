package defpackage;

import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oc8 implements nc8 {
    public final /* synthetic */ a a;

    public oc8(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
        nc8 nc8Var = this.a.c;
        if (nc8Var != null) {
            nc8Var.G(webPayConfig);
        }
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        a aVar = this.a;
        xw5 xw5Var = aVar.j;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        nc8 nc8Var = aVar.c;
        if (nc8Var != null) {
            nc8Var.N(i2, str, num, webPayConfig);
        }
        aVar.e = false;
        aVar.f = null;
        aVar.f2155h = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        WebPayConfig webPayConfig;
        WebPayConfig webPayConfig2;
        WebPayConfig.WebSkuDetail webSkuDetail;
        SkuDetail skuDetail;
        a aVar = this.a;
        xw5 xw5Var = aVar.j;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        PurchaseItem purchaseItem = aVar.f;
        if (purchaseItem == null || purchaseItem.getType() != 1) {
            Lazy lazy = s2b.a;
            PurchaseItem purchaseItem2 = aVar.f;
            int report_channel = (purchaseItem2 == null && ((webPayConfig = aVar.a) == null || (purchaseItem2 = webPayConfig.getPurchaseItem()) == null)) ? 0 : purchaseItem2.getReport_channel();
            if (report_channel > 0) {
                s2b.k().h(report_channel, "last_success_pay_report_channel");
            }
        }
        WebPayConfig webPayConfig3 = aVar.a;
        if (((webPayConfig3 == null || (skuDetail = webPayConfig3.getSkuDetail()) == null) ? 0 : skuDetail.getVip_type()) > 0 || ((webPayConfig2 = aVar.a) != null && (webSkuDetail = webPayConfig2.getWebSkuDetail()) != null && webSkuDetail.getIsSub())) {
            com.newleaf.app.android.victor.manager.a.f();
        }
        nc8 nc8Var = aVar.c;
        if (nc8Var != null) {
            nc8Var.r(i2, i3, i4, i5, z, obj, z2, z3);
        }
        aVar.e = false;
        aVar.f = null;
        aVar.f2155h = null;
    }
}

package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dhb implements nc8 {
    public final /* synthetic */ VipMainActivityV2 a;

    public dhb(VipMainActivityV2 vipMainActivityV2) {
        this.a = vipMainActivityV2;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
        this.a.J = true;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        VipMainActivityV2 vipMainActivityV2;
        VipMainActivityV2 vipMainActivityV3 = this.a;
        int i3 = 4;
        if (i2 != 4) {
            if (i2 == 108) {
                vipMainActivityV3.I = true;
                a.a(vipMainActivityV3, "main_scene", "my_vip", null, null, null, str, new ygb(vipMainActivityV3, 11), null, new ygb(vipMainActivityV3, 12), Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
            } else if (i2 == 102) {
                vipMainActivityV2 = vipMainActivityV3;
                vipMainActivityV2.I = true;
                vipMainActivityV2.N().dismiss();
                if (vipMainActivityV2.H != null) {
                    p pVar = p.a;
                    ReportBean reportBeanP = vipMainActivityV2.P();
                    VipSkuDetail vipSkuDetail = vipMainActivityV2.H;
                    vipSkuDetail.getClass();
                    vipMainActivityV3 = vipMainActivityV2;
                    p.t(vipMainActivityV3, reportBeanP, vipSkuDetail.getVip_type(), null, new ygb(vipMainActivityV2, i3), new bhb(vipMainActivityV2, 3), new wj1(107, (cy7) null, 6), new ygb(vipMainActivityV2, 5), 8);
                }
            } else if (i2 == 103) {
                vipMainActivityV2 = vipMainActivityV3;
                int i4 = VipMainActivityV2.W;
                xw5 xw5VarN = vipMainActivityV2.N();
                if (xw5VarN != null) {
                    xw5VarN.dismiss();
                }
                na4.a.c = null;
                rea.g(R.string.google_pay_not_available);
            } else if (i2 == 105) {
                vipMainActivityV2 = vipMainActivityV3;
                vipMainActivityV2.I = true;
                new sc8(vipMainActivityV2, "main_scene", "my_vip", (String) null, (String) null, (Integer) null, new ygb(vipMainActivityV2, 10), 120).show();
            } else if (i2 != 106) {
                vipMainActivityV3.I = true;
                vipMainActivityV3.N().dismiss();
                PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                purchaseFailReportInfo.setSceneName("main_scene");
                purchaseFailReportInfo.setPageName("my_vip");
                purchaseFailReportInfo.setSkuPayType(13);
                vipMainActivityV2 = vipMainActivityV3;
                new oc2(vipMainActivityV2, purchaseFailReportInfo, webPayConfig, num, (dhb) vipMainActivityV3.U.getValue()).s();
            } else {
                vipMainActivityV2 = vipMainActivityV3;
                vipMainActivityV2.I = true;
                vipMainActivityV2.N().dismiss();
            }
            vipMainActivityV2 = vipMainActivityV3;
        } else {
            vipMainActivityV2 = vipMainActivityV3;
            int i5 = VipMainActivityV2.W;
            vipMainActivityV2.N().dismiss();
            rea.g(R.string.v_subscribe_restore_none);
        }
        vipMainActivityV2.H = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        VipMainActivityV2 vipMainActivityV2 = this.a;
        if (vipMainActivityV2.J) {
            vipMainActivityV2.J = false;
            vipMainActivityV2.K = true;
        }
        vipMainActivityV2.N().dismiss();
        ((com.newleaf.app.android.victor.vip.v2.a) vipMainActivityV2.D()).j(true);
        vipMainActivityV2.M();
        if (!z3) {
            vipMainActivityV2.W(vipMainActivityV2.H, vipMainActivityV2.F, null);
        }
        vipMainActivityV2.H = null;
    }
}

package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.PurchaseParams;
import com.newleaf.app.android.victor.webReward.PurchaseResp;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hnb implements nc8 {
    public final /* synthetic */ VipSkuDetail a;
    public final /* synthetic */ WebFragment2 b;
    public final /* synthetic */ PurchaseParams.PayParams c;
    public final /* synthetic */ WebProtocol d;

    public hnb(VipSkuDetail vipSkuDetail, WebFragment2 webFragment2, PurchaseParams.PayParams payParams, WebProtocol webProtocol) {
        this.a = vipSkuDetail;
        this.b = webFragment2;
        this.c = payParams;
        this.d = webProtocol;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        String pageName;
        String sceneName;
        String pageName2;
        String sceneName2;
        String sceneName3;
        String pageName3;
        WebProtocol webProtocol = this.d;
        String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, str, webProtocol.getName(), new PurchaseResp("2", i2)));
        json.getClass();
        WebFragment2 webFragment2 = this.b;
        EarnRewardWebView earnRewardWebView = webFragment2.g;
        if (earnRewardWebView != null) {
            earnRewardWebView.a(json);
        }
        if (i2 == 4) {
            Context context = webFragment2.getContext();
            if (context != null) {
                rea.j(context.getString(R.string.v_subscribe_restore_none));
                return;
            }
            return;
        }
        if (i2 == 102) {
            Context context2 = webFragment2.getContext();
            if (context2 != null) {
                rea.j(context2.getString(R.string.pay_cancel));
                return;
            }
            return;
        }
        if (i2 == 103) {
            Context context3 = webFragment2.getContext();
            if (context3 != null) {
                rea.j(context3.getString(R.string.google_pay_not_available));
            }
            na4.a.c = null;
            return;
        }
        if (i2 == 105) {
            Context context4 = webFragment2.getContext();
            if (context4 != null) {
                WebPageParams webPageParams = webFragment2.l;
                String str2 = (webPageParams == null || (sceneName = webPageParams.getSceneName()) == null) ? "" : sceneName;
                WebPageParams webPageParams2 = webFragment2.l;
                new sc8(context4, str2, (webPageParams2 == null || (pageName = webPageParams2.getPageName()) == null) ? "" : pageName, (String) null, (String) null, (Integer) null, (Function0) null, 248).show();
                return;
            }
            return;
        }
        if (i2 != 106) {
            if (i2 == 108) {
                FragmentActivity activity = webFragment2.getActivity();
                if (activity != null) {
                    WebPageParams webPageParams3 = webFragment2.l;
                    String str3 = (webPageParams3 == null || (sceneName2 = webPageParams3.getSceneName()) == null) ? "" : sceneName2;
                    WebPageParams webPageParams4 = webFragment2.l;
                    a.a(activity, str3, (webPageParams4 == null || (pageName2 = webPageParams4.getPageName()) == null) ? "" : pageName2, null, null, null, str, new qb(this.c, webFragment2, webProtocol, i2, 16), null, null, 824);
                    return;
                }
                return;
            }
            if (i2 != 109) {
                String str4 = "";
                Context context5 = webFragment2.getContext();
                if (context5 != null) {
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    WebPageParams webPageParams5 = webFragment2.l;
                    if (webPageParams5 == null || (sceneName3 = webPageParams5.getSceneName()) == null) {
                        sceneName3 = str4;
                    }
                    purchaseFailReportInfo.setSceneName(sceneName3);
                    WebPageParams webPageParams6 = webFragment2.l;
                    if (webPageParams6 != null && (pageName3 = webPageParams6.getPageName()) != null) {
                        str4 = pageName3;
                    }
                    purchaseFailReportInfo.setPageName(str4);
                    purchaseFailReportInfo.setSkuPayType(11);
                    new oc2(context5, purchaseFailReportInfo, webPayConfig, num, this).s();
                }
            }
        }
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        FragmentActivity activity;
        boolean zNeedShowToast = this.a.needShowToast();
        WebFragment2 webFragment2 = this.b;
        if (zNeedShowToast && (activity = webFragment2.getActivity()) != null) {
            com.newleaf.app.android.victor.common.a.h(i2, activity, i3);
        }
        PurchaseParams.PayParams payParams = this.c;
        if (payParams.isSubscribe()) {
            WebFragment2.v(webFragment2, payParams.getBookId(), payParams.getChapId(), payParams.getChapOrderId());
        }
        EarnRewardWebView earnRewardWebView = webFragment2.g;
        if (earnRewardWebView != null) {
            WebProtocol webProtocol = this.d;
            String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), new PurchaseResp("1", 0, 2, null), 6, null));
            json.getClass();
            earnRewardWebView.a(json);
        }
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}

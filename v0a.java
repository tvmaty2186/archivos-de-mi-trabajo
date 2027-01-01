package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.h;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v0a implements nc8 {
    public final /* synthetic */ SubscribeVipDialog a;

    public v0a(SubscribeVipDialog subscribeVipDialog) {
        this.a = subscribeVipDialog;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        FragmentActivity activity;
        ReportBean reportBean;
        wj1 wj1Var;
        SubscribeVipDialog subscribeVipDialog = this.a;
        FragmentActivity activity2 = subscribeVipDialog.getActivity();
        if (activity2 != null) {
            switch (i2) {
                case 102:
                    VipSkuDetail vipSkuDetail = subscribeVipDialog.n;
                    if (vipSkuDetail != null && subscribeVipDialog.q && (activity = subscribeVipDialog.getActivity()) != null) {
                        if (!(activity instanceof AppCompatActivity)) {
                            rea.h(activity, R.string.pay_cancel);
                        } else {
                            ReportBean reportBean2 = subscribeVipDialog.o;
                            if (reportBean2 != null) {
                                reportBean2.setPopPosition(PopPosition.PLAYER.getValue());
                                reportBean = reportBean2;
                            } else {
                                reportBean = null;
                            }
                            p pVar = p.a;
                            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                            reportBean.getClass();
                            int vip_type = vipSkuDetail.getVip_type();
                            a15 a15Var = new a15(activity, 6);
                            ee1 ee1Var = new ee1(15, subscribeVipDialog, activity);
                            h hVar = subscribeVipDialog.r;
                            if (hVar == null) {
                                wj1Var = null;
                            } else {
                                if (!(activity instanceof EpisodePlayerActivity)) {
                                    hVar = null;
                                }
                                if (hVar != null) {
                                    wj1Var = new wj1(108, b.a(hVar, hVar.F), 4);
                                } else {
                                    wj1Var = null;
                                }
                            }
                            p.t(appCompatActivity, reportBean, vip_type, null, a15Var, ee1Var, wj1Var, null, 128);
                        }
                    }
                    break;
                case 103:
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    FragmentActivity activity3 = subscribeVipDialog.getActivity();
                    if (activity3 != null) {
                        PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                        ReportBean reportBean3 = subscribeVipDialog.o;
                        purchaseFailReportInfo.setSceneName(reportBean3 != null ? reportBean3.getSceneName() : null);
                        ReportBean reportBean4 = subscribeVipDialog.o;
                        purchaseFailReportInfo.setPageName(reportBean4 != null ? reportBean4.getPageName() : null);
                        purchaseFailReportInfo.setSkuPayType(13);
                        new oc2(activity3, purchaseFailReportInfo, webPayConfig, num, (nc8) null).s();
                    }
                    break;
                case 105:
                    ReportBean reportBean5 = subscribeVipDialog.o;
                    String sceneName = reportBean5 != null ? reportBean5.getSceneName() : null;
                    ReportBean reportBean6 = subscribeVipDialog.o;
                    new sc8(activity2, sceneName, reportBean6 != null ? reportBean6.getPageName() : null, (String) null, (String) null, (Integer) null, new ue9(subscribeVipDialog, 25), 120).show();
                    break;
                case 106:
                    break;
                case 108:
                    ReportBean reportBean7 = subscribeVipDialog.o;
                    String sceneName2 = reportBean7 != null ? reportBean7.getSceneName() : null;
                    ReportBean reportBean8 = subscribeVipDialog.o;
                    a.a(activity2, sceneName2, reportBean8 != null ? reportBean8.getPageName() : null, null, null, null, str, new lk9(subscribeVipDialog, 3), null, new ue9(subscribeVipDialog, 26), Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
                    break;
            }
        }
        subscribeVipDialog.n = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        EpisodeEntity episodeEntity3;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        SubscribeVipDialog subscribeVipDialog = this.a;
        subscribeVipDialog.m = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        Context context = subscribeVipDialog.getContext();
        if (context != null) {
            ReportBean reportBean = subscribeVipDialog.o;
            String sceneName = reportBean != null ? reportBean.getSceneName() : null;
            ReportBean reportBean2 = subscribeVipDialog.o;
            String pageName = reportBean2 != null ? reportBean2.getPageName() : null;
            h hVar = subscribeVipDialog.r;
            String book_id = (hVar == null || (episodeEntity3 = hVar.F) == null) ? null : episodeEntity3.getBook_id();
            h hVar2 = subscribeVipDialog.r;
            String chapter_id = (hVar2 == null || (episodeEntity2 = hVar2.F) == null) ? null : episodeEntity2.getChapter_id();
            h hVar3 = subscribeVipDialog.r;
            Integer numValueOf = (hVar3 == null || (episodeEntity = hVar3.F) == null) ? null : Integer.valueOf(episodeEntity.getSerial_number());
            String value = PopPosition.SUB_FAST_PAY.getValue();
            String str = subscribeVipDialog.l;
            VipSkuDetail vipSkuDetail = subscribeVipDialog.n;
            if (vipSkuDetail == null) {
                vipSkuDetail = null;
            }
            t57.l(context, sceneName, pageName, book_id, chapter_id, numValueOf, value, str, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, subscribeVipDialog.getChildFragmentManager(), new t0a(subscribeVipDialog, 1));
        }
        subscribeVipDialog.n = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}

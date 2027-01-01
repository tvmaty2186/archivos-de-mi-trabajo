package defpackage;

import android.content.Context;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ao8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RechargeMethodV2Dialog b;

    public /* synthetic */ ao8(RechargeMethodV2Dialog rechargeMethodV2Dialog, int i2) {
        this.a = i2;
        this.b = rechargeMethodV2Dialog;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.newleaf.app.android.victor.bean.ReportBean] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ReportBean reportConfig;
        List<PayPromotionItem> iap_promo;
        List<PayPromotionItem> list;
        String protection_url;
        String strS;
        String str;
        ReportBean reportConfig2;
        String protection_url2;
        ReportBean reportConfig3;
        int i2 = this.a;
        Object iap_promo2 = null;
        int vip_type = 0;
        RechargeMethodV2Dialog rechargeMethodV2Dialog = this.b;
        switch (i2) {
            case 0:
                a.l.e = false;
                rechargeMethodV2Dialog.dismissAllowingStateLoss();
                return Unit.a;
            case 1:
                return new do8(rechargeMethodV2Dialog);
            case 2:
                ArrayList arrayList = rechargeMethodV2Dialog.m;
                PurchaseItem purchaseItem = (PurchaseItem) CollectionsKt.R(rechargeMethodV2Dialog.s, arrayList);
                WebPayConfig webPayConfig = rechargeMethodV2Dialog.f2162i;
                if (webPayConfig != null && (reportConfig = webPayConfig.getReportConfig()) != null) {
                    c cVar = lt8.a;
                    String sceneName = reportConfig.getSceneName();
                    String pageName = reportConfig.getPageName();
                    String orderSrc = reportConfig.getOrderSrc();
                    String bookId = reportConfig.getBookId();
                    String chapterId = reportConfig.getChapterId();
                    Integer chapterOrderId = reportConfig.getChapterOrderId();
                    String tBookId = reportConfig.getTBookId();
                    String clipId = reportConfig.getClipId();
                    String clickClipId = reportConfig.getClickClipId();
                    String playTraceId = reportConfig.getPlayTraceId();
                    int report_channel = purchaseItem != null ? purchaseItem.getReport_channel() : 0;
                    ShowPayMethodBean showPayMethodBean = rechargeMethodV2Dialog.o;
                    SkuDetail skuDetail = rechargeMethodV2Dialog.f2161h;
                    int vip_type2 = skuDetail != null ? skuDetail.getVip_type() : 0;
                    PayPromotionInfo payPromotionInfo = rechargeMethodV2Dialog.l;
                    if (vip_type2 > 0) {
                        if (payPromotionInfo != null) {
                            iap_promo = payPromotionInfo.getSub_promo();
                            list = iap_promo;
                        } else {
                            list = null;
                        }
                    } else if (payPromotionInfo != null) {
                        iap_promo = payPromotionInfo.getIap_promo();
                        list = iap_promo;
                    } else {
                        list = null;
                    }
                    c.y0(cVar, "choose_page_close", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, report_channel, showPayMethodBean, list, 98304);
                }
                PurchaseItem purchaseItem2 = (PurchaseItem) CollectionsKt.R(rechargeMethodV2Dialog.s, arrayList);
                gn7 gn7VarD = bxb.d(rechargeMethodV2Dialog.f2161h, purchaseItem2 != null ? rechargeMethodV2Dialog.y(purchaseItem2) : null, rechargeMethodV2Dialog.k);
                if (purchaseItem2 != null && bxb.e(rechargeMethodV2Dialog.k, purchaseItem2, gn7VarD) && rechargeMethodV2Dialog.isAdded()) {
                    yu0 yu0Var = rechargeMethodV2Dialog.p;
                    yu0Var.b = 2;
                    yu0Var.a = purchaseItem2.getReport_channel();
                    yu0Var.c = rechargeMethodV2Dialog.o;
                    PayPromotionItem payPromotionItemY = rechargeMethodV2Dialog.y(purchaseItem2);
                    yu0Var.d = payPromotionItemY != null ? cd1.k(payPromotionItemY) : EmptyList.INSTANCE;
                    Context contextRequireContext = rechargeMethodV2Dialog.requireContext();
                    contextRequireContext.getClass();
                    WebPayConfig webPayConfig2 = rechargeMethodV2Dialog.f2162i;
                    new dn7(contextRequireContext, webPayConfig2 != null ? webPayConfig2.getReportConfig() : null, rechargeMethodV2Dialog.p, gn7VarD, new vc8(10), new t97(17, rechargeMethodV2Dialog, purchaseItem2), new ao8(rechargeMethodV2Dialog, vip_type)).show();
                } else {
                    a.l.e = false;
                    rechargeMethodV2Dialog.dismissAllowingStateLoss();
                }
                return Unit.a;
            case 3:
                PayWays payWays = rechargeMethodV2Dialog.k;
                String protection_url3 = payWays != null ? payWays.getProtection_url() : null;
                if (protection_url3 != null && protection_url3.length() != 0) {
                    PayWays payWays2 = rechargeMethodV2Dialog.k;
                    if (payWays2 == null || (protection_url2 = payWays2.getProtection_url()) == null || !StringsKt.M(protection_url2, "?", false)) {
                        PayWays payWays3 = rechargeMethodV2Dialog.k;
                        protection_url = payWays3 != null ? payWays3.getProtection_url() : null;
                        strS = r32.s();
                        str = "?lang=";
                    } else {
                        PayWays payWays4 = rechargeMethodV2Dialog.k;
                        protection_url = payWays4 != null ? payWays4.getProtection_url() : null;
                        strS = r32.s();
                        str = "&lang=";
                    }
                    String strI = js1.i(protection_url, str, strS);
                    PaymentProtectionDialog paymentProtectionDialog = new PaymentProtectionDialog();
                    paymentProtectionDialog.f2157h = strI;
                    WebPayConfig webPayConfig3 = rechargeMethodV2Dialog.f2162i;
                    paymentProtectionDialog.f2158i = webPayConfig3 != null ? webPayConfig3.getReportConfig() : null;
                    w parentFragmentManager = rechargeMethodV2Dialog.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    paymentProtectionDialog.x(parentFragmentManager);
                    PurchaseItem purchaseItem3 = (PurchaseItem) CollectionsKt.R(rechargeMethodV2Dialog.s, rechargeMethodV2Dialog.m);
                    WebPayConfig webPayConfig4 = rechargeMethodV2Dialog.f2162i;
                    if (webPayConfig4 != null && (reportConfig2 = webPayConfig4.getReportConfig()) != null) {
                        c cVar2 = lt8.a;
                        String sceneName2 = reportConfig2.getSceneName();
                        String pageName2 = reportConfig2.getPageName();
                        String orderSrc2 = reportConfig2.getOrderSrc();
                        String bookId2 = reportConfig2.getBookId();
                        String chapterId2 = reportConfig2.getChapterId();
                        Integer chapterOrderId2 = reportConfig2.getChapterOrderId();
                        String tBookId2 = reportConfig2.getTBookId();
                        String clipId2 = reportConfig2.getClipId();
                        String clickClipId2 = reportConfig2.getClickClipId();
                        String playTraceId2 = reportConfig2.getPlayTraceId();
                        int report_channel2 = purchaseItem3 != null ? purchaseItem3.getReport_channel() : 0;
                        ShowPayMethodBean showPayMethodBean2 = rechargeMethodV2Dialog.o;
                        SkuDetail skuDetail2 = rechargeMethodV2Dialog.f2161h;
                        vip_type = skuDetail2 != null ? skuDetail2.getVip_type() : 0;
                        PayPromotionInfo payPromotionInfo2 = rechargeMethodV2Dialog.l;
                        if (vip_type > 0) {
                            if (payPromotionInfo2 != null) {
                                iap_promo2 = payPromotionInfo2.getSub_promo();
                            }
                        } else if (payPromotionInfo2 != null) {
                            iap_promo2 = payPromotionInfo2.getIap_promo();
                        }
                        c.y0(cVar2, "safe_tips_click", sceneName2, pageName2, orderSrc2, bookId2, chapterId2, chapterOrderId2, tBookId2, clipId2, clickClipId2, playTraceId2, report_channel2, showPayMethodBean2, iap_promo2, 98304);
                    }
                }
                return Unit.a;
            default:
                PurchaseItem purchaseItem4 = (PurchaseItem) CollectionsKt.R(rechargeMethodV2Dialog.s, rechargeMethodV2Dialog.m);
                if (purchaseItem4 != null) {
                    WebPayConfig webPayConfig5 = rechargeMethodV2Dialog.f2162i;
                    if (webPayConfig5 != null && (reportConfig3 = webPayConfig5.getReportConfig()) != null) {
                        c cVar3 = lt8.a;
                        String sceneName3 = reportConfig3.getSceneName();
                        String pageName3 = reportConfig3.getPageName();
                        String orderSrc3 = reportConfig3.getOrderSrc();
                        String bookId3 = reportConfig3.getBookId();
                        String chapterId3 = reportConfig3.getChapterId();
                        Integer chapterOrderId3 = reportConfig3.getChapterOrderId();
                        String tBookId3 = reportConfig3.getTBookId();
                        String clipId3 = reportConfig3.getClipId();
                        String clickClipId3 = reportConfig3.getClickClipId();
                        String playTraceId3 = reportConfig3.getPlayTraceId();
                        int report_channel3 = purchaseItem4.getReport_channel();
                        ShowPayMethodBean showPayMethodBean3 = rechargeMethodV2Dialog.o;
                        PayPromotionItem payPromotionItemY2 = rechargeMethodV2Dialog.y(purchaseItem4);
                        c.y0(cVar3, "continue_click", sceneName3, pageName3, orderSrc3, bookId3, chapterId3, chapterOrderId3, tBookId3, clipId3, clickClipId3, playTraceId3, report_channel3, showPayMethodBean3, payPromotionItemY2 != null ? cd1.k(payPromotionItemY2) : EmptyList.INSTANCE, 98304);
                    }
                    rechargeMethodV2Dialog.H(purchaseItem4);
                }
                return Unit.a;
        }
    }
}

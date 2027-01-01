package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vn8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RechargeMethodDialog b;

    public /* synthetic */ vn8(RechargeMethodDialog rechargeMethodDialog, int i2) {
        this.a = i2;
        this.b = rechargeMethodDialog;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ReportBean reportConfig;
        List<PayPromotionItem> iap_promo;
        List<PayPromotionItem> list;
        int i2 = this.a;
        RechargeMethodDialog rechargeMethodDialog = this.b;
        switch (i2) {
            case 0:
                return new xn8(rechargeMethodDialog);
            case 1:
                WebPayConfig webPayConfig = rechargeMethodDialog.f2160i;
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
                    ShowPayMethodBean showPayMethodBean = rechargeMethodDialog.s;
                    SkuDetail skuDetail = rechargeMethodDialog.f2159h;
                    int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
                    PayPromotionInfo payPromotionInfo = rechargeMethodDialog.o;
                    if (vip_type > 0) {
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
                    c.y0(cVar, "choose_page_close", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, 0, showPayMethodBean, list, 114688);
                }
                PurchaseItem purchaseItem = (PurchaseItem) CollectionsKt.firstOrNull(rechargeMethodDialog.p);
                gn7 gn7VarD = bxb.d(rechargeMethodDialog.f2159h, purchaseItem != null ? rechargeMethodDialog.y(purchaseItem) : null, rechargeMethodDialog.n);
                if (purchaseItem != null && bxb.e(rechargeMethodDialog.n, purchaseItem, gn7VarD) && rechargeMethodDialog.isAdded()) {
                    yu0 yu0Var = rechargeMethodDialog.t;
                    yu0Var.b = 1;
                    yu0Var.a = purchaseItem.getReport_channel();
                    yu0Var.c = rechargeMethodDialog.s;
                    PayPromotionItem payPromotionItemY = rechargeMethodDialog.y(purchaseItem);
                    yu0Var.d = payPromotionItemY != null ? cd1.k(payPromotionItemY) : EmptyList.INSTANCE;
                    Context contextRequireContext = rechargeMethodDialog.requireContext();
                    contextRequireContext.getClass();
                    WebPayConfig webPayConfig2 = rechargeMethodDialog.f2160i;
                    new dn7(contextRequireContext, webPayConfig2 != null ? webPayConfig2.getReportConfig() : null, rechargeMethodDialog.t, gn7VarD, new vc8(9), new t97(16, rechargeMethodDialog, purchaseItem), new vn8(rechargeMethodDialog, 2)).show();
                } else {
                    a.l.e = false;
                    rechargeMethodDialog.dismissAllowingStateLoss();
                }
                return Unit.a;
            default:
                a.l.e = false;
                rechargeMethodDialog.dismissAllowingStateLoss();
                return Unit.a;
        }
    }
}

package com.newleaf.app.android.victor.paylib.webpay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.b46;
import defpackage.fa4;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lj3;
import defpackage.lt8;
import defpackage.nc8;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ps6;
import defpackage.rba;
import defpackage.un8;
import defpackage.xxa;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final a f = rba.a;
    public WebPayConfig a;
    public ReportBean b;
    public WebPayConfig.WebSkuDetail c;
    public nc8 d;
    public un8 e;

    public static /* synthetic */ void c(a aVar, int i2, String str, int i3) {
        if ((i3 & 2) != 0) {
            str = "";
        }
        aVar.b(i2, -1000001, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r32v2 */
    public static void f(a aVar, String str, String str2, Integer num, Integer num2, List list, int i2, HashMap map, int i3) {
        HashMap map2;
        String str3;
        String str4 = (i3 & 8) != 0 ? "" : "3007   code = 2";
        String str5 = (i3 & 16) != 0 ? null : "Pre-order failed";
        Integer num3 = (i3 & 32) != 0 ? 0 : num;
        Integer num4 = (i3 & 64) != 0 ? 1001 : num2;
        int i4 = (i3 & 256) != 0 ? 0 : i2;
        if ((i3 & 512) != 0) {
            str3 = null;
            map2 = null;
        } else {
            map2 = map;
            str3 = null;
        }
        c cVar = lt8.a;
        ReportBean reportBean = aVar.b;
        String sceneName = reportBean != null ? reportBean.getSceneName() : str3;
        ReportBean reportBean2 = aVar.b;
        String pageName = reportBean2 != null ? reportBean2.getPageName() : str3;
        ReportBean reportBean3 = aVar.b;
        String orderSrc = reportBean3 != null ? reportBean3.getOrderSrc() : str3;
        WebPayConfig.WebSkuDetail webSkuDetail = aVar.c;
        String strValueOf = webSkuDetail != null ? String.valueOf(webSkuDetail.getGid()) : str3;
        WebPayConfig.WebSkuDetail webSkuDetail2 = aVar.c;
        String productId = webSkuDetail2 != null ? webSkuDetail2.getProductId() : str3;
        WebPayConfig.WebSkuDetail webSkuDetail3 = aVar.c;
        ?? reportPrice = webSkuDetail3 != null ? webSkuDetail3.getReportPrice() : str3;
        ReportBean reportBean4 = aVar.b;
        String traceId = reportBean4 != null ? reportBean4.getTraceId() : str3;
        ReportBean reportBean5 = aVar.b;
        String bookId = reportBean5 != null ? reportBean5.getBookId() : str3;
        ReportBean reportBean6 = aVar.b;
        String chapterId = reportBean6 != null ? reportBean6.getChapterId() : str3;
        ReportBean reportBean7 = aVar.b;
        ?? chapterOrderId = reportBean7 != null ? reportBean7.getChapterOrderId() : str3;
        ReportBean reportBean8 = aVar.b;
        String tBookId = reportBean8 != null ? reportBean8.getTBookId() : str3;
        ReportBean reportBean9 = aVar.b;
        String playTraceId = reportBean9 != null ? reportBean9.getPlayTraceId() : str3;
        ReportBean reportBean10 = aVar.b;
        String clipId = reportBean10 != null ? reportBean10.getClipId() : str3;
        ReportBean reportBean11 = aVar.b;
        String clickClipId = reportBean11 != null ? reportBean11.getClickClipId() : str3;
        ReportBean reportBean12 = aVar.b;
        String reportInfo = reportBean12 != null ? reportBean12.getReportInfo() : str3;
        WebPayConfig.WebSkuDetail webSkuDetail4 = aVar.c;
        String discountId = webSkuDetail4 != null ? webSkuDetail4.getDiscountId() : str3;
        ReportBean reportBean13 = aVar.b;
        ?? screenType = reportBean13 != null ? reportBean13.getScreenType() : str3;
        ReportBean reportBean14 = aVar.b;
        c.F(cVar, str, sceneName, pageName, orderSrc, str2, "", strValueOf, productId, reportPrice, traceId, bookId, chapterId, chapterOrderId, tBookId, num4, playTraceId, clipId, clickClipId, reportInfo, discountId, screenType, str4, str5, num3, reportBean14 != null ? reportBean14.getPayMode() : str3, null, list, i4, str.equals("pay_start") ? com.newleaf.app.android.victor.paylib.a.l.g : str3, map2, null, -2046820352);
    }

    public final void a() {
        c(this, 101, ji1.o(R.string.pre_order_failed), 4);
        WebPayConfig webPayConfig = this.a;
        f(this, "pay_failed", "", null, null, webPayConfig != null ? webPayConfig.getDiscountChannelInfo() : null, 0, null, 864);
        c cVar = lt8.a;
        String strO = ji1.o(R.string.pre_order_failed);
        cVar.getClass();
        c.s(cVar, "3007 code=2", strO, "pay", "", "", 0, 0, "", "", null, 512);
    }

    public final void b(int i2, int i3, String str) {
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, b46.a, null, new ThirdPayHelper$fail$1(this, i2, str, i3, null), 2);
    }

    public final void d(WebPayConfig webPayConfig, nc8 nc8Var) {
        webPayConfig.getClass();
        this.d = nc8Var;
        this.a = webPayConfig;
        this.b = webPayConfig.getReportConfig();
        WebPayConfig webPayConfig2 = this.a;
        this.c = webPayConfig2 != null ? webPayConfig2.getWebSkuDetail() : null;
        WebPayConfig webPayConfig3 = this.a;
        if (TextUtils.isEmpty(webPayConfig3 != null ? webPayConfig3.getOrderId() : null)) {
            return;
        }
        WebPayConfig webPayConfig4 = this.a;
        webPayConfig4.getClass();
        String orderId = webPayConfig4.getOrderId();
        orderId.getClass();
        e(orderId, "", null);
    }

    public final void e(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
            WebPayConfig webPayConfig = this.a;
            aVar.getClass();
            str3 = com.newleaf.app.android.victor.paylib.a.c(webPayConfig);
        }
        if (TextUtils.isEmpty(str3)) {
            c(this, 55, ji1.o(R.string.purchase_failed), 4);
            c cVar = lt8.a;
            cVar.getClass();
            c.s(cVar, "3012", "doThirdPay  --> jumpUrl is null", "pay", "", "", 0, 0, "", "", null, 512);
            return;
        }
        ps6 ps6Var = os6.a;
        Activity activityD = ps6Var.d();
        activityD.getClass();
        un8 un8Var = new un8(activityD, str, str2, this.a);
        this.e = un8Var;
        un8Var.show();
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str3));
            intent.addFlags(268435456);
            ps6Var.d().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void g(WebPayConfig webPayConfig, nc8 nc8Var) {
        webPayConfig.getClass();
        this.d = nc8Var;
        this.a = webPayConfig;
        this.b = webPayConfig.getReportConfig();
        WebPayConfig webPayConfig2 = this.a;
        this.c = webPayConfig2 != null ? webPayConfig2.getWebSkuDetail() : null;
        PurchaseItem purchaseItem = webPayConfig.getPurchaseItem();
        if (purchaseItem != null) {
            int type = purchaseItem.getType();
            PurchaseItem.Companion.getClass();
            if (type == PurchaseItem.WEB_SPECIFIC) {
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "api/video/store/createThirdPayOrder", new ThirdPayHelper$createOrderForDirectThirdPay$1(this, null), new ThirdPayHelper$createOrderForDirectThirdPay$2(this, null, null));
                return;
            }
        }
        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/store/createOrder", new ThirdPayHelper$createOrderForThirdPay$1(this, null), new ThirdPayHelper$createOrderForThirdPay$2(this, null, null));
    }

    public final void h(CheckResponse checkResponse) {
        checkResponse.getClass();
        Lazy lazy = lj3.a;
        WebPayConfig.WebSkuDetail webSkuDetail = this.c;
        lj3.c(webSkuDetail != null ? webSkuDetail.getProductId() : null, checkResponse.getAmount());
        WebPayConfig.WebSkuDetail webSkuDetail2 = this.c;
        String productId = webSkuDetail2 != null ? webSkuDetail2.getProductId() : null;
        double amount = checkResponse.getAmount();
        WebPayConfig.WebSkuDetail webSkuDetail3 = this.c;
        com.newleaf.app.android.victor.report.kissreport.a.d(productId, String.valueOf(webSkuDetail3 != null ? Integer.valueOf(webSkuDetail3.getGid()) : null), amount);
        if (checkResponse.getAccount() != null) {
            try {
                xxa.a.E0(checkResponse.getAccount(), true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, b46.a, null, new ThirdPayHelper$success$2(this, checkResponse, null), 2);
    }
}

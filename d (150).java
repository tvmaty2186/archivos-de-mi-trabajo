package com.newleaf.app.android.victor.paylib.iap;

import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.b46;
import defpackage.fa4;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.nc8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pa4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public static BillingClient a = null;
    public static WebPayConfig b = null;
    public static SkuDetail c = null;
    public static ReportBean d = null;
    public static nc8 e = null;
    public static String f = "";
    public static pa4 g;

    public static void a(int i2, String str, Integer num) {
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, b46.a, null, new GoogleUSPayBilling$payFail$1(i2, str, num, null), 2);
    }

    public static void b(int i2, String str, String str2, String str3, String str4) {
        String str5;
        String orderSrc;
        String str6;
        String strValueOf;
        String playTraceId = "";
        if ((i2 & 8) != 0) {
            SkuDetail skuDetail = c;
            if (skuDetail == null || (strValueOf = String.valueOf(skuDetail.getGid())) == null) {
                strValueOf = "";
            }
            str5 = strValueOf;
        } else {
            str5 = str3;
        }
        String str7 = (i2 & 16) != 0 ? "" : str4;
        String str8 = (i2 & 128) != 0 ? "" : "3007";
        String str9 = (i2 & 256) != 0 ? null : "Pre-order failed";
        SkuDetail skuDetail2 = c;
        int iValueOf = 1001;
        int iCalculatePriceAmount = skuDetail2 != null ? skuDetail2.calculatePriceAmount() : 0;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        ReportBean reportBean = d;
        String sceneName = reportBean != null ? reportBean.getSceneName() : null;
        ReportBean reportBean2 = d;
        String pageName = reportBean2 != null ? reportBean2.getPageName() : null;
        if (TextUtils.isEmpty("")) {
            ReportBean reportBean3 = d;
            orderSrc = reportBean3 != null ? reportBean3.getOrderSrc() : null;
        } else {
            orderSrc = "";
        }
        Integer numValueOf = Integer.valueOf(iCalculatePriceAmount);
        ReportBean reportBean4 = d;
        String traceId = reportBean4 != null ? reportBean4.getTraceId() : null;
        ReportBean reportBean5 = d;
        String bookId = reportBean5 != null ? reportBean5.getBookId() : null;
        ReportBean reportBean6 = d;
        String chapterId = reportBean6 != null ? reportBean6.getChapterId() : null;
        ReportBean reportBean7 = d;
        Integer chapterOrderId = reportBean7 != null ? reportBean7.getChapterOrderId() : null;
        ReportBean reportBean8 = d;
        String tBookId = reportBean8 != null ? reportBean8.getTBookId() : null;
        if (str.equals("pay_start")) {
            PurchaseItem purchaseItem = com.newleaf.app.android.victor.paylib.a.l.f;
            iValueOf = Integer.valueOf(purchaseItem != null ? purchaseItem.getReport_channel() : 1000001);
        }
        if (TextUtils.isEmpty("")) {
            ReportBean reportBean9 = d;
            if (reportBean9 != null) {
                playTraceId = reportBean9.getPlayTraceId();
                str6 = playTraceId;
            } else {
                str6 = null;
            }
        } else {
            str6 = playTraceId;
        }
        ReportBean reportBean10 = d;
        String clipId = reportBean10 != null ? reportBean10.getClipId() : null;
        ReportBean reportBean11 = d;
        String clickClipId = reportBean11 != null ? reportBean11.getClickClipId() : null;
        ReportBean reportBean12 = d;
        String reportInfo = reportBean12 != null ? reportBean12.getReportInfo() : null;
        SkuDetail skuDetail3 = c;
        String promotion_id = skuDetail3 != null ? skuDetail3.getPromotion_id() : null;
        ReportBean reportBean13 = d;
        Integer screenType = reportBean13 != null ? reportBean13.getScreenType() : null;
        ReportBean reportBean14 = d;
        com.newleaf.app.android.victor.report.kissreport.c.F(cVar, str, sceneName, pageName, orderSrc, str2, "", str5, str7, numValueOf, traceId, bookId, chapterId, chapterOrderId, tBookId, iValueOf, str6, clipId, clickClipId, reportInfo, promotion_id, screenType, str8, str9, 0, reportBean14 != null ? reportBean14.getPayMode() : null, null, null, 0, str.equals("pay_start") ? com.newleaf.app.android.victor.paylib.a.l.g : null, null, null, -570425344);
    }
}

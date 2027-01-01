package com.newleaf.app.android.victor.paylib.iap;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.LaunchExternalLinkParams;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.b46;
import defpackage.fa4;
import defpackage.ho3;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ps6;
import defpackage.zy5;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Integer num = (Integer) obj2;
        num.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(str);
        fa4 fa4Var = fa4.a;
        if (zIsEmpty) {
            String strO = ji1.o(R.string.pre_order_failed);
            pa2 pa2Var = ow2.a;
            ki1.C(fa4Var, b46.a, null, new GoogleUSPayBilling$payFail$1(101, strO, num, null), 2);
        } else {
            ps6 ps6Var = os6.a;
            Activity activityE = ps6Var.e();
            if (activityE == null || activityE.isFinishing() || activityE.isDestroyed()) {
                activityE = ps6Var.d();
            }
            if (activityE == null || activityE.isFinishing() || activityE.isDestroyed()) {
                activityE = null;
            }
            WebPayConfig webPayConfig = d.b;
            String showThirdPayUrl = webPayConfig != null ? webPayConfig.getShowThirdPayUrl() : null;
            Integer numValueOf = Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK);
            if (activityE == null || activityE.isFinishing() || activityE.isDestroyed()) {
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                cVar.getClass();
                com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3014", "doGooglePay  --> purchase activity is null or destroyed", "pay", "", "", 0, 0, "", "", null, 512);
                pa2 pa2Var2 = ow2.a;
                ki1.C(fa4Var, b46.a, null, new GoogleUSPayBilling$payFail$1(101, "purchase activity is null or destroyed", numValueOf, null), 2);
            } else {
                zy5 zy5Var = zy5.a;
                zy5Var.f("cms_pay", "US pay start launchExternalLink");
                if (str == null || str.length() == 0 || showThirdPayUrl == null || showThirdPayUrl.length() == 0) {
                    zy5Var.f("cms_pay", "US pay start launchExternalLink paymentToke or thirdPayUrl is null");
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    cVar2.getClass();
                    com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, "3014", "doGooglePay  --> paymentToke or thirdPayUrl is null", "pay", "", "", 0, 0, "", "", null, 512);
                    pa2 pa2Var3 = ow2.a;
                    ki1.C(fa4Var, b46.a, null, new GoogleUSPayBilling$payFail$1(101, "paymentToke or thirdPayUrl is null", numValueOf, null), 2);
                } else {
                    LaunchExternalLinkParams launchExternalLinkParamsBuild = LaunchExternalLinkParams.newBuilder().setBillingProgram(1).setLinkUri(Uri.parse(showThirdPayUrl)).setLinkType(1).setLaunchMode(2).build();
                    launchExternalLinkParamsBuild.getClass();
                    ho3 ho3Var = new ho3(26);
                    BillingClient billingClient = d.a;
                    if (billingClient != null) {
                        billingClient.launchExternalLink(activityE, launchExternalLinkParamsBuild, ho3Var);
                    }
                }
            }
        }
        return Unit.a;
    }
}

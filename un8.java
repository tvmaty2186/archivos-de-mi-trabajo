package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.lt8;
import defpackage.un8;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class un8 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f4304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4305i;
    public final String j;
    public final WebPayConfig k;
    public final Lazy l;
    public final Lazy m;
    public ReportBean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un8(Activity activity, String str, String str2, WebPayConfig webPayConfig) {
        super(activity, R.style.commonDialog);
        activity.getClass();
        this.f4304h = activity;
        this.f4305i = str;
        this.j = str2;
        this.k = webPayConfig;
        this.l = a.b(new nw7(this, 5));
        this.m = a.b(new tn8(this, 0));
    }

    @Override // defpackage.td0
    public final void h() {
        o(0, 0);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        WebPayConfig webPayConfig = this.k;
        this.n = webPayConfig != null ? webPayConfig.getReportConfig() : null;
        setOnDismissListener(new v71(this, 5));
        yl2 yl2Var = (yl2) this.l.getValue();
        if (yl2Var != null) {
            goa.n(new Function0() { // from class: com.newleaf.app.android.victor.paylib.dialog.a
                /* JADX WARN: Code duplicated, block: B:17:0x0059  */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    PurchaseItem purchaseItem;
                    c cVar = lt8.a;
                    un8 un8Var = this.a;
                    ReportBean reportBean = un8Var.n;
                    String str = un8Var.f4305i;
                    String sceneName = reportBean != null ? reportBean.getSceneName() : null;
                    ReportBean reportBean2 = un8Var.n;
                    c.i0(cVar, "confirm", "multipay_confirm", sceneName, reportBean2 != null ? reportBean2.getPageName() : null, null, 48);
                    WebPayConfig webPayConfig2 = un8Var.k;
                    if (webPayConfig2 == null || (purchaseItem = webPayConfig2.getPurchaseItem()) == null) {
                        un8Var.p().show();
                        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, "api/video/store/getOrderStatus", new RechargeConfirmDialog$getOrderStatus$1(un8Var, null), new RechargeConfirmDialog$getOrderStatus$2(str, un8Var, null));
                    } else {
                        int type = purchaseItem.getType();
                        PurchaseItem.Companion.getClass();
                        if (type == PurchaseItem.WEB_SPECIFIC) {
                            un8Var.p().show();
                            Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, "api/video/store/checkOrder", new RechargeConfirmDialog$checkOrder$1(un8Var, null), new RechargeConfirmDialog$checkOrder$2(str, un8Var, null));
                        } else {
                            un8Var.p().show();
                            Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, "api/video/store/getOrderStatus", new RechargeConfirmDialog$getOrderStatus$1(un8Var, null), new RechargeConfirmDialog$getOrderStatus$2(str, un8Var, null));
                        }
                    }
                    return Unit.a;
                }
            }, yl2Var.q);
            goa.n(new tn8(this, 1), yl2Var.s);
        }
        o(0, 0);
    }

    @Override // defpackage.pk1, android.app.Dialog
    public final void onStart() {
        super.onStart();
        c cVar = lt8.a;
        ReportBean reportBean = this.n;
        String sceneName = reportBean != null ? reportBean.getSceneName() : null;
        ReportBean reportBean2 = this.n;
        c.i0(cVar, "show", "multipay_confirm", sceneName, reportBean2 != null ? reportBean2.getPageName() : null, null, 48);
    }

    public final xw5 p() {
        return (xw5) this.m.getValue();
    }

    @Override // defpackage.td0
    public final void k() {
    }
}

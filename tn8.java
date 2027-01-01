package defpackage;

import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.paylib.webpay.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tn8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ un8 b;

    public /* synthetic */ tn8(un8 un8Var, int i2) {
        this.a = i2;
        this.b = un8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        un8 un8Var = this.b;
        switch (i2) {
            case 0:
                return new xw5(un8Var.f4304h);
            default:
                c cVar = lt8.a;
                ReportBean reportBean = un8Var.n;
                String sceneName = reportBean != null ? reportBean.getSceneName() : null;
                ReportBean reportBean2 = un8Var.n;
                c.i0(cVar, "cancel", "multipay_confirm", sceneName, reportBean2 != null ? reportBean2.getPageName() : null, null, 48);
                a.c(a.f, 102, null, 6);
                un8Var.dismiss();
                return Unit.a;
        }
    }
}

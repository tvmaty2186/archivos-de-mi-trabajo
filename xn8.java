package defpackage;

import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xn8 implements nc8 {
    public final /* synthetic */ RechargeMethodDialog a;

    public xn8(RechargeMethodDialog rechargeMethodDialog) {
        this.a = rechargeMethodDialog;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
        oc8 oc8Var = this.a.l;
        if (oc8Var != null) {
            oc8Var.G(webPayConfig);
        }
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        RechargeMethodDialog rechargeMethodDialog = this.a;
        xw5 xw5Var = rechargeMethodDialog.x;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        rechargeMethodDialog.x = null;
        oc8 oc8Var = rechargeMethodDialog.l;
        if (oc8Var != null) {
            oc8Var.N(i2, str, num, webPayConfig);
        }
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        RechargeMethodDialog rechargeMethodDialog = this.a;
        xw5 xw5Var = rechargeMethodDialog.x;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        rechargeMethodDialog.x = null;
        oc8 oc8Var = rechargeMethodDialog.l;
        if (oc8Var != null) {
            oc8Var.r(i2, i3, i4, i5, z, obj, z2, z3);
        }
    }
}

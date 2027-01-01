package defpackage;

import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class do8 implements nc8 {
    public final /* synthetic */ RechargeMethodV2Dialog a;

    public do8(RechargeMethodV2Dialog rechargeMethodV2Dialog) {
        this.a = rechargeMethodV2Dialog;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
        oc8 oc8Var = this.a.j;
        if (oc8Var != null) {
            oc8Var.G(webPayConfig);
        }
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        RechargeMethodV2Dialog rechargeMethodV2Dialog = this.a;
        xw5 xw5Var = rechargeMethodV2Dialog.w;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        rechargeMethodV2Dialog.w = null;
        oc8 oc8Var = rechargeMethodV2Dialog.j;
        if (oc8Var != null) {
            oc8Var.N(i2, str, num, webPayConfig);
        }
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        RechargeMethodV2Dialog rechargeMethodV2Dialog = this.a;
        xw5 xw5Var = rechargeMethodV2Dialog.w;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        rechargeMethodV2Dialog.w = null;
        oc8 oc8Var = rechargeMethodV2Dialog.j;
        if (oc8Var != null) {
            oc8Var.r(i2, i3, i4, i5, z, obj, z2, z3);
        }
    }
}

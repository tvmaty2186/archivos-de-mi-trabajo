package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qd3 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3956i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd3(Context context) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f3955h = a.b(new xr2(this, 3));
    }

    @Override // defpackage.td0
    public final void h() {
        o(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        Lazy lazy = this.f3955h;
        if (((ak2) lazy.getValue()) != null) {
            ak2 ak2Var = (ak2) lazy.getValue();
            ak2Var.t.setOnClickListener(new kg(this, 29));
            ak2Var.q.setBackground(new xx1(kotlin.collections.a.b(new rx1(cd1.i(new qx1(Color.parseColor("#180A02"), 0.75f), new qx1(Color.parseColor("#1A0500"), 0.8f), new qx1(Color.parseColor("#331603"), 0.85f), new qx1(Color.parseColor("#4D1D08"), 0.9f), new qx1(Color.parseColor("#843412"), 0.95f), new qx1(Color.parseColor("#BB4C02"), 1.0f)), CustomBackgroundLinearDrawable$Angle.BOTTOM_TOP)), z69.b(12.0f), new rx1(cd1.i(new qx1(Color.parseColor("#CCDEAD93"), 0.0f), new qx1(Color.parseColor("#26FFFFFF"), 0.3f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM), z69.b(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
            ak2Var.t.setBackground(new pd3(z69.b(4.0f)));
            TextView textView = ak2Var.u;
            textView.getClass();
            textView.post(new iw9(9, textView, new String[]{"#FFBD7A", "#FFF7F4", "#FFBD7A"}));
            o(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE);
        }
    }

    public final void p() {
        this.f3956i = 1000;
        this.j = 500;
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        ak2 ak2Var = (ak2) this.f3955h.getValue();
        ak2Var.r.setText(String.valueOf(this.f3956i));
        TextView textView = ak2Var.r;
        textView.getClass();
        try {
            textView.post(new bw4(textView, 23, new int[]{Color.parseColor("#FFF5DA"), Color.parseColor("#F0BB86")}, new float[]{0.0f, 0.78261f}));
        } catch (Exception e) {
            e.printStackTrace();
        }
        ak2Var.s.setText(ji1.p(R.string.redeem_code_success_description, String.valueOf(this.j)));
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sc8 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4116i;
    public final String j;
    public final String k;
    public final Integer l;
    public final int m;
    public Function0 n;
    public el2 o;
    public Function0 p;
    public String q;

    public /* synthetic */ sc8(Context context, String str, String str2, String str3, String str4, Integer num, Function0 function0, int i2) {
        this(context, str, str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? 1 : num, 5, (i2 & 128) != 0 ? null : function0);
    }

    @Override // defpackage.td0
    public final void h() {
        View view;
        try {
            el2 el2Var = (el2) z02.c(getLayoutInflater(), R.layout.dialog_pay_pending_content, null, false);
            this.o = el2Var;
            if (el2Var != null && (view = el2Var.d) != null) {
                setContentView(view);
            }
            p();
            o(0, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        el2 el2Var = (el2) z02.c(getLayoutInflater(), R.layout.dialog_pay_pending_content, null, false);
        this.o = el2Var;
        if (el2Var != null && (view = el2Var.d) != null) {
            setContentView(view);
        }
        p();
        o(0, 0);
        setOnDismissListener(new y4(this, 13));
    }

    public final void p() {
        el2 el2Var = this.o;
        if (el2Var != null) {
            el2Var.r.setText(TextUtils.isEmpty(this.q) ? ji1.o(R.string.pay_pending_state) : this.q);
            goa.n(new u58(this, 3), el2Var.s);
        }
    }

    public final void q(String str) {
        Context context = this.d;
        Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
        int iE = activityD != null ? u8b.e(activityD) : 1;
        try {
            c cVar = lt8.a;
            String str2 = this.f4115h;
            String str3 = str2 == null ? "" : str2;
            String str4 = this.f4116i;
            cVar.h0(iE, str, "vip_membership_exist_uid_unmatched", str3, str4 == null ? "" : str4, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void r(String str) {
        Context context = this.d;
        Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
        lt8.a.M0(this.f4115h, this.f4116i, str, this.j, this.k, this.l, this.m, activityD != null ? u8b.e(activityD) : 1);
    }

    public final void s() {
        this.q = "Your purchase is pending. Please wait for confirmation.";
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        r("show");
        q("show");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc8(Context context, String str, String str2, String str3, String str4, Integer num, int i2, Function0 function0) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f4115h = str;
        this.f4116i = str2;
        this.j = str3;
        this.k = str4;
        this.l = num;
        this.m = i2;
        this.n = function0;
        this.q = "";
    }
}

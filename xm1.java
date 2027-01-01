package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xm1 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4571h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f4572i;
    public Object j;
    public Function0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm1(Context context) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.j = context;
        this.f4572i = a.b(new xr2(this, 5));
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2 = this.f4571h;
        final int i3 = 1;
        Lazy lazy = this.f4572i;
        final int i4 = 0;
        switch (i2) {
            case 0:
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                sj2 sj2Var = (sj2) lazy.getValue();
                if (sj2Var != null) {
                    goa.n(new wm1(this, 0), sj2Var.q);
                    goa.n(new wm1(this, 1), sj2Var.r);
                }
                o(0, 0);
                break;
            default:
                super.onCreate(bundle);
                goa.n(new Function0(this) { // from class: sx3
                    public final /* synthetic */ xm1 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        xm1 xm1Var = this.b;
                        switch (i5) {
                            case 0:
                                Function0 function0 = xm1Var.k;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                xm1Var.dismiss();
                                break;
                            default:
                                xm1Var.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                }, ((ek2) lazy.getValue()).s);
                goa.n(new Function0(this) { // from class: sx3
                    public final /* synthetic */ xm1 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i3;
                        xm1 xm1Var = this.b;
                        switch (i5) {
                            case 0:
                                Function0 function0 = xm1Var.k;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                xm1Var.dismiss();
                                break;
                            default:
                                xm1Var.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                }, ((ek2) lazy.getValue()).q);
                o(0, 0);
                break;
        }
    }

    public void p() {
        ((sj2) this.f4572i.getValue()).s.setText("jump 前置条件配置错误，请检查xx条件配置");
    }

    public void q(Function0 function0) {
        this.j = (wm1) function0;
    }

    public void r(Function0 function0) {
        this.k = (wm1) function0;
    }

    public void s(r8a r8aVar) {
        this.k = r8aVar;
    }

    public void t(String str) {
        str.getClass();
        ((sj2) this.f4572i.getValue()).t.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm1(TestDialogActivity testDialogActivity) {
        super(testDialogActivity, R.style.commonDialog);
        testDialogActivity.getClass();
        this.f4572i = a.b(new a5(this, 16));
    }
}

package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yr2 extends xe0 {
    public final Lazy l;
    public zp2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr2(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        fragmentActivity.getClass();
        this.l = a.b(new xr2(this, 0));
    }

    @Override // defpackage.qk2
    public final String b() {
        return "no_id";
    }

    @Override // defpackage.td0
    public final void h() {
        o(0, 0);
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yj2 yj2Var = (yj2) this.l.getValue();
        ConstraintLayout constraintLayout = yj2Var.q;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#292929"));
        gradientDrawable.setCornerRadius(goa.e(12.0f));
        constraintLayout.setBackground(gradientDrawable);
        TextView textView = yj2Var.u;
        textView.getClass();
        u8b.r(goa.e(4.0f), textView);
        TextView textView2 = yj2Var.r;
        textView2.getClass();
        u8b.r(goa.e(4.0f), textView2);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: wr2
            public final /* synthetic */ yr2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                yr2 yr2Var = this.b;
                switch (i3) {
                    case 0:
                        yr2Var.dismiss();
                        c.O0(lt8.a, "close", 1, 6);
                        break;
                    default:
                        c.O0(lt8.a, "click", 1, 6);
                        zp2 zp2Var = yr2Var.m;
                        if (zp2Var != null) {
                            zp2Var.invoke();
                        }
                        yr2Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: wr2
            public final /* synthetic */ yr2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                yr2 yr2Var = this.b;
                switch (i4) {
                    case 0:
                        yr2Var.dismiss();
                        c.O0(lt8.a, "close", 1, 6);
                        break;
                    default:
                        c.O0(lt8.a, "click", 1, 6);
                        zp2 zp2Var = yr2Var.m;
                        if (zp2Var != null) {
                            zp2Var.invoke();
                        }
                        yr2Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, textView);
        o(0, 0);
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        c.O0(lt8.a, "show", 1, 6);
    }
}

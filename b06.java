package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.util.g;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b06 extends xe0 {
    public final Lazy l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b06(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        fragmentActivity.getClass();
        this.l = a.b(new xr2(this, 12));
    }

    @Override // defpackage.qk2
    public final String b() {
        return "no_id";
    }

    @Override // defpackage.td0
    public final void h() {
        mk2 mk2VarR = r();
        AppCompatImageView appCompatImageView = mk2VarR != null ? mk2VarR.q : null;
        mk2 mk2VarR2 = r();
        l(appCompatImageView, mk2VarR2 != null ? mk2VarR2.r : null, o(0, i(300)), 0);
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        mv8 mv8VarE;
        super.onCreate(bundle);
        mk2 mk2VarR = r();
        final int i2 = 0;
        if (mk2VarR != null) {
            int i3 = xxa.a.n0() ? R.drawable.bg_login_reward_dialog_v2 : R.drawable.bg_login_reward_dialog;
            Set set = x94.a;
            LinearLayout linearLayout = mk2VarR.r;
            linearLayout.getClass();
            Pair pairP = x94.p(linearLayout);
            int iIntValue = ((Number) pairP.component1()).intValue();
            int iIntValue2 = ((Number) pairP.component2()).intValue();
            rv8 rv8VarA = x94.a(false, false);
            if (iIntValue > 0 && iIntValue2 > 0) {
                rv8VarA.t(iIntValue, iIntValue2);
            }
            try {
                mv8VarE = com.bumptech.glide.a.e(linearLayout);
            } catch (Exception unused) {
                mv8VarE = null;
            }
            final int i4 = 1;
            if (mv8VarE != null) {
                wu8 wu8Var = (wu8) mv8VarE.p(Integer.valueOf(i3)).a(rv8VarA).N(x94.b).z(true);
                wu8Var.L(new v94(linearLayout), null, wu8Var, lu0.g);
            }
            mk2VarR.q.setOnClickListener(new View.OnClickListener(this) { // from class: a06
                public final /* synthetic */ b06 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i2;
                    b06 b06Var = this.b;
                    switch (i5) {
                        case 0:
                            lt8.a.A("close", "main_scene", "discover", "first_login_popup");
                            b06Var.dismiss();
                            break;
                        default:
                            int i6 = LoginNewActivity.L;
                            Context context = b06Var.d;
                            context.getClass();
                            t57.e(context, "discover", "first_install", "main_scene", false);
                            lt8.a.A("guide_click", "main_scene", "discover", "first_login_popup");
                            b06Var.dismiss();
                            break;
                    }
                }
            });
            mk2VarR.s.setOnClickListener(new View.OnClickListener(this) { // from class: a06
                public final /* synthetic */ b06 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i4;
                    b06 b06Var = this.b;
                    switch (i5) {
                        case 0:
                            lt8.a.A("close", "main_scene", "discover", "first_login_popup");
                            b06Var.dismiss();
                            break;
                        default:
                            int i6 = LoginNewActivity.L;
                            Context context = b06Var.d;
                            context.getClass();
                            t57.e(context, "discover", "first_install", "main_scene", false);
                            lt8.a.A("guide_click", "main_scene", "discover", "first_login_popup");
                            b06Var.dismiss();
                            break;
                    }
                }
            });
        }
        mk2 mk2VarR2 = r();
        AppCompatImageView appCompatImageView = mk2VarR2 != null ? mk2VarR2.q : null;
        mk2 mk2VarR3 = r();
        l(appCompatImageView, mk2VarR3 != null ? mk2VarR3.r : null, o(0, i(300)), 0);
    }

    public final mk2 r() {
        return (mk2) this.l.getValue();
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        TextView textView = r().t;
        textView.getClass();
        w34.k(textView, new c35(10));
        lt8.a.A("show", "main_scene", "discover", "first_login_popup");
        g gVar = g.a;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.g("login_reward_dialog_showed", true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        g58 g58Var2 = g.b;
        if (g58Var2 != null) {
            g58Var2.i(jCurrentTimeMillis, "hall_login_reward_dialog_show_time");
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }
}

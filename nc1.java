package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.CoinsExperience;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nc1 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CoinsExperience f3715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f3716i;
    public r55 j;
    public CountDownTimer k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc1(Context context, CoinsExperience coinsExperience) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f3715h = coinsExperience;
        this.f3716i = a.b(new a5(this, 9));
        this.l = 6;
    }

    public static final void p(nc1 nc1Var) {
        TextView textView;
        String str = ji1.o(R.string.unlock_now) + " (" + nc1Var.l + ")";
        lj2 lj2Var = (lj2) nc1Var.f3716i.getValue();
        if (lj2Var == null || (textView = lj2Var.t) == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // defpackage.td0
    public final void k() {
        dismiss();
        r55 r55Var = this.j;
        if (r55Var != null) {
            r55Var.invoke();
        }
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.k = null;
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String title;
        String unlock_coin_text;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        lj2 lj2Var = (lj2) this.f3716i.getValue();
        if (lj2Var != null) {
            TextView textView = lj2Var.r;
            TextView textView2 = lj2Var.u;
            String str = "";
            CoinsExperience coinsExperience = this.f3715h;
            if (coinsExperience == null || (title = coinsExperience.getTitle()) == null) {
                title = "";
            }
            textView2.setText(title);
            w34.J(textView2, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
            if (coinsExperience != null && (unlock_coin_text = coinsExperience.getUnlock_coin_text()) != null) {
                str = unlock_coin_text;
            }
            textView.setText(str);
            w34.J(textView, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
            lj2Var.s.setText(coinsExperience != null ? coinsExperience.getSubtitle() : null);
            goa.n(new qd0(this, 13), lj2Var.q);
            this.k = new mc1(this).start();
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        c.i0(lt8.a, "show", "unlock_reward_popup", "main_scene", "player", null, 48);
        super.show();
    }
}

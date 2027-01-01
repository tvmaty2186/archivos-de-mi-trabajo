package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.CloseVotePopup;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ejb extends td0 {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CloseVotePopup f2686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2687i;
    public final Lazy j;
    public Function0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejb(Context context, CloseVotePopup closeVotePopup) {
        super(context, R.style.commonDialog);
        context.getClass();
        closeVotePopup.getClass();
        this.f2686h = closeVotePopup;
        this.f2687i = a.b(new nw7(this, 23));
        this.j = a.b(new ib(context, 21));
    }

    @Override // defpackage.td0
    public final void h() {
        o(0, 0);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String vote_id;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        zm2 zm2Var = (zm2) this.f2687i.getValue();
        if (zm2Var != null) {
            AppCompatTextView appCompatTextView = zm2Var.u;
            AppCompatTextView appCompatTextView2 = zm2Var.r;
            AppCompatTextView appCompatTextView3 = zm2Var.s;
            ConstraintLayout constraintLayout = zm2Var.q;
            constraintLayout.getClass();
            bh7.U(constraintLayout);
            appCompatTextView.getClass();
            w34.J(appCompatTextView, new String[]{"#FFF1D9", "#FF9350"}, 1);
            appCompatTextView3.getClass();
            jr0.O(appCompatTextView3, goa.e(3.0f));
            appCompatTextView2.getClass();
            jr0.O(appCompatTextView2, goa.e(3.0f));
            Context context = appCompatTextView3.getContext();
            context.getClass();
            appCompatTextView3.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
            Context context2 = appCompatTextView2.getContext();
            context2.getClass();
            appCompatTextView2.setBackground(new djb(context2, djb.j, R.drawable.btn_vote_campaign, 3));
            CloseVotePopup closeVotePopup = this.f2686h;
            String title = closeVotePopup.getTitle();
            if (title == null) {
                title = "";
            }
            appCompatTextView.setText(title);
            AppCompatTextView appCompatTextView4 = zm2Var.t;
            String subtitle = closeVotePopup.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            appCompatTextView4.setText(subtitle);
            String remind_btn_text = closeVotePopup.getRemind_btn_text();
            if (remind_btn_text == null) {
                remind_btn_text = "";
            }
            appCompatTextView3.setText(remind_btn_text);
            String close_btn_text = closeVotePopup.getClose_btn_text();
            appCompatTextView2.setText(close_btn_text != null ? close_btn_text : "");
            appCompatTextView3.setAlpha((closeVotePopup.getRemind_status() == 1 || (vote_id = closeVotePopup.getVote_id()) == null || vote_id.length() == 0) ? 0.3f : 1.0f);
            goa.n(new vr9(19, this, zm2Var), appCompatTextView3);
            goa.n(new pr9(this, 21), appCompatTextView2);
        }
        o(0, 0);
        setOnDismissListener(new y4(this, 17));
    }

    public final void p(Function0 function0) {
        this.k = function0;
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mjb extends td0 {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3643h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f3644i;
    public boolean j;
    public Serializable k;
    public x44 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(Context context, VoteExpiredPopup voteExpiredPopup, boolean z) {
        super(context, R.style.commonDialog);
        context.getClass();
        voteExpiredPopup.getClass();
        this.k = voteExpiredPopup;
        this.j = z;
        this.f3644i = a.b(new nw7(this, 25));
    }

    @Override // defpackage.td0
    public final void h() {
        switch (this.f3643h) {
            case 0:
                o(0, 0);
                break;
            default:
                o(0, 0);
                break;
        }
    }

    @Override // defpackage.td0
    public void k() {
        switch (this.f3643h) {
            case 1:
                if (!this.j) {
                    dismiss();
                } else {
                    Context context = this.d;
                    context.getClass();
                    ((Activity) context).finish();
                }
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2 = this.f3643h;
        int i3 = 1;
        Lazy lazy = this.f3644i;
        switch (i2) {
            case 0:
                VoteExpiredPopup voteExpiredPopup = (VoteExpiredPopup) this.k;
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                bn2 bn2Var = (bn2) lazy.getValue();
                if (bn2Var != null) {
                    AppCompatTextView appCompatTextView = bn2Var.t;
                    AppCompatTextView appCompatTextView2 = bn2Var.r;
                    ConstraintLayout constraintLayout = bn2Var.q;
                    constraintLayout.getClass();
                    bh7.U(constraintLayout);
                    appCompatTextView.getClass();
                    w34.J(appCompatTextView, new String[]{"#FFF1D9", "#FF9350"}, 1);
                    appCompatTextView2.getClass();
                    jr0.O(appCompatTextView2, goa.e(3.0f));
                    Context context = appCompatTextView2.getContext();
                    context.getClass();
                    appCompatTextView2.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
                    String title = voteExpiredPopup.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    appCompatTextView.setText(title);
                    AppCompatTextView appCompatTextView3 = bn2Var.s;
                    String subtitle = voteExpiredPopup.getSubtitle();
                    if (subtitle == null) {
                        subtitle = "";
                    }
                    appCompatTextView3.setText(subtitle);
                    String confirm_btn_text = voteExpiredPopup.getConfirm_btn_text();
                    appCompatTextView2.setText(confirm_btn_text != null ? confirm_btn_text : "");
                    goa.n(new pr9(this, 23), appCompatTextView2);
                }
                o(0, 0);
                setOnDismissListener(new v71(this, 8));
                break;
            default:
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                goa.n(new q8a(this, i3), ((in2) lazy.getValue()).t);
                goa.n(new q8a(this, 2), ((in2) lazy.getValue()).q);
                if (!TextUtils.isEmpty((String) this.k)) {
                    ((in2) lazy.getValue()).t.setText((String) this.k);
                }
                o(0, 0);
                break;
        }
    }

    public void p(Function0 function0) {
        this.l = function0;
    }

    public void q(String str) {
        str.getClass();
        this.k = str;
    }

    public void r(String str) {
        str.getClass();
        ((in2) this.f3644i.getValue()).r.setText(str);
    }

    public void s() {
        this.j = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.style.commonDialog);
        fragmentActivity.getClass();
        this.f3644i = a.b(new nw7(this, 29));
        this.k = "";
    }
}

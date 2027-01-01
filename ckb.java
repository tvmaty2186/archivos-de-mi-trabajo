package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.common.vote.VoteRetentionType;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ckb extends td0 {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final VoteRetentionType f454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f455i;
    public final Function0 j;
    public final Function0 k;
    public final Lazy l;
    public boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckb(BaseVMActivity baseVMActivity, VoteRetentionType voteRetentionType, int i2, Function0 function0, Function0 function1) {
        super(baseVMActivity, R.style.commonDialog);
        voteRetentionType.getClass();
        this.f454h = voteRetentionType;
        this.f455i = i2;
        this.j = function0;
        this.k = function1;
        this.l = a.b(new nw7(this, 28));
    }

    @Override // defpackage.td0
    public final void h() {
        o(0, 0);
    }

    @Override // defpackage.td0
    public final void k() {
        dismiss();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i2 = 0;
        setCanceledOnTouchOutside(false);
        fn2 fn2Var = (fn2) this.l.getValue();
        if (fn2Var != null) {
            AppCompatTextView appCompatTextView = fn2Var.v;
            AppCompatTextView appCompatTextView2 = fn2Var.s;
            AppCompatTextView appCompatTextView3 = fn2Var.r;
            ConstraintLayout constraintLayout = fn2Var.q;
            constraintLayout.getClass();
            bh7.U(constraintLayout);
            int i3 = this.f455i;
            if (i3 < 0) {
                i3 = 0;
            }
            AppCompatTextView appCompatTextView4 = fn2Var.t;
            AppCompatTextView appCompatTextView5 = fn2Var.u;
            appCompatTextView.setText("x" + i3);
            int i4 = bkb.$EnumSwitchMapping$0[this.f454h.ordinal()];
            final int i5 = 1;
            Context context = this.d;
            if (i4 == 1) {
                appCompatTextView5.setText(context.getString(R.string.vote_retention_remaining_title, Integer.valueOf(i3)));
                appCompatTextView4.setText(R.string.vote_retention_remaining_subtitle);
                appCompatTextView3.setText(R.string.continue_voting);
            } else {
                if (i4 != 2) {
                    l2c.g();
                    return;
                }
                appCompatTextView.setVisibility(8);
                appCompatTextView5.setText(context.getString(R.string.vote_retention_tasks_title, Integer.valueOf(i3)));
                appCompatTextView4.setText(R.string.vote_retention_tasks_subtitle);
                appCompatTextView3.setText(R.string.get_votes);
            }
            appCompatTextView2.setText(R.string.vote_maybe_later);
            appCompatTextView3.getClass();
            jr0.O(appCompatTextView3, goa.e(4.0f));
            Context context2 = appCompatTextView3.getContext();
            context2.getClass();
            appCompatTextView3.setBackground(new djb(context2, djb.f2625i, R.drawable.btn_vote_light, 4));
            goa.n(new Function0(this) { // from class: akb
                public final /* synthetic */ ckb b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i2;
                    ckb ckbVar = this.b;
                    switch (i6) {
                        case 0:
                            Function0 function0 = ckbVar.j;
                            if (!ckbVar.m) {
                                ckbVar.m = true;
                                ckbVar.dismiss();
                                function0.invoke();
                            }
                            VoteRetentionType voteRetentionType = ckbVar.f454h;
                            VoteRetentionType voteRetentionType2 = VoteRetentionType.REMAINING_VOTES;
                            String str = voteRetentionType == voteRetentionType2 ? "continue_voting_click" : "popup_get_vote_click";
                            c cVar = lt8.a;
                            p57.p(str, Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene", cVar.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, ckbVar.f454h == voteRetentionType2 ? 3 : 4, 16376);
                            break;
                        default:
                            Function0 function1 = ckbVar.k;
                            if (!ckbVar.m) {
                                ckbVar.m = true;
                                ckbVar.dismiss();
                                function1.invoke();
                            }
                            c cVar2 = lt8.a;
                            p57.p("comeback_tomorrow_click", Intrinsics.b(cVar2.a, "player") ? "chap_play_scene" : "main_scene", cVar2.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, ckbVar.f454h == VoteRetentionType.REMAINING_VOTES ? 3 : 4, 16376);
                            break;
                    }
                    return Unit.a;
                }
            }, appCompatTextView3);
            jr0.O(appCompatTextView2, goa.e(4.0f));
            Context context3 = appCompatTextView2.getContext();
            context3.getClass();
            appCompatTextView2.setBackground(new djb(context3, djb.j, R.drawable.btn_vote_campaign, 4));
            goa.n(new Function0(this) { // from class: akb
                public final /* synthetic */ ckb b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    ckb ckbVar = this.b;
                    switch (i6) {
                        case 0:
                            Function0 function0 = ckbVar.j;
                            if (!ckbVar.m) {
                                ckbVar.m = true;
                                ckbVar.dismiss();
                                function0.invoke();
                            }
                            VoteRetentionType voteRetentionType = ckbVar.f454h;
                            VoteRetentionType voteRetentionType2 = VoteRetentionType.REMAINING_VOTES;
                            String str = voteRetentionType == voteRetentionType2 ? "continue_voting_click" : "popup_get_vote_click";
                            c cVar = lt8.a;
                            p57.p(str, Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene", cVar.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, ckbVar.f454h == voteRetentionType2 ? 3 : 4, 16376);
                            break;
                        default:
                            Function0 function1 = ckbVar.k;
                            if (!ckbVar.m) {
                                ckbVar.m = true;
                                ckbVar.dismiss();
                                function1.invoke();
                            }
                            c cVar2 = lt8.a;
                            p57.p("comeback_tomorrow_click", Intrinsics.b(cVar2.a, "player") ? "chap_play_scene" : "main_scene", cVar2.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, ckbVar.f454h == VoteRetentionType.REMAINING_VOTES ? 3 : 4, 16376);
                            break;
                    }
                    return Unit.a;
                }
            }, appCompatTextView2);
        }
        o(0, 0);
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        super.setOnShowListener(onShowListener);
        c cVar = lt8.a;
        p57.p("popup_show", Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene", cVar.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, this.f454h == VoteRetentionType.REMAINING_VOTES ? 3 : 4, 16376);
    }
}

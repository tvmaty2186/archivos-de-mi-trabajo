package com.newleaf.app.android.victor.common.vote;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import defpackage.ckb;
import defpackage.gc1;
import defpackage.goa;
import defpackage.in7;
import defpackage.jc7;
import defpackage.js1;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.nt2;
import defpackage.p57;
import defpackage.px8;
import defpackage.qjb;
import defpackage.qo2;
import defpackage.ra3;
import defpackage.rv;
import defpackage.tv7;
import defpackage.u8b;
import defpackage.x57;
import defpackage.xa3;
import defpackage.z69;
import defpackage.zj2;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/EpisodeVoteDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lzj2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EpisodeVoteDialog extends BaseVMDialogFragment<zj2, x57> {
    public tv7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EpisodeVoteFragmentV2 f1930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gc1 f1931i = new gc1(18);
    public ckb j;
    public boolean k;

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_EXPIRED_DIALOG_DISMISS, String.class).observe(this, new jc7(this) { // from class: ya3
            public final /* synthetic */ EpisodeVoteDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                EpisodeVoteDialog episodeVoteDialog = this.b;
                switch (i3) {
                    case 0:
                        episodeVoteDialog.F(true);
                        break;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            episodeVoteDialog.F(true);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_DIALOG_DISMISS, Boolean.TYPE).observe(this, new jc7(this) { // from class: ya3
            public final /* synthetic */ EpisodeVoteDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                EpisodeVoteDialog episodeVoteDialog = this.b;
                switch (i4) {
                    case 0:
                        episodeVoteDialog.F(true);
                        break;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            episodeVoteDialog.F(true);
                        }
                        break;
                }
            }
        });
    }

    public final void F(boolean z) {
        EpisodeVoteFragmentV2 episodeVoteFragmentV2;
        H();
        if (z && (episodeVoteFragmentV2 = this.f1930h) != null) {
            episodeVoteFragmentV2.w();
        }
        dismissAllowingStateLoss();
    }

    public final void H() {
        Unit unit;
        try {
            px8 px8Var = Result.Companion;
            ckb ckbVar = this.j;
            if (ckbVar != null) {
                ckbVar.dismiss();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        this.j = null;
        this.k = false;
    }

    public final void I(VoteRetentionType voteRetentionType, int i2, Function0 function0) {
        FragmentActivity activity = getActivity();
        EpisodePlayerActivity episodePlayerActivity = activity instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) activity : null;
        int i3 = 0;
        if (episodePlayerActivity == null || !isAdded() || !getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) || episodePlayerActivity.isFinishing() || episodePlayerActivity.isDestroyed() || getParentFragmentManager().N()) {
            F(false);
            return;
        }
        this.k = true;
        int i4 = ckb.n;
        ckb ckbVarE0 = in7.E0(episodePlayerActivity, voteRetentionType, i2, function0, new xa3(this, 3), new ra3(voteRetentionType, 1), new xa3(this, i3));
        this.j = ckbVarE0;
        if (ckbVarE0 == null) {
            this.k = false;
            F(false);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 80;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        float f;
        float f2;
        int iH = z69.h();
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            f = iH;
            f2 = 0.8f;
        } else {
            f = iH;
            f2 = 0.9f;
        }
        return (int) (f * f2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int iIntValue;
        String chapId;
        String bookId;
        dialogInterface.getClass();
        H();
        EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.f1930h;
        if (episodeVoteFragmentV2 != null) {
            episodeVoteFragmentV2.w();
        }
        EpisodeVoteFragmentV2 episodeVoteFragmentV3 = this.f1930h;
        if (episodeVoteFragmentV3 != null) {
            c cVar = episodeVoteFragmentV3.f1936h;
            int i2 = cVar != null ? cVar.j : 0;
            if (cVar == null) {
                iIntValue = 0;
            } else {
                qjb qjbVar = cVar.p;
                Integer numValueOf = qjbVar != null ? Integer.valueOf(qjbVar.f) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            if (i2 > 0) {
                LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_SUCCESS_REFRESH_DATA, Integer.TYPE).post(Integer.valueOf(i2));
            }
            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
            String str = Intrinsics.b(cVar2.a, "player") ? "chap_play_scene" : "main_scene";
            String str2 = cVar2.a;
            Arguments arguments = ((com.newleaf.app.android.victor.common.vote.v2.d) episodeVoteFragmentV3.l()).f1944h;
            String str3 = (arguments == null || (bookId = arguments.getBookId()) == null) ? "" : bookId;
            Arguments arguments2 = ((com.newleaf.app.android.victor.common.vote.v2.d) episodeVoteFragmentV3.l()).f1944h;
            String str4 = (arguments2 == null || (chapId = arguments2.getChapId()) == null) ? "" : chapId;
            Arguments arguments3 = ((com.newleaf.app.android.victor.common.vote.v2.d) episodeVoteFragmentV3.l()).f1944h;
            p57.p("leave", str, str2, str3, str4, arguments3 != null ? arguments3.getChapOrderId() : -1, ((com.newleaf.app.android.victor.common.vote.v2.d) episodeVoteFragmentV3.l()).l, i2 > 0 ? i2 : 0, iIntValue > 0 ? iIntValue : 0, 0, 0, null, null, null, 0, 32256);
        }
        super.onDismiss(dialogInterface);
        tv7 tv7Var = this.g;
        if (tv7Var != null) {
            tv7Var.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_episode_vote_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return j();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
        Bundle arguments = getArguments();
        Arguments arguments2 = arguments != null ? (Arguments) arguments.getParcelable("argument_extra") : null;
        Arguments arguments3 = arguments2 != null ? arguments2 : null;
        EpisodeVoteFragmentV2 episodeVoteFragmentV2 = new EpisodeVoteFragmentV2();
        this.f1930h = episodeVoteFragmentV2;
        Bundle bundle = new Bundle();
        bundle.putParcelable("argument_extra", arguments3);
        episodeVoteFragmentV2.setArguments(bundle);
        w childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.d(R.id.fc_container, episodeVoteFragmentV2, "DialogVoteFragment");
        aVar.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        j();
        rv.Y(this, new kp2(this, 17));
        ConstraintLayout constraintLayout = ((zj2) o()).q;
        constraintLayout.getClass();
        u8b.s(goa.e(16.0f), constraintLayout);
        goa.n(new nt2(15), ((zj2) o()).q);
        goa.n(new xa3(this, 1), ((zj2) o()).r);
        goa.n(new xa3(this, 2), ((zj2) o()).s);
        ((zj2) o()).s.postDelayed(new qo2(this, 11), 300L);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }
}

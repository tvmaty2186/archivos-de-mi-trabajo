package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.BookVoteBean;
import com.newleaf.app.android.victor.common.vote.VoteBar;
import com.newleaf.app.android.victor.common.vote.VoteCommend;
import com.newleaf.app.android.victor.common.vote.VoteHead;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.common.vote.v2.d;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import defpackage.bb3;
import defpackage.bbb;
import defpackage.bjb;
import defpackage.bw1;
import defpackage.cb3;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.p57;
import defpackage.pz3;
import defpackage.qo2;
import defpackage.wq8;
import defpackage.yt9;
import defpackage.za3;
import defpackage.zab;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/v2/EpisodeVoteFragmentV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lpz3;", "Lcom/newleaf/app/android/victor/common/vote/v2/d;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EpisodeVoteFragmentV2 extends BaseVMFragment<pz3, d> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.newleaf.app.android.victor.common.vote.c f1936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VoteRewardWebDialog f1937i;
    public yt9 j;

    public EpisodeVoteFragmentV2() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(bjb.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        final za3 za3Var = new za3(this, 1);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) za3Var.invoke();
            }
        });
        wq8.a(c.class);
        new Function0<ebb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        };
        new Function0<cw1>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                if (function1 != null && (cw1Var = (cw1) function1.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        };
        new Function0<bbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        };
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_episode_vote_v2_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String chapId;
        String bookId;
        d dVar = (d) l();
        Bundle arguments = getArguments();
        Arguments arguments2 = arguments != null ? (Arguments) arguments.getParcelable("argument_extra") : null;
        dVar.f1944h = arguments2 != null ? arguments2 : null;
        Arguments arguments3 = ((d) l()).f1944h;
        if (arguments3 == null || arguments3.getNeedVotePage() != 1) {
            v();
            return;
        }
        BookVoteBean bookVoteBean = ((bjb) this.g.getValue()).g;
        if (bookVoteBean == null) {
            v();
            return;
        }
        d dVar2 = (d) l();
        dVar2.t++;
        dVar2.m(bookVoteBean, true, true);
        dVar2.w = bookVoteBean.getTask_vote_left();
        dVar2.j.setNewData(cd1.i(new VoteHead(bookVoteBean.getTitle(), bookVoteBean.getSubtitle(), bookVoteBean.getCount_down(), bookVoteBean.getBook_pic(), bookVoteBean.getT_book_id(), bookVoteBean.getBook_id(), bookVoteBean.getStart_play(), bookVoteBean.getBook_type(), bookVoteBean.getModule_name()), bookVoteBean));
        List<VoteCommend> recommend = bookVoteBean.getRecommend();
        if (recommend != null) {
            dVar2.k.setNewData(recommend);
        }
        bookVoteBean.getGuide_gems_title();
        bookVoteBean.getGuide_gems_subtitle();
        bookVoteBean.getGuide_subscribe_title();
        bookVoteBean.getGuide_subscribe_subtitle();
        Arguments arguments4 = dVar2.f1944h;
        if (arguments4 != null) {
            arguments4.getBookId();
        }
        Arguments arguments5 = dVar2.f1944h;
        if (arguments5 != null) {
            arguments5.getChapId();
        }
        Arguments arguments6 = dVar2.f1944h;
        if (arguments6 != null) {
            arguments6.getChapOrderId();
        }
        VoteBar number_votes = bookVoteBean.getNumber_votes();
        dVar2.l = number_votes != null ? number_votes.getNumber() : 0;
        if (dVar2.n) {
            return;
        }
        dVar2.n = true;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str = Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene";
        String str2 = cVar.a;
        Arguments arguments7 = dVar2.f1944h;
        String str3 = (arguments7 == null || (bookId = arguments7.getBookId()) == null) ? "" : bookId;
        Arguments arguments8 = dVar2.f1944h;
        String str4 = (arguments8 == null || (chapId = arguments8.getChapId()) == null) ? "" : chapId;
        Arguments arguments9 = dVar2.f1944h;
        int chapOrderId = arguments9 != null ? arguments9.getChapOrderId() : -1;
        VoteBar number_votes2 = bookVoteBean.getNumber_votes();
        int number = number_votes2 != null ? number_votes2.getNumber() : 0;
        int daily_left = bookVoteBean.getDaily_left();
        VoteBar ranking = bookVoteBean.getRanking();
        p57.p("vote_show", str, str2, str3, str4, chapOrderId, number, 0, 0, daily_left, ranking != null ? ranking.getNumber() : -1, null, null, null, 0, 31104);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((pz3) k()).q.setEmptyButtonText(ji1.o(R.string.try_again));
        ((pz3) k()).q.setEmptyErrorMsg(getString(R.string.data_is_empty));
        ((pz3) k()).q.setShowButtonToEmpty(false);
        ((pz3) k()).q.setOnClickRefresh(new za3(this, 0));
        Context context = getContext();
        if (context != null) {
            ((pz3) k()).r.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView = ((pz3) k()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((d) l()).j);
        observableListMultiTypeAdapter.register(VoteHead.class, (ItemViewDelegate) new cb3(this));
        com.newleaf.app.android.victor.common.vote.c cVar = new com.newleaf.app.android.victor.common.vote.c(this, (d) l());
        this.f1936h = cVar;
        cVar.n = new za3(this, 2);
        cVar.o = new bb3(this, 0);
        observableListMultiTypeAdapter.register(BookVoteBean.class, (ItemViewDelegate) cVar);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return d.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 3;
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EpisodeVoteFragmentV2$observe$1(this, null), 3);
        Class cls = Integer.TYPE;
        final int i3 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_SUCCESS_REFRESH_DATA, cls).observe(this, new jc7(this) { // from class: ab3
            public final /* synthetic */ EpisodeVoteFragmentV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.b;
                switch (i4) {
                    case 0:
                        if (episodeVoteFragmentV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    case 1:
                        episodeVoteFragmentV2.v();
                        break;
                    case 2:
                        if (((Integer) obj).intValue() > 0) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        d dVar = (d) episodeVoteFragmentV2.l();
                        num.getClass();
                        dVar.w = num.intValue();
                        break;
                }
            }
        });
        final int i4 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: ab3
            public final /* synthetic */ EpisodeVoteFragmentV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.b;
                switch (i5) {
                    case 0:
                        if (episodeVoteFragmentV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    case 1:
                        episodeVoteFragmentV2.v();
                        break;
                    case 2:
                        if (((Integer) obj).intValue() > 0) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        d dVar = (d) episodeVoteFragmentV2.l();
                        num.getClass();
                        dVar.w = num.intValue();
                        break;
                }
            }
        });
        final int i5 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE, cls).observe(this, new jc7(this) { // from class: ab3
            public final /* synthetic */ EpisodeVoteFragmentV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.b;
                switch (i6) {
                    case 0:
                        if (episodeVoteFragmentV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    case 1:
                        episodeVoteFragmentV2.v();
                        break;
                    case 2:
                        if (((Integer) obj).intValue() > 0) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        d dVar = (d) episodeVoteFragmentV2.l();
                        num.getClass();
                        dVar.w = num.intValue();
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_TODAY_VOTE_TASK_LEFT, cls).observe(this, new jc7(this) { // from class: ab3
            public final /* synthetic */ EpisodeVoteFragmentV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i2;
                EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.b;
                switch (i6) {
                    case 0:
                        if (episodeVoteFragmentV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    case 1:
                        episodeVoteFragmentV2.v();
                        break;
                    case 2:
                        if (((Integer) obj).intValue() > 0) {
                            episodeVoteFragmentV2.v();
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        d dVar = (d) episodeVoteFragmentV2.l();
                        num.getClass();
                        dVar.w = num.intValue();
                        break;
                }
            }
        });
    }

    public final void v() {
        String bookId;
        String voteId;
        d dVar = (d) l();
        Arguments arguments = ((d) l()).f1944h;
        String str = "";
        if (arguments == null || (bookId = arguments.getBookId()) == null) {
            bookId = "";
        }
        Arguments arguments2 = ((d) l()).f1944h;
        if (arguments2 != null && (voteId = arguments2.getVoteId()) != null) {
            str = voteId;
        }
        dVar.j(bookId, str);
    }

    public final void w() {
        yt9 yt9Var = this.j;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.j = null;
        VoteRewardWebDialog voteRewardWebDialog = this.f1937i;
        if (voteRewardWebDialog == null) {
            return;
        }
        this.f1937i = null;
        if (voteRewardWebDialog.isAdded()) {
            voteRewardWebDialog.F();
        } else {
            new Handler(Looper.getMainLooper()).post(new qo2(voteRewardWebDialog, 12));
        }
    }

    public final void x(ActivityInfo activityInfo) {
        ds5 ds5Var;
        activityInfo.getClass();
        String activityUrl = activityInfo.getActivityUrl();
        if (activityUrl != null) {
            String str = !StringsKt.V(activityUrl) ? activityUrl : null;
            if (str == null || (ds5Var = (ds5) getViewLifecycleOwnerLiveData().getValue()) == null) {
                return;
            }
            yt9 yt9Var = this.j;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.j = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new EpisodeVoteFragmentV2$openVoteTaskPanel$1(activityInfo, str, ds5Var, this, null), 3);
        }
    }
}

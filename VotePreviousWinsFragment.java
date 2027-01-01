package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.VoteWinnerItemV2;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.ehb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.lt8;
import defpackage.p57;
import defpackage.pr9;
import defpackage.r24;
import defpackage.rl9;
import defpackage.tjb;
import defpackage.wjb;
import defpackage.wq8;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/v2/VotePreviousWinsFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lr24;", "Lwjb;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VotePreviousWinsFragment extends BaseVMFragment<r24, wjb> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f1939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f1940i;

    public VotePreviousWinsFragment() {
        super(true);
        final pr9 pr9Var = new pr9(this, 26);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) pr9Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment$special$$inlined$viewModels$default$3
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
        });
        this.f1939h = kotlin.a.b(new ehb(8));
        this.f1940i = kotlin.a.b(new ehb(9));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_vote_previous_win_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        Context context = getContext();
        if (context != null) {
            ((r24) k()).q.setLayoutManager(new LinearLayoutManager(context));
        }
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ((r24) k()).q.addItemDecoration(new rl9(0, 0, goa.e(16.0f), true));
        RecyclerView recyclerView = ((r24) k()).q;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(v().C);
        observableListMultiTypeAdapter.register(VoteWinnerItemV2.class, (ItemViewDelegate) new tjb(viewLifecycleOwner, this));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String appEntry;
        super.onResume();
        String str = lt8.a.a;
        Arguments arguments = v().f1943i;
        if (arguments == null || (appEntry = arguments.getAppEntry()) == null) {
            appEntry = "";
        }
        p57.p("ranking_show", "main_scene", str, null, null, 0, 0, 0, 0, 0, 0, null, appEntry, "past_winners", 0, 20472);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return wjb.class;
    }

    public final c v() {
        return (c) this.g.getValue();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}

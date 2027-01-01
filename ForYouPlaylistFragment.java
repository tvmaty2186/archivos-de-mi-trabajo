package com.newleaf.app.android.victor.hall.foryou.fragment;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.e;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ds5;
import defpackage.ed9;
import defpackage.f0;
import defpackage.goa;
import defpackage.hr7;
import defpackage.j;
import defpackage.jc7;
import defpackage.jx1;
import defpackage.lw3;
import defpackage.o57;
import defpackage.ob;
import defpackage.ql4;
import defpackage.ql9;
import defpackage.qs7;
import defpackage.tw3;
import defpackage.tz3;
import defpackage.wq2;
import defpackage.wt9;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/fragment/ForYouPlaylistFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ltz3;", "Lcom/newleaf/app/android/victor/hall/foryou/viewmodel/e;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForYouPlaylistFragment extends BaseVMFragment<tz3, e> {
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final lw3 f2046h;

    public ForYouPlaylistFragment() {
        super(true);
        this.f2046h = new lw3(this, 2);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_foryou_playlist_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        e eVar = (e) l();
        Bundle arguments = getArguments();
        eVar.k = arguments != null ? arguments.getInt("tab_id") : 0;
        e eVar2 = (e) l();
        Bundle arguments2 = getArguments();
        eVar2.l = arguments2 != null ? arguments2.getInt("tab_index") : 0;
        e eVar3 = (e) l();
        Bundle arguments3 = getArguments();
        String string = arguments3 != null ? arguments3.getString("cfg_id") : null;
        if (string == null) {
            string = "";
        }
        eVar3.j = string;
        if (((e) l()).n) {
            return;
        }
        ((e) l()).k(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        RecyclerViewAtForYou recyclerViewAtForYou = ((tz3) k()).t;
        recyclerViewAtForYou.a = false;
        recyclerViewAtForYou.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerViewAtForYou.setItemAnimator(null);
        recyclerViewAtForYou.addItemDecoration(new ql9(0, 0, 0, goa.e(12.0f), 0, goa.e(32.0f), null, 87));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((e) l()).g);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new wq2(viewLifecycleOwner, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(hr7.class, (ItemViewDelegate) ql4.L(getViewLifecycleOwner(), 0, "for_you", new tw3(this, 1), new tw3(this, 2), 138));
        recyclerViewAtForYou.setAdapter(observableListMultiTypeAdapter);
        recyclerViewAtForYou.addOnScrollListener(new ob(this, 17));
        SmartRefreshLayout smartRefreshLayout = ((tz3) k()).u;
        smartRefreshLayout.D(new RefreshFooterView(requireContext(), null));
        smartRefreshLayout.B = false;
        smartRefreshLayout.L = false;
        smartRefreshLayout.A(((e) l()).o);
        smartRefreshLayout.C(new j(24, this, smartRefreshLayout));
        LoadFailView loadFailView = ((tz3) k()).q;
        loadFailView.setDark(true);
        loadFailView.setEmptyErrorMsg(getString(R.string.common_no_data));
        loadFailView.g(getViewLifecycleOwner().getLifecycle());
        loadFailView.setOnClickRefresh(new jx1(this, 20));
        ((tz3) k()).s.setVictorRefresh(new wt9(this, 24));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((tz3) k()).t.removeCallbacks(this.f2046h);
        q adapter = ((tz3) k()).t.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        ((tz3) k()).t.setAdapter(null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        if (this.g != 0) {
            ((e) l()).l((int) ((SystemClock.elapsedRealtime() - this.g) / 1000), "sub_page_exit");
            this.g = 0L;
        }
        ((tz3) k()).s.a();
        super.onPause();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.g = SystemClock.elapsedRealtime();
        ((e) l()).l(0, "sub_page_enter");
        v();
        x();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return e.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        ((e) l()).f2052i.observe(getViewLifecycleOwner(), new f0(29, new tw3(this, 0)));
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC, ed9.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: uw3
            public final /* synthetic */ ForYouPlaylistFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                ForYouPlaylistFragment forYouPlaylistFragment = this.b;
                switch (i3) {
                    case 0:
                        ed9 ed9Var = (ed9) obj;
                        e eVar = (e) forYouPlaylistFragment.l();
                        ed9Var.getClass();
                        LinkedHashMap linkedHashMap = eVar.v;
                        if (ed9Var.a) {
                            eVar.w = true;
                            linkedHashMap.clear();
                        }
                        for (PlayListCollectItem playListCollectItem : ed9Var.b) {
                            String playListId = playListCollectItem.getPlayListId();
                            if (playListId != null) {
                                linkedHashMap.put(playListId, playListCollectItem);
                            }
                        }
                        eVar.j();
                        break;
                    default:
                        e eVar2 = (e) forYouPlaylistFragment.l();
                        if (((qs7) obj).e && !eVar2.g.isEmpty()) {
                            eVar2.p = true;
                        }
                        forYouPlaylistFragment.v();
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: uw3
            public final /* synthetic */ ForYouPlaylistFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                ForYouPlaylistFragment forYouPlaylistFragment = this.b;
                switch (i4) {
                    case 0:
                        ed9 ed9Var = (ed9) obj;
                        e eVar = (e) forYouPlaylistFragment.l();
                        ed9Var.getClass();
                        LinkedHashMap linkedHashMap = eVar.v;
                        if (ed9Var.a) {
                            eVar.w = true;
                            linkedHashMap.clear();
                        }
                        for (PlayListCollectItem playListCollectItem : ed9Var.b) {
                            String playListId = playListCollectItem.getPlayListId();
                            if (playListId != null) {
                                linkedHashMap.put(playListId, playListCollectItem);
                            }
                        }
                        eVar.j();
                        break;
                    default:
                        e eVar2 = (e) forYouPlaylistFragment.l();
                        if (((qs7) obj).e && !eVar2.g.isEmpty()) {
                            eVar2.p = true;
                        }
                        forYouPlaylistFragment.v();
                        break;
                }
            }
        });
    }

    public final void v() {
        if (getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && !((e) l()).m && ((e) l()).p) {
            ((e) l()).p = false;
            ((e) l()).k(true);
        }
    }

    public final void w() {
        RecyclerView recyclerView;
        ds5 ds5Var = (ds5) getViewLifecycleOwnerLiveData().getValue();
        if (ds5Var == null || !ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            return;
        }
        v layoutManager = ((tz3) k()).t.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            Object objR = CollectionsKt.R(iFindFirstVisibleItemPosition, ((e) l()).g);
            hr7 hr7Var = objR instanceof hr7 ? (hr7) objR : null;
            if (hr7Var != null) {
                ((e) l()).m("show", hr7Var);
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null && (recyclerView = (RecyclerView) viewFindViewByPosition.findViewById(R.id.rv_series)) != null) {
                    ql4.J(recyclerView, ds5Var);
                }
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final void x() {
        ds5 ds5Var = (ds5) getViewLifecycleOwnerLiveData().getValue();
        if (ds5Var != null && ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.CREATED)) {
            RecyclerViewAtForYou recyclerViewAtForYou = ((tz3) k()).t;
            lw3 lw3Var = this.f2046h;
            recyclerViewAtForYou.removeCallbacks(lw3Var);
            ((tz3) k()).t.post(lw3Var);
        }
    }
}

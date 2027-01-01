package com.newleaf.app.android.victor.hall.foryou.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.OnListChangedCallbackImp;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.adapter.BaseForYouVideoListAdapter$NotifyType;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.view.ForYouGuideView;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.manager.i;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.bean.AbBookReplace;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatView;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;
import defpackage.aa4;
import defpackage.ai;
import defpackage.b04;
import defpackage.b73;
import defpackage.c04;
import defpackage.ds5;
import defpackage.e5b;
import defpackage.ei1;
import defpackage.g58;
import defpackage.gw3;
import defpackage.hj7;
import defpackage.hw3;
import defpackage.iw3;
import defpackage.j8c;
import defpackage.jc7;
import defpackage.jr0;
import defpackage.jw3;
import defpackage.kw3;
import defpackage.nk2;
import defpackage.ob;
import defpackage.ox7;
import defpackage.oz6;
import defpackage.ps7;
import defpackage.qr5;
import defpackage.rf5;
import defpackage.rv;
import defpackage.slb;
import defpackage.tt8;
import defpackage.va3;
import defpackage.x20;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zy5;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/fragment/ForYouNewFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lc04;", "Lcom/newleaf/app/android/victor/hall/foryou/viewmodel/f;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForYouNewFragment extends BaseVMFragment<c04, f> {
    public PagerLayoutWithCacheManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2045i;
    public View j;
    public com.newleaf.app.android.victor.hall.foryou.manage.a k;
    public boolean l;
    public ForYouChannelInfo m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public HallBookBean q;
    public boolean r;
    public boolean s;
    public final ai t;

    public ForYouNewFragment() {
        super(true);
        this.n = kotlin.a.b(new iw3(this, 0));
        this.o = kotlin.a.b(new iw3(this, 1));
        this.t = new ai(this, Looper.getMainLooper(), 7);
    }

    public static final void v(ForYouNewFragment forYouNewFragment) {
        HallBookBean hallBookBean;
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = forYouNewFragment.g;
        if (pagerLayoutWithCacheManager == null) {
            return;
        }
        try {
            hj7 hj7Var = pagerLayoutWithCacheManager.a;
            View viewFindSnapView = hj7Var != null ? hj7Var.findSnapView(pagerLayoutWithCacheManager) : null;
            if (viewFindSnapView == null) {
                return;
            }
            PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = forYouNewFragment.g;
            if (pagerLayoutWithCacheManager2 == null) {
                Intrinsics.h("layoutManager");
                throw null;
            }
            int position = pagerLayoutWithCacheManager2.getPosition(viewFindSnapView);
            if (position == -1 || (hallBookBean = (HallBookBean) CollectionsKt.R(position, ((f) forYouNewFragment.l()).f2054i)) == null) {
                return;
            }
            if (hallBookBean != forYouNewFragment.q && hallBookBean.getItem_type() == 9) {
                com.newleaf.app.android.victor.profile.preference.a.e("show", "for_you", null, null, 12);
            }
            forYouNewFragment.q = hallBookBean;
        } catch (Exception e) {
            zy5 zy5Var = zy5.a;
            yz0.D("ForYouNewFragment report preference show Exception=", e);
        }
    }

    public final void A() {
        if (getLifecycle().b() == Lifecycle$State.RESUMED && !this.f2044h) {
            HashMap map = nk2.a;
            if (nk2.a(TabType.FOR_YOU).e) {
                return;
            }
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            boolean zBooleanValue = g58Var.a("for_you_guide", true).booleanValue();
            if (zBooleanValue) {
                g58 g58Var2 = g.b;
                if (g58Var2 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var2.g("for_you_guide", false);
            }
            if (zBooleanValue) {
                this.f2044h = true;
                int i2 = ForYouGuideView.w;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                fragmentActivityRequireActivity.getClass();
                ForYouGuideView forYouGuideView = new ForYouGuideView(fragmentActivityRequireActivity, null);
                forYouGuideView.setId(R.id.for_you_guide_view);
                Window window = fragmentActivityRequireActivity.getWindow();
                if (window != null) {
                    window.addContentView(forYouGuideView, new ViewGroup.LayoutParams(-1, -1));
                }
                forYouGuideView.setSwipeText(R.string.for_you_guide_text1);
                forYouGuideView.u();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    public final void B() {
        boolean z;
        Lazy lazy = q.a;
        WatchTaskConfig watchTaskConfigF = q.f();
        if (this.r && this.s && ((c04) k()).A.isInited && watchTaskConfigF != null) {
            z = watchTaskConfigF.getFinished() != 1;
        }
        ((c04) k()).A.setPageActive(z);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_foryou_new;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        f fVar = (f) l();
        Bundle arguments = getArguments();
        fVar.g = arguments != null ? arguments.getInt("tabIndex") : 0;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("tabId") : null;
        ForYouChannelInfo forYouChannelInfo = serializable instanceof ForYouChannelInfo ? (ForYouChannelInfo) serializable : null;
        if (forYouChannelInfo != null) {
            this.m = forYouChannelInfo;
        }
        ((f) l()).v = (com.newleaf.app.android.victor.hall.foryou.viewmodel.a) this.n.getValue();
        ((f) l()).b.setValue(1);
        i iVar = i.e;
        if (iVar.a == null) {
            ForYouChannelInfo forYouChannelInfo2 = this.m;
            if (forYouChannelInfo2 != null) {
                f.l((f) l(), forYouChannelInfo2, null, 19);
            }
        } else {
            ((f) l()).o = iVar.d;
        }
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getInitAliPlayerSDK() != 2) {
            rv.C("PlayerCore", "AliSDK not init error");
            aa4 aa4Var = tt8.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("AliYunNot", 3);
            linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(appConfig.getInitAliPlayerSDK()));
            linkedHashMap.put("currentController", Controller.FOR_YOU);
            linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis()));
            Unit unit = Unit.a;
            aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
        }
        ps7 ps7Var = ((f) l()).p;
        if (ps7Var.C == 0) {
            ps7Var.C = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.recyclerview.widget.v, com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        Context context = getContext();
        int i2 = 1;
        int i3 = 0;
        if (context != null) {
            ((c04) k()).v.D(new RefreshFooterView(context, null));
            ((c04) k()).v.B = false;
            ((c04) k()).v.A(true);
            ((c04) k()).v.L = false;
            ((c04) k()).v.N = false;
            ((c04) k()).v.C(new kw3(this, i3));
        }
        ((c04) k()).t.setVictorRefresh(new oz6(this, 28));
        ((c04) k()).r.setDark(true);
        ((c04) k()).r.setShowButtonToEmpty(true);
        ((c04) k()).r.setOnClickRefresh(new iw3(this, 7));
        ((c04) k()).u.a = false;
        boolean zB = ox7.b();
        ?? pagerLayoutWithCacheManager = new PagerLayoutWithCacheManager(requireContext());
        this.g = pagerLayoutWithCacheManager;
        ?? r5 = !zB;
        pagerLayoutWithCacheManager.setItemPrefetchEnabled(r5);
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = this.g;
        ?? r6 = r5;
        if (pagerLayoutWithCacheManager2 == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        if (r5 < 0) {
            r6 = 0;
        }
        pagerLayoutWithCacheManager2.f = r6;
        ((c04) k()).u.setItemAnimator(null);
        RecyclerViewAtForYou recyclerViewAtForYou = ((c04) k()).u;
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = this.g;
        if (pagerLayoutWithCacheManager3 == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        recyclerViewAtForYou.setLayoutManager(pagerLayoutWithCacheManager3);
        ((c04) k()).u.setDrawingCacheEnabled(true);
        ((c04) k()).u.setDrawingCacheQuality(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        RecyclerViewAtForYou recyclerViewAtForYou2 = ((c04) k()).u;
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        e5b e5bVar = new e5b(this, viewLifecycleOwner);
        ObservableArrayList observableArrayList = ((f) l()).f2054i;
        ei1 ei1Var = ((f) l()).q;
        observableArrayList.getClass();
        e5bVar.j = observableArrayList;
        e5bVar.q = ei1Var;
        if (e5bVar.m == null) {
            e5bVar.m = new OnListChangedCallbackImp(e5bVar);
        }
        ObservableArrayList observableArrayList2 = e5bVar.j;
        observableArrayList2.getClass();
        OnListChangedCallbackImp onListChangedCallbackImp = e5bVar.m;
        if (onListChangedCallbackImp == null) {
            Intrinsics.h("mListChangedCallback");
            throw null;
        }
        observableArrayList2.removeOnListChangedCallback(onListChangedCallbackImp);
        ObservableArrayList observableArrayList3 = e5bVar.j;
        observableArrayList3.getClass();
        OnListChangedCallbackImp onListChangedCallbackImp2 = e5bVar.m;
        if (onListChangedCallbackImp2 == null) {
            Intrinsics.h("mListChangedCallback");
            throw null;
        }
        observableArrayList3.addOnListChangedCallback(onListChangedCallbackImp2);
        int i4 = 2;
        e5bVar.t = new iw3(this, i4);
        e5bVar.u = new jw3(this, i3);
        int i5 = 3;
        e5bVar.v = new iw3(this, i5);
        e5bVar.w = new iw3(this, 4);
        e5bVar.x = new iw3(this, 5);
        e5bVar.y = new hw3(this, i4);
        e5bVar.z = new jw3(this, i2);
        recyclerViewAtForYou2.setAdapter(e5bVar);
        ((c04) k()).u.setSaveEnabled(false);
        ((c04) k()).u.addOnScrollListener(new ob(this, 16));
        ((c04) k()).u.setItemViewCacheSize(zB ? 0 : 2);
        if (zB) {
            ((c04) k()).u.getRecycledViewPool().c(0, 0);
        }
        com.newleaf.app.android.victor.hall.foryou.manage.a aVar = this.k;
        if (aVar != null) {
            aVar.D();
        }
        this.k = null;
        RecyclerViewAtForYou recyclerViewAtForYou3 = ((c04) k()).u;
        recyclerViewAtForYou3.getClass();
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        f fVar = (f) l();
        Lazy lazy = this.n;
        com.newleaf.app.android.victor.hall.foryou.manage.a aVar2 = new com.newleaf.app.android.victor.hall.foryou.manage.a(this, recyclerViewAtForYou3, lifecycle, fVar, (com.newleaf.app.android.victor.hall.foryou.viewmodel.a) lazy.getValue());
        this.k = aVar2;
        aVar2.f2934h = new hw3(this, i5);
        androidx.recyclerview.widget.q adapter = ((c04) k()).u.getAdapter();
        adapter.getClass();
        com.newleaf.app.android.victor.hall.foryou.manage.a aVar3 = this.k;
        aVar3.getClass();
        ((e5b) adapter).f2660i = aVar3;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        qr5 lifecycle2 = getLifecycle();
        lifecycle2.getClass();
        x20.I(contextRequireContext, lifecycle2, new iw3(this, 6));
        i iVar = i.e;
        if (iVar.a != null) {
            f fVar2 = (f) l();
            ForYouResp forYouResp = iVar.a;
            forYouResp.getClass();
            fVar2.q(forYouResp);
            com.newleaf.app.android.victor.hall.foryou.viewmodel.a aVar4 = (com.newleaf.app.android.victor.hall.foryou.viewmodel.a) lazy.getValue();
            if (aVar4 != null) {
                ForYouResp forYouResp2 = iVar.a;
                aVar4.j(forYouResp2 != null ? forYouResp2.getWatchContinueInfo() : null);
            }
        }
        rv.Y(this, new hw3(this, i3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        layoutInflater.getClass();
        this.p = bundle != null ? bundle.getBoolean("has_save_state", false) : false;
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (viewGroup2 = (ViewGroup) activity.findViewById(R.id.cl_for_you_watch_task_host)) != null) {
            WatchTaskFloatContainer watchTaskFloatContainer = ((c04) k()).A;
            watchTaskFloatContainer.getClass();
            if (watchTaskFloatContainer.getParent() != viewGroup2) {
                watchTaskFloatContainer.setId(View.generateViewId());
                watchTaskFloatContainer.setSaveFromParentEnabled(false);
                watchTaskFloatContainer.setPageActive(false);
                ViewParent parent = watchTaskFloatContainer.getParent();
                ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup3 != null) {
                    viewGroup3.removeView(watchTaskFloatContainer);
                }
                viewGroup2.addView(watchTaskFloatContainer, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        ForYouChannelFragment forYouChannelFragmentX = x();
        if (forYouChannelFragmentX != null) {
            forYouChannelFragmentX.j.add(this);
            forYouChannelFragmentX.z(((b04) forYouChannelFragmentX.k()).w.getCurrentItem());
        }
        if (bundle != null) {
            y();
        }
        return viewOnCreateView;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ObservableArrayList observableArrayList;
        LottieAnimationView lottieAnimationView;
        this.s = false;
        this.r = false;
        ForYouChannelFragment forYouChannelFragmentX = x();
        if (forYouChannelFragmentX != null) {
            forYouChannelFragmentX.j.remove(this);
        }
        ViewParent parent = ((c04) k()).A.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(((c04) k()).A);
        }
        super.onDestroyView();
        Lazy lazy = this.o;
        if (lazy.isInitialized()) {
            ((xw5) lazy.getValue()).dismiss();
        }
        this.t.removeCallbacksAndMessages(null);
        View view = this.j;
        if (view != null && (lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.img_video_collect_guide_hand)) != null) {
            lottieAnimationView.d();
            lottieAnimationView.j();
        }
        this.j = null;
        com.newleaf.app.android.victor.hall.foryou.manage.a aVar = this.k;
        if (aVar != null) {
            aVar.D();
        }
        com.newleaf.app.android.victor.hall.foryou.manage.a aVar2 = this.k;
        if (aVar2 != null) {
            e5b e5bVar = aVar2.q;
            if (e5bVar != null && (observableArrayList = e5bVar.j) != null) {
                observableArrayList.removeOnListChangedCallback(aVar2.N);
            }
            aVar2.d.q.a();
        }
        this.k = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        this.s = false;
        B();
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i2 = ForYouGuideView.w;
            ForYouGuideView forYouGuideView = (ForYouGuideView) activity.findViewById(R.id.for_you_guide_view);
            if (forYouGuideView != null) {
                forYouGuideView.t();
            }
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - ((f) l()).f2053h) / 1000);
        f fVar = (f) l();
        ForYouChannelInfo forYouChannelInfo = this.m;
        fVar.o(forYouChannelInfo != null ? forYouChannelInfo.getTabId() : 0, iCurrentTimeMillis, "sub_page_exit");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        androidx.recyclerview.widget.q adapter;
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView;
        super.onResume();
        this.s = true;
        B();
        ((f) l()).f2053h = System.currentTimeMillis();
        f fVar = (f) l();
        ForYouChannelInfo forYouChannelInfo = this.m;
        fVar.o(forYouChannelInfo != null ? forYouChannelInfo.getTabId() : 0, 0, "sub_page_enter");
        if (this.f2045i) {
            this.f2045i = false;
            ForYouChannelInfo forYouChannelInfo2 = this.m;
            if (forYouChannelInfo2 != null) {
                f.l((f) l(), forYouChannelInfo2, null, 19);
            }
        }
        if (((c04) k()).A.isInited) {
            Lazy lazy = q.a;
            q.t();
            Test3WatchTaskFloatView test3WatchTaskFloatView = ((c04) k()).A.s;
            if (test3WatchTaskFloatView != null && (test3WatchTaskFloatChildView = test3WatchTaskFloatView.B) != null) {
                test3WatchTaskFloatChildView.p();
            }
            WatchTaskConfig watchTaskConfigF = q.f();
            if (watchTaskConfigF != null && watchTaskConfigF.getFinished() == 1) {
                B();
            }
        }
        if (((f) l()).f2054i.isEmpty() || (adapter = ((c04) k()).u.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(((f) l()).t, BaseForYouVideoListAdapter$NotifyType.LEVEL_TAG);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("has_save_state", true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        VictorRefreshLayoutV3 victorRefreshLayoutV3;
        super.onStop();
        if (!q() || (victorRefreshLayoutV3 = ((c04) k()).t) == null) {
            return;
        }
        victorRefreshLayoutV3.a();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY, Integer.TYPE).observe(getViewLifecycleOwner(), new gw3(this, 2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return f.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("tabIndex") : 0) == 0 && !this.p;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        boolean zBooleanValue;
        Boolean userProtocolSwitch;
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        final int i2 = 1;
        final int i3 = 0;
        if ((userInfoB == null || (userProtocolSwitch = userInfoB.getUserProtocolSwitch()) == null) ? true : userProtocolSwitch.booleanValue()) {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            zBooleanValue = g58Var.a("user_protocol", true).booleanValue();
        } else {
            g gVar = g.a;
            g.w0();
            zBooleanValue = false;
        }
        if (zBooleanValue && !lVar.f2145h) {
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(getViewLifecycleOwner(), new gw3(this, i3));
        }
        LiveEventBus.get("book_offline", String.class).observeSticky(this, new gw3(this, 5));
        int i4 = 6;
        LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_REPLACE_BOOK_REFRESH, AbBookReplace.class).observeSticky(this, new gw3(this, i4));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new gw3(this, 7));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_PREFERENCE_SAVE_SUCCESS).observe(this, new gw3(this, i2));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.a
            public final /* synthetic */ ForYouNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i3;
                ForYouNewFragment forYouNewFragment = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str, forYouNewFragment, true, null));
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str2, forYouNewFragment, false, null));
                        }
                        break;
                    case 2:
                        Pair pair = (Pair) obj;
                        ForYouNewFragment forYouNewFragment2 = this.b;
                        if (!forYouNewFragment2.isResumed()) {
                            Object first = pair.getFirst();
                            first.getClass();
                            String str3 = (String) first;
                            Object second = pair.getSecond();
                            second.getClass();
                            forYouNewFragment2.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment2, str3, (String) second, true, null));
                        }
                        break;
                    case 3:
                        Pair pair2 = (Pair) obj;
                        ForYouNewFragment forYouNewFragment3 = this.b;
                        if (!forYouNewFragment3.isResumed()) {
                            Object first2 = pair2.getFirst();
                            first2.getClass();
                            String str4 = (String) first2;
                            Object second2 = pair2.getSecond();
                            second2.getClass();
                            forYouNewFragment3.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment3, str4, (String) second2, false, null));
                        }
                        break;
                    default:
                        Pair pair3 = (Pair) obj;
                        Object first3 = pair3.getFirst();
                        String str5 = first3 instanceof String ? (String) first3 : null;
                        Object second3 = pair3.getSecond();
                        forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemAdult$1(str5, forYouNewFragment, second3 instanceof Integer ? (Integer) second3 : null, null));
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.a
            public final /* synthetic */ ForYouNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i2;
                ForYouNewFragment forYouNewFragment = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str, forYouNewFragment, true, null));
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str2, forYouNewFragment, false, null));
                        }
                        break;
                    case 2:
                        Pair pair = (Pair) obj;
                        ForYouNewFragment forYouNewFragment2 = this.b;
                        if (!forYouNewFragment2.isResumed()) {
                            Object first = pair.getFirst();
                            first.getClass();
                            String str3 = (String) first;
                            Object second = pair.getSecond();
                            second.getClass();
                            forYouNewFragment2.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment2, str3, (String) second, true, null));
                        }
                        break;
                    case 3:
                        Pair pair2 = (Pair) obj;
                        ForYouNewFragment forYouNewFragment3 = this.b;
                        if (!forYouNewFragment3.isResumed()) {
                            Object first2 = pair2.getFirst();
                            first2.getClass();
                            String str4 = (String) first2;
                            Object second2 = pair2.getSecond();
                            second2.getClass();
                            forYouNewFragment3.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment3, str4, (String) second2, false, null));
                        }
                        break;
                    default:
                        Pair pair3 = (Pair) obj;
                        Object first3 = pair3.getFirst();
                        String str5 = first3 instanceof String ? (String) first3 : null;
                        Object second3 = pair3.getSecond();
                        forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemAdult$1(str5, forYouNewFragment, second3 instanceof Integer ? (Integer) second3 : null, null));
                        break;
                }
            }
        });
        final int i5 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_LIKE_CHANGE_ADD, Pair.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.a
            public final /* synthetic */ ForYouNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                ForYouNewFragment forYouNewFragment = this.b;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str, forYouNewFragment, true, null));
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str2, forYouNewFragment, false, null));
                        }
                        break;
                    case 2:
                        Pair pair = (Pair) obj;
                        ForYouNewFragment forYouNewFragment2 = this.b;
                        if (!forYouNewFragment2.isResumed()) {
                            Object first = pair.getFirst();
                            first.getClass();
                            String str3 = (String) first;
                            Object second = pair.getSecond();
                            second.getClass();
                            forYouNewFragment2.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment2, str3, (String) second, true, null));
                        }
                        break;
                    case 3:
                        Pair pair2 = (Pair) obj;
                        ForYouNewFragment forYouNewFragment3 = this.b;
                        if (!forYouNewFragment3.isResumed()) {
                            Object first2 = pair2.getFirst();
                            first2.getClass();
                            String str4 = (String) first2;
                            Object second2 = pair2.getSecond();
                            second2.getClass();
                            forYouNewFragment3.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment3, str4, (String) second2, false, null));
                        }
                        break;
                    default:
                        Pair pair3 = (Pair) obj;
                        Object first3 = pair3.getFirst();
                        String str5 = first3 instanceof String ? (String) first3 : null;
                        Object second3 = pair3.getSecond();
                        forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemAdult$1(str5, forYouNewFragment, second3 instanceof Integer ? (Integer) second3 : null, null));
                        break;
                }
            }
        });
        final int i6 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_LIKE_CHANGE_DEL, Pair.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.a
            public final /* synthetic */ ForYouNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i6;
                ForYouNewFragment forYouNewFragment = this.b;
                switch (i7) {
                    case 0:
                        String str = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str, forYouNewFragment, true, null));
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str2, forYouNewFragment, false, null));
                        }
                        break;
                    case 2:
                        Pair pair = (Pair) obj;
                        ForYouNewFragment forYouNewFragment2 = this.b;
                        if (!forYouNewFragment2.isResumed()) {
                            Object first = pair.getFirst();
                            first.getClass();
                            String str3 = (String) first;
                            Object second = pair.getSecond();
                            second.getClass();
                            forYouNewFragment2.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment2, str3, (String) second, true, null));
                        }
                        break;
                    case 3:
                        Pair pair2 = (Pair) obj;
                        ForYouNewFragment forYouNewFragment3 = this.b;
                        if (!forYouNewFragment3.isResumed()) {
                            Object first2 = pair2.getFirst();
                            first2.getClass();
                            String str4 = (String) first2;
                            Object second2 = pair2.getSecond();
                            second2.getClass();
                            forYouNewFragment3.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment3, str4, (String) second2, false, null));
                        }
                        break;
                    default:
                        Pair pair3 = (Pair) obj;
                        Object first3 = pair3.getFirst();
                        String str5 = first3 instanceof String ? (String) first3 : null;
                        Object second3 = pair3.getSecond();
                        forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemAdult$1(str5, forYouNewFragment, second3 instanceof Integer ? (Integer) second3 : null, null));
                        break;
                }
            }
        });
        ((f) l()).c.observe(this, new va3(3, new b73(11)));
        ((f) l()).b.observe(this, new va3(3, new hw3(this, i2)));
        final int i7 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_ADULT_CHANGE, Pair.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.a
            public final /* synthetic */ ForYouNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i8 = i7;
                ForYouNewFragment forYouNewFragment = this.b;
                switch (i8) {
                    case 0:
                        String str = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str, forYouNewFragment, true, null));
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (!forYouNewFragment.isResumed()) {
                            forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemCollect$1(str2, forYouNewFragment, false, null));
                        }
                        break;
                    case 2:
                        Pair pair = (Pair) obj;
                        ForYouNewFragment forYouNewFragment2 = this.b;
                        if (!forYouNewFragment2.isResumed()) {
                            Object first = pair.getFirst();
                            first.getClass();
                            String str3 = (String) first;
                            Object second = pair.getSecond();
                            second.getClass();
                            forYouNewFragment2.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment2, str3, (String) second, true, null));
                        }
                        break;
                    case 3:
                        Pair pair2 = (Pair) obj;
                        ForYouNewFragment forYouNewFragment3 = this.b;
                        if (!forYouNewFragment3.isResumed()) {
                            Object first2 = pair2.getFirst();
                            first2.getClass();
                            String str4 = (String) first2;
                            Object second2 = pair2.getSecond();
                            second2.getClass();
                            forYouNewFragment3.l().h(null, null, new ForYouNewFragment$notifyItemLike$1(forYouNewFragment3, str4, (String) second2, false, null));
                        }
                        break;
                    default:
                        Pair pair3 = (Pair) obj;
                        Object first3 = pair3.getFirst();
                        String str5 = first3 instanceof String ? (String) first3 : null;
                        Object second3 = pair3.getSecond();
                        forYouNewFragment.l().h(null, null, new ForYouNewFragment$notifyItemAdult$1(str5, forYouNewFragment, second3 instanceof Integer ? (Integer) second3 : null, null));
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_PLAYER_ACTIVITY, Integer.TYPE).observeSticky(this, new gw3(this, i6));
        LiveEventBus.get(EventBusConfigKt.EVENT_PUSH_JUMP_FORYOU_REFRESH, String.class).observeSticky(this, new gw3(this, i7));
        ((f) l()).x.observe(getViewLifecycleOwner(), new va3(3, new hw3(this, i4)));
        ((f) l()).y.observe(getViewLifecycleOwner(), new va3(3, new b73(12)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HallBookBean w() {
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = this.g;
        if (pagerLayoutWithCacheManager != null) {
            if (pagerLayoutWithCacheManager == null) {
                Intrinsics.h("layoutManager");
                throw null;
            }
            int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1 && iFindFirstVisibleItemPosition < ((f) l()).f2054i.size()) {
                return (HallBookBean) ((f) l()).f2054i.get(iFindFirstVisibleItemPosition);
            }
        }
        return null;
    }

    public final ForYouChannelFragment x() {
        if (getParentFragment() instanceof ForYouChannelFragment) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof ForYouChannelFragment) {
                return (ForYouChannelFragment) parentFragment;
            }
        }
        return null;
    }

    public final void y() {
        if (((c04) k()).A.isInited) {
            return;
        }
        Lazy lazy = q.a;
        if (q.f() != null) {
            WatchTaskConfig watchTaskConfigF = q.f();
            if ((watchTaskConfigF == null || watchTaskConfigF.getFinished() != 1) && !((f) l()).f2054i.isEmpty()) {
                q.t();
                WatchTaskFloatContainer watchTaskFloatContainer = ((c04) k()).A;
                f fVar = (f) l();
                slb slbVar = new slb();
                slbVar.b = fVar;
                watchTaskFloatContainer.q(this, slbVar);
                B();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(boolean z) {
        LottieAnimationView lottieAnimationView;
        int iFindFirstCompletelyVisibleItemPosition;
        com.newleaf.app.android.victor.hall.foryou.manage.a aVar;
        j8c j8cVarI;
        ai aiVar = this.t;
        if (!z) {
            aiVar.removeMessages(100);
            View view = this.j;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.j;
            if (view2 == null || (lottieAnimationView = (LottieAnimationView) view2.findViewById(R.id.img_video_collect_guide_hand)) == null) {
                return;
            }
            lottieAnimationView.d();
            lottieAnimationView.j();
            return;
        }
        v layoutManager = ((c04) k()).u.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition()) == -1 || iFindFirstCompletelyVisibleItemPosition >= ((f) l()).f2054i.size() || ((HallBookBean) ((f) l()).f2054i.get(iFindFirstCompletelyVisibleItemPosition)).getIs_collect() != 0) {
            return;
        }
        if (this.j == null) {
            ViewStub viewStub = (ViewStub) ((c04) k()).y.a;
            this.j = viewStub != null ? viewStub.inflate() : null;
        }
        if (((c04) k()).u.getChildCount() <= 0 || (aVar = this.k) == null || (j8cVarI = aVar.i(iFindFirstCompletelyVisibleItemPosition)) == null) {
            return;
        }
        rf5 rf5Var = (rf5) j8cVarI.b;
        ImageView imageView = rf5Var != null ? rf5Var.q.q : null;
        if (imageView != null) {
            int[] iArr = new int[2];
            imageView.getLocationOnScreen(iArr);
            View view3 = this.j;
            view3.getClass();
            jr0.E(view3, 0, iArr[1] - z69.a(10.0f), 0, 0);
            View view4 = this.j;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            aiVar.sendEmptyMessageDelayed(100, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }
}

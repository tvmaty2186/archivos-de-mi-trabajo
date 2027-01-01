package com.newleaf.app.android.victor.library.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.common.vote.VoteEntranceView;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LibraryHistoryRecyclerView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.au6;
import defpackage.c35;
import defpackage.cjb;
import defpackage.e15;
import defpackage.goa;
import defpackage.gt6;
import defpackage.ibb;
import defpackage.it6;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.kt6;
import defpackage.l53;
import defpackage.lb0;
import defpackage.lt6;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.nt6;
import defpackage.ql9;
import defpackage.qr5;
import defpackage.qs6;
import defpackage.qs7;
import defpackage.qt6;
import defpackage.rs6;
import defpackage.rt6;
import defpackage.rv;
import defpackage.ss6;
import defpackage.st6;
import defpackage.tt6;
import defpackage.u8b;
import defpackage.ut6;
import defpackage.va3;
import defpackage.w5b;
import defpackage.w7b;
import defpackage.wt6;
import defpackage.x04;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.ya;
import defpackage.z02;
import defpackage.z69;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/MyListFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lx04;", "Lcom/newleaf/app/android/victor/library/viewmodel/d;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyListFragment extends BaseVMFragment<x04, d> {
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xw5 f2106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2107i;
    public final int j;
    public final Lazy k;
    public final Lazy l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListFragment() {
        FragmentActivity activity;
        super(true);
        int i2 = 1;
        this.g = true;
        this.f2107i = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        this.j = 20002;
        this.k = kotlin.a.b(new it6(this, 0));
        this.l = kotlin.a.b(new it6(this, i2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_my_list_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        if (getActivity() instanceof MainActivity) {
            HashMap map = nk2.a;
            b bVarA = nk2.a(TabType.LIBRARY);
            qr5 lifecycle = getLifecycle();
            lifecycle.getClass();
            bVarA.j(lifecycle, null, null);
        }
        Bundle arguments = getArguments();
        this.g = arguments != null ? arguments.getBoolean("show_back_btn", true) : true;
        ((d) l()).n(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        View view;
        View view2;
        int i2 = 2;
        rv.Y(this, new kt6(this, i2));
        if (this.g) {
            RelativeLayout relativeLayout = ((x04) k()).y;
            relativeLayout.getClass();
            relativeLayout.setVisibility(0);
            ((x04) k()).u.setOnClickListener(new e15(this, 8));
        } else {
            RelativeLayout relativeLayout2 = ((x04) k()).y;
            relativeLayout2.getClass();
            relativeLayout2.setVisibility(8);
        }
        ((x04) k()).x.setEmptyErrorMsg(ji1.o(R.string.data_is_empty));
        ((x04) k()).x.setOnClickRefresh(new it6(this, i2));
        Context context = getContext();
        if (context != null) {
            ((x04) k()).C.E(new RefreshHeaderView(context, null));
            ((x04) k()).C.D(new RefreshFooterView(context, null));
            if (!this.g && xxa.a.Y()) {
                ((x04) k()).C.n0 = getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_occupied_height);
            }
            ((x04) k()).C.B = true;
            ((x04) k()).C.A(false);
            ((x04) k()).C.W = new nt6(this);
            ((x04) k()).C.C(new nt6(this));
        }
        Context context2 = getContext();
        if (context2 != null) {
            goa.n(new it6(this, 6), ((x04) k()).H);
            goa.n(new it6(this, 7), ((x04) k()).I);
            ((x04) k()).z.clearOnScrollListeners();
            ((x04) k()).z.setOnFlingListener(null);
            ((x04) k()).z.setNestedScrollingEnabled(false);
            ((x04) k()).z.setItemAnimator(null);
            ql9 ql9Var = new ql9(0, 0, z69.a(5.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((d) l()).o);
            observableListMultiTypeAdapter.register(w5b.class, (ItemViewDelegate) new rt6(this));
            observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) new st6(this, context2));
            LibraryHistoryRecyclerView libraryHistoryRecyclerView = ((x04) k()).z;
            libraryHistoryRecyclerView.getClass();
            lb0.Y(libraryHistoryRecyclerView, ql9Var);
            ((x04) k()).z.setAdapter(observableListMultiTypeAdapter);
            ((x04) k()).z.setLayoutManager(new LinearLayoutManager(context2, 0, false));
        }
        Context context3 = getContext();
        if (context3 != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter(((d) l()).n);
            observableListMultiTypeAdapter2.register(rs6.class, (ItemViewDelegate) new wt6(this, (d) l()));
            observableListMultiTypeAdapter2.register(ss6.class, (ItemViewDelegate) new au6(this, (d) l()));
            observableListMultiTypeAdapter2.register(qs6.class, (ItemViewDelegate) new tt6(this, context3));
            MaxHeightRecyclerView maxHeightRecyclerView = ((x04) k()).A;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context3, this.f2107i, 0);
            gridLayoutManager.g = (ut6) this.k.getValue();
            maxHeightRecyclerView.setLayoutManager(gridLayoutManager);
            ((x04) k()).A.setItemAnimator(null);
            ((x04) k()).A.setHasFixedSize(true);
            MaxHeightRecyclerView maxHeightRecyclerView2 = ((x04) k()).A;
            maxHeightRecyclerView2.getClass();
            lb0.Y(maxHeightRecyclerView2, new l53((d) l(), 1));
            ((x04) k()).A.setAdapter(observableListMultiTypeAdapter2);
            ((x04) k()).A.post(new lt6(this, 1));
        }
        MyListEditView myListEditView = ((x04) k()).K;
        myListEditView.setViewModel((d) l());
        myListEditView.setMLifecycleOwner(this);
        boolean z = this.g;
        if (myListEditView.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(myListEditView.getContext()), R.layout.view_my_list_layout, myListEditView, true);
            w7bVarC.getClass();
            myListEditView.s = (ibb) w7bVarC;
        }
        ibb ibbVar = myListEditView.s;
        if (z) {
            if (ibbVar != null && (view2 = ibbVar.t) != null) {
                view2.setVisibility(0);
            }
        } else if (ibbVar != null && (view = ibbVar.t) != null) {
            view.setVisibility(8);
        }
        ibb ibbVar2 = myListEditView.s;
        RecyclerView recyclerView = ibbVar2 != null ? ibbVar2.q : null;
        Context context4 = myListEditView.getContext();
        context4.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context4);
        if (activityB != null) {
            int i3 = z69.c ? 4 : 3;
            int i4 = (z69.i() - ((z69.a(16.0f) * 2) + (z69.a(6.0f) * (i3 - 1)))) / i3;
            int i5 = (i4 * 148) / 111;
            myListEditView.x = new Pair(Integer.valueOf(i4), Integer.valueOf(i5));
            d dVar = myListEditView.viewModel;
            if (dVar != null && recyclerView != null) {
                lb0.Y(recyclerView, new l53(dVar, 0));
            }
            if (recyclerView != null) {
                recyclerView.setItemAnimator(null);
            }
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(activityB, i3, 0));
            }
            d dVar2 = myListEditView.viewModel;
            if (dVar2 != null && recyclerView != null) {
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter3 = new ObservableListMultiTypeAdapter(dVar2.p);
                observableListMultiTypeAdapter3.register(LibraryBookBean.class, (ItemViewDelegate) new gt6(i4, i5, myListEditView, myListEditView.mLifecycleOwner));
                recyclerView.setAdapter(observableListMultiTypeAdapter3);
            }
        }
        try {
            goa.n(new it6(this, 5), ((x04) k()).s.q);
            ((x04) k()).B.setCanIntercept(new ya(this, 18));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        super.onCreate(bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getOnBackPressedDispatcher().a(this, (qt6) this.l.getValue());
        }
        this.f2107i = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((qt6) this.l.getValue()).f(false);
        ((d) l()).g("main_scene", "library_main");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((qt6) this.l.getValue()).f(true);
        com.newleaf.app.android.victor.base.mvvm.a aVarL = l();
        c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarL, "main_scene", "library_main", cVar.a, null, true, null, null, 104);
        cVar.s1("library_main");
        if (((d) l()).q) {
            ((d) l()).n(true);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return d.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 3;
        final int i3 = 8;
        ((d) l()).m.observe(this, new va3(8, new kt6(this, i2)));
        final int i4 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_SELECT_MAIN_TABLE_PAGE).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i5 = i4;
                MyListFragment myListFragment = this.b;
                switch (i5) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i6 = cjbVar.b;
                                voteNextSeasonBean.setVote(i6 >= 0 ? i6 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        final int i5 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i6 = i5;
                MyListFragment myListFragment = this.b;
                switch (i6) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i7 = cjbVar.b;
                                voteNextSeasonBean.setVote(i7 >= 0 ? i7 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i6 = i2;
                MyListFragment myListFragment = this.b;
                switch (i6) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i7 = cjbVar.b;
                                voteNextSeasonBean.setVote(i7 >= 0 ? i7 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        final int i6 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS, Boolean.TYPE).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i7 = i6;
                MyListFragment myListFragment = this.b;
                switch (i7) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i8 = cjbVar.b;
                                voteNextSeasonBean.setVote(i8 >= 0 ? i8 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        final int i7 = 5;
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i8 = i7;
                MyListFragment myListFragment = this.b;
                switch (i8) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i9 = cjbVar.b;
                                voteNextSeasonBean.setVote(i9 >= 0 ? i9 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        final int i8 = 6;
        LiveEventBus.get(EventBusConfigKt.EVENT_LIBRARY_REFRESH_SYNC_DATA).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i9 = i8;
                MyListFragment myListFragment = this.b;
                switch (i9) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i10 = cjbVar.b;
                                voteNextSeasonBean.setVote(i10 >= 0 ? i10 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        final int i9 = 0;
        ((d) l()).g.observe(this, new va3(8, new kt6(this, i9)));
        ((d) l()).f2123i.observe(this, new va3(8, new kt6(this, i4)));
        ((d) l()).c.observe(this, new va3(8, new c35(19)));
        ((d) l()).j.observe(this, new va3(8, new kt6(this, i6)));
        ((d) l()).k.observe(this, new va3(8, new kt6(this, i7)));
        final int i10 = 7;
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i11 = i10;
                MyListFragment myListFragment = this.b;
                switch (i11) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i12 = cjbVar.b;
                                voteNextSeasonBean.setVote(i12 >= 0 ? i12 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i11 = i3;
                MyListFragment myListFragment = this.b;
                switch (i11) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i12 = cjbVar.b;
                                voteNextSeasonBean.setVote(i12 >= 0 ? i12 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ((d) l()).l.observe(this, new va3(8, new kt6(this, i8)));
        ((d) l()).x.observe(this, new va3(8, new kt6(this, i10)));
        final int i11 = 9;
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE, Integer.TYPE).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i12 = i11;
                MyListFragment myListFragment = this.b;
                switch (i12) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i13 = cjbVar.b;
                                voteNextSeasonBean.setVote(i13 >= 0 ? i13 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        LiveEventBus.get("event_vote_balance_update", cjb.class).observe(this, new jc7(this) { // from class: jt6
            public final /* synthetic */ MyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                FragmentActivity activity;
                VoteNextSeasonBean voteNextSeasonBean2;
                int i12 = i9;
                MyListFragment myListFragment = this.b;
                switch (i12) {
                    case 0:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        if (voteEntranceView.getVisibility() == 0 && (voteNextSeasonBean = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                            String str = cjbVar.a;
                            if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean.getVote_id(), cjbVar.a)) {
                                int i13 = cjbVar.b;
                                voteNextSeasonBean.setVote(i13 >= 0 ? i13 : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean.getVote());
                            }
                            break;
                        }
                        break;
                    case 1:
                        if ((myListFragment.getActivity() instanceof MyListActivity) && (activity = myListFragment.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                    case 2:
                        ((d) myListFragment.l()).n(true);
                        break;
                    case 3:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 4:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 5:
                        ((d) myListFragment.l()).j((String) obj);
                        break;
                    case 6:
                        if (myListFragment.isAdded()) {
                            ((d) myListFragment.l()).q = true;
                        }
                        break;
                    case 7:
                        ConstraintLayout constraintLayout = ((x04) myListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((d) myListFragment.l()).n(true);
                        }
                        break;
                    case 8:
                        FragmentActivity activity2 = myListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(myListFragment), 200L, new it6(myListFragment, 3));
                        break;
                    default:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                            voteEntranceView2.getClass();
                            if (voteEntranceView2.getVisibility() == 0 && (voteNextSeasonBean2 = (VoteNextSeasonBean) ((d) myListFragment.l()).x.getValue()) != null) {
                                int iIntValue = num.intValue() + voteNextSeasonBean2.getVote();
                                voteNextSeasonBean2.setVote(iIntValue >= 0 ? iIntValue : 0);
                                ((x04) myListFragment.k()).M.q(voteNextSeasonBean2.getVote());
                                break;
                            }
                        }
                        break;
                }
            }
        });
    }
}

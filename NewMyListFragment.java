package com.newleaf.app.android.victor.library.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.VoteEntranceView;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.NewMyListTabInfo;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.c;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.view.LibraryHistoryRecyclerView;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a14;
import defpackage.b14;
import defpackage.bbb;
import defpackage.bj0;
import defpackage.bt6;
import defpackage.bw1;
import defpackage.bw4;
import defpackage.c14;
import defpackage.c27;
import defpackage.c35;
import defpackage.c37;
import defpackage.cd1;
import defpackage.cjb;
import defpackage.ct6;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.e15;
import defpackage.e37;
import defpackage.ebb;
import defpackage.ed9;
import defpackage.eq8;
import defpackage.f37;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.h37;
import defpackage.i37;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.k37;
import defpackage.l46;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.oi5;
import defpackage.ql9;
import defpackage.qr5;
import defpackage.qs7;
import defpackage.rv;
import defpackage.tbb;
import defpackage.va3;
import defpackage.w04;
import defpackage.w27;
import defpackage.w5b;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y27;
import defpackage.ya;
import defpackage.yi0;
import defpackage.z02;
import defpackage.z69;
import defpackage.zab;
import defpackage.zo6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/NewMyListFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "La14;", "Lcom/newleaf/app/android/victor/library/viewmodel/e;", "<init>", "()V", "yi0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewMyListFragment extends BaseVMFragment<a14, e> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public xw5 f2111i;
    public yi0 j;
    public String k;
    public boolean l;
    public boolean m;
    public bt6 n;
    public final int o;
    public final bj0 p;
    public final Lazy q;

    public NewMyListFragment() {
        super(true);
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function2 = function1;
                if (function2 != null && (cw1Var = (cw1) function2.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
        this.f2110h = true;
        this.k = StatisticData.ERROR_CODE_NOT_FOUND;
        this.o = 20002;
        this.p = new bj0(this, 4);
        this.q = kotlin.a.b(new e37(this, 0));
    }

    public static boolean C(String str) {
        return Intrinsics.b(str, "300") || Intrinsics.b(str, "400");
    }

    public final RecyclerView A() {
        int currentItem;
        yi0 yi0Var = this.j;
        Fragment fragmentH = (yi0Var == null || (currentItem = ((a14) k()).x.getCurrentItem()) < 0 || currentItem >= ((ArrayList) yi0Var.s).size()) ? null : yi0Var.h(currentItem);
        if (fragmentH instanceof NewMyListSavedFragment) {
            NewMyListSavedFragment newMyListSavedFragment = (NewMyListSavedFragment) fragmentH;
            if (newMyListSavedFragment.getView() != null) {
                return ((b14) newMyListSavedFragment.k()).q;
            }
        } else {
            if (fragmentH instanceof NewMyListWatchListFragment) {
                NewMyListWatchListFragment newMyListWatchListFragment = (NewMyListWatchListFragment) fragmentH;
                if (newMyListWatchListFragment.getView() == null) {
                    return null;
                }
                return ((c14) newMyListWatchListFragment.k()).r;
            }
            if (fragmentH instanceof MyListBooksFragment) {
                MyListBooksFragment myListBooksFragment = (MyListBooksFragment) fragmentH;
                if (myListBooksFragment.getView() != null) {
                    return ((w04) myListBooksFragment.k()).r;
                }
            }
        }
        return null;
    }

    public final xw5 B() {
        Context context = getContext();
        if (context != null && this.f2111i == null) {
            this.f2111i = new xw5(context);
        }
        return this.f2111i;
    }

    public final void D(boolean z) {
        bt6 bt6VarK = z().k(this.k, z);
        this.n = bt6VarK;
        if (bt6VarK == null) {
            if (z) {
                ((a14) k()).C.s();
            } else {
                ((a14) k()).C.r(true);
            }
        }
    }

    public final void E(String str) {
        boolean zB = Intrinsics.b(this.k, str);
        this.k = str;
        if (str.equals(StatisticData.ERROR_CODE_NOT_FOUND)) {
            e eVar = (e) l();
            if (eVar.D != eVar.C) {
                if (eVar.G) {
                    eVar.E = true;
                } else {
                    eVar.o(true);
                }
            }
        }
        if (str.equals("200")) {
            e eVar2 = (e) l();
            if (!eVar2.M && !eVar2.L) {
                eVar2.q(true);
            }
        } else if (C(str)) {
            ct6 ct6VarM = z().m(str);
            if (!zB || ((ct6VarM == null || !ct6VarM.f) && (ct6VarM == null || !ct6VarM.e))) {
                if (getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                    eq8.a.c(str);
                    L();
                }
                z().k(str, true);
            }
        }
        J();
        H();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    public final void F(List list, boolean z) {
        int i2;
        int iIntValue;
        String string;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NewMyListTabInfo newMyListTabInfo = (NewMyListTabInfo) obj;
            if (Intrinsics.b(newMyListTabInfo.getTabKey(), StatisticData.ERROR_CODE_NOT_FOUND) || Intrinsics.b(newMyListTabInfo.getTabKey(), "200") || C(newMyListTabInfo.getTabKey())) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (hashSet.add(((NewMyListTabInfo) obj2).getTabKey())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        String str = this.k;
        this.m = true;
        ((a14) k()).E.k();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                break;
            }
            Object obj3 = arrayList2.get(i4);
            i4++;
            NewMyListTabInfo newMyListTabInfo2 = (NewMyListTabInfo) obj3;
            String title = newMyListTabInfo2.getTitle();
            string = title != null ? title : "";
            if (string.length() == 0) {
                String tabKey = newMyListTabInfo2.getTabKey();
                if (tabKey == null) {
                    string = getString(R.string.saved);
                } else {
                    int iHashCode = tabKey.hashCode();
                    if (iHashCode != 49586) {
                        if (iHashCode != 50547) {
                            if (iHashCode == 51508 && tabKey.equals("400")) {
                                string = getString(R.string.my_list_reserved);
                            } else {
                                string = getString(R.string.saved);
                            }
                        } else if (tabKey.equals("300")) {
                            string = getString(R.string.my_list_catch_up);
                        } else {
                            string = getString(R.string.saved);
                        }
                    } else if (tabKey.equals("200")) {
                        string = getString(R.string.new_my_list_watchlist);
                    } else {
                        string = getString(R.string.saved);
                    }
                }
                string.getClass();
            }
            TabLayout tabLayout = ((a14) k()).E;
            b bVarI = ((a14) k()).E.i();
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.item_new_my_list_tab_layout, (ViewGroup) ((a14) k()).E, false);
            ((AppCompatTextView) viewInflate.findViewById(R.id.tv_tab)).setText(string);
            bVarI.f = viewInflate;
            bVarI.c();
            bVarI.a = newMyListTabInfo2.getTabKey();
            tabLayout.b(bVarI, false);
        }
        yi0 yi0Var = this.j;
        if (yi0Var != null) {
            ArrayList arrayList3 = (ArrayList) yi0Var.s;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            yi0Var.notifyDataSetChanged();
        }
        int size3 = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i2 = -1;
            if (i6 >= size3) {
                i5 = -1;
                break;
            }
            Object obj4 = arrayList2.get(i6);
            i6++;
            NewMyListTabInfo newMyListTabInfo3 = (NewMyListTabInfo) obj4;
            if (z && Intrinsics.b(newMyListTabInfo3.getTabKey(), str)) {
                break;
            } else {
                i5++;
            }
        }
        Integer numValueOf = Integer.valueOf(i5);
        if (i5 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int size4 = arrayList2.size();
            int i7 = 0;
            int i8 = 0;
            while (i8 < size4) {
                Object obj5 = arrayList2.get(i8);
                i8++;
                if (((NewMyListTabInfo) obj5).getDefaultSelected() == 1) {
                    i2 = i7;
                    break;
                }
                i7++;
            }
            Integer numValueOf2 = i2 >= 0 ? Integer.valueOf(i2) : null;
            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
        }
        ((a14) k()).x.d(iIntValue, false);
        b bVarH = ((a14) k()).E.h(iIntValue);
        if (bVarH != null) {
            bVarH.b();
        }
        this.m = false;
        b bVarH2 = ((a14) k()).E.h(iIntValue);
        if (bVarH2 != null) {
            I(bVarH2, true);
            w(bVarH2);
        }
        String tabKey2 = ((NewMyListTabInfo) arrayList2.get(iIntValue)).getTabKey();
        string = tabKey2 != null ? tabKey2 : "";
        if (!string.equals(str)) {
            v(false);
        }
        E(string);
        L();
    }

    public final void H() {
        ct6 ct6VarM;
        ObservableArrayList observableArrayList;
        AppCompatImageView appCompatImageView = ((a14) k()).s.q;
        appCompatImageView.getClass();
        appCompatImageView.setVisibility((!C(this.k) ? !(!Intrinsics.b(this.k, "200") ? !((e) l()).v.isEmpty() : !((e) l()).w.isEmpty()) : !((ct6VarM = z().m(this.k)) == null || (observableArrayList = ct6VarM.a) == null || !(observableArrayList.isEmpty() ^ true))) ? 8 : 0);
    }

    public final void I(b bVar, boolean z) {
        AppCompatTextView appCompatTextView;
        K(bVar);
        View view = bVar.f;
        if (view == null || (appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_tab)) == null) {
            return;
        }
        appCompatTextView.setTextAppearance(z ? R.style.rs_footnote_medium : R.style.rs_footnote_regular);
        appCompatTextView.setTextColor(ji1.g(z ? R.color.rs_texticon_default_primary : R.color.rs_texticon_default_secondary));
        appCompatTextView.setBackgroundResource(z ? R.drawable.bg_rs_fills_default_fill_3_stroke_line_3_corner49 : R.drawable.bg_rs_line_default_line_3_stroke_corner49);
    }

    public final void J() {
        boolean zB;
        if (C(this.k)) {
            ct6 ct6VarM = z().m(this.k);
            zB = false;
            if (ct6VarM != null && ct6VarM.d) {
                zB = true;
            }
        } else {
            zB = Intrinsics.b(this.k, "200") ? Intrinsics.b(((e) l()).l.getValue(), Boolean.TRUE) : Intrinsics.b(((e) l()).k.getValue(), Boolean.TRUE);
        }
        ((a14) k()).C.A(zB);
    }

    public final void K(b bVar) {
        View view;
        View viewFindViewById;
        String str = bVar.a;
        if (str == null) {
            str = null;
        }
        if (str == null || (view = bVar.f) == null || (viewFindViewById = view.findViewById(R.id.iv_red_point)) == null) {
            return;
        }
        viewFindViewById.setVisibility(eq8.a.e(str) ? 0 : 8);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        viewFindViewById.post(new bw4(viewLifecycleOwner, 13, viewFindViewById, str));
    }

    public final void L() {
        int tabCount = ((a14) k()).E.getTabCount();
        for (int i2 = 0; i2 < tabCount; i2++) {
            b bVarH = ((a14) k()).E.h(i2);
            if (bVarH != null) {
                K(bVarH);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_new_my_list_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        if (getActivity() instanceof MainActivity) {
            HashMap map = nk2.a;
            com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.LIBRARY);
            qr5 lifecycle = getLifecycle();
            lifecycle.getClass();
            bVarA.j(lifecycle, null, null);
        }
        Bundle arguments = getArguments();
        this.f2110h = arguments != null ? arguments.getBoolean("show_back_btn", true) : true;
        ((e) l()).n(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        rv.Y(this, new c37(this, 10));
        if (this.f2110h) {
            RelativeLayout relativeLayout = ((a14) k()).z;
            relativeLayout.getClass();
            relativeLayout.setVisibility(0);
            ((a14) k()).u.setOnClickListener(new e15(this, 11));
        } else {
            RelativeLayout relativeLayout2 = ((a14) k()).z;
            relativeLayout2.getClass();
            relativeLayout2.setVisibility(8);
        }
        ((a14) k()).y.setEmptyErrorMsg(ji1.o(R.string.data_is_empty));
        ((a14) k()).y.setOnClickRefresh(new e37(this, 4));
        Context context = getContext();
        int i2 = 1;
        if (context != null) {
            ((a14) k()).C.E(new RefreshHeaderView(context, null));
            ((a14) k()).C.D(new RefreshFooterView(context, null));
            if (!this.f2110h && xxa.a.Y()) {
                ((a14) k()).C.n0 = getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_occupied_height);
            }
            ((a14) k()).C.B = true;
            ((a14) k()).C.A(false);
            ((a14) k()).C.W = new f37(this);
            ((a14) k()).C.C(new f37(this));
        }
        Context context2 = getContext();
        if (context2 != null) {
            LoadFailView loadFailView = ((a14) k()).F;
            loadFailView.setAsyncBackground(true);
            loadFailView.setEmptyIconResId(R.drawable.icon_empty_night);
            loadFailView.setEmptyErrorMsg(getString(R.string.my_history_empty_data_desc));
            loadFailView.setShowButtonToEmpty(false);
            goa.n(new e37(this, 5), ((a14) k()).I);
            goa.n(new e37(this, 6), ((a14) k()).w);
            ((a14) k()).w.setScaleX(ji1.x() ? -1.0f : 1.0f);
            ((a14) k()).A.clearOnScrollListeners();
            ((a14) k()).A.setOnFlingListener(null);
            ((a14) k()).A.setNestedScrollingEnabled(false);
            ((a14) k()).A.setItemAnimator(null);
            ql9 ql9Var = new ql9(0, 0, z69.a(4.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((e) l()).u);
            observableListMultiTypeAdapter.register(w5b.class, (ItemViewDelegate) new i37(this));
            observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) new k37(this, context2));
            LibraryHistoryRecyclerView libraryHistoryRecyclerView = ((a14) k()).A;
            libraryHistoryRecyclerView.getClass();
            lb0.Y(libraryHistoryRecyclerView, ql9Var);
            ((a14) k()).A.setAdapter(observableListMultiTypeAdapter);
            ((a14) k()).A.setLayoutManager(new LinearLayoutManager(context2, 0, false));
        }
        this.j = new yi0(this);
        ViewPager2 viewPager2 = ((a14) k()).x;
        viewPager2.setSaveEnabled(false);
        viewPager2.setUserInputEnabled(true);
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(this.j);
        viewPager2.b(this.p);
        ((a14) k()).E.a(new l46(this, i2));
        F(x(), false);
        ((a14) k()).x.post(new zo6(this, 13));
        int i3 = this.f2110h ? 104 : 48;
        NewMyListEditView newMyListEditView = ((a14) k()).L;
        newMyListEditView.setViewModel((e) l());
        newMyListEditView.setMLifecycleOwner(this);
        if (newMyListEditView.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(newMyListEditView.getContext()), R.layout.view_new_my_list_layout, newMyListEditView, true);
            w7bVarC.getClass();
            newMyListEditView.s = (tbb) w7bVarC;
        }
        tbb tbbVar = newMyListEditView.s;
        if (tbbVar != null) {
            goa.n(new w27(newMyListEditView, 0), tbbVar.r);
        }
        tbb tbbVar2 = newMyListEditView.s;
        RecyclerView recyclerView = tbbVar2 != null ? tbbVar2.q : null;
        Context context3 = newMyListEditView.getContext();
        context3.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context3);
        int i4 = 3;
        if (activityB != null) {
            int i5 = z69.c ? 4 : 3;
            e eVar = newMyListEditView.viewModel;
            if (eVar != null && recyclerView != null) {
                lb0.Y(recyclerView, new c27(eVar, i3));
            }
            if (recyclerView != null) {
                recyclerView.setItemAnimator(null);
            }
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(activityB, i5, 0));
            }
            e eVar2 = newMyListEditView.viewModel;
            if (eVar2 != null && recyclerView != null) {
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter(eVar2.v);
                observableListMultiTypeAdapter2.register(LibraryBookBean.class, (ItemViewDelegate) new y27(newMyListEditView, newMyListEditView.mLifecycleOwner));
                recyclerView.setAdapter(observableListMultiTypeAdapter2);
            }
        }
        NewMyListWatchListEditView newMyListWatchListEditView = ((a14) k()).M;
        newMyListWatchListEditView.setViewModel((e) l());
        newMyListWatchListEditView.setLifecycleOwner(this);
        newMyListWatchListEditView.s(i3);
        try {
            goa.n(new e37(this, i4), ((a14) k()).s.q);
            ((a14) k()).B.setCanIntercept(new ya(this, 19));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getOnBackPressedDispatcher().a(this, (h37) this.q.getValue());
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.n = null;
        MyListBooksEditView myListBooksEditView = ((a14) k()).K;
        myListBooksEditView.getClass();
        myListBooksEditView.r(false);
        ((a14) k()).x.f(this.p);
        ((a14) k()).x.setAdapter(null);
        this.j = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((h37) this.q.getValue()).f(false);
        ((e) l()).g("main_scene", "library_main");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ct6 ct6VarM;
        super.onResume();
        y();
        com.newleaf.app.android.victor.util.b.m();
        if (C(this.k)) {
            eq8.a.c(this.k);
        }
        L();
        ((h37) this.q.getValue()).f(true);
        com.newleaf.app.android.victor.base.mvvm.a aVarL = l();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarL, "main_scene", "library_main", cVar.a, null, true, null, null, 104);
        cVar.s1("library_main");
        if (C(this.k)) {
            MyListBooksEditView myListBooksEditView = ((a14) k()).K;
            myListBooksEditView.getClass();
            if (myListBooksEditView.getVisibility() != 0 && ((ct6VarM = z().m(this.k)) == null || !ct6VarM.e)) {
                z().k(this.k, true);
            }
        }
        if (((e) l()).B) {
            ((e) l()).o(true);
        }
        if (((e) l()).F) {
            ((e) l()).F = false;
            ((e) l()).q(true);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return e.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        Class cls = Boolean.TYPE;
        final int i2 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_MY_LIST_POINT_UPDATE, cls).observe(getViewLifecycleOwner(), new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i3 = i2;
                Object obj4 = null;
                int i4 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i3) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i5 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i5 >= 0 ? i5 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= size) {
                                    i6 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i7);
                                i7++;
                                int i8 = i6 + 1;
                                if (i6 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i6 = i8;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i6);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i9);
                                i9++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i10 = 0;
                                while (i10 < size3) {
                                    T t = observableArrayList2.get(i10);
                                    i10++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i4 < size4) {
                                Object obj5 = observableArrayList.get(i4);
                                i4++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        final int i3 = 2;
        final int i4 = 10;
        z().f2120h.observe(getViewLifecycleOwner(), new va3(10, new c37(this, i3)));
        z().c.observe(getViewLifecycleOwner(), new va3(10, new c35(24)));
        final int i5 = 6;
        z().j.observe(getViewLifecycleOwner(), new va3(10, new c37(this, i5)));
        final int i6 = 7;
        z().f2121i.observe(getViewLifecycleOwner(), new va3(10, new c37(this, i6)));
        final int i7 = 8;
        ((e) l()).q.observe(this, new va3(10, new c37(this, i7)));
        final int i8 = 9;
        ((e) l()).s.observe(this, new va3(10, new c37(this, i8)));
        final int i9 = 5;
        LiveEventBus.get(EventBusConfigKt.EVENT_SELECT_MAIN_TABLE_PAGE).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i10 = i9;
                Object obj4 = null;
                int i11 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i10) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i12 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i12 >= 0 ? i12 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size) {
                                    i13 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i14);
                                i14++;
                                int i15 = i13 + 1;
                                if (i13 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i13 = i15;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i13);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i16);
                                i16++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    T t = observableArrayList2.get(i17);
                                    i17++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i11 < size4) {
                                Object obj5 = observableArrayList.get(i11);
                                i11++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i10 = i5;
                Object obj4 = null;
                int i11 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i10) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i12 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i12 >= 0 ? i12 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size) {
                                    i13 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i14);
                                i14++;
                                int i15 = i13 + 1;
                                if (i13 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i13 = i15;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i13);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i16);
                                i16++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    T t = observableArrayList2.get(i17);
                                    i17++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i11 < size4) {
                                Object obj5 = observableArrayList.get(i11);
                                i11++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i10 = i6;
                Object obj4 = null;
                int i11 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i10) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i12 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i12 >= 0 ? i12 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size) {
                                    i13 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i14);
                                i14++;
                                int i15 = i13 + 1;
                                if (i13 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i13 = i15;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i13);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i16);
                                i16++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    T t = observableArrayList2.get(i17);
                                    i17++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i11 < size4) {
                                Object obj5 = observableArrayList.get(i11);
                                i11++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS, cls).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i10 = i7;
                Object obj4 = null;
                int i11 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i10) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i12 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i12 >= 0 ? i12 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size) {
                                    i13 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i14);
                                i14++;
                                int i15 = i13 + 1;
                                if (i13 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i13 = i15;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i13);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i16);
                                i16++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    T t = observableArrayList2.get(i17);
                                    i17++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i11 < size4) {
                                Object obj5 = observableArrayList.get(i11);
                                i11++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i10 = i8;
                Object obj4 = null;
                int i11 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i10) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i12 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i12 >= 0 ? i12 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size) {
                                    i13 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i14);
                                i14++;
                                int i15 = i13 + 1;
                                if (i13 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i13 = i15;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i13);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i16);
                                i16++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    T t = observableArrayList2.get(i17);
                                    i17++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i11 < size4) {
                                Object obj5 = observableArrayList.get(i11);
                                i11++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_LIBRARY_REFRESH_SYNC_DATA).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i10 = i4;
                Object obj4 = null;
                int i11 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i10) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i12 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i12 >= 0 ? i12 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size) {
                                    i13 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i14);
                                i14++;
                                int i15 = i13 + 1;
                                if (i13 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i13 = i15;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i13);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i16);
                                i16++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    T t = observableArrayList2.get(i17);
                                    i17++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i11 < size4) {
                                Object obj5 = observableArrayList.get(i11);
                                i11++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        final int i10 = 11;
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC, ed9.class).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i11 = i10;
                Object obj4 = null;
                int i12 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i11) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i13 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i13 >= 0 ? i13 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= size) {
                                    i14 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i15);
                                i15++;
                                int i16 = i14 + 1;
                                if (i14 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i14 = i16;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i14);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i17 = 0;
                            while (true) {
                                if (i17 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i17);
                                i17++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i18 = 0;
                                while (i18 < size3) {
                                    T t = observableArrayList2.get(i18);
                                    i18++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i12 < size4) {
                                Object obj5 = observableArrayList.get(i12);
                                i12++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        ((e) l()).g.observe(this, new va3(10, new c37(this, i10)));
        ((e) l()).f2125i.observe(this, new va3(10, new c37(this, 12)));
        ((e) l()).c.observe(this, new va3(10, new c35(25)));
        ((e) l()).j.observe(this, new va3(10, new c37(this, 13)));
        final int i11 = 0;
        ((e) l()).k.observe(this, new va3(10, new c37(this, i11)));
        final int i12 = 1;
        ((e) l()).l.observe(this, new va3(10, new c37(this, i12)));
        final int i13 = 3;
        ((e) l()).m.observe(this, new va3(10, new c37(this, i13)));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i14 = i11;
                Object obj4 = null;
                int i15 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i14) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i16 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i16 >= 0 ? i16 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= size) {
                                    i17 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i18);
                                i18++;
                                int i19 = i17 + 1;
                                if (i17 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i17 = i19;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i17);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i110 = 0;
                            while (true) {
                                if (i110 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i110);
                                i110++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i111 = 0;
                                while (i111 < size3) {
                                    T t = observableArrayList2.get(i111);
                                    i111++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i15 < size4) {
                                Object obj5 = observableArrayList.get(i15);
                                i15++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i14 = i12;
                Object obj4 = null;
                int i15 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i14) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i16 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i16 >= 0 ? i16 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= size) {
                                    i17 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i18);
                                i18++;
                                int i19 = i17 + 1;
                                if (i17 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i17 = i19;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i17);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i110 = 0;
                            while (true) {
                                if (i110 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i110);
                                i110++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i111 = 0;
                                while (i111 < size3) {
                                    T t = observableArrayList2.get(i111);
                                    i111++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i15 < size4) {
                                Object obj5 = observableArrayList.get(i15);
                                i15++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        ((e) l()).r.observe(this, new va3(10, new c37(this, i2)));
        ((e) l()).R.observe(this, new va3(10, new c37(this, i9)));
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE, Integer.TYPE).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i14 = i3;
                Object obj4 = null;
                int i15 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i14) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i16 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i16 >= 0 ? i16 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= size) {
                                    i17 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i18);
                                i18++;
                                int i19 = i17 + 1;
                                if (i17 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i17 = i19;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i17);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i110 = 0;
                            while (true) {
                                if (i110 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i110);
                                i110++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i111 = 0;
                                while (i111 < size3) {
                                    T t = observableArrayList2.get(i111);
                                    i111++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i15 < size4) {
                                Object obj5 = observableArrayList.get(i15);
                                i15++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
        LiveEventBus.get("event_vote_balance_update", cjb.class).observe(this, new jc7(this) { // from class: d37
            public final /* synthetic */ NewMyListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                VoteNextSeasonBean voteNextSeasonBean;
                VoteNextSeasonBean voteNextSeasonBean2;
                FragmentActivity activity;
                Object obj2;
                Object obj3;
                int i14 = i13;
                Object obj4 = null;
                int i15 = 0;
                NewMyListFragment newMyListFragment = this.b;
                switch (i14) {
                    case 0:
                        ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0) {
                            ((e) newMyListFragment.l()).o(true);
                            return;
                        }
                        return;
                    case 1:
                        FragmentActivity activity2 = newMyListFragment.getActivity();
                        if (activity2 != null) {
                            abc.I(activity2);
                        }
                        a.a(androidx.lifecycle.b.a(newMyListFragment), 200L, new e37(newMyListFragment, 1));
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                            voteEntranceView.getClass();
                            if (voteEntranceView.getVisibility() != 0 || (voteNextSeasonBean = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                                return;
                            }
                            int iIntValue = num.intValue() + voteNextSeasonBean.getVote();
                            voteNextSeasonBean.setVote(iIntValue >= 0 ? iIntValue : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean.getVote());
                            return;
                        }
                        return;
                    case 3:
                        cjb cjbVar = (cjb) obj;
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        if (voteEntranceView2.getVisibility() != 0 || (voteNextSeasonBean2 = (VoteNextSeasonBean) ((e) newMyListFragment.l()).R.getValue()) == null) {
                            return;
                        }
                        String str = cjbVar.a;
                        if (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean2.getVote_id(), cjbVar.a)) {
                            int i16 = cjbVar.b;
                            voteNextSeasonBean2.setVote(i16 >= 0 ? i16 : 0);
                            ((a14) newMyListFragment.k()).O.q(voteNextSeasonBean2.getVote());
                            return;
                        }
                        return;
                    case 4:
                        newMyListFragment.L();
                        return;
                    case 5:
                        if (!(newMyListFragment.getActivity() instanceof MyListActivity) || (activity = newMyListFragment.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        return;
                    case 6:
                        newMyListFragment.v(false);
                        c cVarZ = newMyListFragment.z();
                        for (Map.Entry entry : cVarZ.g.entrySet()) {
                            String str2 = (String) entry.getKey();
                            ct6 ct6Var = (ct6) entry.getValue();
                            ct6Var.f2571i++;
                            yt9 yt9Var = ct6Var.j;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            cVarZ.j(ct6Var);
                            yt9 yt9Var2 = ct6Var.l;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            ct6Var.a.clear();
                            ct6Var.b = 1;
                            ct6Var.c = 0;
                            ct6Var.d = false;
                            ct6Var.e = false;
                            ct6Var.f = false;
                            ct6Var.g = false;
                            ct6Var.f2570h = false;
                            cVarZ.f2120h.setValue(str2);
                        }
                        cVarZ.j.setValue("");
                        newMyListFragment.l = false;
                        newMyListFragment.F(newMyListFragment.x(), false);
                        ((e) newMyListFragment.l()).n(true);
                        return;
                    case 7:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 8:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    case 9:
                        String str3 = (String) obj;
                        e eVar = (e) newMyListFragment.l();
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList = eVar.v;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList2 = eVar.t;
                        com.newleaf.app.android.victor.base.multitype.ObservableArrayList observableArrayList3 = eVar.u;
                        if (str3 != null) {
                            CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                            HistoryRepository.INSTANCE.getInstance().delete(str3);
                            int size = observableArrayList3.size();
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= size) {
                                    i17 = -1;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList3.get(i18);
                                i18++;
                                int i19 = i17 + 1;
                                if (i17 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str3)) {
                                    break;
                                } else {
                                    i17 = i19;
                                }
                            }
                            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                            if (libraryBookBean != null) {
                                observableArrayList3.remove(libraryBookBean);
                                if (observableArrayList3.isEmpty()) {
                                    eVar.o(true);
                                } else {
                                    observableArrayList3.notifyChanged(i17);
                                }
                            }
                            int size2 = observableArrayList2.size();
                            int i110 = 0;
                            while (true) {
                                if (i110 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = observableArrayList2.get(i110);
                                i110++;
                                us6 us6Var = (us6) obj3;
                                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str3)) {
                                    break;
                                }
                            }
                            us6 us6Var2 = (us6) obj3;
                            if (us6Var2 != null) {
                                observableArrayList2.remove(us6Var2);
                                ArrayList arrayList = new ArrayList();
                                int size3 = observableArrayList2.size();
                                int i111 = 0;
                                while (i111 < size3) {
                                    T t = observableArrayList2.get(i111);
                                    i111++;
                                    if (t instanceof rs6) {
                                        arrayList.add(t);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    eVar.o(true);
                                }
                            }
                            int size4 = observableArrayList.size();
                            while (i15 < size4) {
                                Object obj5 = observableArrayList.get(i15);
                                i15++;
                                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                                    obj4 = obj5;
                                    break;
                                }
                            }
                            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
                            if (libraryBookBean3 != null) {
                                observableArrayList.remove(libraryBookBean3);
                                return;
                            }
                            return;
                        }
                        return;
                    case 10:
                        if (newMyListFragment.isAdded()) {
                            ((e) newMyListFragment.l()).B = true;
                            return;
                        }
                        return;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        e eVar2 = (e) newMyListFragment.l();
                        ed9Var.getClass();
                        if (eVar2.O == ed9Var) {
                            eVar2.O = null;
                            return;
                        } else {
                            if (!newMyListFragment.isAdded() || newMyListFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                                return;
                            }
                            ((e) newMyListFragment.l()).F = true;
                            return;
                        }
                }
            }
        });
    }

    public final void v(boolean z) {
        ((a14) k()).K.r(z);
        NewMyListEditView newMyListEditView = ((a14) k()).L;
        newMyListEditView.getClass();
        if (newMyListEditView.getVisibility() != 4) {
            ((a14) k()).L.q();
        }
        NewMyListWatchListEditView newMyListWatchListEditView = ((a14) k()).M;
        newMyListWatchListEditView.getClass();
        if (newMyListWatchListEditView.getVisibility() == 4) {
            return;
        }
        ((a14) k()).M.q();
    }

    public final void w(b bVar) {
        ((a14) k()).E.post(new oi5(24, this, bVar));
    }

    public final List x() {
        return cd1.i(new NewMyListTabInfo(StatisticData.ERROR_CODE_NOT_FOUND, getString(R.string.saved), 1), new NewMyListTabInfo("200", getString(R.string.new_my_list_watchlist), 0, 4, null));
    }

    public final void y() {
        bt6 bt6Var = this.n;
        if (bt6Var == null) {
            return;
        }
        ct6 ct6VarM = z().m(bt6Var.a);
        if (Intrinsics.b(ct6VarM != null ? ct6VarM.k : null, bt6Var)) {
            return;
        }
        this.n = null;
        if (bt6Var.c) {
            ((a14) k()).C.s();
        } else {
            ((a14) k()).C.r(true);
        }
    }

    public final c z() {
        return (c) this.g.getValue();
    }
}

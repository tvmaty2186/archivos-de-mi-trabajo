package com.newleaf.app.android.victor.hall.discover.newhall;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.hall.discover.viewmodel.g;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import com.newleaf.app.android.victor.hall.discover.viewmodel.i;
import com.newleaf.app.android.victor.hall.discover.viewmodel.j;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ag4;
import defpackage.ap2;
import defpackage.au2;
import defpackage.av2;
import defpackage.b52;
import defpackage.bg4;
import defpackage.bo2;
import defpackage.bp2;
import defpackage.br2;
import defpackage.cp2;
import defpackage.cr2;
import defpackage.ct2;
import defpackage.dd1;
import defpackage.ds5;
import defpackage.ed9;
import defpackage.ev2;
import defpackage.fb;
import defpackage.ff4;
import defpackage.fo2;
import defpackage.ft2;
import defpackage.gf4;
import defpackage.gg4;
import defpackage.go2;
import defpackage.hf4;
import defpackage.hg4;
import defpackage.if4;
import defpackage.ig4;
import defpackage.it2;
import defpackage.jg4;
import defpackage.jq2;
import defpackage.jr0;
import defpackage.jt2;
import defpackage.ke0;
import defpackage.kg4;
import defpackage.l52;
import defpackage.le0;
import defpackage.lf4;
import defpackage.lg4;
import defpackage.lu2;
import defpackage.mf4;
import defpackage.mg4;
import defpackage.mr6;
import defpackage.mt2;
import defpackage.nf4;
import defpackage.ng4;
import defpackage.o57;
import defpackage.ob;
import defpackage.of4;
import defpackage.opb;
import defpackage.or2;
import defpackage.oz;
import defpackage.pd9;
import defpackage.pf4;
import defpackage.pt2;
import defpackage.qf4;
import defpackage.qq2;
import defpackage.qs2;
import defpackage.qs7;
import defpackage.qt2;
import defpackage.rg4;
import defpackage.rs2;
import defpackage.rv;
import defpackage.sf4;
import defpackage.sg4;
import defpackage.t76;
import defpackage.td9;
import defpackage.tg4;
import defpackage.tt2;
import defpackage.u11;
import defpackage.u36;
import defpackage.uq2;
import defpackage.us2;
import defpackage.ut2;
import defpackage.vd4;
import defpackage.vq2;
import defpackage.vt2;
import defpackage.wd4;
import defpackage.wp2;
import defpackage.wq2;
import defpackage.ws2;
import defpackage.wt9;
import defpackage.xd4;
import defpackage.xxa;
import defpackage.xz3;
import defpackage.yf4;
import defpackage.yq2;
import defpackage.yt9;
import defpackage.yu2;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zk;
import defpackage.zq2;
import defpackage.zq8;
import defpackage.zs2;
import defpackage.zt2;
import defpackage.zu2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverContentFragment;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Lxz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/c;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverContentFragment extends BaseDiscoverFragment<xz3, com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c> {
    public TryCrashStaggeredGridLayoutManager j;
    public yt9 k;
    public LoadFailView n;
    public boolean o;
    public int p;
    public boolean q;
    public float r;
    public final Lazy l = kotlin.a.b(new cp2(this, 0));
    public final Lazy m = kotlin.a.b(new b52(15));
    public final LinkedHashMap s = new LinkedHashMap();
    public final LinkedHashMap t = new LinkedHashMap();

    public static void O(DiscoverContentFragment discoverContentFragment, int i2, Object obj, int i3) {
        int iA;
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            obj = null;
        }
        if (i2 == 0) {
            Fragment parentFragment = discoverContentFragment.getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            i2 = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
        }
        if (obj == null) {
            obj = CollectionsKt.R(0, ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) discoverContentFragment.l()).f2035i);
        }
        if (obj != null) {
            boolean z = obj instanceof mf4;
            if (z) {
                iA = 0;
            } else if ((obj instanceof nf4) || (obj instanceof of4)) {
                if (discoverContentFragment.B() && discoverContentFragment.C()) {
                    iA = z69.a(144.0f);
                } else if (!discoverContentFragment.B() || discoverContentFragment.C()) {
                    iA = (discoverContentFragment.B() || !discoverContentFragment.C()) ? z69.a(68.0f) : z69.a(100.0f);
                } else {
                    iA = z69.a(100.0f);
                }
            } else if (!(obj instanceof le0) && !(obj instanceof ke0) && !(obj instanceof ag4)) {
                iA = z69.a(103.0f);
            } else if (discoverContentFragment.B() && discoverContentFragment.C()) {
                iA = z69.a(144.0f);
            } else if (!discoverContentFragment.B() || discoverContentFragment.C()) {
                iA = (discoverContentFragment.B() || !discoverContentFragment.C()) ? z69.a(68.0f) : z69.a(100.0f);
            } else {
                iA = z69.a(100.0f);
            }
            int i4 = iA + i2;
            SmartRefreshLayout smartRefreshLayout = ((xz3) discoverContentFragment.k()).t;
            smartRefreshLayout.getClass();
            ViewGroup.LayoutParams layoutParams = smartRefreshLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) == i4) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = ((xz3) discoverContentFragment.k()).t.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                if (z) {
                    layoutParams3.removeRule(3);
                } else {
                    layoutParams3.addRule(3, ((xz3) discoverContentFragment.k()).u.getId());
                }
                layoutParams3.setMargins(0, i4, 0, 0);
                ((xz3) discoverContentFragment.k()).t.setLayoutParams(layoutParams3);
            }
            if (z) {
                View view = ((xz3) discoverContentFragment.k()).v;
                view.getClass();
                view.setVisibility(8);
                return;
            }
            View view2 = ((xz3) discoverContentFragment.k()).v;
            view2.getClass();
            if (view2.getVisibility() == 0) {
                return;
            }
            View view3 = ((xz3) discoverContentFragment.k()).v;
            view3.getClass();
            view3.setVisibility(0);
            ((xz3) discoverContentFragment.k()).v.setBackground((lg4) discoverContentFragment.m.getValue());
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        if (isAdded() && q()) {
            int iComputeVerticalScrollOffset = ((xz3) k()).s.computeVerticalScrollOffset();
            View view = ((xz3) k()).x;
            if (iComputeVerticalScrollOffset > 0) {
                f = 1.0f;
            }
            view.setAlpha(f);
            View view2 = ((xz3) k()).w;
            view2.getClass();
            jr0.E(view2, 0, i2, 0, 0);
            O(this, i2, null, 2);
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = this.j;
        Direction direction = null;
        if (tryCrashStaggeredGridLayoutManager != null) {
            if (tryCrashStaggeredGridLayoutManager.getChildCount() == 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).G = null;
            } else {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).G = new DiscoverContentFragment$setNeedScrollCallbackFunction$1(this, tryCrashStaggeredGridLayoutManager, null);
            }
        }
        this.f2020i = true;
        e eVarX2 = x();
        if (eVarX2 != null && (mr6Var2 = eVarX2.w) != null) {
            direction = (Direction) mr6Var2.getValue();
        }
        Direction direction2 = Direction.UP;
        if (direction != direction2 && (eVarX = x()) != null && (mr6Var = eVarX.w) != null) {
            mr6Var.postValue(direction2);
        }
        ((xz3) k()).r.e();
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
        ((xz3) k()).s.stopScroll();
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = this.j;
        if (tryCrashStaggeredGridLayoutManager != null) {
            tryCrashStaggeredGridLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        H();
    }

    public final void H() {
        float height;
        int iComputeVerticalScrollOffset = ((xz3) k()).s.computeVerticalScrollOffset();
        if (iComputeVerticalScrollOffset > 0) {
            height = (float) ((((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((xz3) k()).x.getHeight()));
            if (height > 1.0f) {
                height = 1.0f;
            }
        } else {
            height = 0.0f;
        }
        Q(height);
        if (((xz3) k()).x.getAlpha() != 1.0f && B()) {
            ((xz3) k()).x.setAlpha(1.0f);
        }
        View view = ((xz3) k()).v;
        view.getClass();
        if (view.getVisibility() == 0) {
            if (iComputeVerticalScrollOffset < 0) {
                iComputeVerticalScrollOffset = 0;
            }
            float f = -iComputeVerticalScrollOffset;
            if (this.q && this.r == f) {
                return;
            }
            ((xz3) k()).v.setTranslationY(f);
            this.r = f;
            this.q = true;
        }
    }

    public final void I(String str, boolean z) {
        if (str != null) {
            int i2 = 0;
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
            if (listSplit$default != null) {
                List list = listSplit$default;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.x0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    this.s.put((String) obj2, Boolean.valueOf(z));
                }
            }
        }
    }

    public final LoadFailView J() {
        LoadFailView loadFailView = this.n;
        if (loadFailView != null) {
            return loadFailView;
        }
        try {
            try {
                ViewStub viewStub = (ViewStub) ((xz3) k()).q.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                LoadFailView loadFailView2 = viewInflate instanceof LoadFailView ? (LoadFailView) viewInflate : null;
                this.n = loadFailView2;
                if (loadFailView2 != null) {
                    loadFailView2.setDark(true);
                    loadFailView2.setEmptyErrorMsg(getString(R.string.common_no_data));
                    loadFailView2.g(getViewLifecycleOwner().getLifecycle());
                    loadFailView2.setOnClickRefresh(new cp2(this, 1));
                }
            } catch (Exception e) {
                yz0.n(e, "ensureLoadFailView failed completely: ", "DiscoverContentFragment");
            }
        } catch (Exception unused) {
            this.n = (LoadFailView) ((xz3) k()).d.findViewById(R.id.load_fail_view);
        }
        return this.n;
    }

    public final void K(RefreshScene refreshScene) {
        com.newleaf.app.android.victor.hall.discover.viewmodel.c.A.clear();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c cVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l();
        int i2 = com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c.Z;
        cVar.z(refreshScene, true);
    }

    public final int L() {
        Object objW = CollectionsKt.W(((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).f2035i);
        return ((objW instanceof gf4) || (objW instanceof vd4) || (objW instanceof ff4)) ? hf4.e() : hf4.g();
    }

    public final void M() {
        try {
            TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = this.j;
            if (tryCrashStaggeredGridLayoutManager != null) {
                Integer numY = oz.y(tryCrashStaggeredGridLayoutManager.s());
                int iIntValue = numY != null ? numY.intValue() : 0;
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                View viewFindViewByPosition = tryCrashStaggeredGridLayoutManager.findViewByPosition(iIntValue);
                if (viewFindViewByPosition != null) {
                    ref$IntRef.element = viewFindViewByPosition.getTop();
                }
                int iL = L();
                if (tryCrashStaggeredGridLayoutManager.a != iL) {
                    tryCrashStaggeredGridLayoutManager.L(iL);
                }
                q adapter = ((xz3) k()).s.getAdapter();
                ((xz3) k()).s.getRecycledViewPool().a();
                ((xz3) k()).s.setAdapter(null);
                ((xz3) k()).s.setAdapter(adapter);
                if (iIntValue > 0 || ref$IntRef.element != 0) {
                    ((xz3) k()).s.post(new u11(tryCrashStaggeredGridLayoutManager, iIntValue, ref$IntRef, 5));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void P() {
        float height;
        if (isAdded() && q()) {
            View view = ((xz3) k()).w;
            ViewGroup.LayoutParams layoutParams = ((xz3) k()).w.getLayoutParams();
            layoutParams.height = A();
            view.setLayoutParams(layoutParams);
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            int iA = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
            View view2 = ((xz3) k()).w;
            view2.getClass();
            jr0.E(view2, 0, iA, 0, 0);
            int iComputeVerticalScrollOffset = ((xz3) k()).s.computeVerticalScrollOffset();
            if (iComputeVerticalScrollOffset > 0) {
                height = (float) ((((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((xz3) k()).x.getHeight()));
                if (height > 1.0f) {
                    height = 1.0f;
                }
            } else {
                height = 0.0f;
            }
            Q(height);
        }
    }

    public final void Q(float f) {
        int iArgb = Color.argb((int) (255.0f * f), 0, 0, 0);
        if (this.o && this.p == iArgb) {
            return;
        }
        ((xz3) k()).x.setBackgroundColor(iArgb);
        this.p = iArgb;
        this.o = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_content_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        try {
            ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).E.observe(getViewLifecycleOwner(), new ap2(this, 12));
            ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).D.observe(this, new fb(22, new bp2(this, 7)));
            ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).D(x(), y(), getArguments());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        rv.Y(this, new bp2(this, 5));
        Context context = getContext();
        int i2 = 6;
        int i3 = 0;
        if (context != null) {
            ((xz3) k()).t.D(new RefreshFooterView(context, null));
            ((xz3) k()).t.B = false;
            ((xz3) k()).t.A(true);
            ((xz3) k()).t.L = false;
            ((xz3) k()).t.K = true;
            SmartRefreshLayout smartRefreshLayout = ((xz3) k()).t;
            opb opbVar = new opb(this, 19);
            smartRefreshLayout.c0 = opbVar;
            zq8 zq8Var = smartRefreshLayout.v0;
            if (zq8Var != null) {
                zq8Var.f4759i.b = opbVar;
            }
            ((xz3) k()).t.C(new l52(this, i2));
        }
        ((xz3) k()).r.setOnListenerScrollDirection(new bp2(this, i2));
        ((xz3) k()).r.setVictorRefresh(new wt9(this, 18));
        int iL = L();
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        l lVar = xxa.a;
        boolean z = lVar.V() && ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).t();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).f2035i);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new wq2(viewLifecycleOwner, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(bg4.class, (ItemViewDelegate) new qs2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        if (z) {
            observableListMultiTypeAdapter.register(wd4.class, (ItemViewDelegate) new fo2(0, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        } else {
            observableListMultiTypeAdapter.register(wd4.class, (ItemViewDelegate) new yu2(viewLifecycleOwner, 1, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false));
        }
        observableListMultiTypeAdapter.register(sf4.class, (ItemViewDelegate) new yu2(viewLifecycleOwner, 2, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false));
        observableListMultiTypeAdapter.register(if4.class, (ItemViewDelegate) new yu2(viewLifecycleOwner, 4, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false));
        observableListMultiTypeAdapter.register(mg4.class, (ItemViewDelegate) new yu2(viewLifecycleOwner, 5, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false));
        observableListMultiTypeAdapter.register(pf4.class, (ItemViewDelegate) new yu2(viewLifecycleOwner, 9, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), z));
        observableListMultiTypeAdapter.register(ng4.class, (ItemViewDelegate) new lu2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(ag4.class, (ItemViewDelegate) new jq2(viewLifecycleOwner, R.layout.item_hall_shelf_name_layout, 2));
        com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l();
        w childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        observableListMultiTypeAdapter.register(ig4.class, (ItemViewDelegate) new au2(viewLifecycleOwner, cVar, childFragmentManager, z));
        observableListMultiTypeAdapter.register(mf4.class, (ItemViewDelegate) new qq2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(nf4.class, (ItemViewDelegate) new uq2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(of4.class, (ItemViewDelegate) new vq2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(vd4.class, (ItemViewDelegate) new bo2(viewLifecycleOwner, R.layout.item_discover_base_grid_item_layout, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false));
        observableListMultiTypeAdapter.register(xd4.class, (ItemViewDelegate) new go2(viewLifecycleOwner, R.layout.item_discover_best_item_layout, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false));
        observableListMultiTypeAdapter.register(gf4.class, (ItemViewDelegate) new com.newleaf.app.android.victor.hall.discover.viewmodel.b(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), z));
        observableListMultiTypeAdapter.register(qf4.class, (ItemViewDelegate) new or2(0, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(ff4.class, (ItemViewDelegate) new wp2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(lf4.class, (ItemViewDelegate) new jq2(viewLifecycleOwner, R.layout.item_discover_load_fail_layout, i3));
        observableListMultiTypeAdapter.register(sg4.class, (ItemViewDelegate) new av2(viewLifecycleOwner, R.layout.item_discover_vip_entry_layout));
        observableListMultiTypeAdapter.register(tg4.class, (ItemViewDelegate) new ev2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        if (z) {
            observableListMultiTypeAdapter.register(d.class, (ItemViewDelegate) new com.newleaf.app.android.victor.hall.discover.d(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(hg4.class, (ItemViewDelegate) new mt2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(com.newleaf.app.android.victor.hall.discover.viewmodel.e.class, (ItemViewDelegate) new us2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(gg4.class, (ItemViewDelegate) new jt2(1, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(g.class, (ItemViewDelegate) new or2(1, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(f.class, (ItemViewDelegate) new zs2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(h.class, (ItemViewDelegate) new ft2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            w childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            observableListMultiTypeAdapter.register(jg4.class, (ItemViewDelegate) new ut2(viewLifecycleOwner, childFragmentManager2));
            observableListMultiTypeAdapter.register(kg4.class, (ItemViewDelegate) new fo2(2, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        } else {
            observableListMultiTypeAdapter.register(d.class, (ItemViewDelegate) new zt2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(hg4.class, (ItemViewDelegate) new pt2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(com.newleaf.app.android.victor.hall.discover.viewmodel.e.class, (ItemViewDelegate) new ws2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(gg4.class, (ItemViewDelegate) new jt2(0, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(g.class, (ItemViewDelegate) new or2(2, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(f.class, (ItemViewDelegate) new ct2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            observableListMultiTypeAdapter.register(h.class, (ItemViewDelegate) new it2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
            w childFragmentManager3 = getChildFragmentManager();
            childFragmentManager3.getClass();
            observableListMultiTypeAdapter.register(jg4.class, (ItemViewDelegate) new vt2(viewLifecycleOwner, childFragmentManager3));
            observableListMultiTypeAdapter.register(kg4.class, (ItemViewDelegate) new fo2(3, viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        }
        observableListMultiTypeAdapter.register(rg4.class, (ItemViewDelegate) new zu2(viewLifecycleOwner, 4, R.layout.view_vip_discount_des_layout));
        observableListMultiTypeAdapter.register(pd9.class, (ItemViewDelegate) new td9(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(cr2.class, (ItemViewDelegate) new br2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(zq2.class, (ItemViewDelegate) new yq2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(j.class, (ItemViewDelegate) new tt2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(i.class, (ItemViewDelegate) new qt2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = new TryCrashStaggeredGridLayoutManager(iL);
        ((xz3) k()).s.setLayoutManager(tryCrashStaggeredGridLayoutManager);
        this.j = tryCrashStaggeredGridLayoutManager;
        ((xz3) k()).s.setItemAnimator(null);
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((xz3) k()).s;
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager2 = this.j;
        tryCrashStaggeredGridLayoutManager2.getClass();
        recyclerViewAtViewPager2.addItemDecoration(new rs2(tryCrashStaggeredGridLayoutManager2, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), z, lVar.h0(), 4));
        ((xz3) k()).s.addOnAttachStateChangeListener(new zk(this, 4));
        ((xz3) k()).s.setAdapter(observableListMultiTypeAdapter);
        ((xz3) k()).s.addOnScrollListener(new ob(this, 9));
        WeakReference weakReference = u36.a;
        ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        RecyclerViewAtViewPager2 recyclerViewAtViewPager3 = ((xz3) k()).s;
        recyclerViewAtViewPager3.getClass();
        u36.c(viewLifecycleOwner2, recyclerViewAtViewPager3);
        P();
        O(this, 0, null, 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        q adapter = ((xz3) k()).s.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.o = false;
        this.q = false;
        this.s.clear();
        this.t.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        yf4.a.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        H();
        LinkedHashMap linkedHashMap = this.s;
        int i2 = 0;
        if (!linkedHashMap.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            String strU = CollectionsKt.U(linkedHashMap2.keySet(), ",", null, null, null, 62);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (!((Boolean) entry2.getValue()).booleanValue()) {
                    linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                }
            }
            String strU2 = CollectionsKt.U(linkedHashMap3.keySet(), ",", null, null, null, 62);
            linkedHashMap.clear();
            if (strU.length() > 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).G(strU, true);
            }
            if (strU2.length() > 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).G(strU2, false);
            }
        }
        LinkedHashMap linkedHashMap4 = this.t;
        if (!linkedHashMap4.isEmpty()) {
            Collection collectionValues = linkedHashMap4.values();
            collectionValues.getClass();
            List listQ0 = CollectionsKt.q0(collectionValues);
            linkedHashMap4.clear();
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c cVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l();
            listQ0.getClass();
            List list = listQ0;
            int iB = t76.b(dd1.o(list, 10));
            if (iB < 16) {
                iB = 16;
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap(iB);
            for (Object obj : list) {
                linkedHashMap5.put(((PlayListCollectItem) obj).getPlayListId(), obj);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ObservableArrayList observableArrayList = cVar.f2035i;
            int size = observableArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                T t = observableArrayList.get(i3);
                i3++;
                zq2 zq2Var = t instanceof zq2 ? (zq2) t : null;
                if (zq2Var != null) {
                    ArrayList arrayListE = zq2Var.e();
                    int size2 = arrayListE.size();
                    int i4 = i2;
                    while (i4 < size2) {
                        Object obj2 = arrayListE.get(i4);
                        i4++;
                        SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) obj2;
                        PlayListCollectItem playListCollectItem = (PlayListCollectItem) linkedHashMap5.get(seriesCombineInfo.getId());
                        if (playListCollectItem != null) {
                            long collectCount = playListCollectItem.getCollectCount();
                            if (collectCount < 0) {
                                collectCount = 0;
                            }
                            if (seriesCombineInfo.isCollect() != playListCollectItem.isCollect() || seriesCombineInfo.getCollectCount() != collectCount) {
                                seriesCombineInfo.setCollect(playListCollectItem.isCollect());
                                seriesCombineInfo.setCollectCount(collectCount);
                                String id = seriesCombineInfo.getId();
                                if (id != null) {
                                    linkedHashSet.add(id);
                                }
                            }
                        }
                    }
                }
                i2 = 0;
            }
            if (!linkedHashSet.isEmpty()) {
                cVar.Y.setValue(linkedHashSet);
            }
        }
        if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).H) {
            K(RefreshScene.EXIT_PLAYER);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (q()) {
            ((xz3) k()).r.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new ap2(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        int i2 = 8;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).F.observe(this, new fb(22, new bp2(this, i2)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).b.observe(this, new fb(22, new bp2(this, 0)));
        int i3 = 2;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).r.observe(this, new fb(22, new a(this, i3)));
        int i4 = 1;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).t.observe(getViewLifecycleOwner(), new fb(22, new bp2(this, i4)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).L.observe(this, new fb(22, new bp2(this, i3)));
        int i5 = 3;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).M.observe(this, new fb(22, new bp2(this, i5)));
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC, ed9.class).observe(this, new ap2(this, 9));
        int i6 = 4;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) l()).Y.observe(getViewLifecycleOwner(), new fb(22, new bp2(this, i6)));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new ap2(this, 10));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new ap2(this, 11));
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_DELETE, String.class).observe(this, new ap2(this, 13));
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED, String.class).observe(this, new ap2(this, i4));
        LiveEventBus.get("book_offline", String.class).observe(this, new b(this, i4));
        LiveEventBus.get(EventBusConfigKt.EVENT_NOTICE_COMPENSATE_VIP).observe(this, new ap2(this, i3));
        LiveEventBus.get(EventBusConfigKt.EVENT_REMOVE_VIP_ENTRY).observe(this, new ap2(this, i5));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new ap2(this, i6));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_ENTRY_REQUEST_SUCCESS).observe(this, new ap2(this, 5));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_ENTRY_STATUS_CHANGE).observe(this, new ap2(this, 6));
        Class cls = Boolean.TYPE;
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS, cls).observe(this, new ap2(this, 7));
        LiveEventBus.get(EventBusConfigKt.EVENT_HISTORY_PRIVACY_SWITCH_CHANGE, cls).observe(this, new ap2(this, i2));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return ((xz3) k()).y;
    }
}

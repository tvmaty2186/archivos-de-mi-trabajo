package com.newleaf.app.android.victor.hall.discover.newhall;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterStickyViewV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterViewV2;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.asa;
import defpackage.b52;
import defpackage.ce1;
import defpackage.dd1;
import defpackage.fb;
import defpackage.ip2;
import defpackage.ji1;
import defpackage.jo2;
import defpackage.jr0;
import defpackage.jx1;
import defpackage.kg;
import defpackage.mr6;
import defpackage.oo2;
import defpackage.oz;
import defpackage.oz6;
import defpackage.po2;
import defpackage.qo2;
import defpackage.qs7;
import defpackage.rea;
import defpackage.rv;
import defpackage.so2;
import defpackage.uz3;
import defpackage.wo2;
import defpackage.wz3;
import defpackage.xo2;
import defpackage.ya;
import defpackage.yf4;
import defpackage.yt9;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverCategoryFragmentV2;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Lwz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/b;", "Ljo2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverCategoryFragmentV2 extends BaseDiscoverFragment<wz3, com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b> implements jo2 {
    public GridLayoutManager j;
    public yt9 k;
    public boolean m;
    public int n;
    public boolean o;
    public float p;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public final Lazy l = kotlin.a.b(new b52(14));
    public final LinkedHashMap q = new LinkedHashMap();
    public final int[] w = new int[2];
    public final int[] x = new int[2];
    public final int[] y = new int[2];

    public static /* synthetic */ void Q(DiscoverCategoryFragmentV2 discoverCategoryFragmentV2, RefreshScene refreshScene, int i2) {
        if ((i2 & 1) != 0) {
            refreshScene = RefreshScene.OTHER;
        }
        discoverCategoryFragmentV2.P(refreshScene, (i2 & 2) == 0);
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        if (isAdded() && q()) {
            View view = ((wz3) k()).D;
            view.getClass();
            jr0.E(view, 0, i2, 0, 0);
            Z(i2);
            ((wz3) k()).r.post(new qo2(this, 0));
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        T();
        this.f2020i = true;
        e eVarX2 = x();
        Direction direction = (eVarX2 == null || (mr6Var2 = eVarX2.w) == null) ? null : (Direction) mr6Var2.getValue();
        Direction direction2 = Direction.UP;
        if (direction != direction2 && (eVarX = x()) != null && (mr6Var = eVarX.w) != null) {
            mr6Var.postValue(direction2);
        }
        ((wz3) k()).y.e();
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
        O().x().stopScroll();
        GridLayoutManager gridLayoutManager = this.j;
        if (gridLayoutManager != null) {
            gridLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        ((wz3) k()).x.scrollTo(0, 0);
        K();
    }

    public final void H(List list, int i2, RequestScene requestScene) {
        wo2 wo2Var;
        Object next;
        ArrayList<FilterTagInfo> list2;
        boolean z;
        list.getClass();
        requestScene.getClass();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l();
        f fVar = bVar.f2034h;
        if (fVar == null) {
            wo2Var = null;
        } else {
            ArrayList arrayList = fVar.m;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) obj;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    DiscoverCategoryInfo discoverCategoryInfo2 = (DiscoverCategoryInfo) next;
                    if (discoverCategoryInfo2.getCategoryType() == discoverCategoryInfo.getCategoryType() && discoverCategoryInfo2.getSortNum() == discoverCategoryInfo.getSortNum()) {
                        break;
                    }
                }
                DiscoverCategoryInfo discoverCategoryInfo3 = (DiscoverCategoryInfo) next;
                if (discoverCategoryInfo3 != null && (list2 = discoverCategoryInfo.getList()) != null) {
                    int size2 = list2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        FilterTagInfo filterTagInfo = list2.get(i4);
                        i4++;
                        FilterTagInfo filterTagInfo2 = filterTagInfo;
                        ArrayList<FilterTagInfo> list3 = discoverCategoryInfo3.getList();
                        if (list3 != null && !list3.isEmpty()) {
                            int size3 = list3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size3) {
                                    z = false;
                                    break;
                                    break;
                                }
                                FilterTagInfo filterTagInfo3 = list3.get(i5);
                                i5++;
                                FilterTagInfo filterTagInfo4 = filterTagInfo3;
                                if (filterTagInfo4.isSelect()) {
                                    if (filterTagInfo2.isAll() ? filterTagInfo4.isAll() : Intrinsics.b(filterTagInfo4.getId(), filterTagInfo2.getId())) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                        } else {
                            z = false;
                            break;
                        }
                        filterTagInfo2.setSelect(z);
                    }
                }
            }
            fVar.p = i2;
            ArrayList arrayListN = fVar.n();
            int size4 = arrayListN.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj2 = arrayListN.get(i6);
                i6++;
                BookSortInfo bookSortInfo = (BookSortInfo) obj2;
                bookSortInfo.setSelect(bookSortInfo.getType() == i2);
            }
            fVar.o = new ArrayList(arrayList);
            bVar.z(arrayList);
            wo2Var = new wo2(fVar.o, i2, requestScene);
        }
        if (wo2Var == null) {
            return;
        }
        int i7 = wo2Var.b;
        List list4 = wo2Var.a;
        J();
        F();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar2 = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l();
        list4.getClass();
        if (bVar2.Q.get(new xo2(bVar2.J, i7, com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.A(list4))) != null) {
            M();
        } else {
            U();
        }
        S(list4, i7, wo2Var.c);
    }

    public final void I() {
        f fVarY;
        if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).E.getValue() == null && (fVarY = y()) != null) {
            if (!fVarY.m.isEmpty() || ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).J > 0) {
                fVarY.k(((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).J, new oo2(this, 4), new oo2(this, 5));
            }
        }
    }

    public final void J() {
        if (this.r) {
            this.r = false;
            ((wz3) k()).t.animate().cancel();
            ((wz3) k()).t.setAlpha(1.0f);
            ((wz3) k()).t.setTranslationY(0.0f);
            FrameLayout frameLayout = ((wz3) k()).u;
            frameLayout.getClass();
            frameLayout.setVisibility(8);
            ViewParent parent = ((wz3) k()).t.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(((wz3) k()).t);
            }
            ((wz3) k()).v.addView(((wz3) k()).t);
            ((wz3) k()).t.setFloatingMode(false);
            FrameLayout frameLayout2 = ((wz3) k()).v;
            ViewGroup.LayoutParams layoutParams = ((wz3) k()).v.getLayoutParams();
            layoutParams.height = -2;
            frameLayout2.setLayoutParams(layoutParams);
            X();
        }
    }

    public final void K() {
        float height;
        int iComputeVerticalScrollOffset = O().x().computeVerticalScrollOffset() + ((wz3) k()).x.getScrollY();
        if (iComputeVerticalScrollOffset > 0) {
            height = (float) ((((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((wz3) k()).E.getHeight()));
            if (height > 1.0f) {
                height = 1.0f;
            }
        } else {
            height = 0.0f;
        }
        int iE = ce1.e(ji1.g(R.color.rs_fills_backgrounds_bg_1), (int) (255.0f * height));
        if (!this.m || this.n != iE) {
            ((wz3) k()).E.setBackgroundColor(iE);
            this.n = iE;
            this.m = true;
        }
        if (((wz3) k()).E.getAlpha() != 1.0f && B()) {
            ((wz3) k()).E.setAlpha(1.0f);
        }
        if (iComputeVerticalScrollOffset < 0) {
            iComputeVerticalScrollOffset = 0;
        }
        float f = -iComputeVerticalScrollOffset;
        if (this.o && this.p == f) {
            return;
        }
        ((wz3) k()).C.setTranslationY(f);
        this.p = f;
        this.o = true;
    }

    public final void L(String str, boolean z) {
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
                    this.q.put((String) obj2, Boolean.valueOf(z));
                }
            }
        }
    }

    public final void M() {
        SmartRefreshLayout smartRefreshLayout = ((uz3) O().k()).s;
        smartRefreshLayout.getClass();
        smartRefreshLayout.o();
        smartRefreshLayout.B = false;
    }

    public final DiscoverCategoryBookListFragmentV2 O() {
        Fragment fragmentC = getChildFragmentManager().C(R.id.book_list_fragment);
        fragmentC.getClass();
        return (DiscoverCategoryBookListFragmentV2) fragmentC;
    }

    public final void P(RefreshScene refreshScene, boolean z) {
        M();
        com.newleaf.app.android.victor.hall.discover.viewmodel.c.A.clear();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l();
        HallSecondChannelDetail hallSecondChannelDetail = bVar.o;
        if ((hallSecondChannelDetail == null || !hallSecondChannelDetail.getIsFilterResultPage()) && (!bVar.N || z)) {
            bVar.C(refreshScene, true);
        } else {
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.H(bVar, refreshScene, null, 5);
        }
    }

    public final void R() {
        if (!this.t) {
            this.u = true;
            return;
        }
        this.u = false;
        V();
        M();
        O().w().i();
        rea.g(R.string.network_exception_des);
    }

    public final void S(List list, int i2, RequestScene requestScene) {
        if (requestScene != RequestScene.REQUEST_FILTER && i2 == ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).K) {
            return;
        }
        T();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l();
        ArrayList arrayList = bVar.M;
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        bVar.N = true;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            FilterTagInfo filterTagInfo = null;
            if (!it.hasNext()) {
                arrayList.clear();
                arrayList.addAll(arrayList2);
                bVar.K = i2;
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.H(bVar, null, requestScene, 3);
                return;
            }
            Object next = it.next();
            ArrayList<FilterTagInfo> list2 = ((DiscoverCategoryInfo) next).getList();
            if (list2 != null) {
                int size = list2.size();
                int i3 = 0;
                while (i3 < size) {
                    FilterTagInfo filterTagInfo2 = list2.get(i3);
                    i3++;
                    if (filterTagInfo2.isSelect()) {
                        filterTagInfo = filterTagInfo2;
                        break;
                    }
                }
                filterTagInfo = filterTagInfo;
            }
            if (filterTagInfo != null) {
                arrayList2.add(next);
            }
        }
    }

    public final void T() {
        GridLayoutManager gridLayoutManager = this.j;
        if (gridLayoutManager != null) {
            if (gridLayoutManager.getChildCount() == 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).G = null;
            } else {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).G = new DiscoverCategoryFragmentV2$setNeedScrollCallbackFunction$1(this, gridLayoutManager, null);
            }
        }
    }

    public final void U() {
        SmartRefreshLayout smartRefreshLayout = ((uz3) O().k()).s;
        smartRefreshLayout.getClass();
        smartRefreshLayout.B = true;
        smartRefreshLayout.n();
    }

    public final void V() {
        this.s = true;
        if (this.t) {
            O().x().setVisibility(0);
            if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).f2035i.isEmpty()) {
                return;
            }
            O().w().f();
        }
    }

    public final void W(int i2) {
        if (i2 <= 0 || ((wz3) k()).q.getLayoutParams().height == i2) {
            return;
        }
        FragmentContainerView fragmentContainerView = ((wz3) k()).q;
        ViewGroup.LayoutParams layoutParams = ((wz3) k()).q.getLayoutParams();
        layoutParams.height = i2;
        fragmentContainerView.setLayoutParams(layoutParams);
    }

    public final void X() {
        if (((wz3) k()).t.getHeight() <= 0 || this.r) {
            return;
        }
        DiscoverCategoryFilterViewV2 discoverCategoryFilterViewV2 = ((wz3) k()).t;
        int[] iArr = this.w;
        discoverCategoryFilterViewV2.getLocationOnScreen(iArr);
        FrameLayout frameLayout = ((wz3) k()).r;
        int[] iArr2 = this.x;
        frameLayout.getLocationOnScreen(iArr2);
        boolean z = ((wz3) k()).t.getHeight() + iArr[1] <= iArr2[1] + 1;
        DiscoverCategoryFilterStickyViewV2 discoverCategoryFilterStickyViewV2 = ((wz3) k()).s;
        discoverCategoryFilterStickyViewV2.getClass();
        discoverCategoryFilterStickyViewV2.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public final void Y() {
        FrameLayout frameLayoutH;
        FrameLayout frameLayout = ((wz3) k()).r;
        int[] iArr = this.x;
        frameLayout.getLocationOnScreen(iArr);
        DiscoverFirstChannelFragment discoverFirstChannelFragmentW = w();
        Integer numValueOf = null;
        ConstraintLayout constraintLayoutM = discoverFirstChannelFragmentW != null ? discoverFirstChannelFragmentW.M() : null;
        DiscoverSecondChannelFragment discoverSecondChannelFragmentZ = z();
        if (discoverSecondChannelFragmentZ != null) {
            frameLayoutH = discoverSecondChannelFragmentZ.H();
            if (!frameLayoutH.isShown() || frameLayoutH.getHeight() <= 0) {
                frameLayoutH = null;
            }
        } else {
            frameLayoutH = null;
        }
        Iterator it = oz.v(new View[]{constraintLayoutM, frameLayoutH}).iterator();
        if (it.hasNext()) {
            View view = (View) it.next();
            int[] iArr2 = this.y;
            view.getLocationOnScreen(iArr2);
            numValueOf = Integer.valueOf(view.getHeight() + iArr2[1]);
            while (it.hasNext()) {
                View view2 = (View) it.next();
                view2.getLocationOnScreen(iArr2);
                Integer numValueOf2 = Integer.valueOf(view2.getHeight() + iArr2[1]);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        }
        this.v = (numValueOf != null ? numValueOf.intValue() : iArr[1]) - iArr[1];
        ((wz3) k()).s.setTranslationY(this.v);
        ((wz3) k()).u.setTranslationY(this.v);
        X();
    }

    public final void Z(int i2) {
        int iA;
        if (i2 == 0) {
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            i2 = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
        }
        if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).D()) {
            iA = B() ? z69.a(100.0f) : z69.a(68.0f);
        } else if (B() && C()) {
            iA = z69.a(135.0f);
        } else if (B() && !C()) {
            iA = z69.a(100.0f);
        } else if (B() || !C()) {
            iA = z69.a(68.0f);
        } else {
            iA = ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).D() ? z69.a(97.0f) : z69.a(100.0f);
        }
        if (iA > 0) {
            iA += i2;
        }
        FrameLayout frameLayout = ((wz3) k()).r;
        frameLayout.getClass();
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) == iA) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = ((wz3) k()).r.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.addRule(3, ((wz3) k()).z.getId());
            layoutParams3.setMargins(0, iA, 0, 0);
            ((wz3) k()).r.setLayoutParams(layoutParams3);
        }
    }

    public final void a0() {
        int iA;
        if (isAdded() && q()) {
            View view = ((wz3) k()).D;
            ViewGroup.LayoutParams layoutParams = ((wz3) k()).D.getLayoutParams();
            if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).D()) {
                iA = z69.a(B() ? 94.0f : 56.0f);
            } else {
                iA = A();
            }
            layoutParams.height = iA;
            view.setLayoutParams(layoutParams);
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            int iA2 = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
            View view2 = ((wz3) k()).D;
            view2.getClass();
            jr0.E(view2, 0, iA2, 0, 0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_category_v2_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ArrayList<HallBookBean> books;
        ArrayList<HallBookBean> books2;
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l();
        e eVarX = x();
        f fVarY = y();
        Bundle arguments = getArguments();
        ObservableArrayList observableArrayList = bVar.f2035i;
        bVar.g = eVarX;
        bVar.f2034h = fVarY;
        if (arguments != null) {
            bVar.m = arguments.getInt("hall_content_position");
            bVar.n = arguments.getInt("hall_first_channel_id");
            Serializable serializable = arguments.getSerializable("hall_second_channel_info");
            bVar.o = serializable instanceof HallSecondChannelDetail ? (HallSecondChannelDetail) serializable : null;
        }
        bVar.m();
        bVar.B();
        f fVar = bVar.f2034h;
        bVar.K = fVar != null ? fVar.p : 0;
        HallSecondChannelDetail hallSecondChannelDetail = bVar.o;
        if (hallSecondChannelDetail != null && hallSecondChannelDetail.getIsFilterResultPage()) {
            if (!bVar.M.isEmpty()) {
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.H(bVar, null, RequestScene.REQUEST_FILTER, 3);
                return;
            } else {
                bVar.D.setValue(11);
                rv.C("DiscoverDataHelper", "DiscoverCategoryViewModel  initData-> FilterResultPage Filter TagList is Empty");
                return;
            }
        }
        HallResponse hallResponseP = eVarX != null ? eVarX.p(bVar.n, bVar.o) : null;
        if (hallResponseP != null) {
            ArrayList<HallBookShelf> lists = hallResponseP.getLists();
            HallBookShelf hallBookShelf = lists != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists) : null;
            int hall_id = hallResponseP.getHall_id();
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            ArrayList arrayListQ = com.newleaf.app.android.victor.hall.discover.viewmodel.a.q(hall_id, hallBookShelf);
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.F(arrayListQ, (hallBookShelf == null || (books2 = hallBookShelf.getBooks()) == null || !(books2.isEmpty() ^ true)) ? false : true);
            if (arrayListQ != null && (!arrayListQ.isEmpty())) {
                bVar.y = 1;
                bVar.J = hallBookShelf != null ? hallBookShelf.getBs_id() : 0;
                bVar.l = hallResponseP.getShow_session_id();
                bVar.L = hallBookShelf != null ? hallBookShelf.getLastBookId() : null;
                int ui_style = hallBookShelf != null ? hallBookShelf.getUi_style() : 0;
                bVar.v = ui_style;
                bVar.B.setValue(Integer.valueOf(ui_style));
                observableArrayList.setNewData(arrayListQ);
                boolean z = !(hallBookShelf != null && hallBookShelf.isFinished() == 1);
                bVar.P = z;
                bVar.r.setValue(Boolean.valueOf(z));
                bVar.C.setValue(Boolean.TRUE);
                bVar.I(bVar.y(), arrayListQ, (hallBookShelf == null || (books = hallBookShelf.getBooks()) == null) ? 0 : books.size());
            }
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData() || observableArrayList.isEmpty()) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            ArrayList<HallBookShelf> lists2 = hallResponseP != null ? hallResponseP.getLists() : null;
            bVar.C(refreshScene, lists2 == null || lists2.isEmpty());
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((wz3) k()).y.setOnListenerScrollDirection(new oo2(this, 7));
        ((wz3) k()).y.setVictorRefresh(new oz6(this, 22));
        DiscoverCategoryFilterViewV2 discoverCategoryFilterViewV2 = ((wz3) k()).t;
        discoverCategoryFilterViewV2.getClass();
        final int i2 = 0;
        discoverCategoryFilterViewV2.setVisibility(0);
        this.s = false;
        ((wz3) k()).s.setOnClickListener(new kg(this, 26));
        ((wz3) k()).t.setOnFilterChanged(new jx1(this, 5));
        ((wz3) k()).t.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: ro2
            public final /* synthetic */ DiscoverCategoryFragmentV2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                int i11 = i2;
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = this.b;
                switch (i11) {
                    case 0:
                        if (i6 - i4 != i10 - i8) {
                            discoverCategoryFragmentV2.X();
                        }
                        break;
                    default:
                        int i12 = i6 - i4;
                        if (i12 != i10 - i8) {
                            discoverCategoryFragmentV2.W(i12);
                        }
                        discoverCategoryFragmentV2.Y();
                        break;
                }
            }
        });
        int i3 = 6;
        ((wz3) k()).x.setCanIntercept(new ya(this, i3));
        ((wz3) k()).x.setOnScroll(new oo2(this, i3));
        final int i4 = 1;
        ((wz3) k()).x.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: ro2
            public final /* synthetic */ DiscoverCategoryFragmentV2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                int i13 = i4;
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = this.b;
                switch (i13) {
                    case 0:
                        if (i8 - i6 != i12 - i10) {
                            discoverCategoryFragmentV2.X();
                        }
                        break;
                    default:
                        int i14 = i8 - i6;
                        if (i14 != i12 - i10) {
                            discoverCategoryFragmentV2.W(i14);
                        }
                        discoverCategoryFragmentV2.Y();
                        break;
                }
            }
        });
        CustomNestedScrollView customNestedScrollView = ((wz3) k()).x;
        customNestedScrollView.getClass();
        if (!customNestedScrollView.isLaidOut() || customNestedScrollView.isLayoutRequested()) {
            customNestedScrollView.addOnLayoutChangeListener(new so2(this, 0));
        } else {
            W(customNestedScrollView.getMeasuredHeight());
            Y();
        }
        View view = ((wz3) k()).F;
        view.getClass();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new so2(this, 1));
        } else {
            Y();
        }
        I();
        a0();
        Z(0);
        ((wz3) k()).C.setBackground((asa) this.l.getValue());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        yt9 yt9Var = this.k;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.k = null;
        super.onDestroyView();
        this.m = false;
        this.o = false;
        this.q.clear();
        this.r = false;
        this.t = false;
        this.u = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        yf4.a.clear();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LinkedHashMap linkedHashMap = this.q;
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
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).G(strU, true);
            }
            if (strU2.length() > 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).G(strU2, false);
            }
        }
        if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).H) {
            P(RefreshScene.EXIT_PLAYER, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (q()) {
            ((wz3) k()).y.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(getViewLifecycleOwner(), new po2(this, 3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        int i2 = 21;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).E.observe(getViewLifecycleOwner(), new fb(i2, new oo2(this, 8)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).F.observe(getViewLifecycleOwner(), new fb(i2, new oo2(this, 9)));
        int i3 = 0;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).D.observe(getViewLifecycleOwner(), new fb(i2, new oo2(this, i3)));
        int i4 = 1;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).b.observe(getViewLifecycleOwner(), new fb(i2, new oo2(this, i4)));
        int i5 = 2;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).C.observe(getViewLifecycleOwner(), new fb(i2, new oo2(this, i5)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).B.observe(getViewLifecycleOwner(), new fb(i2, new oo2(this, 3)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) l()).r.observe(getViewLifecycleOwner(), new fb(i2, new a(this, i4)));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(getViewLifecycleOwner(), new po2(this, i3));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(getViewLifecycleOwner(), new po2(this, i4));
        LiveEventBus.get("book_offline", String.class).observe(getViewLifecycleOwner(), new po2(this, i5));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return ((wz3) k()).F;
    }
}

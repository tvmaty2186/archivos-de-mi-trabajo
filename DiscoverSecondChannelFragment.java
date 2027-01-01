package com.newleaf.app.android.victor.hall.discover.newhall;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.dialog.e;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTag;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.df4;
import defpackage.ds2;
import defpackage.ebb;
import defpackage.es2;
import defpackage.f8b;
import defpackage.fb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.g8b;
import defpackage.goa;
import defpackage.gs2;
import defpackage.hb;
import defpackage.hya;
import defpackage.is2;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.mr6;
import defpackage.ofa;
import defpackage.rv;
import defpackage.s2b;
import defpackage.wq8;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.z69;
import defpackage.zab;
import defpackage.zr2;
import defpackage.zz3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverSecondChannelFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lzz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/f;", "<init>", "()V", "gs2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverSecondChannelFragment extends BaseVMFragment<zz3, f> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f2024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f2025i;
    public g8b j;
    public f8b k;
    public com.newleaf.app.android.victor.dialog.c l;
    public e m;
    public boolean n;
    public String o;
    public final Lazy p;

    public DiscoverSecondChannelFragment() {
        super(true);
        final ds2 ds2Var = new ds2(this, 3);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) ds2Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.g = new zab(wq8.a(com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment$special$$inlined$viewModels$default$3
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
        this.p = kotlin.a.b(new ds2(this, 4));
    }

    public static void J(DiscoverSecondChannelFragment discoverSecondChannelFragment, View view, Function0 function0, Function0 function1) {
        int tab_id;
        int i2;
        FragmentActivity activity = discoverSecondChannelFragment.getActivity();
        if (activity != null) {
            f fVar = (f) discoverSecondChannelFragment.l();
            hb hbVar = new hb(27, discoverSecondChannelFragment, activity);
            Function1 es2Var = new es2(discoverSecondChannelFragment, activity, function0, view, function1);
            ArrayList arrayList = fVar.m;
            if (arrayList.isEmpty()) {
                HallChannelDetail hallChannelDetail = fVar.j;
                if (hallChannelDetail == null || hallChannelDetail.getTabCategory() != 3) {
                    HallChannelDetail hallChannelDetail2 = fVar.j;
                    tab_id = hallChannelDetail2 != null ? hallChannelDetail2.getTab_id() : 0;
                    i2 = 0;
                } else {
                    i2 = fVar.n;
                    tab_id = 0;
                }
                xw5 xw5Var = (xw5) discoverSecondChannelFragment.p.getValue();
                try {
                    if (!xw5Var.isShowing()) {
                        xw5Var.show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Unit unit = Unit.a;
                fVar.l(tab_id, i2, true, hbVar, es2Var);
            } else {
                es2Var.invoke(arrayList);
            }
            f.q((f) discoverSecondChannelFragment.l(), "filter_show", discoverSecondChannelFragment.B(), null, 12);
        }
    }

    public final View A() {
        Fragment fragmentC = C();
        BaseDiscoverFragment baseDiscoverFragment = fragmentC instanceof BaseDiscoverFragment ? (BaseDiscoverFragment) fragmentC : null;
        if (baseDiscoverFragment != null) {
            return baseDiscoverFragment.v();
        }
        return null;
    }

    public final String B() {
        String secondChannelId;
        try {
            int currentItem = ((zz3) k()).s.getCurrentItem();
            List list = (List) ((f) l()).l.getValue();
            HallSecondChannelDetail hallSecondChannelDetail = list != null ? (HallSecondChannelDetail) list.get(currentItem) : null;
            if (hallSecondChannelDetail == null || !hallSecondChannelDetail.getIsFilterResultPage()) {
                return (hallSecondChannelDetail == null || (secondChannelId = hallSecondChannelDetail.getSecondChannelId()) == null) ? "" : secondChannelId;
            }
            return "filter-001";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final Fragment C() {
        try {
            int currentItem = ((zz3) k()).s.getCurrentItem();
            q adapter = ((zz3) k()).s.getAdapter();
            if (adapter instanceof gs2) {
                return ((gs2) adapter).h(currentItem);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final int D() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int iE;
        View view = this.f2025i;
        if (view == null || !goa.k(view)) {
            FrameLayout frameLayout = ((zz3) k()).q;
            frameLayout.getClass();
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            i2 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
            iE = goa.e(36.0f);
        } else {
            FrameLayout frameLayout2 = ((zz3) k()).q;
            frameLayout2.getClass();
            ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            i2 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
            iE = goa.e(27.0f);
        }
        return iE + i2;
    }

    public final com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e E() {
        if (getParentFragment() != null) {
            return (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e) this.g.getValue();
        }
        return null;
    }

    public final df4 F() {
        g8b g8bVar = this.j;
        if (g8bVar == null) {
            return null;
        }
        df4 df4Var = xxa.a.V() ? g8bVar.v : g8bVar.u;
        df4Var.getClass();
        return df4Var;
    }

    public final FrameLayout H() {
        FrameLayout frameLayout = ((zz3) k()).q;
        frameLayout.getClass();
        return frameLayout;
    }

    public final boolean I(List list, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(list.size());
        sb.append(';');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HallSecondChannelDetail hallSecondChannelDetail = (HallSecondChannelDetail) it.next();
            hya.h(sb, Integer.valueOf(hallSecondChannelDetail.getType()));
            HallSecondChannelTab tab = hallSecondChannelDetail.getTab();
            String tagName = null;
            hya.h(sb, tab != null ? Integer.valueOf(tab.getTabId()) : null);
            HallSecondChannelTab tab2 = hallSecondChannelDetail.getTab();
            hya.h(sb, tab2 != null ? tab2.getTabName() : null);
            HallSecondChannelTag tag = hallSecondChannelDetail.getTag();
            hya.h(sb, tag != null ? tag.getTagId() : null);
            HallSecondChannelTag tag2 = hallSecondChannelDetail.getTag();
            if (tag2 != null) {
                tagName = tag2.getTagName();
            }
            hya.h(sb, tagName);
            hya.h(sb, Boolean.valueOf(hallSecondChannelDetail.getIsItemSelect()));
            hya.h(sb, Boolean.valueOf(hallSecondChannelDetail.isDisplayRedPoint()));
            hya.h(sb, hallSecondChannelDetail.getRedPointTabMark());
            hya.h(sb, Boolean.valueOf(hallSecondChannelDetail.getIsFilterResultPage()));
            hya.h(sb, Integer.valueOf(hallSecondChannelDetail.getDefaultTabCategory()));
        }
        String string = sb.toString();
        if (!z && string.equals(this.o)) {
            return false;
        }
        this.o = string;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void K() {
        boolean z;
        Group group;
        HallChannelDetail hallChannelDetail = ((f) l()).j;
        if (hallChannelDetail != null) {
            z = hallChannelDetail.isShowFilter();
        }
        g8b g8bVar = this.j;
        if (g8bVar != null && (group = g8bVar.s) != null) {
            group.setVisibility(z ? 0 : 8);
        }
        df4 df4VarF = F();
        if (df4VarF != null) {
            df4VarF.setRightFadingEdge(z);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_second_channel;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        mr6 mr6Var;
        HallChannelDetail hallChannelDetail;
        int iIntValue;
        ArrayList<HallChannelDetail> tabList;
        HallChannelDetail hallChannelDetail2;
        f fVar = (f) l();
        Bundle arguments = getArguments();
        try {
            fVar.f2030h = E();
            if (arguments != null) {
                fVar.k = arguments.getInt("hall_first_channel_id");
                arguments.getInt("hall_channel_position");
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar = fVar.f2030h;
                if (eVar != null) {
                    int i2 = fVar.k;
                    HallResponse hallResponse = eVar.g;
                    if (hallResponse == null || (tabList = hallResponse.getTabList()) == null) {
                        hallChannelDetail = null;
                    } else {
                        int size = tabList.size();
                        int i3 = 0;
                        do {
                            if (i3 >= size) {
                                hallChannelDetail2 = null;
                                break;
                            } else {
                                hallChannelDetail2 = tabList.get(i3);
                                i3++;
                            }
                        } while (hallChannelDetail2.getTab_id() != i2);
                        hallChannelDetail = hallChannelDetail2;
                    }
                } else {
                    hallChannelDetail = null;
                }
                fVar.j = hallChannelDetail;
                fVar.f2031i = hallChannelDetail != null ? hallChannelDetail.getTab_md5() : null;
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar2 = fVar.f2030h;
                if (eVar2 == null) {
                    iIntValue = 0;
                } else {
                    HallChannelDetail hallChannelDetail3 = fVar.j;
                    Integer num = (Integer) eVar2.q.get(hallChannelDetail3 != null ? hallChannelDetail3.getTab_id() : 0);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
                fVar.p = iIntValue;
                ArrayList arrayListN = fVar.n();
                int size2 = arrayListN.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayListN.get(i4);
                    i4++;
                    BookSortInfo bookSortInfo = (BookSortInfo) obj;
                    bookSortInfo.setSelect(bookSortInfo.getType() == fVar.p);
                }
                fVar.l.setValue(fVar.j(fVar.j));
            }
            HallChannelDetail hallChannelDetail4 = fVar.j;
            if (hallChannelDetail4 == null || !hallChannelDetail4.isShowRedPoint()) {
                return;
            }
            HallChannelDetail hallChannelDetail5 = fVar.j;
            if (hallChannelDetail5 == null || !hallChannelDetail5.isShowChildTabRedPoint()) {
                Lazy lazy = s2b.a;
                HallChannelDetail hallChannelDetail6 = fVar.j;
                s2b.t(hallChannelDetail6 != null ? hallChannelDetail6.getRedPointTabMark() : null);
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar3 = fVar.f2030h;
                if (eVar3 == null || (mr6Var = eVar3.x) == null) {
                    return;
                }
                HallChannelDetail hallChannelDetail7 = fVar.j;
                mr6Var.postValue(hallChannelDetail7 != null ? hallChannelDetail7.getRedPointTabMark() : null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        rv.Y(this, new zr2(this, 0));
        ((zz3) k()).s.setUserInputEnabled(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o = null;
        this.f2024h = null;
        this.j = null;
        this.f2025i = null;
        this.k = null;
        if (q()) {
            ((zz3) k()).s.setAdapter(null);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Collection collection = (Collection) ((f) l()).l.getValue();
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int i2 = ((f) l()).k;
        Pair pair = ofa.f3804i;
        if (pair != null && i2 == ((Number) pair.getFirst()).intValue()) {
            int iIntValue = ((Number) pair.getSecond()).intValue();
            ofa.f3804i = null;
            ofa.f3803h = null;
            ((zz3) k()).s.setCurrentItem(iIntValue);
            df4 df4VarF = F();
            if (df4VarF != null) {
                df4VarF.setCurrentItem(iIntValue);
            }
            K();
            Unit unit = Unit.a;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((f) l()).l.observe(getViewLifecycleOwner(), new fb(26, new zr2(this, 4)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return f.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_channel_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        mr6 mr6Var;
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVarE = E();
        if (eVarE == null || (mr6Var = eVarE.x) == null) {
            return;
        }
        mr6Var.observe(this, new fb(26, new zr2(this, 2)));
    }

    public final void v() {
        Fragment parentFragment = getParentFragment();
        DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment : null;
        int iZ = z() + (discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0);
        FrameLayout frameLayout = ((zz3) k()).q;
        frameLayout.getClass();
        jr0.E(frameLayout, 0, iZ, 0, 0);
    }

    public final void w(TextView textView, LottieAnimationView lottieAnimationView, boolean z, boolean z2) {
        if (textView == null || lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setSpeed(z ? 1.0f : -1.0f);
        lottieAnimationView.j();
        lottieAnimationView.c(new is2(this, textView, z, z2));
        lottieAnimationView.i();
    }

    public final void y(boolean z) {
        this.n = z;
        g8b g8bVar = this.j;
        if (g8bVar != null) {
            LottieAnimationView lottieAnimationView = g8bVar.t;
            if (!z) {
                lottieAnimationView.setAnimation("v_filter_unselected.json");
                lottieAnimationView.setProgress(0.0f);
                g8bVar.w.setTextColor(ji1.g(R.color.color_ffffff_alpha_50));
            } else {
                df4 df4VarF = F();
                if (df4VarF != null) {
                    df4VarF.c();
                }
                lottieAnimationView.setAnimation("v_filter_selected.json");
            }
        }
    }

    public final int z() {
        mr6 mr6Var;
        List list;
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVarE = E();
        return ((eVarE == null || (mr6Var = eVarE.r) == null || (list = (List) mr6Var.getValue()) == null) ? 0 : list.size()) == 1 ? z69.a(59.0f) : z69.a(97.0f);
    }
}

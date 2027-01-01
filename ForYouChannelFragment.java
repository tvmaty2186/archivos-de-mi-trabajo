package com.newleaf.app.android.victor.hall.foryou.fragment;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.flyco.tablayout.widget.MsgView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.ContinueWatchCardInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.b04;
import defpackage.bj0;
import defpackage.g58;
import defpackage.goa;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.nb;
import defpackage.nk2;
import defpackage.qo2;
import defpackage.qr5;
import defpackage.tv3;
import defpackage.va3;
import defpackage.vk;
import defpackage.wv3;
import defpackage.xxa;
import defpackage.yc8;
import defpackage.yt9;
import defpackage.z6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/fragment/ForYouChannelFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lb04;", "Lcom/newleaf/app/android/victor/hall/foryou/viewmodel/a;", "<init>", "()V", "wv3", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForYouChannelFragment extends BaseVMFragment<b04, com.newleaf.app.android.victor.hall.foryou.viewmodel.a> {
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yt9 f2041i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public List l;
    public final vk m;
    public final nb n;
    public final bj0 o;

    public ForYouChannelFragment() {
        super(true);
        this.f2040h = "";
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.l = EmptyList.INSTANCE;
        this.m = new vk(this, 3);
        this.n = new nb(this, 2);
        this.o = new bj0(this, 2);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_foryou_channel_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        HashMap map = nk2.a;
        b bVarA = nk2.a(TabType.FOR_YOU);
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        bVarA.j(lifecycle, new tv3(this, 2), new tv3(this, 3));
        ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) l()).k(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        b04 b04Var = (b04) k();
        ((b04) k()).r.setEmptyButtonText(ji1.o(R.string.try_again));
        ((b04) k()).r.setEmptyErrorMsg(getString(R.string.data_is_empty));
        ((b04) k()).r.setShowButtonToEmpty(true);
        ((b04) k()).r.setOnClickRefresh(new tv3(this, 0));
        goa.n(new tv3(this, 1), b04Var.q);
        XSlidingTabLayout2 xSlidingTabLayout2 = b04Var.s;
        xSlidingTabLayout2.getViewTreeObserver().addOnGlobalLayoutListener(this.m);
        xSlidingTabLayout2.getViewTreeObserver().addOnScrollChangedListener(this.n);
        xSlidingTabLayout2.setSnapOnTabClick(true);
        ViewPager2 viewPager2 = b04Var.w;
        viewPager2.setSaveEnabled(false);
        viewPager2.b(this.o);
        xSlidingTabLayout2.getViewTreeObserver().addOnGlobalLayoutListener(new z6(b04Var, 6));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((b04) k()).s.getViewTreeObserver().removeOnGlobalLayoutListener(this.m);
        ((b04) k()).s.getViewTreeObserver().removeOnScrollChangedListener(this.n);
        this.k.clear();
        this.l = EmptyList.INSTANCE;
        LinkedHashSet<ForYouNewFragment> linkedHashSet = this.j;
        for (ForYouNewFragment forYouNewFragment : linkedHashSet) {
            forYouNewFragment.r = false;
            forYouNewFragment.B();
        }
        linkedHashSet.clear();
        super.onDestroyView();
        ((b04) k()).w.f(this.o);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.k.clear();
        ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) l()).g("main_play_scene", "for_you");
        ((b04) k()).v.s();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        yc8 yc8Var;
        super.onResume();
        yc8 yc8Var2 = com.newleaf.app.android.victor.fcm.b.d;
        yc8 yc8Var3 = yc8Var2 == null ? com.newleaf.app.android.victor.fcm.b.e : yc8Var2;
        if (yc8Var3 == null) {
            yc8Var = yc8Var3;
        } else {
            if (yc8Var2 != null && Intrinsics.b(yc8Var3.a, "6")) {
                com.newleaf.app.android.victor.fcm.b.d = null;
            } else if (com.newleaf.app.android.victor.fcm.b.e == null || yc8Var3.d != 2) {
                yc8Var = null;
            } else {
                com.newleaf.app.android.victor.fcm.b.e = null;
            }
            yc8Var = yc8Var3;
        }
        this.f2040h = yc8Var != null ? "push" : lt8.a.a;
        com.newleaf.app.android.victor.base.mvvm.a aVarL = l();
        String str = yc8Var == null ? lt8.a.a : "push";
        c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarL, "main_play_scene", "for_you", str, null, cVar.z("for_you") || yc8Var != null, null, yc8Var, 40);
        cVar.s1("for_you");
        ((b04) k()).s.post(new qo2(this, 28));
        if (xxa.a.W()) {
            y();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return com.newleaf.app.android.victor.hall.foryou.viewmodel.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return xxa.a.r0();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        boolean zBooleanValue;
        Boolean userProtocolSwitch;
        final int i2 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(getViewLifecycleOwner(), new jc7(this) { // from class: uv3
            public final /* synthetic */ ForYouChannelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ObservableArrayList observableArrayList;
                Object obj2;
                int i3 = i2;
                int i4 = 0;
                ForYouChannelFragment forYouChannelFragment = this.b;
                switch (i3) {
                    case 0:
                        rv.r("forYouFragment", "login success, do user protocol");
                        forYouChannelFragment.y();
                        break;
                    case 1:
                        forYouChannelFragment.k.clear();
                        forYouChannelFragment.l = EmptyList.INSTANCE;
                        forYouChannelFragment.w();
                        for (ForYouNewFragment forYouNewFragment : forYouChannelFragment.j) {
                            forYouNewFragment.r = false;
                            forYouNewFragment.B();
                        }
                        List listF = forYouChannelFragment.getChildFragmentManager().c.f();
                        listF.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : listF) {
                            if (obj3 instanceof ForYouNewFragment) {
                                arrayList.add(obj3);
                            }
                        }
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList.get(i5);
                            i5++;
                            ForYouNewFragment forYouNewFragment2 = (ForYouNewFragment) obj4;
                            a aVar = forYouNewFragment2.k;
                            if (aVar != null) {
                                f fVar = aVar.d;
                                RecyclerView recyclerView = aVar.b;
                                if (!aVar.t) {
                                    aVar.t = true;
                                    aVar.u.removeCallbacksAndMessages(null);
                                    aVar.f2934h = null;
                                    aVar.f2935i = null;
                                    e5b e5bVar = aVar.q;
                                    if (e5bVar != null) {
                                        e5bVar.f2660i = null;
                                    }
                                    int childCount = recyclerView.getChildCount();
                                    for (int i6 = 0; i6 < childCount; i6++) {
                                        c0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i6));
                                        je0 je0Var = childViewHolder instanceof je0 ? (je0) childViewHolder : null;
                                        if (je0Var != null) {
                                            wi wiVar = je0Var.e;
                                            if (wiVar != null) {
                                                wiVar.q = null;
                                            }
                                            je0Var.l(fVar.q);
                                        }
                                    }
                                    fVar.r.f();
                                    e5b e5bVar2 = aVar.q;
                                    if (e5bVar2 != null && (observableArrayList = e5bVar2.j) != null) {
                                        observableArrayList.removeOnListChangedCallback(aVar.N);
                                    }
                                    fVar.q.a();
                                    aVar.z = null;
                                    dv9.s(fVar.u, "releaseForAccountChange sessionId=", "PlayForYou");
                                }
                            }
                            forYouNewFragment2.k = null;
                        }
                        ((b04) forYouChannelFragment.k()).w.setAdapter(null);
                        ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) forYouChannelFragment.l()).k(true);
                        break;
                    default:
                        FragmentActivity activity = forYouChannelFragment.getActivity();
                        if (activity != null) {
                            obj.getClass();
                            ArrayList arrayList2 = (ArrayList) obj;
                            int size2 = arrayList2.size();
                            while (true) {
                                if (i4 >= size2) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayList2.get(i4);
                                i4++;
                                NoticeDetail noticeDetail = (NoticeDetail) obj2;
                                if (noticeDetail.getType() == 4 && noticeDetail.getVer_force() == 1) {
                                    break;
                                }
                            }
                            NoticeDetail noticeDetail2 = (NoticeDetail) obj2;
                            MainFragment mainFragment = ((MainActivity) activity).A;
                            TabType tabTypeF = mainFragment != null ? mainFragment.F() : null;
                            TabType tabType = TabType.FOR_YOU;
                            if (tabTypeF == tabType && noticeDetail2 != null) {
                                b bVarA = nk2.a(tabType);
                                ArrayList arrayList3 = new ArrayList(1);
                                arrayList3.add(noticeDetail2);
                                Unit unit = Unit.a;
                                bVarA.t(activity, arrayList3);
                                Fragment fragmentV = forYouChannelFragment.v();
                                if (fragmentV != null && (fragmentV instanceof ForYouNewFragment)) {
                                    ForYouNewFragment forYouNewFragment3 = (ForYouNewFragment) fragmentV;
                                    a aVar2 = forYouNewFragment3.k;
                                    if (aVar2 != null) {
                                        aVar2.k("ForYouNewFragment.handleForceUpdate");
                                    }
                                    a aVar3 = forYouNewFragment3.k;
                                    if (aVar3 != null) {
                                        aVar3.e = true;
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) l()).f2048i.observe(this, new va3(1, new Function1(this) { // from class: vv3
            public final /* synthetic */ ForYouChannelFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List<ForYouChannelInfo> list;
                switch (i2) {
                    case 0:
                        ForYouChannelFragment forYouChannelFragment = this.b;
                        ContinueWatchCardInfo continueWatchCardInfo = (ContinueWatchCardInfo) obj;
                        try {
                            yt9 yt9Var = forYouChannelFragment.f2041i;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            forYouChannelFragment.f2041i = ki1.C(androidx.lifecycle.b.a(forYouChannelFragment), null, null, new ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1(forYouChannelFragment, null, forYouChannelFragment, continueWatchCardInfo), 3);
                            break;
                        } catch (Exception e) {
                            yz0.n(e, "continueWatchCardLiveData withOnResumed error: ", "ForYou");
                        }
                        return Unit.a;
                    default:
                        ForYouChannelResp forYouChannelResp = (ForYouChannelResp) obj;
                        ForYouChannelFragment forYouChannelFragment2 = this.b;
                        if (forYouChannelFragment2.isAdded() && (list = forYouChannelResp.getList()) != null) {
                            int i3 = 0;
                            if (list.size() == 1) {
                                XSlidingTabLayout2 xSlidingTabLayout2 = ((b04) forYouChannelFragment2.k()).s;
                                xSlidingTabLayout2.getClass();
                                xSlidingTabLayout2.setVisibility(8);
                            } else {
                                XSlidingTabLayout2 xSlidingTabLayout3 = ((b04) forYouChannelFragment2.k()).s;
                                xSlidingTabLayout3.getClass();
                                xSlidingTabLayout3.setVisibility(0);
                            }
                            List<ForYouChannelInfo> list2 = list;
                            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                String str = "";
                                if (!it.hasNext()) {
                                    break;
                                }
                                String tabName = ((ForYouChannelInfo) it.next()).getTabName();
                                if (tabName != null) {
                                    str = tabName;
                                }
                                arrayList.add(str);
                            }
                            forYouChannelFragment2.l = EmptyList.INSTANCE;
                            XSlidingTabLayout2 xSlidingTabLayout4 = ((b04) forYouChannelFragment2.k()).s;
                            ViewPager2 viewPager2 = ((b04) forYouChannelFragment2.k()).w;
                            String cfgId = forYouChannelResp.getCfgId();
                            if (cfgId == null) {
                                cfgId = "";
                            }
                            xSlidingTabLayout4.g(viewPager2, arrayList, new wv3(forYouChannelFragment2, list, cfgId, ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) forYouChannelFragment2.l()).m));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = list2.iterator();
                            int i4 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    forYouChannelFragment2.l = arrayList2;
                                    Typeface typefaceB = cx8.b(R.font.noto_sans_semibold, forYouChannelFragment2.requireContext());
                                    e05 it3 = cd1.g(arrayList).iterator();
                                    while (it3.c) {
                                        View viewFindViewById = ((b04) forYouChannelFragment2.k()).s.d.getChildAt(it3.nextInt()).findViewById(R.id.tv_tab_title);
                                        viewFindViewById.getClass();
                                        ((TextView) viewFindViewById).setTypeface(typefaceB);
                                    }
                                    if (((b04) forYouChannelFragment2.k()).w.getOffscreenPageLimit() != arrayList.size() && !arrayList.isEmpty()) {
                                        ((b04) forYouChannelFragment2.k()).w.setOffscreenPageLimit(arrayList.size());
                                    }
                                    XSlidingTabLayout2 xSlidingTabLayout5 = ((b04) forYouChannelFragment2.k()).s;
                                    xSlidingTabLayout5.e = 0;
                                    xSlidingTabLayout5.f = 0;
                                    ViewPager2 viewPager3 = xSlidingTabLayout5.b;
                                    if (viewPager3 != null) {
                                        viewPager3.d(0, false);
                                    }
                                    g gVar = g.a;
                                    if (g.n()) {
                                        Iterator<T> it4 = list2.iterator();
                                        int i5 = 0;
                                        while (true) {
                                            if (!it4.hasNext()) {
                                                break;
                                            }
                                            Object next = it4.next();
                                            int i6 = i5 + 1;
                                            if (i5 < 0) {
                                                cd1.n();
                                                throw null;
                                            }
                                            if (((ForYouChannelInfo) next).getType() == 2) {
                                                ((b04) forYouChannelFragment2.k()).s.h(i5);
                                                XSlidingTabLayout2 xSlidingTabLayout6 = ((b04) forYouChannelFragment2.k()).s;
                                                int i7 = xSlidingTabLayout6.tabCount;
                                                if (i5 >= i7) {
                                                    i5 = i7 - 1;
                                                }
                                                View viewFindViewById2 = xSlidingTabLayout6.d.getChildAt(i5).findViewById(R.id.rtv_msg_tip);
                                                viewFindViewById2.getClass();
                                                MsgView msgView = (MsgView) viewFindViewById2;
                                                msgView.setBackgroundColor(Color.parseColor("#E52E2E"));
                                                ViewGroup.LayoutParams layoutParams = msgView.getLayoutParams();
                                                layoutParams.width = goa.e(6.0f);
                                                layoutParams.height = goa.e(6.0f);
                                                msgView.setLayoutParams(layoutParams);
                                                LiveEventBus.get(EventBusConfigKt.EVENT_NEW_FORYOU_RED_POINT_SHOW).post(Boolean.TRUE);
                                                break;
                                            }
                                            i5 = i6;
                                        }
                                    }
                                    Iterator<T> it5 = list2.iterator();
                                    int i8 = 0;
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it5.next();
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            cd1.n();
                                            throw null;
                                        }
                                        if (((ForYouChannelInfo) next2).getTabId() == forYouChannelResp.isCurrent()) {
                                            i3 = i8;
                                            break;
                                        }
                                        i8 = i9;
                                    }
                                    ((b04) forYouChannelFragment2.k()).w.setCurrentItem(i3);
                                    forYouChannelFragment2.z(i3);
                                    break;
                                }
                                Object next3 = it2.next();
                                int i10 = i4 + 1;
                                if (i4 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                ForYouChannelInfo forYouChannelInfo = (ForYouChannelInfo) next3;
                                Pair pair = forYouChannelInfo.getType() == 3 ? new Pair(Integer.valueOf(i4), Integer.valueOf(forYouChannelInfo.getTabId())) : null;
                                if (pair != null) {
                                    arrayList2.add(pair);
                                }
                                i4 = i10;
                            }
                        }
                        return Unit.a;
                }
            }
        }));
        l lVar = xxa.a;
        if (lVar.r0()) {
            if (lVar.W()) {
                y();
            }
            final int i3 = 2;
            LiveEventBus.get(EventBusConfigKt.EVENT_NOTICE_QUERY_COMPLETE).observeSticky(this, new jc7(this) { // from class: uv3
                public final /* synthetic */ ForYouChannelFragment b;

                {
                    this.b = this;
                }

                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    ObservableArrayList observableArrayList;
                    Object obj2;
                    int i4 = i3;
                    int i5 = 0;
                    ForYouChannelFragment forYouChannelFragment = this.b;
                    switch (i4) {
                        case 0:
                            rv.r("forYouFragment", "login success, do user protocol");
                            forYouChannelFragment.y();
                            break;
                        case 1:
                            forYouChannelFragment.k.clear();
                            forYouChannelFragment.l = EmptyList.INSTANCE;
                            forYouChannelFragment.w();
                            for (ForYouNewFragment forYouNewFragment : forYouChannelFragment.j) {
                                forYouNewFragment.r = false;
                                forYouNewFragment.B();
                            }
                            List listF = forYouChannelFragment.getChildFragmentManager().c.f();
                            listF.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : listF) {
                                if (obj3 instanceof ForYouNewFragment) {
                                    arrayList.add(obj3);
                                }
                            }
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj4 = arrayList.get(i6);
                                i6++;
                                ForYouNewFragment forYouNewFragment2 = (ForYouNewFragment) obj4;
                                a aVar = forYouNewFragment2.k;
                                if (aVar != null) {
                                    f fVar = aVar.d;
                                    RecyclerView recyclerView = aVar.b;
                                    if (!aVar.t) {
                                        aVar.t = true;
                                        aVar.u.removeCallbacksAndMessages(null);
                                        aVar.f2934h = null;
                                        aVar.f2935i = null;
                                        e5b e5bVar = aVar.q;
                                        if (e5bVar != null) {
                                            e5bVar.f2660i = null;
                                        }
                                        int childCount = recyclerView.getChildCount();
                                        for (int i7 = 0; i7 < childCount; i7++) {
                                            c0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i7));
                                            je0 je0Var = childViewHolder instanceof je0 ? (je0) childViewHolder : null;
                                            if (je0Var != null) {
                                                wi wiVar = je0Var.e;
                                                if (wiVar != null) {
                                                    wiVar.q = null;
                                                }
                                                je0Var.l(fVar.q);
                                            }
                                        }
                                        fVar.r.f();
                                        e5b e5bVar2 = aVar.q;
                                        if (e5bVar2 != null && (observableArrayList = e5bVar2.j) != null) {
                                            observableArrayList.removeOnListChangedCallback(aVar.N);
                                        }
                                        fVar.q.a();
                                        aVar.z = null;
                                        dv9.s(fVar.u, "releaseForAccountChange sessionId=", "PlayForYou");
                                    }
                                }
                                forYouNewFragment2.k = null;
                            }
                            ((b04) forYouChannelFragment.k()).w.setAdapter(null);
                            ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) forYouChannelFragment.l()).k(true);
                            break;
                        default:
                            FragmentActivity activity = forYouChannelFragment.getActivity();
                            if (activity != null) {
                                obj.getClass();
                                ArrayList arrayList2 = (ArrayList) obj;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i5 >= size2) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList2.get(i5);
                                    i5++;
                                    NoticeDetail noticeDetail = (NoticeDetail) obj2;
                                    if (noticeDetail.getType() == 4 && noticeDetail.getVer_force() == 1) {
                                        break;
                                    }
                                }
                                NoticeDetail noticeDetail2 = (NoticeDetail) obj2;
                                MainFragment mainFragment = ((MainActivity) activity).A;
                                TabType tabTypeF = mainFragment != null ? mainFragment.F() : null;
                                TabType tabType = TabType.FOR_YOU;
                                if (tabTypeF == tabType && noticeDetail2 != null) {
                                    b bVarA = nk2.a(tabType);
                                    ArrayList arrayList3 = new ArrayList(1);
                                    arrayList3.add(noticeDetail2);
                                    Unit unit = Unit.a;
                                    bVarA.t(activity, arrayList3);
                                    Fragment fragmentV = forYouChannelFragment.v();
                                    if (fragmentV != null && (fragmentV instanceof ForYouNewFragment)) {
                                        ForYouNewFragment forYouNewFragment3 = (ForYouNewFragment) fragmentV;
                                        a aVar2 = forYouNewFragment3.k;
                                        if (aVar2 != null) {
                                            aVar2.k("ForYouNewFragment.handleForceUpdate");
                                        }
                                        a aVar3 = forYouNewFragment3.k;
                                        if (aVar3 != null) {
                                            aVar3.e = true;
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        }
        UserInfo userInfoB = lVar.B();
        final int i4 = 0;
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
        if (zBooleanValue && !lVar.W()) {
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(getViewLifecycleOwner(), new jc7(this) { // from class: uv3
                public final /* synthetic */ ForYouChannelFragment b;

                {
                    this.b = this;
                }

                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    ObservableArrayList observableArrayList;
                    Object obj2;
                    int i5 = i4;
                    int i6 = 0;
                    ForYouChannelFragment forYouChannelFragment = this.b;
                    switch (i5) {
                        case 0:
                            rv.r("forYouFragment", "login success, do user protocol");
                            forYouChannelFragment.y();
                            break;
                        case 1:
                            forYouChannelFragment.k.clear();
                            forYouChannelFragment.l = EmptyList.INSTANCE;
                            forYouChannelFragment.w();
                            for (ForYouNewFragment forYouNewFragment : forYouChannelFragment.j) {
                                forYouNewFragment.r = false;
                                forYouNewFragment.B();
                            }
                            List listF = forYouChannelFragment.getChildFragmentManager().c.f();
                            listF.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : listF) {
                                if (obj3 instanceof ForYouNewFragment) {
                                    arrayList.add(obj3);
                                }
                            }
                            int size = arrayList.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj4 = arrayList.get(i7);
                                i7++;
                                ForYouNewFragment forYouNewFragment2 = (ForYouNewFragment) obj4;
                                a aVar = forYouNewFragment2.k;
                                if (aVar != null) {
                                    f fVar = aVar.d;
                                    RecyclerView recyclerView = aVar.b;
                                    if (!aVar.t) {
                                        aVar.t = true;
                                        aVar.u.removeCallbacksAndMessages(null);
                                        aVar.f2934h = null;
                                        aVar.f2935i = null;
                                        e5b e5bVar = aVar.q;
                                        if (e5bVar != null) {
                                            e5bVar.f2660i = null;
                                        }
                                        int childCount = recyclerView.getChildCount();
                                        for (int i8 = 0; i8 < childCount; i8++) {
                                            c0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i8));
                                            je0 je0Var = childViewHolder instanceof je0 ? (je0) childViewHolder : null;
                                            if (je0Var != null) {
                                                wi wiVar = je0Var.e;
                                                if (wiVar != null) {
                                                    wiVar.q = null;
                                                }
                                                je0Var.l(fVar.q);
                                            }
                                        }
                                        fVar.r.f();
                                        e5b e5bVar2 = aVar.q;
                                        if (e5bVar2 != null && (observableArrayList = e5bVar2.j) != null) {
                                            observableArrayList.removeOnListChangedCallback(aVar.N);
                                        }
                                        fVar.q.a();
                                        aVar.z = null;
                                        dv9.s(fVar.u, "releaseForAccountChange sessionId=", "PlayForYou");
                                    }
                                }
                                forYouNewFragment2.k = null;
                            }
                            ((b04) forYouChannelFragment.k()).w.setAdapter(null);
                            ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) forYouChannelFragment.l()).k(true);
                            break;
                        default:
                            FragmentActivity activity = forYouChannelFragment.getActivity();
                            if (activity != null) {
                                obj.getClass();
                                ArrayList arrayList2 = (ArrayList) obj;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i6 >= size2) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList2.get(i6);
                                    i6++;
                                    NoticeDetail noticeDetail = (NoticeDetail) obj2;
                                    if (noticeDetail.getType() == 4 && noticeDetail.getVer_force() == 1) {
                                        break;
                                    }
                                }
                                NoticeDetail noticeDetail2 = (NoticeDetail) obj2;
                                MainFragment mainFragment = ((MainActivity) activity).A;
                                TabType tabTypeF = mainFragment != null ? mainFragment.F() : null;
                                TabType tabType = TabType.FOR_YOU;
                                if (tabTypeF == tabType && noticeDetail2 != null) {
                                    b bVarA = nk2.a(tabType);
                                    ArrayList arrayList3 = new ArrayList(1);
                                    arrayList3.add(noticeDetail2);
                                    Unit unit = Unit.a;
                                    bVarA.t(activity, arrayList3);
                                    Fragment fragmentV = forYouChannelFragment.v();
                                    if (fragmentV != null && (fragmentV instanceof ForYouNewFragment)) {
                                        ForYouNewFragment forYouNewFragment3 = (ForYouNewFragment) fragmentV;
                                        a aVar2 = forYouNewFragment3.k;
                                        if (aVar2 != null) {
                                            aVar2.k("ForYouNewFragment.handleForceUpdate");
                                        }
                                        a aVar3 = forYouNewFragment3.k;
                                        if (aVar3 != null) {
                                            aVar3.e = true;
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        }
        ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) l()).j.observe(this, new va3(1, new Function1(this) { // from class: vv3
            public final /* synthetic */ ForYouChannelFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List<ForYouChannelInfo> list;
                switch (i4) {
                    case 0:
                        ForYouChannelFragment forYouChannelFragment = this.b;
                        ContinueWatchCardInfo continueWatchCardInfo = (ContinueWatchCardInfo) obj;
                        try {
                            yt9 yt9Var = forYouChannelFragment.f2041i;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            forYouChannelFragment.f2041i = ki1.C(androidx.lifecycle.b.a(forYouChannelFragment), null, null, new ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1(forYouChannelFragment, null, forYouChannelFragment, continueWatchCardInfo), 3);
                            break;
                        } catch (Exception e) {
                            yz0.n(e, "continueWatchCardLiveData withOnResumed error: ", "ForYou");
                        }
                        return Unit.a;
                    default:
                        ForYouChannelResp forYouChannelResp = (ForYouChannelResp) obj;
                        ForYouChannelFragment forYouChannelFragment2 = this.b;
                        if (forYouChannelFragment2.isAdded() && (list = forYouChannelResp.getList()) != null) {
                            int i5 = 0;
                            if (list.size() == 1) {
                                XSlidingTabLayout2 xSlidingTabLayout2 = ((b04) forYouChannelFragment2.k()).s;
                                xSlidingTabLayout2.getClass();
                                xSlidingTabLayout2.setVisibility(8);
                            } else {
                                XSlidingTabLayout2 xSlidingTabLayout3 = ((b04) forYouChannelFragment2.k()).s;
                                xSlidingTabLayout3.getClass();
                                xSlidingTabLayout3.setVisibility(0);
                            }
                            List<ForYouChannelInfo> list2 = list;
                            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                String str = "";
                                if (!it.hasNext()) {
                                    break;
                                }
                                String tabName = ((ForYouChannelInfo) it.next()).getTabName();
                                if (tabName != null) {
                                    str = tabName;
                                }
                                arrayList.add(str);
                            }
                            forYouChannelFragment2.l = EmptyList.INSTANCE;
                            XSlidingTabLayout2 xSlidingTabLayout4 = ((b04) forYouChannelFragment2.k()).s;
                            ViewPager2 viewPager2 = ((b04) forYouChannelFragment2.k()).w;
                            String cfgId = forYouChannelResp.getCfgId();
                            if (cfgId == null) {
                                cfgId = "";
                            }
                            xSlidingTabLayout4.g(viewPager2, arrayList, new wv3(forYouChannelFragment2, list, cfgId, ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) forYouChannelFragment2.l()).m));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = list2.iterator();
                            int i6 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    forYouChannelFragment2.l = arrayList2;
                                    Typeface typefaceB = cx8.b(R.font.noto_sans_semibold, forYouChannelFragment2.requireContext());
                                    e05 it3 = cd1.g(arrayList).iterator();
                                    while (it3.c) {
                                        View viewFindViewById = ((b04) forYouChannelFragment2.k()).s.d.getChildAt(it3.nextInt()).findViewById(R.id.tv_tab_title);
                                        viewFindViewById.getClass();
                                        ((TextView) viewFindViewById).setTypeface(typefaceB);
                                    }
                                    if (((b04) forYouChannelFragment2.k()).w.getOffscreenPageLimit() != arrayList.size() && !arrayList.isEmpty()) {
                                        ((b04) forYouChannelFragment2.k()).w.setOffscreenPageLimit(arrayList.size());
                                    }
                                    XSlidingTabLayout2 xSlidingTabLayout5 = ((b04) forYouChannelFragment2.k()).s;
                                    xSlidingTabLayout5.e = 0;
                                    xSlidingTabLayout5.f = 0;
                                    ViewPager2 viewPager3 = xSlidingTabLayout5.b;
                                    if (viewPager3 != null) {
                                        viewPager3.d(0, false);
                                    }
                                    g gVar2 = g.a;
                                    if (g.n()) {
                                        Iterator<T> it4 = list2.iterator();
                                        int i7 = 0;
                                        while (true) {
                                            if (!it4.hasNext()) {
                                                break;
                                            }
                                            Object next = it4.next();
                                            int i8 = i7 + 1;
                                            if (i7 < 0) {
                                                cd1.n();
                                                throw null;
                                            }
                                            if (((ForYouChannelInfo) next).getType() == 2) {
                                                ((b04) forYouChannelFragment2.k()).s.h(i7);
                                                XSlidingTabLayout2 xSlidingTabLayout6 = ((b04) forYouChannelFragment2.k()).s;
                                                int i9 = xSlidingTabLayout6.tabCount;
                                                if (i7 >= i9) {
                                                    i7 = i9 - 1;
                                                }
                                                View viewFindViewById2 = xSlidingTabLayout6.d.getChildAt(i7).findViewById(R.id.rtv_msg_tip);
                                                viewFindViewById2.getClass();
                                                MsgView msgView = (MsgView) viewFindViewById2;
                                                msgView.setBackgroundColor(Color.parseColor("#E52E2E"));
                                                ViewGroup.LayoutParams layoutParams = msgView.getLayoutParams();
                                                layoutParams.width = goa.e(6.0f);
                                                layoutParams.height = goa.e(6.0f);
                                                msgView.setLayoutParams(layoutParams);
                                                LiveEventBus.get(EventBusConfigKt.EVENT_NEW_FORYOU_RED_POINT_SHOW).post(Boolean.TRUE);
                                                break;
                                            }
                                            i7 = i8;
                                        }
                                    }
                                    Iterator<T> it5 = list2.iterator();
                                    int i10 = 0;
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it5.next();
                                        int i11 = i10 + 1;
                                        if (i10 < 0) {
                                            cd1.n();
                                            throw null;
                                        }
                                        if (((ForYouChannelInfo) next2).getTabId() == forYouChannelResp.isCurrent()) {
                                            i5 = i10;
                                            break;
                                        }
                                        i10 = i11;
                                    }
                                    ((b04) forYouChannelFragment2.k()).w.setCurrentItem(i5);
                                    forYouChannelFragment2.z(i5);
                                    break;
                                }
                                Object next3 = it2.next();
                                int i12 = i6 + 1;
                                if (i6 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                ForYouChannelInfo forYouChannelInfo = (ForYouChannelInfo) next3;
                                Pair pair = forYouChannelInfo.getType() == 3 ? new Pair(Integer.valueOf(i6), Integer.valueOf(forYouChannelInfo.getTabId())) : null;
                                if (pair != null) {
                                    arrayList2.add(pair);
                                }
                                i6 = i12;
                            }
                        }
                        return Unit.a;
                }
            }
        }));
    }

    public final Fragment v() {
        try {
            int currentItem = ((b04) k()).w.getCurrentItem();
            q adapter = ((b04) k()).w.getAdapter();
            if (adapter instanceof wv3) {
                return ((wv3) adapter).h(currentItem);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void w() {
        Fragment fragmentV = v();
        if (fragmentV != null) {
            if (!(fragmentV instanceof ForYouNewFragment)) {
                if (fragmentV instanceof ForYouNewBookFragment) {
                }
            } else {
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar = ((ForYouNewFragment) fragmentV).k;
                if (aVar != null) {
                    aVar.k("ForYouChannelFragment.pauseCurrentFragmentPlay.newFragment");
                }
            }
        }
    }

    public final void x() {
        if (isResumed() && getView() != null && ((b04) k()).s.isShown()) {
            for (Pair pair : this.l) {
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                Integer numValueOf = Integer.valueOf(iIntValue2);
                LinkedHashSet linkedHashSet = this.k;
                if (!linkedHashSet.contains(numValueOf)) {
                    View viewFindViewById = ((b04) k()).s.d.getChildAt(iIntValue).findViewById(R.id.tv_tab_title);
                    viewFindViewById.getClass();
                    TextView textView = (TextView) viewFindViewById;
                    if (textView.isShown() && textView.getGlobalVisibleRect(new Rect())) {
                        linkedHashSet.add(Integer.valueOf(iIntValue2));
                        c.q1(lt8.a, "main_scene", "for_you", "foryou_watchlist", null, null, 0, 10019, 184);
                    }
                }
            }
        }
    }

    public final void y() {
        boolean zBooleanValue;
        Boolean userProtocolSwitch;
        if (this.g) {
            return;
        }
        UserInfo userInfoB = xxa.a.B();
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
        if (zBooleanValue && isResumed()) {
            this.g = true;
            w();
            HashMap map = nk2.a;
            b bVarA = nk2.a(TabType.FOR_YOU);
            w parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            bVarA.u(parentFragmentManager, "for_you");
        }
    }

    public final void z(int i2) {
        List<ForYouChannelInfo> list;
        ForYouChannelInfo forYouChannelInfo;
        ForYouChannelResp forYouChannelResp = (ForYouChannelResp) ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) l()).f2048i.getValue();
        ForYouNewFragment forYouNewFragment = null;
        Integer numValueOf = (forYouChannelResp == null || (list = forYouChannelResp.getList()) == null || (forYouChannelInfo = (ForYouChannelInfo) CollectionsKt.R(i2, list)) == null) ? null : Integer.valueOf(forYouChannelInfo.getType());
        if (numValueOf == null || numValueOf.intValue() != 2) {
            Fragment fragmentV = v();
            if (fragmentV instanceof ForYouNewFragment) {
                forYouNewFragment = (ForYouNewFragment) fragmentV;
            }
        }
        for (ForYouNewFragment forYouNewFragment2 : this.j) {
            forYouNewFragment2.r = forYouNewFragment2 == forYouNewFragment;
            forYouNewFragment2.B();
        }
    }
}

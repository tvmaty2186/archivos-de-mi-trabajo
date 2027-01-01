package com.newleaf.app.android.victor.hall;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.InAppMessageParams;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.DeeplinkRecommendJumpInfo;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.common.PlayExitScene;
import com.newleaf.app.android.victor.common.e;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopLogic;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.fcm.FcmPushParam;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchFloatView2;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.hall.discover.fragment.DiscoverHomeFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouHomeFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.view.PreferenceSavedTipView;
import com.newleaf.app.android.victor.library.fragment.LibraryHomeFragment;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.m;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.profile.ProfileFragment;
import com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment;
import com.newleaf.app.android.victor.rewards.WrapperEarnRewardsFragment;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView;
import com.newleaf.app.android.victor.rewards.widget.VipRewardBubbleView;
import com.newleaf.app.android.victor.skin.FestivalSkinBean;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LibraryNestedScrollView;
import com.newleaf.app.android.victor.view.floatview.EarnRewardGuideFloatView;
import com.newleaf.app.android.victor.webReward.PrimaryTabParams;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.a46;
import defpackage.aa4;
import defpackage.bw4;
import defpackage.c46;
import defpackage.c94;
import defpackage.cd1;
import defpackage.d46;
import defpackage.dq8;
import defpackage.ds5;
import defpackage.dt1;
import defpackage.e16;
import defpackage.e46;
import defpackage.eq8;
import defpackage.fr5;
import defpackage.g58;
import defpackage.goa;
import defpackage.h46;
import defpackage.ho3;
import defpackage.i46;
import defpackage.ix3;
import defpackage.j46;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jx5;
import defpackage.k8;
import defpackage.ki1;
import defpackage.l25;
import defpackage.l2c;
import defpackage.l46;
import defpackage.lt8;
import defpackage.m46;
import defpackage.na4;
import defpackage.nk2;
import defpackage.ns;
import defpackage.pq1;
import defpackage.qc4;
import defpackage.qk2;
import defpackage.qs7;
import defpackage.r32;
import defpackage.s2b;
import defpackage.tm9;
import defpackage.u57;
import defpackage.w42;
import defpackage.w46;
import defpackage.wmb;
import defpackage.wq8;
import defpackage.x94;
import defpackage.xa;
import defpackage.xk5;
import defpackage.xxa;
import defpackage.y02;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.yz7;
import defpackage.z36;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/MainFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lk8;", "Lw46;", "<init>", "()V", "h46", "g46", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainFragment extends BaseVMFragment<k8, w46> {
    public static final LinkedHashSet L;
    public wmb A;
    public WebFragment2 B;
    public yt9 C;
    public boolean D;
    public RewardTabStyle E;
    public PopData F;
    public TabType G;
    public Boolean H;
    public final WeakHashMap I;
    public final WeakHashMap J;
    public final ns K;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DiscoverHomeFragment f1992i;
    public ForYouHomeFragment j;
    public BaseEarnRewardsFragment k;
    public boolean l;
    public boolean m;
    public FestivalSkinBean n;
    public final long o;
    public long p;
    public boolean q;
    public boolean r;
    public boolean s;
    public EarnRewardGuideFloatView t;
    public Runnable u;
    public boolean v;
    public ContinuousWatchView2 w;
    public w42 x;
    public View y;
    public boolean z;

    static {
        TabType[] tabTypeArrValues = TabType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (TabType tabType : tabTypeArrValues) {
            linkedHashSet.add("f" + tabType.getItemId());
        }
        L = linkedHashSet;
    }

    public MainFragment() {
        super(true);
        this.g = new ArrayList();
        this.o = 300L;
        this.I = new WeakHashMap();
        this.J = new WeakHashMap();
        this.K = new ns(this, 2);
    }

    public static RewardTabStyle M() {
        l lVar = xxa.a;
        if (lVar.I() == 1 && lVar.b0()) {
            g gVar = g.a;
            if (g.L()) {
                return RewardTabStyle.VIP;
            }
        }
        return lVar.n0() ? RewardTabStyle.SPLIT : RewardTabStyle.NORMAL;
    }

    public static String S(TabType tabType) {
        return y02.i(tabType.getItemId(), "main_primary_fragment_");
    }

    public static final DiscoverHomeFragment v(MainFragment mainFragment) {
        DiscoverHomeFragment discoverHomeFragment = mainFragment.f1992i;
        if (discoverHomeFragment != null) {
            if (!discoverHomeFragment.isAdded()) {
                discoverHomeFragment = null;
            }
            if (discoverHomeFragment != null) {
                return discoverHomeFragment;
            }
        }
        mainFragment.f1992i = null;
        if (mainFragment.isAdded()) {
            Fragment fragmentD = mainFragment.getChildFragmentManager().D(S(TabType.HOME));
            mainFragment.f1992i = fragmentD instanceof DiscoverHomeFragment ? (DiscoverHomeFragment) fragmentD : null;
        }
        return mainFragment.f1992i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    public static final void w(MainFragment mainFragment, TabType tabType) {
        int serial_number;
        String book_id;
        String chapter_id;
        ForYouHomeFragment forYouHomeFragmentK;
        Object next;
        mainFragment.getClass();
        if (!Intrinsics.b(lt8.a.a, "for_you") || (forYouHomeFragmentK = mainFragment.K()) == null) {
            serial_number = 0;
            book_id = "";
            chapter_id = book_id;
        } else {
            ForYouChannelFragment forYouChannelFragment = (ForYouChannelFragment) forYouHomeFragmentK.g.getValue();
            forYouChannelFragment.getClass();
            HallBookBean hallBookBeanW = null;
            try {
                List listF = forYouChannelFragment.getChildFragmentManager().c.f();
                listF.getClass();
                Iterator it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Fragment) next) instanceof ForYouNewFragment));
                Fragment fragment = (Fragment) next;
                if (fragment != null && (fragment instanceof ForYouNewFragment)) {
                    hallBookBeanW = ((ForYouNewFragment) fragment).w();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (hallBookBeanW != null) {
                book_id = hallBookBeanW.getBook_id();
                chapter_id = hallBookBeanW.getChapter_id();
                serial_number = hallBookBeanW.getSerial_number();
            } else {
                serial_number = 0;
                book_id = "";
                chapter_id = book_id;
            }
        }
        int i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
        String str = "home";
        if (i2 != 1) {
            if (i2 == 2) {
                str = "for_you";
            } else if (i2 == 3) {
                str = "library";
            } else if (i2 == 4) {
                str = "earn_rewards_hall";
            } else if (i2 == 5) {
                str = "profile";
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        linkedHashMap.put("_scene_name", Intrinsics.b(cVar.a, "for_you") ? "main_play_scene" : "main_scene");
        linkedHashMap.put("_page_name", cVar.a);
        linkedHashMap.put("_element_name", str);
        linkedHashMap.put("_story_id", book_id);
        yz0.t(linkedHashMap, "_chap_id", chapter_id, serial_number, "_chap_order_id");
        cVar.I("m_widget_click", "", linkedHashMap);
    }

    public static final void x(MainFragment mainFragment, com.google.android.material.tabs.b bVar, boolean z) {
        h46 h46Var;
        View view;
        if (bVar == null || (h46Var = (h46) CollectionsKt.R(bVar.e, mainFragment.g)) == null || (view = bVar.f) == null) {
            return;
        }
        if (Intrinsics.b(mainFragment.H, Boolean.TRUE)) {
            mainFragment.X(view, h46Var, null, z);
            return;
        }
        FestivalSkinBean festivalSkinBean = mainFragment.n;
        if (festivalSkinBean == null) {
            return;
        }
        mainFragment.X(view, h46Var, festivalSkinBean, z);
    }

    public static void z(int i2, View view) {
        if (view instanceof SmartRefreshLayout) {
            ((SmartRefreshLayout) view).n0 = i2;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                childAt.getClass();
                z(i2, childAt);
            }
        }
    }

    public final void A(Fragment fragment, TabType tabType) {
        View view = fragment.getView();
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), (Intrinsics.b(this.H, Boolean.TRUE) && tabType == TabType.FOR_YOU) ? getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_foryou_content_bottom_padding) : 0);
        if (tabType != TabType.FOR_YOU) {
            B(T(), view);
        }
        if (tabType == TabType.HOME) {
            z(T(), view);
        }
    }

    public final void B(int i2, View view) {
        if (view instanceof RecyclerView) {
            v layoutManager = ((RecyclerView) view).getLayoutManager();
            if (layoutManager == null || !layoutManager.canScrollVertically()) {
                return;
            }
            g0((ViewGroup) view, i2);
            return;
        }
        if (view instanceof LibraryNestedScrollView) {
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rlv_library);
            boolean z = view.findViewById(R.id.library_view_pager) != null;
            if (recyclerView != null) {
                g0((ViewGroup) view, 0);
                g0(recyclerView, i2);
                return;
            } else if (z) {
                g0((ViewGroup) view, 0);
                return;
            } else {
                g0((ViewGroup) view, i2);
                return;
            }
        }
        if (view instanceof NestedScrollView) {
            g0((ViewGroup) view, i2);
            return;
        }
        if (view instanceof ScrollView) {
            g0((ViewGroup) view, i2);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                childAt.getClass();
                B(i2, childAt);
            }
        }
    }

    public final void C() {
        if (xxa.a.W()) {
            RewardTabStyle rewardTabStyleM = M();
            RewardTabStyle rewardTabStyle = this.E;
            if (rewardTabStyle != null && rewardTabStyle != rewardTabStyleM) {
                V();
            }
            this.E = rewardTabStyleM;
        }
    }

    public final void D(Fragment fragment) {
        if (fragment.equals(this.f1992i)) {
            this.f1992i = null;
        } else if (fragment.equals(this.j)) {
            this.j = null;
        } else if (fragment.equals(this.k)) {
            this.k = null;
        }
    }

    public final boolean E() {
        h46 h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
        return (h46Var != null ? h46Var.a : null) == TabType.REWARDS;
    }

    public final TabType F() {
        h46 h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
        if (h46Var != null) {
            return h46Var.a;
        }
        return null;
    }

    public final String H() {
        TabType tabTypeF = F();
        int i2 = tabTypeF == null ? -1 : i46.$EnumSwitchMapping$0[tabTypeF.ordinal()];
        if (i2 == 1) {
            return "discover";
        }
        if (i2 == 2) {
            return "for_you";
        }
        if (i2 == 3) {
            return "library_main";
        }
        if (i2 != 4) {
            return i2 != 5 ? "discover" : "profile_main";
        }
        return "earn_rewards";
    }

    public final void I(ImageView imageView, String str, int i2) {
        if (getActivity() == null) {
            return;
        }
        Set set = x94.a;
        x94.g(str, imageView, Integer.valueOf(i2), Integer.valueOf(i2), null, null, false, false, false, null, 8176);
    }

    public final ContinuousWatchView2 J() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        ContinuousWatchView2 continuousWatchView2 = this.w;
        if (continuousWatchView2 == null) {
            continuousWatchView2 = new ContinuousWatchView2(context, null);
            continuousWatchView2.setId(View.generateViewId());
            continuousWatchView2.setVisibility(8);
        }
        this.w = continuousWatchView2;
        if (continuousWatchView2.getParent() == null) {
            ((k8) k()).v.addView(this.w, new FrameLayout.LayoutParams(-1, -2));
        }
        return this.w;
    }

    public final ForYouHomeFragment K() {
        ForYouHomeFragment forYouHomeFragment = this.j;
        if (forYouHomeFragment != null) {
            if (!forYouHomeFragment.isAdded()) {
                forYouHomeFragment = null;
            }
            if (forYouHomeFragment != null) {
                return forYouHomeFragment;
            }
        }
        this.j = null;
        if (isAdded()) {
            Fragment fragmentD = getChildFragmentManager().D(S(TabType.FOR_YOU));
            this.j = fragmentD instanceof ForYouHomeFragment ? (ForYouHomeFragment) fragmentD : null;
        }
        return this.j;
    }

    public final BaseEarnRewardsFragment L() {
        BaseEarnRewardsFragment baseEarnRewardsFragment = this.k;
        if (baseEarnRewardsFragment != null) {
            if (!baseEarnRewardsFragment.isAdded()) {
                baseEarnRewardsFragment = null;
            }
            if (baseEarnRewardsFragment != null) {
                return baseEarnRewardsFragment;
            }
        }
        this.k = null;
        if (isAdded()) {
            Fragment fragmentD = getChildFragmentManager().D(S(TabType.REWARDS));
            this.k = fragmentD instanceof WrapperEarnRewardsFragment ? (WrapperEarnRewardsFragment) fragmentD : null;
        }
        return this.k;
    }

    public final void O() {
        Boolean myListTabSwitch;
        h46 h46Var = new h46(TabType.HOME, R.string.table_home, R.drawable.main_select_main_home, R.drawable.main_select_main_home_night, R.color.hall_table_name_color, R.color.hall_table_name_color_night);
        ArrayList arrayList = this.g;
        arrayList.add(h46Var);
        arrayList.add(new h46(TabType.FOR_YOU, R.string.hall_for_your, R.drawable.main_select_main_foryou_night, R.drawable.main_select_main_foryou_night, R.color.hall_table_name_color, R.color.hall_table_name_color_night));
        UserInfo userInfoB = xxa.a.B();
        if ((userInfoB == null || (myListTabSwitch = userInfoB.getMyListTabSwitch()) == null) ? true : myListTabSwitch.booleanValue()) {
            arrayList.add(new h46(TabType.LIBRARY, R.string.table_library, R.drawable.main_select_main_library, R.drawable.main_select_main_library, R.color.hall_table_name_color, R.color.hall_table_name_color_night));
        }
        MainBottomTabView mainBottomTabView = ((k8) k()).x;
        RewardTabStyle rewardTabStyleM = M();
        mainBottomTabView.getClass();
        int iR = MainBottomTabView.r(rewardTabStyleM);
        arrayList.add(new h46(TabType.REWARDS, R.string.table_rewards, iR, iR, R.color.hall_table_name_color, R.color.hall_table_name_color_night));
        arrayList.add(new h46(TabType.PROFILE, R.string.table_profile, R.drawable.main_select_main_profile, R.drawable.main_select_main_profile_night, R.color.hall_table_name_color, R.color.hall_table_name_color_night));
    }

    public final void P() {
        ((k8) k()).x.L.clear();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            h46 h46Var = (h46) obj;
            com.google.android.material.tabs.b bVarI = ((k8) k()).x.i();
            MainBottomTabView mainBottomTabView = ((k8) k()).x;
            layoutInflaterFrom.getClass();
            mainBottomTabView.getClass();
            View viewInflate = layoutInflaterFrom.inflate(mainBottomTabView.a0 ? R.layout.main_view_main_tab_floating : R.layout.main_view_main_tab, (ViewGroup) null);
            viewInflate.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            TabType tabType = TabType.REWARDS;
            TabType tabType2 = h46Var.a;
            Class cls = Boolean.TYPE;
            if (tabType == tabType2) {
                LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_POINT_UPDATE, cls).observeSticky(this, new d46(this, 19));
            }
            if (TabType.LIBRARY == tabType2) {
                View viewFindViewById = viewInflate.findViewById(R.id.iv_red_point);
                viewFindViewById.getClass();
                viewFindViewById.setVisibility(eq8.a.e(null) ? 0 : 8);
            }
            if (TabType.PROFILE == tabType2) {
                View viewFindViewById2 = viewInflate.findViewById(R.id.iv_red_point);
                viewFindViewById2.getClass();
                MsgRedPointBean msgRedPointBean = eq8.k;
                viewFindViewById2.setVisibility((msgRedPointBean != null ? msgRedPointBean.getFeedBackReplyCount() : 0) > 0 ? 0 : 8);
                LiveEventBus.get(EventBusConfigKt.EVENT_PROFILE_POINT_UPDATE, cls).observeSticky(this, new xa(viewFindViewById2, 24));
            }
            if (TabType.FOR_YOU == tabType2) {
                View viewFindViewById3 = viewInflate.findViewById(R.id.iv_red_point);
                viewFindViewById3.getClass();
                g gVar = g.a;
                viewFindViewById3.setVisibility(g.H() ? 8 : 0);
            }
            bVarI.f = viewInflate;
            bVarI.c();
            MainBottomTabView mainBottomTabView2 = ((k8) k()).x;
            mainBottomTabView2.b(bVarI, mainBottomTabView2.b.isEmpty());
            X(viewInflate, h46Var, this.n, bVarI.a());
        }
        ((k8) k()).x.s();
        ((k8) k()).x.a(new l46(this, i2));
        try {
            ((k8) k()).x.getViewTreeObserver().addOnGlobalLayoutListener(new m46(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void Q(Integer num, String str, boolean z) {
        try {
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1(viewLifecycleOwner, null, num, str, z, this), 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void R(FcmPushParam fcmPushParam) {
        try {
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new MainFragment$jumpForyouTable$lambda$0$$inlined$withOnResumed$1(viewLifecycleOwner, null, this, fcmPushParam), 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int T() {
        if (Intrinsics.b(this.H, Boolean.TRUE)) {
            return getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_occupied_height);
        }
        return 0;
    }

    public final void U() {
        int i2;
        int iIntValue;
        TabType tabType;
        TabType tabTypeF = F();
        ArrayList arrayList = this.g;
        arrayList.clear();
        O();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = -1;
            if (i4 >= size) {
                i3 = -1;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            if (((h46) obj).a == tabTypeF) {
                break;
            } else {
                i3++;
            }
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int size2 = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                if (((h46) obj2).a == TabType.HOME) {
                    i2 = i5;
                    break;
                }
                i5++;
            }
            iIntValue = i2 >= 0 ? i2 : 0;
        }
        this.f1991h = iIntValue;
        ((k8) k()).x.k();
        P();
        com.google.android.material.tabs.b bVarH = ((k8) k()).x.h(this.f1991h);
        int selectedTabPosition = ((k8) k()).x.getSelectedTabPosition();
        int i7 = this.f1991h;
        if (selectedTabPosition != i7) {
            if (bVarH != null) {
                bVarH.b();
            }
        } else {
            h46 h46Var = (h46) CollectionsKt.R(i7, arrayList);
            if (h46Var == null || (tabType = h46Var.a) == null) {
                return;
            }
            b0(tabType);
        }
    }

    public final void V() {
        View view;
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            if (((h46) obj).a == TabType.REWARDS) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        h46 h46Var = (h46) arrayList.get(i2);
        RewardTabStyle rewardTabStyleM = M();
        ((k8) k()).x.getClass();
        int iR = MainBottomTabView.r(rewardTabStyleM);
        TabType tabType = h46Var.a;
        int i4 = h46Var.b;
        int i5 = h46Var.e;
        int i6 = h46Var.f;
        tabType.getClass();
        h46 h46Var2 = new h46(tabType, i4, iR, iR, i5, i6);
        arrayList.set(i2, h46Var2);
        this.E = rewardTabStyleM;
        com.google.android.material.tabs.b bVarH = ((k8) k()).x.h(i2);
        if (bVarH == null || (view = bVarH.f) == null) {
            return;
        }
        FestivalSkinBean festivalSkinBean = this.n;
        com.google.android.material.tabs.b bVarH2 = ((k8) k()).x.h(i2);
        if (bVarH2 != null && bVarH2.a()) {
            z = true;
        }
        X(view, h46Var2, festivalSkinBean, z);
    }

    public final void W() {
        h46 h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
        TabType tabType = h46Var != null ? h46Var.a : null;
        int i2 = tabType == null ? -1 : i46.$EnumSwitchMapping$0[tabType.ordinal()];
        String str = "discover";
        if (i2 != 1) {
            if (i2 == 2) {
                str = "for_you";
            } else if (i2 == 3) {
                str = "library_main";
            } else if (i2 == 4) {
                str = "earn_rewards";
            } else if (i2 == 5) {
                str = "profile_main";
            }
        }
        u57.l("main_scene", str, "show", null, null, null, null, 0, 248);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0190  */
    /* JADX WARN: Code duplicated, block: B:90:0x0194  */
    public final void X(View view, h46 h46Var, FestivalSkinBean festivalSkinBean, boolean z) {
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_tab);
        TextView textView = (TextView) view.findViewById(R.id.tv_tab);
        int i2 = h46Var.b;
        int i3 = h46Var.f;
        textView.setText(i2);
        TabType tabType = h46Var.a;
        RewardTabStyle rewardTabStyleM = tabType == TabType.REWARDS ? M() : RewardTabStyle.NORMAL;
        MainBottomTabView mainBottomTabView = ((k8) k()).x;
        int i4 = h46Var.b;
        mainBottomTabView.getClass();
        tabType.getClass();
        rewardTabStyleM.getClass();
        if (!mainBottomTabView.a0) {
            if (festivalSkinBean == null) {
                imageView.setImageResource(h46Var.d);
                textView.setTextColor(pq1.getColorStateList(AppConfig.INSTANCE.getApplication(), i3));
                return;
            }
            textView.setTextColor(pq1.getColorStateList(AppConfig.INSTANCE.getApplication(), i3));
            int i5 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
            if (i5 == 1) {
                imageView.getClass();
                FestivalSkinBean.HomeTabbar home_tabbar = festivalSkinBean.getHome_tabbar();
                I(imageView, z ? home_tabbar.getV_img_tabselect_home() : home_tabbar.getV_img_tabunselect_home(), z ? R.drawable.icon_home_night : R.drawable.icon_home2);
                return;
            }
            if (i5 == 2) {
                imageView.getClass();
                FestivalSkinBean.HomeTabbar home_tabbar2 = festivalSkinBean.getHome_tabbar();
                I(imageView, z ? home_tabbar2.getV_img_tabselect_foryou() : home_tabbar2.getV_img_tabunselect_foryou(), z ? R.drawable.icon_foryou_night : R.drawable.icon_foryou2);
                return;
            }
            if (i5 == 3) {
                imageView.getClass();
                FestivalSkinBean.HomeTabbar home_tabbar3 = festivalSkinBean.getHome_tabbar();
                I(imageView, z ? home_tabbar3.getV_img_tabselect_library() : home_tabbar3.getV_img_tabunselect_library(), z ? R.drawable.icon_library_pre : R.drawable.icon_library);
                return;
            } else {
                if (i5 == 4) {
                    int i6 = xxa.a.n0() ? R.drawable.icon_tab_earn_reward_night_split : R.drawable.icon_tab_earn_reward_night;
                    imageView.getClass();
                    FestivalSkinBean.HomeTabbar home_tabbar4 = festivalSkinBean.getHome_tabbar();
                    I(imageView, z ? home_tabbar4.getV_img_tabselect_rewards() : home_tabbar4.getV_img_tabunselect_rewards(), i6);
                    return;
                }
                if (i5 != 5) {
                    return;
                }
                imageView.getClass();
                FestivalSkinBean.HomeTabbar home_tabbar5 = festivalSkinBean.getHome_tabbar();
                I(imageView, z ? home_tabbar5.getV_img_tabselect_profile() : home_tabbar5.getV_img_tabunselect_profile(), z ? R.drawable.icon_profile_night : R.drawable.icon_profile2);
                return;
            }
        }
        ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_tab);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_tab);
        view.setSelected(z);
        imageView2.setSelected(z);
        textView2.setSelected(z);
        textView2.setText(i4);
        view.setBackgroundResource(android.R.color.transparent);
        View viewFindViewById = view.findViewById(R.id.v_selected_background);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        imageView2.clearColorFilter();
        int i7 = a46.$EnumSwitchMapping$1[tabType.ordinal()];
        int i8 = R.drawable.ic_home_tab_night_v2;
        if (i7 != 1) {
            if (i7 == 2) {
                i8 = z ? R.drawable.ic_foryou_tab_night_v2 : R.drawable.ic_foryou_tab_v2;
            } else if (i7 == 3) {
                i8 = z ? R.drawable.ic_mylist_tab_night_v2 : R.drawable.ic_mylist_tab_v2;
            } else if (i7 == 4) {
                int i9 = a46.$EnumSwitchMapping$0[rewardTabStyleM.ordinal()];
                if (i9 == 1) {
                    i8 = z ? R.drawable.ic_rewards_vip_tab_night_v2 : R.drawable.ic_rewards_vip_tab_v2;
                } else if (i9 != 2) {
                    if (i9 != 3) {
                        l2c.g();
                        return;
                    } else if (z) {
                        i8 = R.drawable.ic_rewards_tab_night_v2;
                    } else {
                        i8 = R.drawable.ic_rewards_tab_v2;
                    }
                } else if (z) {
                    i8 = R.drawable.ic_rewards_tab_night_v2;
                } else {
                    i8 = R.drawable.ic_rewards_tab_v2;
                }
            } else if (i7 == 5) {
                i8 = z ? R.drawable.ic_profile_tab_night_v2 : R.drawable.ic_profile_tab_v2;
            }
        } else if (!z) {
            i8 = R.drawable.ic_home_tab_v2;
        }
        imageView2.setImageResource(i8);
    }

    public final void Y(int i2) {
        com.google.android.material.tabs.b bVarH;
        View view;
        try {
            if (xxa.a.I() == 1) {
                return;
            }
            int i3 = 0;
            if (i2 > 0) {
                ((k8) k()).z.setCoinsNum(String.valueOf(i2));
                EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = ((k8) k()).z;
                if (earnRewardBubbleAnimatorView.v == null && earnRewardBubbleAnimatorView.w == null && earnRewardBubbleAnimatorView.getVisibility() != 0) {
                    earnRewardBubbleAnimatorView.setVisibility(0);
                    earnRewardBubbleAnimatorView.w();
                }
            } else {
                ((k8) k()).z.v();
            }
            ArrayList arrayList = this.g;
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i3 = -1;
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                if (((h46) obj).a == TabType.REWARDS) {
                    break;
                } else {
                    i3 = i5;
                }
            }
            if (i3 == -1 || (bVarH = ((k8) k()).x.h(i3)) == null || (view = bVarH.f) == null) {
                return;
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_red_point);
            if (i2 > 0) {
                imageView.getClass();
                if (imageView.getVisibility() == 0) {
                    imageView.setVisibility(8);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:102:0x020e  */
    /* JADX WARN: Code duplicated, block: B:105:0x021a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0227  */
    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:110:0x022e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0232  */
    /* JADX WARN: Code duplicated, block: B:114:0x023a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096 A[Catch: Exception -> 0x01cc, TRY_LEAVE, TryCatch #0 {Exception -> 0x01cc, blocks: (B:43:0x0090, B:45:0x0096), top: B:120:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010b A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010f A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0154 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    /* JADX WARN: Code duplicated, block: B:72:0x015e A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0169 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0180 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ad A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c8 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:47:0x00b6, B:52:0x00d8, B:54:0x00dc, B:56:0x00f7, B:57:0x010b, B:58:0x010e, B:59:0x010f, B:60:0x0112, B:61:0x0113, B:64:0x0126, B:67:0x014a, B:69:0x0154, B:72:0x015e, B:73:0x0163, B:75:0x0169, B:77:0x0175, B:78:0x0178, B:80:0x0180, B:82:0x0186, B:86:0x01a9, B:88:0x01ad, B:89:0x01c8, B:90:0x01cb, B:93:0x01d0, B:94:0x01d5), top: B:122:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0096, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x00dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00f7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0126, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x01ad, please report this as an issue */
    public final void Z() {
        WatchTaskConfig watchTaskConfigD;
        boolean zBooleanValue;
        h46 h46Var;
        TabType tabType;
        int i2;
        g58 g58Var;
        int i3;
        AttributeSet attributeSet;
        EarnRewardGuideFloatView earnRewardGuideFloatView;
        EarnRewardGuideFloatView earnRewardGuideFloatView2;
        Context context;
        int i4;
        EarnRewardGuideFloatView earnRewardGuideFloatView3;
        EarnRewardGuideFloatView earnRewardGuideFloatView4;
        g58 g58Var2;
        long jLongValue;
        zy5 zy5Var;
        String strE;
        List listSplit$default;
        String str;
        Iterator it;
        int i5;
        WatchVideoTask watchVideoTaskE;
        int close_num;
        g58 g58Var3;
        g58 g58Var4;
        g58 g58Var5;
        UserSysConfigInfo userSysConfigInfoT;
        l lVar = xxa.a;
        if (lVar.P()) {
            g gVar = g.a;
            if (g.o()) {
                Lazy lazy = q.a;
                if (q.d() != null) {
                    watchTaskConfigD = q.d();
                    zBooleanValue = true;
                    if (watchTaskConfigD != null) {
                        h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
                        if (h46Var != null) {
                            tabType = h46Var.a;
                        } else {
                            tabType = null;
                        }
                        if (tabType == null) {
                            i2 = -1;
                        } else {
                            i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
                        }
                        if (i2 == 1) {
                            k.k.getClass();
                            g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            zBooleanValue = g58Var.a("video_float_switch", false).booleanValue();
                        } else if (i2 == 2) {
                            zBooleanValue = false;
                        } else if (i2 == 3) {
                            userSysConfigInfoT = k.k.t();
                            if (userSysConfigInfoT != null) {
                                zBooleanValue = userSysConfigInfoT.getWatchVideoFloatSwitchMylist();
                            } else {
                                zBooleanValue = false;
                            }
                        } else if (i2 != 4) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            i3 = 6;
                            g gVar2 = g.a;
                            g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            jLongValue = g58Var2.d(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A()).longValue();
                            int iA = ji1.a(jLongValue);
                            attributeSet = null;
                            zy5Var = zy5.a;
                            zy5Var.f("FloatControl", "floating hiddenTime-->" + jLongValue + ", calcOffsetDay-->" + iA);
                            if (jLongValue != 0) {
                            }
                            if (jLongValue != 0) {
                                g58Var4 = g.b;
                                if (g58Var4 == null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                g58Var4.j("earn_reward_manual_close_float_time_record_" + lVar.A(), "");
                                g58Var5 = g.b;
                                if (g58Var5 == null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                g58Var5.i(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A());
                            }
                            strE = g.e();
                            zy5Var.f("FloatControl", "floating closeTime-->".concat(strE));
                            if (strE.length() != 0) {
                                listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                                zy5Var.f("FloatControl", "floating closeTimeList-->" + listSplit$default);
                                str = (String) CollectionsKt.W(listSplit$default);
                                if (str != null) {
                                    if (ji1.a(Long.parseLong(str)) == 0) {
                                        zy5Var.f("FloatControl", "floating close on same day, can not show");
                                    } else {
                                        it = listSplit$default.iterator();
                                        i5 = 0;
                                        while (it.hasNext()) {
                                            if (((String) it.next()).length() > 0) {
                                                i5++;
                                            }
                                        }
                                        Lazy lazy2 = q.a;
                                        watchVideoTaskE = q.e();
                                        if (watchVideoTaskE != null) {
                                            close_num = watchVideoTaskE.getClose_num();
                                        } else {
                                            close_num = 0;
                                        }
                                        zy5.a.f("FloatControl", "floating closeCount-->" + i5 + ", limitCount-->" + close_num);
                                        if (close_num != 0) {
                                            g58Var3 = g.b;
                                            if (g58Var3 == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            g58Var3.i(System.currentTimeMillis(), "earn_reward_guide_float_hidden_start_time_record_" + xxa.a.A());
                                        }
                                    }
                                }
                            }
                            earnRewardGuideFloatView = this.t;
                            if (earnRewardGuideFloatView == null) {
                                if (earnRewardGuideFloatView.getVisibility() == 0) {
                                    return;
                                }
                                earnRewardGuideFloatView2 = this.t;
                                if (earnRewardGuideFloatView2 != null) {
                                    earnRewardGuideFloatView2.setVisibility(0);
                                }
                                W();
                                return;
                            }
                            context = getContext();
                            if (context != null) {
                                i4 = 0;
                                this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                                ((k8) k()).u.addView(this.t);
                                earnRewardGuideFloatView3 = this.t;
                                if (earnRewardGuideFloatView3 != null) {
                                    earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                                }
                                earnRewardGuideFloatView4 = this.t;
                                if (earnRewardGuideFloatView4 != null) {
                                    earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                                }
                                W();
                                return;
                            }
                            return;
                            zy5.a.e("FloatControl", "floating control exception==>" + e);
                            earnRewardGuideFloatView = this.t;
                            if (earnRewardGuideFloatView == null) {
                                if (earnRewardGuideFloatView.getVisibility() == 0) {
                                    return;
                                }
                                earnRewardGuideFloatView2 = this.t;
                                if (earnRewardGuideFloatView2 != null) {
                                    earnRewardGuideFloatView2.setVisibility(0);
                                }
                                W();
                                return;
                            }
                            context = getContext();
                            if (context != null) {
                                i4 = 0;
                                this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                                ((k8) k()).u.addView(this.t);
                                earnRewardGuideFloatView3 = this.t;
                                if (earnRewardGuideFloatView3 != null) {
                                    earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                                }
                                earnRewardGuideFloatView4 = this.t;
                                if (earnRewardGuideFloatView4 != null) {
                                    earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                                }
                                W();
                                return;
                            }
                            return;
                        }
                    } else {
                        h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
                        if (h46Var != null) {
                            tabType = h46Var.a;
                        } else {
                            tabType = null;
                        }
                        if (tabType == null) {
                            i2 = -1;
                        } else {
                            i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
                        }
                        if (i2 == 1) {
                            k.k.getClass();
                            g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            zBooleanValue = g58Var.a("video_float_switch", false).booleanValue();
                        } else if (i2 == 2) {
                            zBooleanValue = false;
                        } else if (i2 == 3) {
                            userSysConfigInfoT = k.k.t();
                            if (userSysConfigInfoT != null) {
                                zBooleanValue = userSysConfigInfoT.getWatchVideoFloatSwitchMylist();
                            } else {
                                zBooleanValue = false;
                            }
                        } else if (i2 != 4) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            i3 = 6;
                            g gVar3 = g.a;
                            g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            jLongValue = g58Var2.d(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A()).longValue();
                            int iA2 = ji1.a(jLongValue);
                            attributeSet = null;
                            zy5Var = zy5.a;
                            zy5Var.f("FloatControl", "floating hiddenTime-->" + jLongValue + ", calcOffsetDay-->" + iA2);
                            if (jLongValue != 0) {
                            }
                            if (jLongValue != 0) {
                                g58Var4 = g.b;
                                if (g58Var4 == null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                g58Var4.j("earn_reward_manual_close_float_time_record_" + lVar.A(), "");
                                g58Var5 = g.b;
                                if (g58Var5 == null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                g58Var5.i(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A());
                            }
                            strE = g.e();
                            zy5Var.f("FloatControl", "floating closeTime-->".concat(strE));
                            if (strE.length() != 0) {
                                listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                                zy5Var.f("FloatControl", "floating closeTimeList-->" + listSplit$default);
                                str = (String) CollectionsKt.W(listSplit$default);
                                if (str != null) {
                                    if (ji1.a(Long.parseLong(str)) == 0) {
                                        zy5Var.f("FloatControl", "floating close on same day, can not show");
                                    } else {
                                        it = listSplit$default.iterator();
                                        i5 = 0;
                                        while (it.hasNext()) {
                                            if (((String) it.next()).length() > 0) {
                                                i5++;
                                            }
                                        }
                                        Lazy lazy3 = q.a;
                                        watchVideoTaskE = q.e();
                                        if (watchVideoTaskE != null) {
                                            close_num = watchVideoTaskE.getClose_num();
                                        } else {
                                            close_num = 0;
                                        }
                                        zy5.a.f("FloatControl", "floating closeCount-->" + i5 + ", limitCount-->" + close_num);
                                        if (close_num != 0) {
                                            g58Var3 = g.b;
                                            if (g58Var3 == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            g58Var3.i(System.currentTimeMillis(), "earn_reward_guide_float_hidden_start_time_record_" + xxa.a.A());
                                        }
                                    }
                                }
                            }
                            earnRewardGuideFloatView = this.t;
                            if (earnRewardGuideFloatView == null) {
                                if (earnRewardGuideFloatView.getVisibility() == 0) {
                                    return;
                                }
                                earnRewardGuideFloatView2 = this.t;
                                if (earnRewardGuideFloatView2 != null) {
                                    earnRewardGuideFloatView2.setVisibility(0);
                                }
                                W();
                                return;
                            }
                            context = getContext();
                            if (context != null) {
                                i4 = 0;
                                this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                                ((k8) k()).u.addView(this.t);
                                earnRewardGuideFloatView3 = this.t;
                                if (earnRewardGuideFloatView3 != null) {
                                    earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                                }
                                earnRewardGuideFloatView4 = this.t;
                                if (earnRewardGuideFloatView4 != null) {
                                    earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                                }
                                W();
                                return;
                            }
                            return;
                            zy5.a.e("FloatControl", "floating control exception==>" + e);
                            earnRewardGuideFloatView = this.t;
                            if (earnRewardGuideFloatView == null) {
                                if (earnRewardGuideFloatView.getVisibility() == 0) {
                                    return;
                                }
                                earnRewardGuideFloatView2 = this.t;
                                if (earnRewardGuideFloatView2 != null) {
                                    earnRewardGuideFloatView2.setVisibility(0);
                                }
                                W();
                                return;
                            }
                            context = getContext();
                            if (context != null) {
                                i4 = 0;
                                this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                                ((k8) k()).u.addView(this.t);
                                earnRewardGuideFloatView3 = this.t;
                                if (earnRewardGuideFloatView3 != null) {
                                    earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                                }
                                earnRewardGuideFloatView4 = this.t;
                                if (earnRewardGuideFloatView4 != null) {
                                    earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                                }
                                W();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (!lVar.P()) {
                Lazy lazy4 = q.a;
                if (q.d() != null) {
                    watchTaskConfigD = q.d();
                    zBooleanValue = true;
                    if ((watchTaskConfigD != null || watchTaskConfigD.getFinished() != 1) && !EarnRewardGuideFloatView.D) {
                        h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
                        if (h46Var != null) {
                            tabType = h46Var.a;
                        } else {
                            tabType = null;
                        }
                        if (tabType == null) {
                            i2 = -1;
                        } else {
                            i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
                        }
                        if (i2 == 1) {
                            k.k.getClass();
                            g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            zBooleanValue = g58Var.a("video_float_switch", false).booleanValue();
                        } else if (i2 == 2) {
                            zBooleanValue = false;
                        } else if (i2 == 3) {
                            userSysConfigInfoT = k.k.t();
                            if (userSysConfigInfoT != null) {
                                zBooleanValue = userSysConfigInfoT.getWatchVideoFloatSwitchMylist();
                            } else {
                                zBooleanValue = false;
                            }
                        } else if (i2 != 4 || i2 == 5) {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            i3 = 6;
                            try {
                                g gVar4 = g.a;
                                g58Var2 = g.b;
                                try {
                                    if (g58Var2 == null) {
                                        Intrinsics.h("preferences");
                                        throw null;
                                    }
                                    jLongValue = g58Var2.d(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A()).longValue();
                                    int iA3 = ji1.a(jLongValue);
                                    attributeSet = null;
                                    zy5Var = zy5.a;
                                    zy5Var.f("FloatControl", "floating hiddenTime-->" + jLongValue + ", calcOffsetDay-->" + iA3);
                                    if (jLongValue != 0 || iA3 > 7) {
                                        if (jLongValue != 0) {
                                            g58Var4 = g.b;
                                            if (g58Var4 == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            g58Var4.j("earn_reward_manual_close_float_time_record_" + lVar.A(), "");
                                            g58Var5 = g.b;
                                            if (g58Var5 == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            g58Var5.i(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A());
                                        }
                                        strE = g.e();
                                        zy5Var.f("FloatControl", "floating closeTime-->".concat(strE));
                                        if (strE.length() != 0) {
                                            listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                                            zy5Var.f("FloatControl", "floating closeTimeList-->" + listSplit$default);
                                            str = (String) CollectionsKt.W(listSplit$default);
                                            if (str != null) {
                                                if (ji1.a(Long.parseLong(str)) == 0) {
                                                    zy5Var.f("FloatControl", "floating close on same day, can not show");
                                                } else {
                                                    it = listSplit$default.iterator();
                                                    i5 = 0;
                                                    while (it.hasNext()) {
                                                        if (((String) it.next()).length() > 0) {
                                                            i5++;
                                                        }
                                                    }
                                                    Lazy lazy5 = q.a;
                                                    watchVideoTaskE = q.e();
                                                    if (watchVideoTaskE != null) {
                                                        close_num = watchVideoTaskE.getClose_num();
                                                    } else {
                                                        close_num = 0;
                                                    }
                                                    zy5.a.f("FloatControl", "floating closeCount-->" + i5 + ", limitCount-->" + close_num);
                                                    if (close_num != 0 && i5 > close_num) {
                                                        g58Var3 = g.b;
                                                        if (g58Var3 == null) {
                                                            Intrinsics.h("preferences");
                                                            throw null;
                                                        }
                                                        g58Var3.i(System.currentTimeMillis(), "earn_reward_guide_float_hidden_start_time_record_" + xxa.a.A());
                                                    }
                                                }
                                            }
                                        }
                                        earnRewardGuideFloatView = this.t;
                                        if (earnRewardGuideFloatView == null) {
                                            if (earnRewardGuideFloatView.getVisibility() == 0) {
                                                return;
                                            }
                                            earnRewardGuideFloatView2 = this.t;
                                            if (earnRewardGuideFloatView2 != null) {
                                                earnRewardGuideFloatView2.setVisibility(0);
                                            }
                                            W();
                                            return;
                                        }
                                        context = getContext();
                                        if (context != null) {
                                            i4 = 0;
                                            this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                                            ((k8) k()).u.addView(this.t);
                                            earnRewardGuideFloatView3 = this.t;
                                            if (earnRewardGuideFloatView3 != null) {
                                                earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                                            }
                                            earnRewardGuideFloatView4 = this.t;
                                            if (earnRewardGuideFloatView4 != null) {
                                                earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                                            }
                                            W();
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    zy5.a.e("FloatControl", "floating control exception==>" + e);
                                }
                            } catch (Exception e2) {
                                e = e2;
                                attributeSet = null;
                            }
                            zy5.a.e("FloatControl", "floating control exception==>" + e);
                            earnRewardGuideFloatView = this.t;
                            if (earnRewardGuideFloatView == null) {
                                if (earnRewardGuideFloatView.getVisibility() == 0) {
                                    return;
                                }
                                earnRewardGuideFloatView2 = this.t;
                                if (earnRewardGuideFloatView2 != null) {
                                    earnRewardGuideFloatView2.setVisibility(0);
                                }
                                W();
                                return;
                            }
                            context = getContext();
                            if (context != null) {
                                i4 = 0;
                                this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                                ((k8) k()).u.addView(this.t);
                                earnRewardGuideFloatView3 = this.t;
                                if (earnRewardGuideFloatView3 != null) {
                                    earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                                }
                                earnRewardGuideFloatView4 = this.t;
                                if (earnRewardGuideFloatView4 != null) {
                                    earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                                }
                                W();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        } else if (!lVar.P()) {
            Lazy lazy6 = q.a;
            if (q.d() != null) {
                watchTaskConfigD = q.d();
                zBooleanValue = true;
                if (watchTaskConfigD != null) {
                    h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
                    if (h46Var != null) {
                        tabType = h46Var.a;
                    } else {
                        tabType = null;
                    }
                    if (tabType == null) {
                        i2 = -1;
                    } else {
                        i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
                    }
                    if (i2 == 1) {
                        k.k.getClass();
                        g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        zBooleanValue = g58Var.a("video_float_switch", false).booleanValue();
                    } else if (i2 == 2) {
                        zBooleanValue = false;
                    } else if (i2 == 3) {
                        userSysConfigInfoT = k.k.t();
                        if (userSysConfigInfoT != null) {
                            zBooleanValue = userSysConfigInfoT.getWatchVideoFloatSwitchMylist();
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (i2 != 4) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        i3 = 6;
                        g gVar5 = g.a;
                        g58Var2 = g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        jLongValue = g58Var2.d(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A()).longValue();
                        int iA4 = ji1.a(jLongValue);
                        attributeSet = null;
                        zy5Var = zy5.a;
                        zy5Var.f("FloatControl", "floating hiddenTime-->" + jLongValue + ", calcOffsetDay-->" + iA4);
                        if (jLongValue != 0) {
                        }
                        if (jLongValue != 0) {
                            g58Var4 = g.b;
                            if (g58Var4 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var4.j("earn_reward_manual_close_float_time_record_" + lVar.A(), "");
                            g58Var5 = g.b;
                            if (g58Var5 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var5.i(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A());
                        }
                        strE = g.e();
                        zy5Var.f("FloatControl", "floating closeTime-->".concat(strE));
                        if (strE.length() != 0) {
                            listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                            zy5Var.f("FloatControl", "floating closeTimeList-->" + listSplit$default);
                            str = (String) CollectionsKt.W(listSplit$default);
                            if (str != null) {
                                if (ji1.a(Long.parseLong(str)) == 0) {
                                    zy5Var.f("FloatControl", "floating close on same day, can not show");
                                } else {
                                    it = listSplit$default.iterator();
                                    i5 = 0;
                                    while (it.hasNext()) {
                                        if (((String) it.next()).length() > 0) {
                                            i5++;
                                        }
                                    }
                                    Lazy lazy7 = q.a;
                                    watchVideoTaskE = q.e();
                                    if (watchVideoTaskE != null) {
                                        close_num = watchVideoTaskE.getClose_num();
                                    } else {
                                        close_num = 0;
                                    }
                                    zy5.a.f("FloatControl", "floating closeCount-->" + i5 + ", limitCount-->" + close_num);
                                    if (close_num != 0) {
                                        g58Var3 = g.b;
                                        if (g58Var3 == null) {
                                            Intrinsics.h("preferences");
                                            throw null;
                                        }
                                        g58Var3.i(System.currentTimeMillis(), "earn_reward_guide_float_hidden_start_time_record_" + xxa.a.A());
                                    }
                                }
                            }
                        }
                        earnRewardGuideFloatView = this.t;
                        if (earnRewardGuideFloatView == null) {
                            if (earnRewardGuideFloatView.getVisibility() == 0) {
                                return;
                            }
                            earnRewardGuideFloatView2 = this.t;
                            if (earnRewardGuideFloatView2 != null) {
                                earnRewardGuideFloatView2.setVisibility(0);
                            }
                            W();
                            return;
                        }
                        context = getContext();
                        if (context != null) {
                            i4 = 0;
                            this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                            ((k8) k()).u.addView(this.t);
                            earnRewardGuideFloatView3 = this.t;
                            if (earnRewardGuideFloatView3 != null) {
                                earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                            }
                            earnRewardGuideFloatView4 = this.t;
                            if (earnRewardGuideFloatView4 != null) {
                                earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                            }
                            W();
                            return;
                        }
                        return;
                        zy5.a.e("FloatControl", "floating control exception==>" + e);
                        earnRewardGuideFloatView = this.t;
                        if (earnRewardGuideFloatView == null) {
                            if (earnRewardGuideFloatView.getVisibility() == 0) {
                                return;
                            }
                            earnRewardGuideFloatView2 = this.t;
                            if (earnRewardGuideFloatView2 != null) {
                                earnRewardGuideFloatView2.setVisibility(0);
                            }
                            W();
                            return;
                        }
                        context = getContext();
                        if (context != null) {
                            i4 = 0;
                            this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                            ((k8) k()).u.addView(this.t);
                            earnRewardGuideFloatView3 = this.t;
                            if (earnRewardGuideFloatView3 != null) {
                                earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                            }
                            earnRewardGuideFloatView4 = this.t;
                            if (earnRewardGuideFloatView4 != null) {
                                earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                            }
                            W();
                            return;
                        }
                        return;
                    }
                } else {
                    h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
                    if (h46Var != null) {
                        tabType = h46Var.a;
                    } else {
                        tabType = null;
                    }
                    if (tabType == null) {
                        i2 = -1;
                    } else {
                        i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
                    }
                    if (i2 == 1) {
                        k.k.getClass();
                        g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        zBooleanValue = g58Var.a("video_float_switch", false).booleanValue();
                    } else if (i2 == 2) {
                        zBooleanValue = false;
                    } else if (i2 == 3) {
                        userSysConfigInfoT = k.k.t();
                        if (userSysConfigInfoT != null) {
                            zBooleanValue = userSysConfigInfoT.getWatchVideoFloatSwitchMylist();
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (i2 != 4) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        i3 = 6;
                        g gVar6 = g.a;
                        g58Var2 = g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        jLongValue = g58Var2.d(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A()).longValue();
                        int iA5 = ji1.a(jLongValue);
                        attributeSet = null;
                        zy5Var = zy5.a;
                        zy5Var.f("FloatControl", "floating hiddenTime-->" + jLongValue + ", calcOffsetDay-->" + iA5);
                        if (jLongValue != 0) {
                        }
                        if (jLongValue != 0) {
                            g58Var4 = g.b;
                            if (g58Var4 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var4.j("earn_reward_manual_close_float_time_record_" + lVar.A(), "");
                            g58Var5 = g.b;
                            if (g58Var5 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var5.i(0L, "earn_reward_guide_float_hidden_start_time_record_" + lVar.A());
                        }
                        strE = g.e();
                        zy5Var.f("FloatControl", "floating closeTime-->".concat(strE));
                        if (strE.length() != 0) {
                            listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                            zy5Var.f("FloatControl", "floating closeTimeList-->" + listSplit$default);
                            str = (String) CollectionsKt.W(listSplit$default);
                            if (str != null) {
                                if (ji1.a(Long.parseLong(str)) == 0) {
                                    zy5Var.f("FloatControl", "floating close on same day, can not show");
                                } else {
                                    it = listSplit$default.iterator();
                                    i5 = 0;
                                    while (it.hasNext()) {
                                        if (((String) it.next()).length() > 0) {
                                            i5++;
                                        }
                                    }
                                    Lazy lazy8 = q.a;
                                    watchVideoTaskE = q.e();
                                    if (watchVideoTaskE != null) {
                                        close_num = watchVideoTaskE.getClose_num();
                                    } else {
                                        close_num = 0;
                                    }
                                    zy5.a.f("FloatControl", "floating closeCount-->" + i5 + ", limitCount-->" + close_num);
                                    if (close_num != 0) {
                                        g58Var3 = g.b;
                                        if (g58Var3 == null) {
                                            Intrinsics.h("preferences");
                                            throw null;
                                        }
                                        g58Var3.i(System.currentTimeMillis(), "earn_reward_guide_float_hidden_start_time_record_" + xxa.a.A());
                                    }
                                }
                            }
                        }
                        earnRewardGuideFloatView = this.t;
                        if (earnRewardGuideFloatView == null) {
                            if (earnRewardGuideFloatView.getVisibility() == 0) {
                                return;
                            }
                            earnRewardGuideFloatView2 = this.t;
                            if (earnRewardGuideFloatView2 != null) {
                                earnRewardGuideFloatView2.setVisibility(0);
                            }
                            W();
                            return;
                        }
                        context = getContext();
                        if (context != null) {
                            i4 = 0;
                            this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                            ((k8) k()).u.addView(this.t);
                            earnRewardGuideFloatView3 = this.t;
                            if (earnRewardGuideFloatView3 != null) {
                                earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                            }
                            earnRewardGuideFloatView4 = this.t;
                            if (earnRewardGuideFloatView4 != null) {
                                earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                            }
                            W();
                            return;
                        }
                        return;
                        zy5.a.e("FloatControl", "floating control exception==>" + e);
                        earnRewardGuideFloatView = this.t;
                        if (earnRewardGuideFloatView == null) {
                            if (earnRewardGuideFloatView.getVisibility() == 0) {
                                return;
                            }
                            earnRewardGuideFloatView2 = this.t;
                            if (earnRewardGuideFloatView2 != null) {
                                earnRewardGuideFloatView2.setVisibility(0);
                            }
                            W();
                            return;
                        }
                        context = getContext();
                        if (context != null) {
                            i4 = 0;
                            this.t = new EarnRewardGuideFloatView(context, attributeSet, i3, i4);
                            ((k8) k()).u.addView(this.t);
                            earnRewardGuideFloatView3 = this.t;
                            if (earnRewardGuideFloatView3 != null) {
                                earnRewardGuideFloatView3.setJumpClick(new e46(this, context, i4));
                            }
                            earnRewardGuideFloatView4 = this.t;
                            if (earnRewardGuideFloatView4 != null) {
                                earnRewardGuideFloatView4.setCloseClick(new l25(this, 3));
                            }
                            W();
                            return;
                        }
                        return;
                    }
                }
            }
        }
        EarnRewardGuideFloatView earnRewardGuideFloatView5 = this.t;
        if (earnRewardGuideFloatView5 != null) {
            earnRewardGuideFloatView5.setVisibility(8);
        }
    }

    public final void a0(boolean z) {
        try {
            ki1.C(androidx.lifecycle.b.a(this), null, null, new MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1(this, null, this, z), 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final Fragment b0(TabType tabType) {
        w childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        String strS = S(tabType);
        Fragment fragmentD = childFragmentManager.D(strS);
        if (fragmentD != null) {
            if (fragmentD instanceof DiscoverHomeFragment) {
                this.f1992i = (DiscoverHomeFragment) fragmentD;
            } else if (fragmentD instanceof ForYouHomeFragment) {
                this.j = (ForYouHomeFragment) fragmentD;
            } else if (fragmentD instanceof WrapperEarnRewardsFragment) {
                this.k = (BaseEarnRewardsFragment) fragmentD;
            }
        }
        if (childFragmentManager.N()) {
            this.G = tabType;
            return childFragmentManager.D(strS);
        }
        this.G = null;
        Fragment fragmentD2 = childFragmentManager.D(strS);
        if (fragmentD2 == null) {
            int i2 = i46.$EnumSwitchMapping$0[tabType.ordinal()];
            if (i2 == 1) {
                fragmentD2 = new DiscoverHomeFragment();
            } else if (i2 == 2) {
                fragmentD2 = new ForYouHomeFragment();
            } else if (i2 == 3) {
                fragmentD2 = new LibraryHomeFragment();
            } else if (i2 != 4) {
                fragmentD2 = i2 != 5 ? new Fragment() : new ProfileFragment();
            } else {
                fragmentD2 = new WrapperEarnRewardsFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("select_tab_index", xxa.a.I() == 1 ? 1 : 0);
                fragmentD2.setArguments(bundle);
            }
        }
        ArrayList arrayList = this.g;
        HashSet hashSet = new HashSet(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            hashSet.add(S(((h46) obj).a));
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.p = true;
        List<Fragment> listF = childFragmentManager.c.f();
        listF.getClass();
        for (Fragment fragment : listF) {
            String tag = fragment.getTag();
            if (tag != null) {
                if (L.contains(tag)) {
                    aVar.k(fragment);
                    D(fragment);
                } else if (kotlin.text.d.y(tag, "main_primary_fragment_", false)) {
                    if (!hashSet.contains(tag)) {
                        aVar.k(fragment);
                        D(fragment);
                    } else if (fragment != fragmentD2) {
                        fragment.setMenuVisibility(false);
                        aVar.j(fragment);
                        aVar.l(fragment, Lifecycle$State.STARTED);
                    }
                }
            }
        }
        fragmentD2.setMenuVisibility(true);
        if (fragmentD2.isAdded()) {
            aVar.m(fragmentD2);
        } else {
            aVar.c(R.id.main_fragment_container, fragmentD2, strS, 1);
        }
        aVar.l(fragmentD2, Lifecycle$State.RESUMED);
        aVar.g();
        if (fragmentD2 instanceof DiscoverHomeFragment) {
            this.f1992i = (DiscoverHomeFragment) fragmentD2;
        } else if (fragmentD2 instanceof ForYouHomeFragment) {
            this.j = (ForYouHomeFragment) fragmentD2;
        } else if (fragmentD2 instanceof WrapperEarnRewardsFragment) {
            this.k = (BaseEarnRewardsFragment) fragmentD2;
        }
        A(fragmentD2, tabType);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            e16.a.b(activity);
        }
        ConstraintLayout constraintLayout = ((k8) k()).r;
        constraintLayout.getClass();
        TabType tabType2 = TabType.FOR_YOU;
        constraintLayout.setVisibility(tabType != tabType2 ? 8 : 0);
        ContinuousWatchView2 continuousWatchView2 = this.w;
        if (tabType == tabType2) {
            if (continuousWatchView2 != null && continuousWatchView2.isAttachedToWindow()) {
                continuousWatchView2.J.removeMessages(256);
                continuousWatchView2.setVisibility(8);
                ContinuousWatchFloatView2 continuousWatchFloatView2 = continuousWatchView2.F;
                if (continuousWatchFloatView2 != null) {
                    continuousWatchFloatView2.setVisibility(8);
                    return fragmentD2;
                }
            }
        } else if (continuousWatchView2 != null) {
            continuousWatchView2.v();
        }
        return fragmentD2;
    }

    public final void c0(TabType tabType) {
        l lVar = xxa.a;
        if (lVar.I() == 1 && lVar.b0()) {
            g gVar = g.a;
            if (g.L() || !lVar.W() || nk2.a(tabType).i(wq8.a(RewardGuideDialog.class))) {
                return;
            }
            l().h(null, null, new MainFragment$showRewardGuideDialog$1(this, tabType, null));
        }
    }

    public final void d0(boolean z) {
        View view = this.y;
        if (view == null) {
            ViewStub viewStub = (ViewStub) ((k8) k()).B.a;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.y = viewInflate;
            if (viewInflate != null) {
                viewInflate.setVisibility(z ? 0 : 8);
            }
        } else {
            view.setVisibility(z ? 0 : 8);
        }
        View view2 = this.y;
        if (view2 != null) {
            view2.setBackgroundColor(pq1.getColor(requireContext(), R.color.color_black));
        }
        View view3 = this.y;
        LottieAnimationView lottieAnimationView = view3 != null ? (LottieAnimationView) view3.findViewById(R.id.lottie_speed_loading) : null;
        if (z) {
            if (lottieAnimationView != null) {
                lottieAnimationView.i();
            }
            ((k8) k()).s.q(false);
            ((k8) k()).z.v();
        } else if (lottieAnimationView != null) {
            lottieAnimationView.d();
        }
        View view4 = this.y;
        if (view4 != null) {
            goa.n(new jx5(22), view4);
        }
    }

    public final void e0() {
        if (xxa.a.Z()) {
            h46 h46Var = (h46) CollectionsKt.R(this.f1991h, this.g);
            TabType tabType = h46Var != null ? h46Var.a : null;
            TabType tabType2 = TabType.HOME;
            if (tabType == tabType2 && !this.m && isResumed()) {
                this.m = true;
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    com.newleaf.app.android.victor.common.b bVarA = nk2.a(tabType2);
                    w supportFragmentManager = activity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    bVarA.u(supportFragmentManager, "discover");
                }
            }
        }
    }

    public final void f0() {
        com.google.android.material.tabs.b bVarH;
        View view;
        View viewFindViewById;
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (((h46) obj).a == TabType.LIBRARY && (bVarH = ((k8) k()).x.h(i2)) != null && (view = bVarH.f) != null && (viewFindViewById = view.findViewById(R.id.iv_red_point)) != null) {
                viewFindViewById.setVisibility(eq8.a.e(null) ? 0 : 8);
                ds5 viewLifecycleOwner = getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                viewFindViewById.post(new bw4(viewLifecycleOwner, 4, viewFindViewById, this));
            }
            i2 = i4;
        }
    }

    public final void g0(ViewGroup viewGroup, int i2) {
        WeakHashMap weakHashMap = this.I;
        Object objValueOf = weakHashMap.get(viewGroup);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(viewGroup.getPaddingBottom());
            weakHashMap.put(viewGroup, objValueOf);
        }
        Integer num = (Integer) objValueOf;
        WeakHashMap weakHashMap2 = this.J;
        Object objValueOf2 = weakHashMap2.get(viewGroup);
        if (objValueOf2 == null) {
            objValueOf2 = Boolean.valueOf(viewGroup.getClipToPadding());
            weakHashMap2.put(viewGroup, objValueOf2);
        }
        Boolean bool = (Boolean) objValueOf2;
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), num.intValue() + i2);
        viewGroup.setClipToPadding(i2 > 0 ? false : bool.booleanValue());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.activity_main;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        FragmentActivity activity;
        O();
        if (!xxa.a.O() || (activity = getActivity()) == null) {
            return;
        }
        activity.getOnBackPressedDispatcher().a(this, new j46(this, activity));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        TabType tabType;
        boolean z = this.l;
        int i2 = -1;
        ArrayList arrayList = this.g;
        if (!z && (xxa.a.r0() || com.newleaf.app.android.victor.deeplink.b.I.w)) {
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                if (((h46) obj).a == TabType.FOR_YOU) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 >= 0) {
            this.f1991h = i2;
        }
        y(false);
        int size2 = arrayList.size();
        int i5 = this.f1991h;
        if (i5 < 0 || i5 >= size2) {
            this.f1991h = 0;
        }
        h46 h46Var = (h46) CollectionsKt.R(this.f1991h, arrayList);
        if (h46Var != null && (tabType = h46Var.a) != null) {
            b0(tabType);
        }
        P();
        ki1.C(androidx.lifecycle.b.a(this), null, null, new MainFragment$initView$$inlined$withOnResumed$1(this, null, this, i2), 3);
        getViewLifecycleOwner().getLifecycle().a(m.a);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().U(this.K, true);
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new d46(this, 17));
        LiveEventBus.get(EventBusConfigKt.EVENT_NOTICE_QUERY_COMPLETE).observeSticky(this, new d46(this, 18));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        getChildFragmentManager().h0(this.K);
        super.onDestroy();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Runnable runnable = this.u;
        if (runnable != null) {
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler != null) {
                mainHandler.removeCallbacks(runnable);
            }
            this.u = null;
        }
        ((w46) l()).f4453h.b = null;
        ((w46) l()).g.setValue(null);
        this.f1992i = null;
        this.j = null;
        this.k = null;
        this.G = null;
        this.z = false;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        w42 w42Var;
        h46 h46Var;
        TabType tabType;
        Object next;
        l lVar = xxa.a;
        if (lVar.W()) {
            e0();
        }
        int i2 = 0;
        if (!this.a) {
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null ? userInfoB.getRenewalFailedMessageSwitch() : false) {
                com.newleaf.app.android.victor.paylib.iap.b bVar = na4.a;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                fragmentActivityRequireActivity.getClass();
                bVar.getClass();
                BillingClient billingClient = com.newleaf.app.android.victor.paylib.iap.a.a;
                InAppMessageParams inAppMessageParamsBuild = InAppMessageParams.newBuilder().addInAppMessageCategoryToShow(2).build();
                inAppMessageParamsBuild.getClass();
                lt8.a.j0(0, "request");
                BillingClient billingClient2 = com.newleaf.app.android.victor.paylib.iap.a.a;
                if (billingClient2 != null) {
                    billingClient2.showInAppMessages(fragmentActivityRequireActivity, inAppMessageParamsBuild, new ho3(24));
                }
            }
        }
        SimpleBookInfo simpleBookInfo = com.newleaf.app.android.victor.deeplink.b.I.k;
        ArrayList arrayList = this.g;
        if (simpleBookInfo != null && ((w42Var = this.x) == null || !w42Var.isShowing())) {
            h46 h46Var2 = (h46) CollectionsKt.R(this.f1991h, arrayList);
            TabType tabType2 = h46Var2 != null ? h46Var2.a : null;
            TabType tabType3 = TabType.HOME;
            if (tabType2 == tabType3) {
                Iterator it = nk2.a(tabType3).b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((qk2) next) instanceof w42));
                if (next != null) {
                    h46Var = (h46) CollectionsKt.R(this.f1991h, arrayList);
                    if (h46Var != null) {
                        tabType = h46Var.a;
                    } else {
                        tabType = null;
                    }
                    if (tabType == TabType.FOR_YOU) {
                        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                        fragmentActivityRequireActivity2.getClass();
                        SimpleBookInfo simpleBookInfo2 = com.newleaf.app.android.victor.deeplink.b.I.k;
                        simpleBookInfo2.getClass();
                        w42 w42Var2 = new w42(fragmentActivityRequireActivity2, simpleBookInfo2, new c46(this, i2));
                        this.x = w42Var2;
                        w42Var2.show();
                        LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                    } else {
                        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                        fragmentActivityRequireActivity3.getClass();
                        SimpleBookInfo simpleBookInfo3 = com.newleaf.app.android.victor.deeplink.b.I.k;
                        simpleBookInfo3.getClass();
                        w42 w42Var3 = new w42(fragmentActivityRequireActivity3, simpleBookInfo3, null);
                        this.x = w42Var3;
                        w42Var3.show();
                    }
                } else {
                    FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
                    fragmentActivityRequireActivity4.getClass();
                    SimpleBookInfo simpleBookInfo4 = com.newleaf.app.android.victor.deeplink.b.I.k;
                    simpleBookInfo4.getClass();
                    this.x = new w42(fragmentActivityRequireActivity4, simpleBookInfo4, null);
                    HashMap map = nk2.a;
                    com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.HOME);
                    w42 w42Var4 = this.x;
                    w42Var4.getClass();
                    bVarA.b(w42Var4);
                }
            } else {
                h46Var = (h46) CollectionsKt.R(this.f1991h, arrayList);
                if (h46Var != null) {
                    tabType = h46Var.a;
                } else {
                    tabType = null;
                }
                if (tabType == TabType.FOR_YOU) {
                    FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
                    fragmentActivityRequireActivity5.getClass();
                    SimpleBookInfo simpleBookInfo5 = com.newleaf.app.android.victor.deeplink.b.I.k;
                    simpleBookInfo5.getClass();
                    w42 w42Var5 = new w42(fragmentActivityRequireActivity5, simpleBookInfo5, new c46(this, i2));
                    this.x = w42Var5;
                    w42Var5.show();
                    LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                } else {
                    FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
                    fragmentActivityRequireActivity6.getClass();
                    SimpleBookInfo simpleBookInfo6 = com.newleaf.app.android.victor.deeplink.b.I.k;
                    simpleBookInfo6.getClass();
                    w42 w42Var6 = new w42(fragmentActivityRequireActivity6, simpleBookInfo6, null);
                    this.x = w42Var6;
                    w42Var6.show();
                }
            }
        }
        TabType tabTypeF = F();
        if (tabTypeF == null) {
            tabTypeF = TabType.HOME;
        }
        c0(tabTypeF);
        C();
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            e16.a.b(activity);
        }
        f0();
        TabType tabType4 = this.G;
        if (tabType4 != null) {
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((h46) obj).a == tabType4) {
                        b0(tabType4);
                        return;
                    }
                }
            }
            this.G = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putInt("curTabPosition", r32.k ? 0 : this.f1991h);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        if (bundle != null) {
            this.l = true;
            this.f1991h = bundle.getInt("curTabPosition");
        }
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_FCM_JUMP_ACTION, FcmPushParam.class).observeSticky(this, new d46(this, 16));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return w46.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        Class cls = Boolean.TYPE;
        LiveEventBus.get(EventBusConfigKt.EVENT_MY_LIST_POINT_UPDATE, cls).observe(getViewLifecycleOwner(), new d46(this, 5));
        f0();
        final int i2 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_DIALOG_SUCCESS).observe(this, new dt1(i2, this, new Ref$ObjectRef()));
        int i3 = 8;
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_APP_RATE_DIALOG, String.class).observe(this, new d46(this, i3));
        int i4 = 9;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_INFO_UPDATE).observe(this, new d46(this, i4));
        int i5 = 10;
        LiveEventBus.get(EventBusConfigKt.EVENT_REWARD_CHECK_IN_SUCCESS).observe(this, new d46(this, i5));
        int i6 = 11;
        LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_CHECK_IN_DIALOG_SHOW, cls).observe(this, new d46(this, i6));
        final int i7 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_CHECK_IN, PopData.class).observeSticky(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.c
            public final /* synthetic */ MainFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r12v15, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r12v17, types: [T, java.lang.Object, java.lang.String] */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ArrayList arrayListO;
                ContinuousWatchView2 continuousWatchView2;
                Object data;
                int i8 = 1;
                switch (i7) {
                    case 0:
                        MainFragment mainFragment = this.b;
                        LinkedHashSet linkedHashSet = MainFragment.L;
                        mainFragment.y(true);
                        Iterator it = nk2.a.entrySet().iterator();
                        while (it.hasNext()) {
                            ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it.next()).getValue()).g();
                        }
                        ContinuousWatchView2 continuousWatchView3 = (ContinuousWatchView2) ((w46) mainFragment.l()).f4453h.b;
                        if (continuousWatchView3 != null) {
                            continuousWatchView3.u();
                        }
                        tm9.b();
                        mainFragment.Y(0);
                        Lazy lazy = s2b.a;
                        if (TextUtils.isEmpty(s2b.k().f("rewardad_empty_ecpm_adunitid", ""))) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.element = "";
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        ref$ObjectRef2.element = "";
                        try {
                            JSONObject jSONObject = new JSONObject(s2b.k().f("rewardad_empty_ecpm_adunitid", ""));
                            ?? OptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
                            OptString.getClass();
                            ref$ObjectRef.element = OptString;
                            ?? OptString2 = jSONObject.optString("adValue");
                            OptString2.getClass();
                            ref$ObjectRef2.element = OptString2;
                            break;
                        } catch (Exception unused) {
                        }
                        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, null, null, new MainFragment$observe$19$1(ref$ObjectRef, ref$ObjectRef2, null));
                        return;
                    case 1:
                        MainFragment mainFragment2 = this.b;
                        qs7 qs7Var = (qs7) obj;
                        LinkedHashSet linkedHashSet2 = MainFragment.L;
                        ArrayList arrayList = e.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj2 = arrayList.get(i9);
                                i9++;
                                if (((PopData) obj2).getCondition() == PopScene.OUT_PLAYER_IN_DISCOVER.getCondition()) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = e.b;
                            if (arrayList3 != null) {
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                arrayList4.removeAll(arrayList2);
                                e.b = arrayList4;
                            }
                            yt9 yt9Var = e.a;
                            arrayListO = e.o(PopScene.OUT_PLAYER_IN_DISCOVER, arrayList2);
                        } else {
                            arrayListO = null;
                        }
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "exit player, web check in pop list==>" + arrayListO);
                        if (arrayListO != null) {
                            int size2 = arrayListO.size();
                            int i10 = 0;
                            while (i10 < size2) {
                                Object obj3 = arrayListO.get(i10);
                                i10++;
                                HashMap map = nk2.a;
                                nk2.a(TabType.HOME).a((qk2) obj3);
                            }
                        }
                        if (qs7Var.c == PlayExitScene.DEEPLINK) {
                            com.newleaf.app.android.victor.deeplink.b.I.G = true;
                        }
                        aa4.g = false;
                        h46 h46Var = (h46) CollectionsKt.R(mainFragment2.f1991h, mainFragment2.g);
                        if ((h46Var != null ? h46Var.a : null) != TabType.FOR_YOU && (continuousWatchView2 = mainFragment2.w) != null) {
                            continuousWatchView2.v();
                        }
                        long j = qs7Var.b;
                        g gVar = g.a;
                        if (!g.o()) {
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.g(xxa.a.A() + "#earn_reward_new_user_has_enter_player", true);
                        }
                        androidx.lifecycle.b.a(mainFragment2).b(new MainFragment$observe$21$2(mainFragment2, null));
                        if (xxa.a.P()) {
                            if (j == 0 || ji1.a(j) >= 1) {
                                dq8 dq8VarB = eq8.a.b();
                                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/redPoint", new MainFragment$observe$21$5(null), new MainFragment$observe$21$6(dq8VarB, mainFragment2, null));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        MainFragment mainFragment3 = this.b;
                        LinkedHashSet linkedHashSet3 = MainFragment.L;
                        Context context = mainFragment3.getContext();
                        if (context == null) {
                            return;
                        }
                        int i11 = PreferenceSavedTipView.B;
                        FrameLayout frameLayout = ((k8) mainFragment3.k()).u;
                        frameLayout.getClass();
                        MainFragment$showPreferenceSavedTipView$1 mainFragment$showPreferenceSavedTipView$1 = new MainFragment$showPreferenceSavedTipView$1(mainFragment3);
                        e46 e46Var = new e46(mainFragment3, context, i8);
                        PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) frameLayout.findViewById(R.id.preference_saved_tip_view);
                        if (preferenceSavedTipView != null) {
                            preferenceSavedTipView.s();
                        }
                        Context context2 = frameLayout.getContext();
                        context2.getClass();
                        PreferenceSavedTipView preferenceSavedTipView2 = new PreferenceSavedTipView(context2, null, 6, 0);
                        preferenceSavedTipView2.setId(R.id.preference_saved_tip_view);
                        preferenceSavedTipView2.setTranslationZ(goa.e(1.0f));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                        layoutParams.setMarginStart(goa.e(16.0f));
                        layoutParams.setMarginEnd(goa.e(16.0f));
                        Context context3 = frameLayout.getContext();
                        context3.getClass();
                        layoutParams.bottomMargin = goa.e(16.0f) + context3.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
                        frameLayout.addView(preferenceSavedTipView2, layoutParams);
                        preferenceSavedTipView2.bringToFront();
                        preferenceSavedTipView2.t = mainFragment$showPreferenceSavedTipView$1;
                        preferenceSavedTipView2.u = e46Var;
                        preferenceSavedTipView2.z = false;
                        preferenceSavedTipView2.A = false;
                        yz7 yz7Var = preferenceSavedTipView2.v;
                        preferenceSavedTipView2.removeCallbacks(yz7Var);
                        preferenceSavedTipView2.postDelayed(yz7Var, 3000L);
                        preferenceSavedTipView2.q();
                        preferenceSavedTipView2.setAlpha(0.0f);
                        preferenceSavedTipView2.setTranslationY(goa.e(12.0f));
                        preferenceSavedTipView2.animate().alpha(1.0f).translationY(0.0f).setDuration(267L).start();
                        return;
                    default:
                        MainFragment mainFragment4 = this.b;
                        PopData popData = (PopData) obj;
                        if (mainFragment4.B != null) {
                            return;
                        }
                        mainFragment4.F = popData;
                        PopLogic popLogic = (popData == null || (data = popData.getData()) == null) ? null : (PopLogic) qc4.a.fromJson(c94.H(data), PopLogic.class);
                        ds5 ds5Var = (ds5) mainFragment4.getViewLifecycleOwnerLiveData().getValue();
                        if (ds5Var == null) {
                            return;
                        }
                        String str = lt8.a.a;
                        yt9 yt9Var2 = mainFragment4.C;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        mainFragment4.C = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new MainFragment$observe$7$1(popLogic, ds5Var, mainFragment4, str, popData, null), 3);
                        return;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_NEW_FORYOU_RED_POINT_SHOW, cls).observeSticky(this, new d46(this, 12));
        LiveEventBus.get(EventBusConfigKt.EVENT_USE_CONFIG_UPDATE).observeSticky(this, new d46(this, 13));
        LiveEventBus.get(EventBusConfigKt.EVENT_WATCH_VIDEO_FINISHED).observe(this, new d46(this, 15));
        LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_BUBBLE_UPDATE, Integer.TYPE).observeSticky(this, new d46(this, 14));
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE, cls).observe(this, new d46(this, 20));
        LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_AVAILABLE_STATE, cls).observe(this, new fr5(i4));
        LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_CHANGE_STATE).observe(this, new fr5(i5));
        LiveEventBus.get(EventBusConfigKt.EVENT_SELECT_MAIN_TABLE_PAGE).observe(this, new d46(this, 21));
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_JUMP_PRIMARY_TAB, PrimaryTabParams.class).observeSticky(this, new d46(this, 22));
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SWITCH_LANGUAGE, cls).observe(this, new fr5(i6));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observeSticky(this, new d46(this, 23));
        final int i8 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.c
            public final /* synthetic */ MainFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r12v15, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r12v17, types: [T, java.lang.Object, java.lang.String] */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ArrayList arrayListO;
                ContinuousWatchView2 continuousWatchView2;
                Object data;
                int i9 = 1;
                switch (i8) {
                    case 0:
                        MainFragment mainFragment = this.b;
                        LinkedHashSet linkedHashSet = MainFragment.L;
                        mainFragment.y(true);
                        Iterator it = nk2.a.entrySet().iterator();
                        while (it.hasNext()) {
                            ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it.next()).getValue()).g();
                        }
                        ContinuousWatchView2 continuousWatchView3 = (ContinuousWatchView2) ((w46) mainFragment.l()).f4453h.b;
                        if (continuousWatchView3 != null) {
                            continuousWatchView3.u();
                        }
                        tm9.b();
                        mainFragment.Y(0);
                        Lazy lazy = s2b.a;
                        if (TextUtils.isEmpty(s2b.k().f("rewardad_empty_ecpm_adunitid", ""))) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.element = "";
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        ref$ObjectRef2.element = "";
                        try {
                            JSONObject jSONObject = new JSONObject(s2b.k().f("rewardad_empty_ecpm_adunitid", ""));
                            ?? OptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
                            OptString.getClass();
                            ref$ObjectRef.element = OptString;
                            ?? OptString2 = jSONObject.optString("adValue");
                            OptString2.getClass();
                            ref$ObjectRef2.element = OptString2;
                            break;
                        } catch (Exception unused) {
                        }
                        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, null, null, new MainFragment$observe$19$1(ref$ObjectRef, ref$ObjectRef2, null));
                        return;
                    case 1:
                        MainFragment mainFragment2 = this.b;
                        qs7 qs7Var = (qs7) obj;
                        LinkedHashSet linkedHashSet2 = MainFragment.L;
                        ArrayList arrayList = e.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj2 = arrayList.get(i10);
                                i10++;
                                if (((PopData) obj2).getCondition() == PopScene.OUT_PLAYER_IN_DISCOVER.getCondition()) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = e.b;
                            if (arrayList3 != null) {
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                arrayList4.removeAll(arrayList2);
                                e.b = arrayList4;
                            }
                            yt9 yt9Var = e.a;
                            arrayListO = e.o(PopScene.OUT_PLAYER_IN_DISCOVER, arrayList2);
                        } else {
                            arrayListO = null;
                        }
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "exit player, web check in pop list==>" + arrayListO);
                        if (arrayListO != null) {
                            int size2 = arrayListO.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj3 = arrayListO.get(i11);
                                i11++;
                                HashMap map = nk2.a;
                                nk2.a(TabType.HOME).a((qk2) obj3);
                            }
                        }
                        if (qs7Var.c == PlayExitScene.DEEPLINK) {
                            com.newleaf.app.android.victor.deeplink.b.I.G = true;
                        }
                        aa4.g = false;
                        h46 h46Var = (h46) CollectionsKt.R(mainFragment2.f1991h, mainFragment2.g);
                        if ((h46Var != null ? h46Var.a : null) != TabType.FOR_YOU && (continuousWatchView2 = mainFragment2.w) != null) {
                            continuousWatchView2.v();
                        }
                        long j = qs7Var.b;
                        g gVar = g.a;
                        if (!g.o()) {
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.g(xxa.a.A() + "#earn_reward_new_user_has_enter_player", true);
                        }
                        androidx.lifecycle.b.a(mainFragment2).b(new MainFragment$observe$21$2(mainFragment2, null));
                        if (xxa.a.P()) {
                            if (j == 0 || ji1.a(j) >= 1) {
                                dq8 dq8VarB = eq8.a.b();
                                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/redPoint", new MainFragment$observe$21$5(null), new MainFragment$observe$21$6(dq8VarB, mainFragment2, null));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        MainFragment mainFragment3 = this.b;
                        LinkedHashSet linkedHashSet3 = MainFragment.L;
                        Context context = mainFragment3.getContext();
                        if (context == null) {
                            return;
                        }
                        int i12 = PreferenceSavedTipView.B;
                        FrameLayout frameLayout = ((k8) mainFragment3.k()).u;
                        frameLayout.getClass();
                        MainFragment$showPreferenceSavedTipView$1 mainFragment$showPreferenceSavedTipView$1 = new MainFragment$showPreferenceSavedTipView$1(mainFragment3);
                        e46 e46Var = new e46(mainFragment3, context, i9);
                        PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) frameLayout.findViewById(R.id.preference_saved_tip_view);
                        if (preferenceSavedTipView != null) {
                            preferenceSavedTipView.s();
                        }
                        Context context2 = frameLayout.getContext();
                        context2.getClass();
                        PreferenceSavedTipView preferenceSavedTipView2 = new PreferenceSavedTipView(context2, null, 6, 0);
                        preferenceSavedTipView2.setId(R.id.preference_saved_tip_view);
                        preferenceSavedTipView2.setTranslationZ(goa.e(1.0f));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                        layoutParams.setMarginStart(goa.e(16.0f));
                        layoutParams.setMarginEnd(goa.e(16.0f));
                        Context context3 = frameLayout.getContext();
                        context3.getClass();
                        layoutParams.bottomMargin = goa.e(16.0f) + context3.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
                        frameLayout.addView(preferenceSavedTipView2, layoutParams);
                        preferenceSavedTipView2.bringToFront();
                        preferenceSavedTipView2.t = mainFragment$showPreferenceSavedTipView$1;
                        preferenceSavedTipView2.u = e46Var;
                        preferenceSavedTipView2.z = false;
                        preferenceSavedTipView2.A = false;
                        yz7 yz7Var = preferenceSavedTipView2.v;
                        preferenceSavedTipView2.removeCallbacks(yz7Var);
                        preferenceSavedTipView2.postDelayed(yz7Var, 3000L);
                        preferenceSavedTipView2.q();
                        preferenceSavedTipView2.setAlpha(0.0f);
                        preferenceSavedTipView2.setTranslationY(goa.e(12.0f));
                        preferenceSavedTipView2.animate().alpha(1.0f).translationY(0.0f).setDuration(267L).start();
                        return;
                    default:
                        MainFragment mainFragment4 = this.b;
                        PopData popData = (PopData) obj;
                        if (mainFragment4.B != null) {
                            return;
                        }
                        mainFragment4.F = popData;
                        PopLogic popLogic = (popData == null || (data = popData.getData()) == null) ? null : (PopLogic) qc4.a.fromJson(c94.H(data), PopLogic.class);
                        ds5 ds5Var = (ds5) mainFragment4.getViewLifecycleOwnerLiveData().getValue();
                        if (ds5Var == null) {
                            return;
                        }
                        String str = lt8.a.a;
                        yt9 yt9Var2 = mainFragment4.C;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        mainFragment4.C = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new MainFragment$observe$7$1(popLogic, ds5Var, mainFragment4, str, popData, null), 3);
                        return;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_COUPONS_ACTIVITY_CLICK_UNIVERSAL_COUPON).observe(this, new d46(this, i8));
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observeSticky(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.c
            public final /* synthetic */ MainFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r12v15, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r12v17, types: [T, java.lang.Object, java.lang.String] */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ArrayList arrayListO;
                ContinuousWatchView2 continuousWatchView2;
                Object data;
                int i9 = 1;
                switch (i2) {
                    case 0:
                        MainFragment mainFragment = this.b;
                        LinkedHashSet linkedHashSet = MainFragment.L;
                        mainFragment.y(true);
                        Iterator it = nk2.a.entrySet().iterator();
                        while (it.hasNext()) {
                            ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it.next()).getValue()).g();
                        }
                        ContinuousWatchView2 continuousWatchView3 = (ContinuousWatchView2) ((w46) mainFragment.l()).f4453h.b;
                        if (continuousWatchView3 != null) {
                            continuousWatchView3.u();
                        }
                        tm9.b();
                        mainFragment.Y(0);
                        Lazy lazy = s2b.a;
                        if (TextUtils.isEmpty(s2b.k().f("rewardad_empty_ecpm_adunitid", ""))) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.element = "";
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        ref$ObjectRef2.element = "";
                        try {
                            JSONObject jSONObject = new JSONObject(s2b.k().f("rewardad_empty_ecpm_adunitid", ""));
                            ?? OptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
                            OptString.getClass();
                            ref$ObjectRef.element = OptString;
                            ?? OptString2 = jSONObject.optString("adValue");
                            OptString2.getClass();
                            ref$ObjectRef2.element = OptString2;
                            break;
                        } catch (Exception unused) {
                        }
                        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, null, null, new MainFragment$observe$19$1(ref$ObjectRef, ref$ObjectRef2, null));
                        return;
                    case 1:
                        MainFragment mainFragment2 = this.b;
                        qs7 qs7Var = (qs7) obj;
                        LinkedHashSet linkedHashSet2 = MainFragment.L;
                        ArrayList arrayList = e.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj2 = arrayList.get(i10);
                                i10++;
                                if (((PopData) obj2).getCondition() == PopScene.OUT_PLAYER_IN_DISCOVER.getCondition()) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = e.b;
                            if (arrayList3 != null) {
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                arrayList4.removeAll(arrayList2);
                                e.b = arrayList4;
                            }
                            yt9 yt9Var = e.a;
                            arrayListO = e.o(PopScene.OUT_PLAYER_IN_DISCOVER, arrayList2);
                        } else {
                            arrayListO = null;
                        }
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "exit player, web check in pop list==>" + arrayListO);
                        if (arrayListO != null) {
                            int size2 = arrayListO.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj3 = arrayListO.get(i11);
                                i11++;
                                HashMap map = nk2.a;
                                nk2.a(TabType.HOME).a((qk2) obj3);
                            }
                        }
                        if (qs7Var.c == PlayExitScene.DEEPLINK) {
                            com.newleaf.app.android.victor.deeplink.b.I.G = true;
                        }
                        aa4.g = false;
                        h46 h46Var = (h46) CollectionsKt.R(mainFragment2.f1991h, mainFragment2.g);
                        if ((h46Var != null ? h46Var.a : null) != TabType.FOR_YOU && (continuousWatchView2 = mainFragment2.w) != null) {
                            continuousWatchView2.v();
                        }
                        long j = qs7Var.b;
                        g gVar = g.a;
                        if (!g.o()) {
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.g(xxa.a.A() + "#earn_reward_new_user_has_enter_player", true);
                        }
                        androidx.lifecycle.b.a(mainFragment2).b(new MainFragment$observe$21$2(mainFragment2, null));
                        if (xxa.a.P()) {
                            if (j == 0 || ji1.a(j) >= 1) {
                                dq8 dq8VarB = eq8.a.b();
                                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/redPoint", new MainFragment$observe$21$5(null), new MainFragment$observe$21$6(dq8VarB, mainFragment2, null));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        MainFragment mainFragment3 = this.b;
                        LinkedHashSet linkedHashSet3 = MainFragment.L;
                        Context context = mainFragment3.getContext();
                        if (context == null) {
                            return;
                        }
                        int i12 = PreferenceSavedTipView.B;
                        FrameLayout frameLayout = ((k8) mainFragment3.k()).u;
                        frameLayout.getClass();
                        MainFragment$showPreferenceSavedTipView$1 mainFragment$showPreferenceSavedTipView$1 = new MainFragment$showPreferenceSavedTipView$1(mainFragment3);
                        e46 e46Var = new e46(mainFragment3, context, i9);
                        PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) frameLayout.findViewById(R.id.preference_saved_tip_view);
                        if (preferenceSavedTipView != null) {
                            preferenceSavedTipView.s();
                        }
                        Context context2 = frameLayout.getContext();
                        context2.getClass();
                        PreferenceSavedTipView preferenceSavedTipView2 = new PreferenceSavedTipView(context2, null, 6, 0);
                        preferenceSavedTipView2.setId(R.id.preference_saved_tip_view);
                        preferenceSavedTipView2.setTranslationZ(goa.e(1.0f));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                        layoutParams.setMarginStart(goa.e(16.0f));
                        layoutParams.setMarginEnd(goa.e(16.0f));
                        Context context3 = frameLayout.getContext();
                        context3.getClass();
                        layoutParams.bottomMargin = goa.e(16.0f) + context3.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
                        frameLayout.addView(preferenceSavedTipView2, layoutParams);
                        preferenceSavedTipView2.bringToFront();
                        preferenceSavedTipView2.t = mainFragment$showPreferenceSavedTipView$1;
                        preferenceSavedTipView2.u = e46Var;
                        preferenceSavedTipView2.z = false;
                        preferenceSavedTipView2.A = false;
                        yz7 yz7Var = preferenceSavedTipView2.v;
                        preferenceSavedTipView2.removeCallbacks(yz7Var);
                        preferenceSavedTipView2.postDelayed(yz7Var, 3000L);
                        preferenceSavedTipView2.q();
                        preferenceSavedTipView2.setAlpha(0.0f);
                        preferenceSavedTipView2.setTranslationY(goa.e(12.0f));
                        preferenceSavedTipView2.animate().alpha(1.0f).translationY(0.0f).setDuration(267L).start();
                        return;
                    default:
                        MainFragment mainFragment4 = this.b;
                        PopData popData = (PopData) obj;
                        if (mainFragment4.B != null) {
                            return;
                        }
                        mainFragment4.F = popData;
                        PopLogic popLogic = (popData == null || (data = popData.getData()) == null) ? null : (PopLogic) qc4.a.fromJson(c94.H(data), PopLogic.class);
                        ds5 ds5Var = (ds5) mainFragment4.getViewLifecycleOwnerLiveData().getValue();
                        if (ds5Var == null) {
                            return;
                        }
                        String str = lt8.a.a;
                        yt9 yt9Var2 = mainFragment4.C;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        mainFragment4.C = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new MainFragment$observe$7$1(popLogic, ds5Var, mainFragment4, str, popData, null), 3);
                        return;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_DISK_CACHE_CLEAR).observe(this, new fr5(i3));
        final int i9 = 2;
        ((w46) l()).g.observe(this, new ix3(i9, new c46(this, i2)));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_CHECK_IN_SUCCESS).observe(this, new d46(this, i2));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_HAS_CHECK_IN, cls).observeSticky(this, new d46(this, i9));
        LiveEventBus.get(EventBusConfigKt.EVENT_TWO_SPEED_PLAYING_FOR_YOU_REFRESH, cls).observeSticky(this, new d46(this, i7));
        LiveEventBus.get(EventBusConfigKt.EVENT_COMEBACK_CHECK_IN_WEB_DISMISS_AND_SHOW_REWARD_POP).observe(this, new d46(this, 4));
        LiveEventBus.get("vip_novel_benefit_channel", xk5.class).observeSticky(this, new d46(this, 6));
        LiveEventBus.get(EventBusConfigKt.EVENT_DEEPLINK_READ_BACK_DISCOVER_JUMP_CHANNEL, DeeplinkRecommendJumpInfo.class).observeSticky(this, new d46(this, 7));
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_PREFERENCE_SAVED_TIP).observe(getViewLifecycleOwner(), new jc7(this) { // from class: com.newleaf.app.android.victor.hall.c
            public final /* synthetic */ MainFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r12v15, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r12v17, types: [T, java.lang.Object, java.lang.String] */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ArrayList arrayListO;
                ContinuousWatchView2 continuousWatchView2;
                Object data;
                int i10 = 1;
                switch (i9) {
                    case 0:
                        MainFragment mainFragment = this.b;
                        LinkedHashSet linkedHashSet = MainFragment.L;
                        mainFragment.y(true);
                        Iterator it = nk2.a.entrySet().iterator();
                        while (it.hasNext()) {
                            ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it.next()).getValue()).g();
                        }
                        ContinuousWatchView2 continuousWatchView3 = (ContinuousWatchView2) ((w46) mainFragment.l()).f4453h.b;
                        if (continuousWatchView3 != null) {
                            continuousWatchView3.u();
                        }
                        tm9.b();
                        mainFragment.Y(0);
                        Lazy lazy = s2b.a;
                        if (TextUtils.isEmpty(s2b.k().f("rewardad_empty_ecpm_adunitid", ""))) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.element = "";
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        ref$ObjectRef2.element = "";
                        try {
                            JSONObject jSONObject = new JSONObject(s2b.k().f("rewardad_empty_ecpm_adunitid", ""));
                            ?? OptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
                            OptString.getClass();
                            ref$ObjectRef.element = OptString;
                            ?? OptString2 = jSONObject.optString("adValue");
                            OptString2.getClass();
                            ref$ObjectRef2.element = OptString2;
                            break;
                        } catch (Exception unused) {
                        }
                        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, null, null, new MainFragment$observe$19$1(ref$ObjectRef, ref$ObjectRef2, null));
                        return;
                    case 1:
                        MainFragment mainFragment2 = this.b;
                        qs7 qs7Var = (qs7) obj;
                        LinkedHashSet linkedHashSet2 = MainFragment.L;
                        ArrayList arrayList = e.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj2 = arrayList.get(i11);
                                i11++;
                                if (((PopData) obj2).getCondition() == PopScene.OUT_PLAYER_IN_DISCOVER.getCondition()) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = e.b;
                            if (arrayList3 != null) {
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                arrayList4.removeAll(arrayList2);
                                e.b = arrayList4;
                            }
                            yt9 yt9Var = e.a;
                            arrayListO = e.o(PopScene.OUT_PLAYER_IN_DISCOVER, arrayList2);
                        } else {
                            arrayListO = null;
                        }
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "exit player, web check in pop list==>" + arrayListO);
                        if (arrayListO != null) {
                            int size2 = arrayListO.size();
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj3 = arrayListO.get(i12);
                                i12++;
                                HashMap map = nk2.a;
                                nk2.a(TabType.HOME).a((qk2) obj3);
                            }
                        }
                        if (qs7Var.c == PlayExitScene.DEEPLINK) {
                            com.newleaf.app.android.victor.deeplink.b.I.G = true;
                        }
                        aa4.g = false;
                        h46 h46Var = (h46) CollectionsKt.R(mainFragment2.f1991h, mainFragment2.g);
                        if ((h46Var != null ? h46Var.a : null) != TabType.FOR_YOU && (continuousWatchView2 = mainFragment2.w) != null) {
                            continuousWatchView2.v();
                        }
                        long j = qs7Var.b;
                        g gVar = g.a;
                        if (!g.o()) {
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.g(xxa.a.A() + "#earn_reward_new_user_has_enter_player", true);
                        }
                        androidx.lifecycle.b.a(mainFragment2).b(new MainFragment$observe$21$2(mainFragment2, null));
                        if (xxa.a.P()) {
                            if (j == 0 || ji1.a(j) >= 1) {
                                dq8 dq8VarB = eq8.a.b();
                                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/redPoint", new MainFragment$observe$21$5(null), new MainFragment$observe$21$6(dq8VarB, mainFragment2, null));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        MainFragment mainFragment3 = this.b;
                        LinkedHashSet linkedHashSet3 = MainFragment.L;
                        Context context = mainFragment3.getContext();
                        if (context == null) {
                            return;
                        }
                        int i13 = PreferenceSavedTipView.B;
                        FrameLayout frameLayout = ((k8) mainFragment3.k()).u;
                        frameLayout.getClass();
                        MainFragment$showPreferenceSavedTipView$1 mainFragment$showPreferenceSavedTipView$1 = new MainFragment$showPreferenceSavedTipView$1(mainFragment3);
                        e46 e46Var = new e46(mainFragment3, context, i10);
                        PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) frameLayout.findViewById(R.id.preference_saved_tip_view);
                        if (preferenceSavedTipView != null) {
                            preferenceSavedTipView.s();
                        }
                        Context context2 = frameLayout.getContext();
                        context2.getClass();
                        PreferenceSavedTipView preferenceSavedTipView2 = new PreferenceSavedTipView(context2, null, 6, 0);
                        preferenceSavedTipView2.setId(R.id.preference_saved_tip_view);
                        preferenceSavedTipView2.setTranslationZ(goa.e(1.0f));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                        layoutParams.setMarginStart(goa.e(16.0f));
                        layoutParams.setMarginEnd(goa.e(16.0f));
                        Context context3 = frameLayout.getContext();
                        context3.getClass();
                        layoutParams.bottomMargin = goa.e(16.0f) + context3.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
                        frameLayout.addView(preferenceSavedTipView2, layoutParams);
                        preferenceSavedTipView2.bringToFront();
                        preferenceSavedTipView2.t = mainFragment$showPreferenceSavedTipView$1;
                        preferenceSavedTipView2.u = e46Var;
                        preferenceSavedTipView2.z = false;
                        preferenceSavedTipView2.A = false;
                        yz7 yz7Var = preferenceSavedTipView2.v;
                        preferenceSavedTipView2.removeCallbacks(yz7Var);
                        preferenceSavedTipView2.postDelayed(yz7Var, 3000L);
                        preferenceSavedTipView2.q();
                        preferenceSavedTipView2.setAlpha(0.0f);
                        preferenceSavedTipView2.setTranslationY(goa.e(12.0f));
                        preferenceSavedTipView2.animate().alpha(1.0f).translationY(0.0f).setDuration(267L).start();
                        return;
                    default:
                        MainFragment mainFragment4 = this.b;
                        PopData popData = (PopData) obj;
                        if (mainFragment4.B != null) {
                            return;
                        }
                        mainFragment4.F = popData;
                        PopLogic popLogic = (popData == null || (data = popData.getData()) == null) ? null : (PopLogic) qc4.a.fromJson(c94.H(data), PopLogic.class);
                        ds5 ds5Var = (ds5) mainFragment4.getViewLifecycleOwnerLiveData().getValue();
                        if (ds5Var == null) {
                            return;
                        }
                        String str = lt8.a.a;
                        yt9 yt9Var2 = mainFragment4.C;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        mainFragment4.C = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new MainFragment$observe$7$1(popLogic, ds5Var, mainFragment4, str, popData, null), 3);
                        return;
                }
            }
        });
    }

    public final void y(boolean z) {
        boolean zY = xxa.a.Y();
        if (Intrinsics.b(this.H, Boolean.valueOf(zY))) {
            return;
        }
        this.H = Boolean.valueOf(zY);
        int dimensionPixelSize = getResources().getDimensionPixelSize(zY ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
        FrameLayout frameLayout = ((k8) k()).q;
        ViewGroup.LayoutParams layoutParams = ((k8) k()).q.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        frameLayout.setLayoutParams(layoutParams);
        FragmentContainerView fragmentContainerView = ((k8) k()).w;
        ViewGroup.LayoutParams layoutParams2 = ((k8) k()).w.getLayoutParams();
        layoutParams2.getClass();
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
        int i2 = 0;
        if (zY) {
            layoutParams3.k = -1;
            layoutParams3.l = 0;
        } else {
            layoutParams3.l = -1;
            layoutParams3.k = R.id.view_line;
        }
        fragmentContainerView.setLayoutParams(layoutParams3);
        MainBottomTabView mainBottomTabView = ((k8) k()).x;
        mainBottomTabView.a0 = zY;
        mainBottomTabView.setTabMode(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, zY ? mainBottomTabView.getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_height) : -1, 80);
        if (zY) {
            layoutParams4.setMarginStart(mainBottomTabView.getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_horizontal_margin));
            layoutParams4.setMarginEnd(mainBottomTabView.getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_horizontal_margin));
            layoutParams4.bottomMargin = mainBottomTabView.getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_bottom_margin);
        }
        mainBottomTabView.setLayoutParams(layoutParams4);
        if (zY) {
            mainBottomTabView.setTabRippleColor(null);
            mainBottomTabView.setBackground(new z36(pq1.getColor(mainBottomTabView.getContext(), R.color.rs_fills_inverse_fill_1), pq1.getColor(mainBottomTabView.getContext(), R.color.rs_line_fixed_line_5), mainBottomTabView.getResources().getDimension(R.dimen.main_bottom_navigation_floating_corner_radius), mainBottomTabView.getResources().getDimension(R.dimen.main_bottom_navigation_floating_stroke_width), pq1.getColor(mainBottomTabView.getContext(), R.color.color_white50)));
        } else {
            mainBottomTabView.setBackgroundResource(android.R.color.transparent);
        }
        mainBottomTabView.setPadding(0, 0, 0, 0);
        mainBottomTabView.s();
        MainBottomTabView mainBottomTabView2 = ((k8) k()).x;
        EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = ((k8) k()).z;
        earnRewardBubbleAnimatorView.getClass();
        VipRewardBubbleView vipRewardBubbleView = ((k8) k()).s;
        vipRewardBubbleView.getClass();
        View[] viewArr = {earnRewardBubbleAnimatorView, vipRewardBubbleView};
        mainBottomTabView2.getClass();
        int dimensionPixelSize2 = mainBottomTabView2.getResources().getDimensionPixelSize(mainBottomTabView2.a0 ? R.dimen.main_bottom_navigation_reward_bubble_margin_floating : R.dimen.main_bottom_navigation_reward_bubble_margin_legacy);
        for (int i3 = 0; i3 < 2; i3++) {
            View view = viewArr[i3];
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null && ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin != dimensionPixelSize2) {
                ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = dimensionPixelSize2;
                view.setLayoutParams(layoutParams6);
            }
        }
        ((k8) k()).z.s(zY);
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h46 h46Var = (h46) obj;
            Fragment fragmentD = getChildFragmentManager().D(S(h46Var.a));
            if (fragmentD != null) {
                A(fragmentD, h46Var.a);
            }
        }
        if (!z || ((k8) k()).x.getTabCount() <= 0) {
            return;
        }
        U();
    }
}

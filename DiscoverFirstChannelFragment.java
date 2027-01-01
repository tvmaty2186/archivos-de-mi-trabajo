package com.newleaf.app.android.victor.hall.discover.newhall;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.HallLoginRewardSwitch;
import com.newleaf.app.android.victor.bean.NegativeFeedBackInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.f;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountFloatInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.hall.discover.fragment.DiscoverHomeFragment;
import com.newleaf.app.android.victor.hall.discover.fragment.DiscoverHomeFragment$recreateDiscoverFragment$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView;
import defpackage.aa;
import defpackage.b06;
import defpackage.b52;
import defpackage.bj0;
import defpackage.bq2;
import defpackage.ca;
import defpackage.dq2;
import defpackage.ds5;
import defpackage.ee1;
import defpackage.fb;
import defpackage.g58;
import defpackage.goa;
import defpackage.gr1;
import defpackage.gs2;
import defpackage.hb;
import defpackage.igb;
import defpackage.j72;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l52;
import defpackage.ls1;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.px8;
import defpackage.qhc;
import defpackage.qn4;
import defpackage.qo2;
import defpackage.qr5;
import defpackage.qs7;
import defpackage.qy6;
import defpackage.rv;
import defpackage.s2b;
import defpackage.u8b;
import defpackage.wk5;
import defpackage.wq8;
import defpackage.xp2;
import defpackage.xxa;
import defpackage.yc8;
import defpackage.ye4;
import defpackage.yp2;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.yz3;
import defpackage.zp2;
import defpackage.zz3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverFirstChannelFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lyz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/e;", "<init>", "()V", "bq2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverFirstChannelFragment extends BaseVMFragment<yz3, e> {
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2023i;
    public boolean j;
    public RewardFloatingView k;
    public boolean l;
    public DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 m;
    public final Lazy n;
    public long o;
    public LoadFailView p;
    public boolean q;
    public final Lazy r;
    public final ca s;
    public qy6 t;
    public boolean u;
    public final dq2 v;
    public ValueAnimator w;
    public float x;

    public DiscoverFirstChannelFragment() {
        super(true);
        l lVar = xxa.a;
        this.g = lVar.V();
        this.f2022h = lVar.R();
        this.n = kotlin.a.b(new zp2(this, 0));
        this.r = kotlin.a.b(new b52(19));
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(1), new l52(this, 8));
        caVarRegisterForActivityResult.getClass();
        this.s = caVarRegisterForActivityResult;
        this.v = new dq2(this);
    }

    public final int A() {
        ConstraintLayout constraintLayout = ((yz3) k()).x;
        constraintLayout.getClass();
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public final int B() {
        int measuredHeight = ((yz3) k()).u.getMeasuredHeight();
        VerticalScrollSearchView verticalScrollSearchView = ((yz3) k()).u;
        verticalScrollSearchView.getClass();
        ViewGroup.LayoutParams layoutParams = verticalScrollSearchView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i2 = measuredHeight + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
        VerticalScrollSearchView verticalScrollSearchView2 = ((yz3) k()).u;
        verticalScrollSearchView2.getClass();
        ViewGroup.LayoutParams layoutParams2 = verticalScrollSearchView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        return i2 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
    }

    public final void C() {
        try {
            if (this.k != null) {
                ConstraintLayout constraintLayout = ((yz3) k()).q;
                constraintLayout.getClass();
                RewardFloatingView rewardFloatingView = this.k;
                rewardFloatingView.getClass();
                if (constraintLayout.indexOfChild(rewardFloatingView) != -1) {
                    ((yz3) k()).q.removeView(this.k);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final LottieAnimationView D() {
        LottieAnimationView lottieAnimationView = ((yz3) k()).s;
        lottieAnimationView.getClass();
        return lottieAnimationView;
    }

    public final void E(float f, int i2) {
        q adapter = ((yz3) k()).z.getAdapter();
        if (adapter instanceof bq2) {
            bq2 bq2Var = (bq2) adapter;
            int size = bq2Var.r.size();
            for (int i3 = 0; i3 < size; i3++) {
                Fragment fragmentH = bq2Var.h(i3);
                if (fragmentH instanceof DiscoverSecondChannelFragment) {
                    DiscoverSecondChannelFragment discoverSecondChannelFragment = (DiscoverSecondChannelFragment) fragmentH;
                    if (discoverSecondChannelFragment.isAdded()) {
                        int i4 = -((int) (i2 * f));
                        if (discoverSecondChannelFragment.q() && discoverSecondChannelFragment.isAdded()) {
                            int iZ = discoverSecondChannelFragment.z() + i4;
                            FrameLayout frameLayout = ((zz3) discoverSecondChannelFragment.k()).q;
                            frameLayout.getClass();
                            jr0.E(frameLayout, 0, iZ, 0, 0);
                            q adapter2 = ((zz3) discoverSecondChannelFragment.k()).s.getAdapter();
                            if (adapter2 instanceof gs2) {
                                gs2 gs2Var = (gs2) adapter2;
                                int size2 = gs2Var.r.size();
                                for (int i5 = 0; i5 < size2; i5++) {
                                    Fragment fragmentH2 = gs2Var.h(i5);
                                    if (fragmentH2 instanceof BaseDiscoverFragment) {
                                        BaseDiscoverFragment baseDiscoverFragment = (BaseDiscoverFragment) fragmentH2;
                                        if (baseDiscoverFragment.isAdded()) {
                                            baseDiscoverFragment.D(f, i4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean F() {
        l lVar = xxa.a;
        boolean z = this.g != lVar.V();
        boolean z2 = this.f2022h != lVar.R();
        if (z || z2) {
            if (this.q) {
                return true;
            }
            Fragment parentFragment = getParentFragment();
            DiscoverHomeFragment discoverHomeFragment = parentFragment instanceof DiscoverHomeFragment ? (DiscoverHomeFragment) parentFragment : null;
            if (discoverHomeFragment != null) {
                this.q = true;
                yt9 yt9Var = discoverHomeFragment.g;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                discoverHomeFragment.g = ki1.C(androidx.lifecycle.b.a(discoverHomeFragment), null, null, new DiscoverHomeFragment$recreateDiscoverFragment$$inlined$withOnResumed$1(discoverHomeFragment, null, discoverHomeFragment), 3);
                return true;
            }
        }
        return false;
    }

    public final void H(boolean z) {
        DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1;
        if (z) {
            try {
                igb igbVar = igb.d;
                VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                    try {
                        qn4 qn4Var = (qn4) igbVar.b.get(vipLimitTimeDiscountManager$DialogShowScene.getValue());
                        if (qn4Var != null) {
                            qn4Var.c(false);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    HashMap map = nk2.a;
                    nk2.a(TabType.HOME).s();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2 = this.m;
        if ((discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2 != null ? discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2.getParent() : null) != null && (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 = this.m) != null) {
            discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1.m();
        }
        this.m = null;
        p.a.w();
    }

    public final void I() {
        Fragment fragmentY = y();
        if (fragmentY instanceof DiscoverSecondChannelFragment) {
            Fragment fragmentC = ((DiscoverSecondChannelFragment) fragmentY).C();
            if (fragmentC instanceof BaseDiscoverFragment) {
                BaseDiscoverFragment baseDiscoverFragment = (BaseDiscoverFragment) fragmentC;
                if (baseDiscoverFragment.isAdded()) {
                    baseDiscoverFragment.F();
                }
            }
        }
    }

    public final void J() {
        HallLoginRewardSwitch hallLoginRewardSwitch;
        HallLoginRewardSwitch hallLoginRewardSwitch2;
        HallLoginRewardSwitch hallLoginRewardSwitch3;
        HallLoginRewardSwitch hallLoginRewardSwitch4;
        l lVar = xxa.a;
        if (lVar.Z() && !this.j && isResumed()) {
            this.j = true;
            FragmentActivity activity = getActivity();
            if (activity == null || lVar.Q()) {
                return;
            }
            UserInfo userInfoB = lVar.B();
            int frequency = 0;
            if ((userInfoB == null || (hallLoginRewardSwitch4 = userInfoB.getHallLoginRewardSwitch()) == null) ? false : hallLoginRewardSwitch4.getEnable()) {
                UserInfo userInfoB2 = lVar.B();
                if ((userInfoB2 != null ? userInfoB2.getWelcome_bonus() : 0) > 0) {
                    UserInfo userInfoB3 = lVar.B();
                    if (((userInfoB3 == null || (hallLoginRewardSwitch3 = userInfoB3.getHallLoginRewardSwitch()) == null) ? 0 : hallLoginRewardSwitch3.getFrequency()) == 1) {
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        if (g58Var.a("login_reward_dialog_showed", false).booleanValue()) {
                            return;
                        }
                    } else {
                        UserInfo userInfoB4 = lVar.B();
                        if (userInfoB4 != null && (hallLoginRewardSwitch2 = userInfoB4.getHallLoginRewardSwitch()) != null) {
                            frequency = hallLoginRewardSwitch2.getFrequency();
                        }
                        if (frequency != 2) {
                            UserInfo userInfoB5 = lVar.B();
                            if (userInfoB5 == null || (hallLoginRewardSwitch = userInfoB5.getHallLoginRewardSwitch()) == null) {
                                return;
                            }
                            hallLoginRewardSwitch.getFrequency();
                            return;
                        }
                        g gVar = g.a;
                        g58 g58Var2 = g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        long jLongValue = g58Var2.d(0L, "hall_login_reward_dialog_show_time").longValue();
                        if ((jLongValue != 0 && ji1.a(jLongValue) <= 0) || g.N() || g.O() || g.Q() || g.M()) {
                            return;
                        }
                    }
                    HashMap map = nk2.a;
                    TabType tabType = TabType.HOME;
                    if (nk2.a(tabType).i(wq8.a(b06.class))) {
                        return;
                    }
                    nk2.a(tabType).a(new b06(activity));
                }
            }
        }
    }

    public final void K(VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, boolean z) {
        try {
            this.l = true;
            FragmentActivity activity = getActivity();
            if (activity != null && !k.k.q()) {
                igb igbVar = igb.d;
                VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                    return;
                }
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                fragmentActivityRequireActivity.getClass();
                igb.c(igbVar, fragmentActivityRequireActivity, this, vipLimitTimeDiscountInfo, null, vipLimitTimeDiscountManager$DialogShowScene, (ReportBean) this.r.getValue(), z, new ee1(2, this, vipLimitTimeDiscountInfo), new ee1(3, this, activity), null, null, 1536);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void L(VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo) {
        VipLimitTimeDiscountFloatInfo susConfig;
        try {
            FragmentActivity activity = getActivity();
            if (activity == null || (susConfig = vipLimitTimeDiscountInfo.getSusConfig()) == null) {
                return;
            }
            g gVar = g.a;
            int iG = g.G(vipLimitTimeDiscountInfo.getCfgId());
            if (susConfig.isShowSus() == 1) {
                if (susConfig.getMaxCloseCount() == 0 || iG < susConfig.getMaxCloseCount()) {
                    this.l = true;
                    int i2 = 0;
                    if (this.m != null) {
                        ConstraintLayout constraintLayout = ((yz3) k()).q;
                        constraintLayout.getClass();
                        DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 = this.m;
                        discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1.getClass();
                        if (constraintLayout.indexOfChild(discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1) != -1) {
                            DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2 = this.m;
                            if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2 != null) {
                                ds5 viewLifecycleOwner = getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2.o(viewLifecycleOwner, vipLimitTimeDiscountInfo);
                            }
                            DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$3 = this.m;
                            if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$3 != null) {
                                discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$3.setVisibility(0);
                                return;
                            }
                            return;
                        }
                    }
                    if (vipLimitTimeDiscountInfo.getCountDown() > 0) {
                        long j = 0;
                        long countDown = ((long) vipLimitTimeDiscountInfo.getCountDown()) - (vipLimitTimeDiscountInfo.getResponseTime() > 0 ? (System.currentTimeMillis() - vipLimitTimeDiscountInfo.getResponseTime()) / 1000 : 0L);
                        if (countDown >= 0) {
                            j = countDown;
                        }
                        p.a.A((int) j);
                    }
                    DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$4 = new DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1(activity, null, 6, i2);
                    this.m = discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$4;
                    discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$4.setViewClick(new hb(25, this, vipLimitTimeDiscountInfo));
                    DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$5 = this.m;
                    if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$5 != null) {
                        discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$5.setCloseClick(new zp2(this, 4));
                    }
                    DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$6 = this.m;
                    if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$6 != null) {
                        ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
                        viewLifecycleOwner2.getClass();
                        discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$6.o(viewLifecycleOwner2, vipLimitTimeDiscountInfo);
                    }
                    ((yz3) k()).q.addView(this.m);
                    DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$7 = this.m;
                    if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$7 != null) {
                        SubscribeLimitTimeDiscountFloatView.n(discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$7, "show");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final ConstraintLayout M() {
        ConstraintLayout constraintLayout = ((yz3) k()).x;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void O(float f, int i2) {
        ((yz3) k()).u.setAlpha(1.0f - f);
        Fragment fragmentY = y();
        int i3 = -((int) (i2 * f));
        if (fragmentY instanceof DiscoverSecondChannelFragment) {
            DiscoverSecondChannelFragment discoverSecondChannelFragment = (DiscoverSecondChannelFragment) fragmentY;
            if (discoverSecondChannelFragment.isAdded() && discoverSecondChannelFragment.q() && discoverSecondChannelFragment.isAdded()) {
                int iZ = discoverSecondChannelFragment.z() + i3;
                FrameLayout frameLayout = ((zz3) discoverSecondChannelFragment.k()).q;
                frameLayout.getClass();
                jr0.E(frameLayout, 0, iZ, 0, 0);
                Fragment fragmentC = discoverSecondChannelFragment.C();
                if (fragmentC instanceof BaseDiscoverFragment) {
                    BaseDiscoverFragment baseDiscoverFragment = (BaseDiscoverFragment) fragmentC;
                    if (baseDiscoverFragment.isAdded()) {
                        baseDiscoverFragment.D(f, i3);
                    }
                }
            }
        }
        ConstraintLayout constraintLayout = ((yz3) k()).x;
        constraintLayout.getClass();
        jr0.E(constraintLayout, 0, i3, 0, 0);
    }

    public final View P() {
        View view = ((yz3) k()).A;
        view.getClass();
        return view;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_first_channel;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        HashMap map = nk2.a;
        com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.HOME);
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        bVarA.j(lifecycle, null, null);
        ((e) l()).q();
        ((e) l()).r.observe(this, new fb(24, new xp2(this, 6)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        yz3 yz3Var = (yz3) k();
        VerticalScrollSearchView verticalScrollSearchView = yz3Var.u;
        XSlidingTabLayout3 xSlidingTabLayout3 = yz3Var.v;
        boolean z = this.g;
        xSlidingTabLayout3.setVisibility(z ? 8 : 0);
        yz3Var.w.setVisibility(z ? 0 : 8);
        goa.n(new gr1(5, yz3Var, this), verticalScrollSearchView);
        verticalScrollSearchView.setLogoClickAction(new zp2(this, 1));
        verticalScrollSearchView.setFilterClickAction(new zp2(this, 2));
        z().setSnapOnTabClick(true);
        XSlidingTabLayout3 xSlidingTabLayout3Z = z();
        ViewPager2 viewPager2 = yz3Var.z;
        bj0 bj0Var = xSlidingTabLayout3Z.c0;
        xSlidingTabLayout3Z.c.clear();
        xSlidingTabLayout3Z.b = viewPager2;
        if (viewPager2 != null) {
            viewPager2.f(bj0Var);
        }
        ViewPager2 viewPager3 = xSlidingTabLayout3Z.b;
        if (viewPager3 != null) {
            viewPager3.b(bj0Var);
        }
        xSlidingTabLayout3Z.d();
        rv.Y(this, new xp2(this, 7));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new yp2(this, 4));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new yp2(this, 5));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        dq2 dq2Var = this.v;
        dq2Var.getClass();
        WeakReference weakReference = qhc.f3968h;
        if ((weakReference != null ? (dq2) weakReference.get() : null) == dq2Var) {
            qhc.f3968h = null;
        }
        try {
            px8 px8Var = Result.Companion;
            ((e) l()).s.setValue(null);
            ((e) l()).t.setValue(Boolean.FALSE);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((e) l()).v.clear();
        qy6 qy6Var = this.t;
        if (qy6Var != null) {
            qy6Var.dismiss();
        }
        if (q()) {
            ((yz3) k()).z.setAdapter(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        if (q()) {
            ((yz3) k()).s.d();
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.w;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.w = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((e) l()).g("main_scene", "discover");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        yc8 yc8Var;
        String str;
        super.onResume();
        yc8 yc8Var2 = com.newleaf.app.android.victor.fcm.b.d;
        yc8 yc8Var3 = yc8Var2 == null ? com.newleaf.app.android.victor.fcm.b.e : yc8Var2;
        if (yc8Var3 == null) {
            yc8Var = yc8Var3;
        } else {
            if (yc8Var2 != null && Intrinsics.b(yc8Var3.a, "4")) {
                com.newleaf.app.android.victor.fcm.b.d = null;
            } else if (com.newleaf.app.android.victor.fcm.b.e == null || yc8Var3.d != 1) {
                yc8Var = null;
            } else {
                com.newleaf.app.android.victor.fcm.b.e = null;
            }
            yc8Var = yc8Var3;
        }
        com.newleaf.app.android.victor.base.mvvm.a aVarL = l();
        String str2 = yc8Var != null ? "push" : lt8.a.a;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarL, "main_scene", "discover", str2, null, cVar.z("discover") || yc8Var != null, null, yc8Var, 40);
        cVar.s1("discover");
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.postDelayed(new qo2(this, 3), 800L);
        }
        if (xxa.a.W()) {
            J();
        }
        Lazy lazy = s2b.a;
        try {
            px8 px8Var = Result.Companion;
            String strF = s2b.k().f("hall_enter_count_record", "");
            if (strF.length() == 0) {
                s2b.k().j("hall_enter_count_record", System.currentTimeMillis() + "#1");
            } else {
                List listSplit$default = StringsKt__StringsKt.split$default(strF, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                String str3 = (String) CollectionsKt.R(0, listSplit$default);
                long j = str3 != null ? Long.parseLong(str3) : 0L;
                String str4 = (String) CollectionsKt.R(1, listSplit$default);
                int i2 = str4 != null ? Integer.parseInt(str4) : 0;
                Lazy lazy2 = u8b.a;
                try {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(j);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    if (calendar2.get(6) == calendar.get(6)) {
                        str = j + SubSlotAdStatusManager.SPLIT_S + (i2 + 1);
                    } else {
                        str = System.currentTimeMillis() + "#1";
                    }
                } catch (Exception unused) {
                }
                s2b.k().j("hall_enter_count_record", str);
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        if (k.k.q()) {
            com.newleaf.app.android.victor.manager.c.a.g();
            H(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (((e) l()).w.getValue() == Direction.DOWN) {
            ((e) l()).w.postValue(Direction.UP);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return e.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        if (xxa.a.W()) {
            J();
        }
        int i2 = 0;
        ((e) l()).b.observe(this, new fb(24, new xp2(this, i2)));
        ((e) l()).c.observe(this, new fb(24, new ls1(9)));
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL, ye4.class).observe(this, new yp2(this, i2));
        int i3 = 1;
        ((e) l()).s.observe(this, new fb(24, new xp2(this, i3)));
        int i4 = 2;
        ((e) l()).t.observe(getViewLifecycleOwner(), new fb(24, new xp2(this, i4)));
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observeSticky(this, new yp2(this, i3));
        int i5 = 3;
        ((e) l()).u.observe(this, new fb(24, new xp2(this, i5)));
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SWITCH_LANGUAGE, Boolean.TYPE).observe(this, new yp2(this, i4));
        ((e) l()).w.observe(this, new fb(24, new xp2(this, 4)));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new yp2(this, i5));
        p.m.observe(this, new fb(24, new xp2(this, 5)));
        LiveEventBus.get(EventBusConfigKt.EVENT_COMEBACK_GIFT_SHOW).observe(this, new yp2(this, 6));
        LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_JUMP_CHANNEL, wk5.class).observeSticky(this, new yp2(this, 7));
        int i6 = 8;
        LiveEventBus.get(EventBusConfigKt.EVENT_NOTICE_COMPENSATE_VIP).observe(this, new yp2(this, i6));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_ENTRY_REQUEST_SUCCESS).observeSticky(this, new yp2(this, 9));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_ENTRY_STATUS_CHANGE).observe(this, new yp2(this, 10));
        ((e) l()).x.observe(this, new fb(24, new xp2(this, i6)));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_PREFERENCE_SAVE_SUCCESS).observe(this, new yp2(this, 11));
    }

    public final void v(VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo) {
        String cfgId = vipLimitTimeDiscountInfo.getCfgId();
        if (cfgId != null) {
            VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = igb.d.a;
            String configId = null;
            String cfgId2 = vipLimitTimeDiscountInfo2 != null ? vipLimitTimeDiscountInfo2.getCfgId() : null;
            if (cfgId2 == null) {
                DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 = this.m;
                if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 != null) {
                    configId = discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1.getConfigId();
                }
            } else {
                configId = cfgId2;
            }
            if (TextUtils.equals(cfgId, configId)) {
                return;
            }
            rv.B("checkVipLimitDiscountConfig curId=" + configId + " configId=" + cfgId + " ");
            H(true);
        }
    }

    public final void w() {
        List<String> arrayList;
        String lottie;
        Context context = getContext();
        if (context != null) {
            k kVar = k.k;
            NegativeFeedBackInfo bookFeedbackInfo = kVar.r().getBookFeedbackInfo();
            if (bookFeedbackInfo == null || (arrayList = bookFeedbackInfo.getPicList()) == null) {
                arrayList = new ArrayList<>();
            }
            NegativeFeedBackInfo bookFeedbackInfo2 = kVar.r().getBookFeedbackInfo();
            if (bookFeedbackInfo2 == null || (lottie = bookFeedbackInfo2.getLottie()) == null) {
                lottie = "";
            }
            g gVar = g.a;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            boolean zBooleanValue = g58Var.a("show_negative_feedback_tips_dialog", false).booleanValue();
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            boolean z = bVar.z;
            boolean z2 = bVar.G;
            if (arrayList.isEmpty() || lottie.length() <= 0 || zBooleanValue || z || z2 || this.u) {
                return;
            }
            qy6 qy6Var = this.t;
            if (qy6Var == null || !qy6Var.isShowing()) {
                this.u = true;
                f.a(AppConfig.INSTANCE.getApplication(), lottie, arrayList, new j72(5, this, context));
            }
        }
    }

    public final LoadFailView x() {
        LoadFailView loadFailView = this.p;
        if (loadFailView != null) {
            return loadFailView;
        }
        try {
            try {
                ViewStub viewStub = (ViewStub) ((yz3) k()).r.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                LoadFailView loadFailView2 = viewInflate instanceof LoadFailView ? (LoadFailView) viewInflate : null;
                this.p = loadFailView2;
                if (loadFailView2 != null) {
                    loadFailView2.setDark(true);
                    loadFailView2.setOnClickRefresh(new zp2(this, 5));
                }
            } catch (Exception e) {
                yz0.n(e, "ensureLoadFailView failed completely: ", "DiscoverFirstChannelFragment");
            }
        } catch (Exception unused) {
            this.p = (LoadFailView) ((yz3) k()).d.findViewById(R.id.load_fail_view);
        }
        return this.p;
    }

    public final Fragment y() {
        try {
            int currentItem = ((yz3) k()).z.getCurrentItem();
            q adapter = ((yz3) k()).z.getAdapter();
            if (adapter instanceof bq2) {
                return ((bq2) adapter).h(currentItem);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final XSlidingTabLayout3 z() {
        if (this.g) {
            XSlidingTabLayout3 xSlidingTabLayout3 = ((yz3) k()).w;
            xSlidingTabLayout3.getClass();
            return xSlidingTabLayout3;
        }
        XSlidingTabLayout3 xSlidingTabLayout4 = ((yz3) k()).v;
        xSlidingTabLayout4.getClass();
        return xSlidingTabLayout4;
    }
}

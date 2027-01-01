package com.newleaf.app.android.victor.rewards;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.WebEarnRewardInfo;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.rewards.bean.EarnRewardArguments;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.ds5;
import defpackage.f0;
import defpackage.g58;
import defpackage.j2b;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.js1;
import defpackage.ki1;
import defpackage.kp2;
import defpackage.kqb;
import defpackage.ls1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.nz3;
import defpackage.os6;
import defpackage.q57;
import defpackage.qs7;
import defpackage.v57;
import defpackage.x43;
import defpackage.xa;
import defpackage.xxa;
import defpackage.y43;
import defpackage.yk7;
import defpackage.yt9;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/EarnRewardsWebFragment;", "Lcom/newleaf/app/android/victor/rewards/BaseEarnRewardsFragment;", "Lnz3;", "Ly43;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardsWebFragment extends BaseEarnRewardsFragment<nz3, y43> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2315h;
    public WebFragment2 j;
    public yt9 k;
    public final AtomicLong g = new AtomicLong(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2316i = true;
    public String l = "";
    public String m = "";
    public final ArrayList n = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.newleaf.app.android.victor.webReward.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public static final Object y(EarnRewardsWebFragment earnRewardsWebFragment, ContinuationImpl continuationImpl) {
        EarnRewardsWebFragment$getLoadUrl$1 earnRewardsWebFragment$getLoadUrl$1;
        String activityId;
        ?? Concat;
        Ref$ObjectRef ref$ObjectRef;
        EarnRewardArguments earnRewardArguments;
        String showGuide;
        Context context;
        earnRewardsWebFragment.getClass();
        if (continuationImpl instanceof EarnRewardsWebFragment$getLoadUrl$1) {
            earnRewardsWebFragment$getLoadUrl$1 = (EarnRewardsWebFragment$getLoadUrl$1) continuationImpl;
            int i2 = earnRewardsWebFragment$getLoadUrl$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                earnRewardsWebFragment$getLoadUrl$1.label = i2 - Integer.MIN_VALUE;
            } else {
                earnRewardsWebFragment$getLoadUrl$1 = new EarnRewardsWebFragment$getLoadUrl$1(earnRewardsWebFragment, continuationImpl);
            }
        } else {
            earnRewardsWebFragment$getLoadUrl$1 = new EarnRewardsWebFragment$getLoadUrl$1(earnRewardsWebFragment, continuationImpl);
        }
        EarnRewardsWebFragment$getLoadUrl$1 earnRewardsWebFragment$getLoadUrl$2 = earnRewardsWebFragment$getLoadUrl$1;
        Object objN = earnRewardsWebFragment$getLoadUrl$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = earnRewardsWebFragment$getLoadUrl$2.label;
        if (i3 == 0) {
            kotlin.b.b(objN);
            FragmentActivity activity = earnRewardsWebFragment.getActivity();
            ?? r8 = ((activity instanceof MainActivity) || (activity instanceof EarnRewardsActivity)) ? 1 : 0;
            l lVar = xxa.a;
            UserInfo userInfoB = lVar.B();
            WebEarnRewardInfo webEarnRewardInfo = userInfoB != null ? userInfoB.getWebEarnRewardInfo() : null;
            if (webEarnRewardInfo == null || (activityId = webEarnRewardInfo.getActivityId()) == null) {
                activityId = "";
            }
            earnRewardsWebFragment.m = activityId;
            FragmentActivity activity2 = earnRewardsWebFragment.getActivity();
            if (activity2 instanceof MainActivity) {
                long jZ = lVar.z();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = new StringBuilder();
                sb.append(jZ);
                sb.append(jCurrentTimeMillis);
                String string = sb.toString();
                earnRewardsWebFragment.l = string;
                Concat = "&pageType=1&traceId=".concat(string);
            } else {
                Concat = activity2 instanceof EarnRewardsActivity ? "&pageType=2" : "&pageType=3";
            }
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = Concat;
            Bundle arguments = earnRewardsWebFragment.getArguments();
            int i4 = arguments != null ? arguments.getInt("select_tab_index") : -1;
            Bundle arguments2 = earnRewardsWebFragment.getArguments();
            ?? r14 = arguments2 != null ? arguments2.getBoolean("fromPlayerFloating") : 0;
            int i5 = lVar.I() == 1 ? 1 : 0;
            int i6 = (!"MainActivity".equals(os6.a.d().getClass().getSimpleName()) || i5 == 0) ? 0 : 1;
            if ((r14 == 0 && i4 != -1 && i4 == 1) || i6 != 0) {
                ref$ObjectRef2.element = ref$ObjectRef2.element + "&router=vip";
            }
            Bundle arguments3 = earnRewardsWebFragment.getArguments();
            if (arguments3 != null && (earnRewardArguments = (EarnRewardArguments) arguments3.getParcelable("argument_extra")) != null && (showGuide = earnRewardArguments.getShowGuide()) != null && showGuide.length() != 0) {
                ref$ObjectRef2.element = ref$ObjectRef2.element + "&showGuide=" + earnRewardArguments.getShowGuide();
            }
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            WebEarnRewardInfo webEarnRewardInfo2 = webEarnRewardInfo;
            ?? P = v57.p();
            Bundle arguments4 = earnRewardsWebFragment.getArguments();
            String string2 = arguments4 != null ? arguments4.getString("_pre_page_name") : null;
            if (string2 == null) {
                string2 = "";
            }
            String activityId2 = webEarnRewardInfo2 != null ? webEarnRewardInfo2.getActivityId() : null;
            if (activityId2 == null) {
                activityId2 = "";
            }
            String activityUrl = webEarnRewardInfo2 != null ? webEarnRewardInfo2.getActivityUrl() : null;
            if (activityUrl == null) {
                activityUrl = "";
            }
            String version = webEarnRewardInfo2 != null ? webEarnRewardInfo2.getVersion() : null;
            if (version == null) {
                version = "";
            }
            earnRewardsWebFragment$getLoadUrl$2.L$0 = SpillingKt.nullOutSpilledVariable(webEarnRewardInfo2);
            earnRewardsWebFragment$getLoadUrl$2.L$1 = SpillingKt.nullOutSpilledVariable(Concat);
            earnRewardsWebFragment$getLoadUrl$2.L$2 = ref$ObjectRef2;
            earnRewardsWebFragment$getLoadUrl$2.L$3 = SpillingKt.nullOutSpilledVariable(P);
            earnRewardsWebFragment$getLoadUrl$2.L$4 = SpillingKt.nullOutSpilledVariable(string2);
            earnRewardsWebFragment$getLoadUrl$2.I$0 = r8;
            earnRewardsWebFragment$getLoadUrl$2.I$1 = i4;
            earnRewardsWebFragment$getLoadUrl$2.I$2 = r14;
            earnRewardsWebFragment$getLoadUrl$2.I$3 = i5;
            earnRewardsWebFragment$getLoadUrl$2.I$4 = i6;
            earnRewardsWebFragment$getLoadUrl$2.label = 1;
            objN = P.n(activityId2, activityUrl, version, string2, r8, earnRewardsWebFragment$getLoadUrl$2);
            if (objN == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) earnRewardsWebFragment$getLoadUrl$2.L$2;
            kotlin.b.b(objN);
        }
        String str = (String) objN;
        if (StringsKt.V(str)) {
            return "";
        }
        String strI = js1.i(str, StringsKt.M(str, "?", false) ? "&" : "?", StringsKt.a0((String) ref$ObjectRef.element, "&"));
        return (!(earnRewardsWebFragment.getActivity() instanceof MainActivity) || (context = earnRewardsWebFragment.getContext()) == null) ? strI : yk7.f(context, strI);
    }

    public static final void z(String str, EarnRewardsWebFragment earnRewardsWebFragment) {
        earnRewardsWebFragment.getClass();
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "EarnRewardWebFragment(), load url --> " + str);
        WebFragment2 webFragment2 = earnRewardsWebFragment.j;
        if (webFragment2 != null) {
            webFragment2.z = new x43(earnRewardsWebFragment, 0);
            webFragment2.O(str, earnRewardsWebFragment.l);
            return;
        }
        Fragment fragmentD = earnRewardsWebFragment.getChildFragmentManager().D("EarnRewardWebFragment");
        WebFragment2 webFragment3 = fragmentD instanceof WebFragment2 ? (WebFragment2) fragmentD : null;
        earnRewardsWebFragment.j = webFragment3;
        if (webFragment3 != null) {
            webFragment3.z = new x43(earnRewardsWebFragment, 4);
            webFragment3.O(str, earnRewardsWebFragment.l);
            return;
        }
        WebFragment2 webFragment4 = new WebFragment2();
        Bundle bundle = new Bundle();
        bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, new WebPageParams(null, str, "earn_rewards", "main_scene", null, false, 0, "EarnRewardWebFragment", null, null, null, null, null, null, null, null, null, true, earnRewardsWebFragment.l, false, 655217, null));
        webFragment4.setArguments(bundle);
        webFragment4.w = new x43(earnRewardsWebFragment, 2);
        webFragment4.z = new x43(earnRewardsWebFragment, 3);
        webFragment4.x = new kp2(earnRewardsWebFragment, 8);
        earnRewardsWebFragment.j = webFragment4;
        w childFragmentManager = earnRewardsWebFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.d(R.id.web_container, webFragment4, "EarnRewardWebFragment");
        aVar.f(false);
    }

    public final void A() {
        ds5 ds5Var = (ds5) getViewLifecycleOwnerLiveData().getValue();
        if (ds5Var == null) {
            return;
        }
        yt9 yt9Var = this.k;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ((nz3) k()).q.f();
        if (this.j == null) {
            ((nz3) k()).q.k();
        }
        this.k = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new EarnRewardsWebFragment$webViewLoadUrl$1(this, ds5Var, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_earn_rewards_web;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        if (!Intrinsics.b(cVar.a, "earn_rewards")) {
            com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "earn_rewards", cVar.a, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
            com.newleaf.app.android.victor.fcm.b.d = null;
            y43 y43Var = (y43) l();
            String str = cVar.a;
            str.getClass();
            y43Var.g = str;
            cVar.s1("earn_rewards");
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_POINT_UPDATE, Boolean.TYPE).post(Boolean.FALSE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((nz3) k()).q.setOnClickRefresh(new x43(this, 1));
        if (!ji1.v()) {
            this.f2315h = true;
        }
        A();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return;
        }
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "WebEarnReward onDestroy, WebView trace action report");
        List listQ0 = CollectionsKt.q0(arrayList);
        arrayList.clear();
        q57.h(this.m, this.l, listQ0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        yt9 yt9Var = this.k;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.k = null;
        this.j = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((y43) l()).g("main_scene", "earn_rewards");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        if (!Intrinsics.b(cVar.a, "earn_rewards")) {
            y43 y43Var = (y43) l();
            String str = cVar.a;
            str.getClass();
            y43Var.g = str;
        }
        cVar.s1("earn_rewards");
        LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_BUBBLE_UPDATE, Integer.TYPE).post(0);
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.i(System.currentTimeMillis(), jl5.h("enter_earn_reward_timestamp_record_", xxa.a.A()));
        k.k.getClass();
        g58 g58Var2 = g.b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var2.a("adjoe_switch", true).booleanValue()) {
            LinkedHashSet linkedHashSet = f.a;
            f.o();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return y43.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((y43) l()).c.observe(this, new f0(17, new ls1(23)));
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.rewards.c
            public final /* synthetic */ EarnRewardsWebFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                EarnRewardsWebFragment earnRewardsWebFragment = this.b;
                switch (i3) {
                    case 0:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$2$1(earnRewardsWebFragment, null), 3);
                        break;
                    case 1:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$3$1(earnRewardsWebFragment, null), 3);
                        break;
                    default:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$4$1(earnRewardsWebFragment, null), 3);
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_BILLING_BUY_SUCCESS).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.rewards.c
            public final /* synthetic */ EarnRewardsWebFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                EarnRewardsWebFragment earnRewardsWebFragment = this.b;
                switch (i4) {
                    case 0:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$2$1(earnRewardsWebFragment, null), 3);
                        break;
                    case 1:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$3$1(earnRewardsWebFragment, null), 3);
                        break;
                    default:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$4$1(earnRewardsWebFragment, null), 3);
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.rewards.c
            public final /* synthetic */ EarnRewardsWebFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                EarnRewardsWebFragment earnRewardsWebFragment = this.b;
                switch (i5) {
                    case 0:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$2$1(earnRewardsWebFragment, null), 3);
                        break;
                    case 1:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$3$1(earnRewardsWebFragment, null), 3);
                        break;
                    default:
                        ki1.C(androidx.lifecycle.b.a(earnRewardsWebFragment), null, null, new EarnRewardsWebFragment$observe$4$1(earnRewardsWebFragment, null), 3);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new xa(this, 13));
    }

    @Override // com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment
    public final void v() {
        if (SystemClock.elapsedRealtime() - this.g.getAndSet(SystemClock.elapsedRealtime()) > 500) {
            androidx.lifecycle.b.a(this).a(new EarnRewardsWebFragment$refresh$1(this, null));
        }
    }

    @Override // com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment
    public final void w() {
        if (this.f2316i) {
            this.f2316i = false;
            return;
        }
        if (SystemClock.elapsedRealtime() - this.g.getAndSet(SystemClock.elapsedRealtime()) > 500) {
            if (!this.f2315h) {
                WebFragment2 webFragment2 = this.j;
                if (webFragment2 != null) {
                    webFragment2.y(true);
                }
            } else if (ji1.v()) {
                this.f2315h = false;
                A();
            }
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        if (Intrinsics.b(cVar.a, "earn_rewards")) {
            return;
        }
        com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "earn_rewards", cVar.a, null, true, null, com.newleaf.app.android.victor.fcm.b.d, 40);
        com.newleaf.app.android.victor.fcm.b.d = null;
        y43 y43Var = (y43) l();
        String str = cVar.a;
        str.getClass();
        y43Var.g = str;
        cVar.s1("earn_rewards");
    }

    @Override // com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment
    public final void x(boolean z) {
        WebFragment2 webFragment2 = this.j;
        if (webFragment2 != null) {
            EarnRewardWebView earnRewardWebView = webFragment2.g;
            if (z) {
                if (earnRewardWebView != null) {
                    Stack stack = kqb.a;
                    kqb.c(earnRewardWebView, true);
                    return;
                }
                return;
            }
            if (earnRewardWebView != null) {
                Stack stack2 = kqb.a;
                kqb.c(earnRewardWebView, false);
            }
        }
    }
}

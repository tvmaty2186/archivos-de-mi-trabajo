package com.newleaf.app.android.victor;

import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.fcm.FcmPushParam;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.aa;
import defpackage.ca;
import defpackage.da8;
import defpackage.ft6;
import defpackage.g58;
import defpackage.gx;
import defpackage.h72;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mjb;
import defpackage.pq1;
import defpackage.qr9;
import defpackage.r32;
import defpackage.rr9;
import defpackage.rv;
import defpackage.ue9;
import defpackage.y02;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/SplashFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SplashFragment extends Fragment {
    public final Lazy a = kotlin.a.b(new ue9(14));
    public rr9 b;
    public boolean c;
    public boolean d;
    public final ca e;

    public SplashFragment() {
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(1), new da8(this, 22));
        caVarRegisterForActivityResult.getClass();
        this.e = caVarRegisterForActivityResult;
    }

    public static final void h(SplashFragment splashFragment, boolean z) {
        FragmentActivity activity;
        if (splashFragment.isStateSaved() || splashFragment.getLifecycle().b() == Lifecycle$State.INITIALIZED || splashFragment.getLifecycle().b() == Lifecycle$State.DESTROYED || (activity = splashFragment.getActivity()) == null) {
            return;
        }
        if (gx.a(activity)) {
            k.k.getClass();
            if (k.y()) {
                FragmentActivity activity2 = splashFragment.getActivity();
                if (activity2 != null) {
                    mjb mjbVar = new mjb(activity2);
                    String string = splashFragment.getString(R.string.vpn_forbid);
                    string.getClass();
                    mjbVar.r(string);
                    mjbVar.s();
                    String string2 = splashFragment.getString(R.string.ok);
                    string2.getClass();
                    mjbVar.q(string2);
                    mjbVar.p(new ft6(activity2, 20, mjbVar, splashFragment));
                    mjbVar.show();
                    lt8.a.l1("show");
                    return;
                }
                return;
            }
        }
        if (activity instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) activity;
            Fragment fragmentD = mainActivity.getSupportFragmentManager().D(AppConfig.TAG);
            MainFragment mainFragment = fragmentD instanceof MainFragment ? (MainFragment) fragmentD : null;
            if (mainFragment == null) {
                mainFragment = mainActivity.A;
            }
            mainActivity.A = mainFragment;
            if (mainFragment == null) {
                mainActivity.A = new MainFragment();
                w supportFragmentManager = mainActivity.getSupportFragmentManager();
                androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
                MainFragment mainFragment2 = mainActivity.A;
                mainFragment2.getClass();
                aVarG.c(R.id.main_layout, mainFragment2, AppConfig.TAG, 1);
                MainFragment mainFragment3 = mainActivity.A;
                mainFragment3.getClass();
                aVarG.l(mainFragment3, Lifecycle$State.CREATED);
                MainFragment mainFragment4 = mainActivity.A;
                mainFragment4.getClass();
                aVarG.l(mainFragment4, Lifecycle$State.STARTED);
                if (z) {
                    MainFragment mainFragment5 = mainActivity.A;
                    mainFragment5.getClass();
                    aVarG.l(mainFragment5, Lifecycle$State.RESUMED);
                }
                aVarG.f(false);
                String str = z ? "and Lifecycle.State.RESUMED" : "";
                h hVar = h.a;
                h.b("main fragment Lifecycle.State.CREATED " + str + " commit");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    public static final void j(SplashFragment splashFragment) {
        FragmentActivity activity;
        g58 g58Var;
        if (splashFragment.isStateSaved() || splashFragment.getLifecycle().b() == Lifecycle$State.INITIALIZED || splashFragment.getLifecycle().b() == Lifecycle$State.DESTROYED || (activity = splashFragment.getActivity()) == null) {
            return;
        }
        try {
            String str = Build.FINGERPRINT;
            if (str.startsWith("generic") || str.startsWith("unknown")) {
                k.k.getClass();
                g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                if (g58Var.a("is_emulator_switch", true).booleanValue()) {
                    rv.C("Splash", "Current device don not support");
                    activity.finish();
                    return;
                }
            } else {
                String str2 = Build.MODEL;
                if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || Build.BRAND.contains("generic")) {
                    k.k.getClass();
                    g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    if (g58Var.a("is_emulator_switch", true).booleanValue()) {
                        rv.C("Splash", "Current device don not support");
                        activity.finish();
                        return;
                    }
                } else {
                    String str3 = Build.DEVICE;
                    if (str3.startsWith("generic") && str3.endsWith("google_sdk")) {
                        k.k.getClass();
                        g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        if (g58Var.a("is_emulator_switch", true).booleanValue()) {
                            rv.C("Splash", "Current device don not support");
                            activity.finish();
                            return;
                        }
                    } else {
                        String str4 = Build.PRODUCT;
                        if (str4.equals(ServiceProvider.NAMED_SDK) || str4.equals("sdk_x86") || str4.equals("vbox86p")) {
                            k.k.getClass();
                            g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            if (g58Var.a("is_emulator_switch", true).booleanValue()) {
                                rv.C("Splash", "Current device don not support");
                                activity.finish();
                                return;
                            }
                        } else {
                            String[] strArr = Build.SUPPORTED_ABIS;
                            if (strArr.length > 0) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 < strArr.length) {
                                        if (strArr[i2].contains("x86")) {
                                            k.k.getClass();
                                            g58Var = g.b;
                                            if (g58Var == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            if (g58Var.a("is_emulator_switch", true).booleanValue()) {
                                                rv.C("Splash", "Current device don not support");
                                                activity.finish();
                                                return;
                                            }
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (gx.a(activity)) {
            k.k.getClass();
            if (k.y()) {
                return;
            }
        }
        Fragment fragmentD = activity.getSupportFragmentManager().D(AppConfig.TAG);
        if (fragmentD != null) {
            w supportFragmentManager = activity.getSupportFragmentManager();
            androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
            aVarG.l(fragmentD, Lifecycle$State.RESUMED);
            aVarG.f(false);
        }
        if (activity instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) activity;
            w supportFragmentManager2 = mainActivity.getSupportFragmentManager();
            supportFragmentManager2.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager2);
            aVar.k(splashFragment);
            aVar.f(false);
            ViewGroup viewGroup = (ViewGroup) mainActivity.findViewById(R.id.screen_layout);
            viewGroup.removeView(viewGroup.findViewById(R.id.splash_layout));
            h hVar = h.a;
            h.b("Remove SplashFragment");
        }
        h hVar2 = h.a;
        h.b("main fragment Lifecycle.State.RESUMED commit");
    }

    public static final void k(SplashFragment splashFragment) {
        splashFragment.getClass();
        rr9 rr9Var = new rr9(splashFragment, 0);
        splashFragment.b = rr9Var;
        try {
            if (Build.VERSION.SDK_INT < 33) {
                rr9Var.invoke(Boolean.TRUE);
                return;
            }
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (g58Var.a("denied_push_permission_splash", false).booleanValue()) {
                rr9Var.invoke(Boolean.TRUE);
            } else if (pq1.checkSelfPermission(splashFragment.requireContext(), "android.permission.POST_NOTIFICATIONS") == 0) {
                rr9Var.invoke(Boolean.TRUE);
            } else {
                l("show");
                splashFragment.e.b("android.permission.POST_NOTIFICATIONS");
            }
        } catch (Exception e) {
            e.printStackTrace();
            rr9Var.invoke(Boolean.TRUE);
        }
    }

    public static void l(String str) {
        lt8.a.I("m_custom_event", "sys_notification_popup", jl5.o("_action", str));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    public final void m(rr9 rr9Var) {
        Lazy lazy = this.a;
        boolean z = true;
        if (((com.newleaf.app.android.victor.splash.a) lazy.getValue()).a != null) {
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            SplashConfigBean splashConfigBean = ((com.newleaf.app.android.victor.splash.a) lazy.getValue()).a;
            bVar.A(splashConfigBean != null ? splashConfigBean.getBookId() : null);
            com.newleaf.app.android.victor.splash.a aVar = (com.newleaf.app.android.victor.splash.a) lazy.getValue();
            SplashConfigBean splashConfigBean2 = aVar.a;
            if (splashConfigBean2 != null) {
                i.a(splashConfigBean2, 11001, null, "splashScreen", 0, 0, 0, splashConfigBean2.getStart_play(), null, "splashScreen", null, 0, 0, null, null, null, 129772);
                aVar.a = null;
                com.newleaf.app.android.victor.fcm.b.b = null;
                h hVar = h.a;
                h.d("Ad");
            }
        } else if (com.newleaf.app.android.victor.fcm.b.b != null) {
            h hVar2 = h.a;
            h.g("push");
            com.newleaf.app.android.victor.deeplink.b bVar2 = com.newleaf.app.android.victor.deeplink.b.I;
            FcmPushParam fcmPushParam = com.newleaf.app.android.victor.fcm.b.b;
            bVar2.A(fcmPushParam != null ? fcmPushParam.getBookId() : null);
            LiveEventBus.get(EventBusConfigKt.EVENT_FCM_JUMP_ACTION).post(com.newleaf.app.android.victor.fcm.b.b);
        } else {
            com.newleaf.app.android.victor.deeplink.b bVar3 = com.newleaf.app.android.victor.deeplink.b.I;
            if (((PowerManager) bVar3.v.getValue()).isInteractive()) {
                String str = bVar3.e != null ? "clipboard" : "deeplink";
                if (bVar3.d()) {
                    rv.S(bVar3.a, "deepLinkActionDeal return true");
                    h hVar3 = h.a;
                    h.d(str);
                } else if (bVar3.c()) {
                    h hVar4 = h.a;
                    h.d("landingPage");
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        rr9Var.invoke(Boolean.valueOf(z));
    }

    public final void n(Function0 function0) {
        FragmentActivity activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity == null) {
            function0.invoke();
        } else if (mainActivity.C.g0()) {
            function0.invoke();
        } else {
            ki1.C(androidx.lifecycle.b.a(mainActivity), null, null, new MainActivity$runAfterMainActivityLaunchReady$1(mainActivity, function0, null), 3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(r32.z().booleanValue() ? R.layout.framlayout_splash_low : R.layout.framlayout_splash, viewGroup, false);
        viewInflate.getClass();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.b = null;
        this.d = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        view.setOnClickListener(new h72(6));
        FrameLayout frameLayout = (FrameLayout) view;
        if (this.d) {
            return;
        }
        int i2 = 1;
        this.d = true;
        Bundle arguments = getArguments();
        boolean z = arguments != null ? arguments.getBoolean("first_launch", false) : false;
        com.newleaf.app.android.victor.splash.a aVar = (com.newleaf.app.android.victor.splash.a) this.a.getValue();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        qr9 qr9Var = new qr9(this, i2);
        int i3 = 2;
        aVar.h(fragmentActivityRequireActivity, this, frameLayout, z, qr9Var, new qr9(this, i3), new rr9(this, i3));
        h hVar = h.a;
        h.b("SplashFragment startSplashFlow");
    }
}

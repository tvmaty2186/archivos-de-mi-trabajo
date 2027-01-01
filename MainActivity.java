package com.newleaf.app.android.victor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.w;
import com.android.billingclient.api.BillingClient;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.im.client.ClientLogger;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.manager.i;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.m;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.paylib.iap.BillingMode;
import com.newleaf.app.android.victor.paylib.iap.a;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$Priority;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$StartPolicy;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.floatview.EarnRewardGuideFloatView;
import defpackage.aa4;
import defpackage.aj1;
import defpackage.ap3;
import defpackage.b72;
import defpackage.bh7;
import defpackage.bia;
import defpackage.bq7;
import defpackage.c35;
import defpackage.d11;
import defpackage.dd8;
import defpackage.dx;
import defpackage.dx0;
import defpackage.e16;
import defpackage.f11;
import defpackage.fg0;
import defpackage.fr5;
import defpackage.g58;
import defpackage.gf8;
import defpackage.gj;
import defpackage.igb;
import defpackage.j2b;
import defpackage.jc7;
import defpackage.jl5;
import defpackage.jna;
import defpackage.jx5;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.lt8;
import defpackage.lu0;
import defpackage.m03;
import defpackage.m36;
import defpackage.m55;
import defpackage.mb1;
import defpackage.mf8;
import defpackage.my5;
import defpackage.n36;
import defpackage.n39;
import defpackage.nk2;
import defpackage.ofa;
import defpackage.os6;
import defpackage.p36;
import defpackage.px8;
import defpackage.py5;
import defpackage.q36;
import defpackage.r32;
import defpackage.rf8;
import defpackage.rv;
import defpackage.sf9;
import defpackage.su9;
import defpackage.te6;
import defpackage.tm9;
import defpackage.tr;
import defpackage.tt8;
import defpackage.u36;
import defpackage.v36;
import defpackage.w69;
import defpackage.wo4;
import defpackage.x36;
import defpackage.x94;
import defpackage.xi9;
import defpackage.xj6;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y02;
import defpackage.yt9;
import defpackage.z58;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/MainActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/CommonActivity;", "<init>", "()V", "xj6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivity extends CommonActivity {
    public static boolean P;
    public static boolean Q;
    public static final Lazy R = kotlin.a.b(new jx5(13));
    public MainFragment A;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean H;
    public boolean I;
    public boolean J;
    public String K;
    public q36 L;
    public p36 M;
    public final AtomicInteger B = new AtomicInteger(0);
    public final aj1 C = new aj1();
    public final AtomicBoolean G = new AtomicBoolean(false);
    public final m36 N = new m36(this, 2);
    public final Lazy O = kotlin.a.b(new n36(this, 18));

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object B(MainActivity mainActivity, dx dxVar, Class cls, ContinuationImpl continuationImpl) {
        MainActivity$runMainActivityStartupInitializer$1 mainActivity$runMainActivityStartupInitializer$1;
        mainActivity.getClass();
        if (continuationImpl instanceof MainActivity$runMainActivityStartupInitializer$1) {
            mainActivity$runMainActivityStartupInitializer$1 = (MainActivity$runMainActivityStartupInitializer$1) continuationImpl;
            int i2 = mainActivity$runMainActivityStartupInitializer$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mainActivity$runMainActivityStartupInitializer$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mainActivity$runMainActivityStartupInitializer$1 = new MainActivity$runMainActivityStartupInitializer$1(mainActivity, continuationImpl);
            }
        } else {
            mainActivity$runMainActivityStartupInitializer$1 = new MainActivity$runMainActivityStartupInitializer$1(mainActivity, continuationImpl);
        }
        Object obj = mainActivity$runMainActivityStartupInitializer$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mainActivity$runMainActivityStartupInitializer$1.label;
        boolean z = true;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                mainActivity$runMainActivityStartupInitializer$1.L$0 = SpillingKt.nullOutSpilledVariable(dxVar);
                mainActivity$runMainActivityStartupInitializer$1.L$1 = SpillingKt.nullOutSpilledVariable(cls);
                mainActivity$runMainActivityStartupInitializer$1.label = 1;
                if (dxVar.f(cls, mainActivity$runMainActivityStartupInitializer$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC != null) {
                firebaseCrashlyticsC.recordException(th);
            }
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    public static void C(MainActivity mainActivity, String str, MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority, MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode, MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy, n36 n36Var, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            mainActivityStartupTaskOrchestrator$RunMode = MainActivityStartupTaskOrchestrator$RunMode.IDLE;
        }
        MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode2 = mainActivityStartupTaskOrchestrator$RunMode;
        if ((i2 & 8) != 0) {
            mainActivityStartupTaskOrchestrator$StartPolicy = MainActivityStartupTaskOrchestrator$StartPolicy.AFTER_START;
        }
        MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy2 = mainActivityStartupTaskOrchestrator$StartPolicy;
        int i3 = 16;
        Function0 jx5Var = n36Var;
        if ((i2 & 16) != 0) {
            jx5Var = new jx5(i3);
        }
        x36 x36Var = (x36) mainActivity.O.getValue();
        x36Var.getClass();
        mainActivityStartupTaskOrchestrator$Priority.getClass();
        mainActivityStartupTaskOrchestrator$RunMode2.getClass();
        mainActivityStartupTaskOrchestrator$StartPolicy2.getClass();
        x36Var.d(new f11(x36Var, str, mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode2, mainActivityStartupTaskOrchestrator$StartPolicy2, jx5Var, function0));
    }

    public static boolean D(Intent intent) {
        boolean z;
        intent.getClass();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            z = false;
        } else {
            String string = extras.getString("google.message_id");
            if (string == null) {
                string = extras.getString("message_id");
            }
            z = !(string == null || string.length() == 0);
        }
        if (!z) {
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            Uri data = intent.getData();
            bVar.getClass();
            if (data != null) {
                try {
                    String string2 = data.toString();
                    string2.getClass();
                    if (d.y(string2, "cmsvictor", false) || d.y(string2, "https", false)) {
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final void E() {
        Object objH;
        if (!this.I && this.H && this.J) {
            this.I = true;
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler != null) {
                mainHandler.removeCallbacks(this.N);
            }
            x36 x36Var = (x36) this.O.getValue();
            x36Var.getClass();
            x36Var.d(new v36(x36Var, 2));
            g gVar = g.a;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (g58Var.a("sequential_switches", false).booleanValue()) {
                Object obj = su9.a;
                boolean zD = xj6.d();
                UserInfo userInfoB = xxa.a.B();
                Boolean boolValueOf = userInfoB != null ? Boolean.valueOf(userInfoB.getAdSdkSwitch()) : null;
                Lazy lazy = com.newleaf.app.android.victor.ad.g.u;
                int iE = n39.o().e();
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(Boolean.valueOf(CmsAdSdk.INSTANCE.isInit()));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool;
                }
                boolean zBooleanValue = ((Boolean) objH).booleanValue();
                boolean z = this.H;
                boolean z2 = this.I;
                boolean z3 = this.J;
                String str = this.K;
                LinkedHashMap linkedHashMapC = su9.c(zD, "startup_task_scheduler_start", boolValueOf, iE, zBooleanValue);
                LinkedHashMap linkedHashMapB = su9.b("startup_task_scheduler_start");
                linkedHashMapB.putAll(linkedHashMapC);
                linkedHashMapB.put("startup_tasks_prepared", Boolean.valueOf(z));
                linkedHashMapB.put("startup_tasks_started", Boolean.valueOf(z2));
                linkedHashMapB.put("startup_scene_ready", Boolean.valueOf(z3));
                if (str == null) {
                    str = "unknown";
                }
                linkedHashMapB.put("startup_scene_ready_reason", str);
                Object obj2 = su9.a;
                su9.a(linkedHashMapB);
                su9.d("ad_delay_ab_perf", linkedHashMapB);
            }
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        tm9.b();
        Lazy lazy = q.a;
        q.b();
        com.newleaf.app.android.victor.deeplink.b.I.G();
        l lVar = xxa.a;
        lVar.e = null;
        lVar.f2145h = false;
        CopyOnWriteArrayList copyOnWriteArrayList = SearchViewModel.A;
        lu0.o();
        rv.S("HomePage", "MainActivity finish=su");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        b72 b72Var = xi9.a;
        xi9.b(i2, i3, intent);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        tm9.b();
        WeakReference weakReference = u36.a;
        if ((weakReference != null ? (MainActivity) weakReference.get() : null) == this) {
            u36.a = null;
        }
        z58.a();
        m03.a();
        h hVar = h.a;
        h.b("MainActivity onDestroy");
        x36 x36Var = (x36) this.O.getValue();
        x36Var.getClass();
        x36Var.d(new v36(x36Var, 0));
        q36 q36Var = this.L;
        if (q36Var != null) {
            mf8.a.f.remove(q36Var);
        }
        p36 p36Var = this.M;
        if (p36Var != null) {
            mf8.a.g.remove(p36Var);
        }
        this.L = null;
        this.M = null;
        n39.p().s();
        i iVar = i.e;
        jna.y().b();
        com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
        bVar.G();
        p.a.w();
        Lazy lazy = wo4.r;
        te6.h0().d();
        Intent intent = getIntent();
        if (intent != null) {
            intent.replaceExtras((Bundle) null);
        }
        gj.a();
        AdFromChannel adFromChannel = c.a;
        c.c();
        Lazy lazy2 = o.a;
        o.f();
        xxa.a.j = -1;
        ContinueWatchCardView.C = false;
        d11.a();
        rv.S("HomePage", "MainActivity onDestroy=su");
        gf8.f2860i.d();
        Set set = x94.a;
        x94.b();
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeCallbacks(this.N);
        }
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = null;
        this.F = false;
        this.G.set(false);
        bVar.A = false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        h hVar = h.a;
        h.b("MainActivity onNewIntent");
        if (D(intent)) {
            bq7.a(true);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
        dd8.b(intent.getExtras());
        com.newleaf.app.android.victor.fcm.b.d(intent.getExtras(), false);
        com.newleaf.app.android.victor.deeplink.b.I.b(intent.getData());
        jna.g(intent.getExtras());
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onRestoreInstanceState(bundle);
        h hVar = h.a;
        h.b("MainActivity onRestoreInstanceState isSwitchLanguage:" + r32.k);
        if (r32.k) {
            r32.k = false;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (r32.k) {
            String str = com.newleaf.app.android.victor.skin.b.b;
            bh7.v().c();
            Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
            ofa.s().b();
            Lazy lazy2 = bia.b;
            bh7.u().b();
            Intent intent = getIntent();
            if (intent != null) {
                intent.replaceExtras((Bundle) null);
            }
            recreate();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void y(Bundle bundle) {
        yt9 yt9Var;
        if (bundle != null) {
            e16 e16Var = e16.a;
            e16.f(this);
        }
        g gVar = g.a;
        if (g.R()) {
            xxa.a.k = true;
        }
        new w69(this, new c35(13));
        if (os6.a.i()) {
            rv.C("HomePage", "Has MainActivity so finish return");
            h hVar = h.a;
            h.b("Has MainActivity so finish return");
            finish();
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(R.id.screen_layout);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FragmentContainerView fragmentContainerView = new FragmentContainerView(this);
        fragmentContainerView.setId(R.id.main_layout);
        fragmentContainerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(fragmentContainerView);
        FragmentContainerView fragmentContainerView2 = new FragmentContainerView(this);
        fragmentContainerView2.setId(R.id.splash_layout);
        fragmentContainerView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(fragmentContainerView2);
        setContentView(frameLayout);
        Fragment fragmentD = getSupportFragmentManager().D(AppConfig.TAG);
        this.A = fragmentD instanceof MainFragment ? (MainFragment) fragmentD : null;
        Fragment fragmentD2 = getSupportFragmentManager().D("splash");
        SplashFragment splashFragment = fragmentD2 instanceof SplashFragment ? (SplashFragment) fragmentD2 : null;
        final int i2 = 0;
        if (this.A == null && splashFragment == null) {
            com.newleaf.app.android.victor.deeplink.b.I.s = false;
            AppConfig appConfig = AppConfig.INSTANCE;
            appConfig.setShowVipFreeToast(false);
            appConfig.getHasShowedVipToastBookList().clear();
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            SplashFragment splashFragment2 = new SplashFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("first_launch", g.R());
            splashFragment2.setArguments(bundle2);
            Unit unit = Unit.a;
            aVar.c(R.id.splash_layout, splashFragment2, "splash", 1);
            aVar.g();
            h hVar2 = h.a;
            h.b("Add SplashFragment commit");
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String strValueOf = String.valueOf((int) (((Math.random() * 9.0d) + 1.0d) * 1.0E7d));
        cVar.l = strValueOf;
        if (strValueOf == null) {
            strValueOf = "";
        }
        mb1.b(new tr(null, null, strValueOf, 59, null, null, null));
        String str = (String) g.E("", "pending_process_kill_reason");
        if (str.length() != 0) {
            long jLongValue = ((Number) g.E(0L, "pending_process_kill_stay_ms")).longValue();
            long jLongValue2 = ((Number) g.E(0L, "pending_process_kill_elapsed_time")).longValue();
            aa4 aa4Var = tt8.a;
            LinkedHashMap linkedHashMapO = jl5.o("reason", str);
            linkedHashMapO.put("stayInBackgroundMs", Long.valueOf(jLongValue));
            linkedHashMapO.put("killElapsedTime", Long.valueOf(jLongValue2));
            Unit unit2 = Unit.a;
            aa4Var.m("m_custom_event", "process_kill", linkedHashMapO);
            g.X("", "pending_process_kill_reason");
            g.X(0L, "pending_process_kill_stay_ms");
            g.X(0L, "pending_process_kill_elapsed_time");
        }
        h hVar3 = h.a;
        h.b("MainActivity onCreate");
        com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
        bVar.A = false;
        bVar.y = -1L;
        bVar.B = SystemClock.elapsedRealtime();
        ContinueWatchCardView.C = false;
        EarnRewardGuideFloatView.D = false;
        dx0.a.compareAndSet(true, false);
        p pVar = p.a;
        HashMap map = p.l;
        HashMap map2 = p.k;
        try {
            yt9 yt9Var2 = p.f2148i;
            if (yt9Var2 != null) {
                yt9Var = null;
                yt9Var2.h(null);
            } else {
                yt9Var = null;
            }
            p.f2148i = yt9Var;
            ((HashMap) p.g.getValue()).clear();
            p.j().clear();
            p.f = false;
            Collection collectionValues = map2.values();
            collectionValues.getClass();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((xw5) it.next()).dismiss();
            }
            map2.clear();
            Collection collectionValues2 = map.values();
            collectionValues2.getClass();
            Iterator it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                ((xw5) it2.next()).dismiss();
            }
            map.clear();
            p.m.postValue(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        igb igbVar = igb.d;
        igbVar.getClass();
        try {
            igbVar.b.clear();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        m.d = false;
        ClientLogger.setLogger(new my5(5));
        LiveEventBus.config().autoClear(true);
        LiveEventBus.config().enableLogger(false);
        Iterator it3 = nk2.a.entrySet().iterator();
        while (it3.hasNext()) {
            ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it3.next()).getValue()).o();
        }
        l8c.f3547i = this;
        synchronized (fg0.a) {
            int i3 = 3;
            if (py5.e == null) {
                py5.e = (Application) getApplicationContext();
                py5.e.registerActivityLifecycleCallbacks(new sf9(i3));
            }
        }
        h hVar4 = h.a;
        h.b("MainActivity initSDK completed");
        q36 q36Var = this.L;
        if (q36Var != null) {
            mf8.a.f.remove(q36Var);
        }
        p36 p36Var = this.M;
        if (p36Var != null) {
            mf8.a.g.remove(p36Var);
        }
        q36 q36Var2 = new q36();
        this.L = q36Var2;
        this.M = new p36();
        rf8 rf8Var = mf8.a;
        rf8Var.f.add(q36Var2);
        p36 p36Var2 = this.M;
        if (p36Var2 != null) {
            rf8Var.g.add(p36Var2);
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new jc7(this) { // from class: o36
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
            /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
            /* JADX WARN: Code duplicated, block: B:51:0x0102  */
            /* JADX WARN: Code duplicated, block: B:52:0x0107  */
            /* JADX WARN: Code duplicated, block: B:55:0x0110  */
            /* JADX WARN: Code duplicated, block: B:56:0x0113  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                BillingMode billingMode;
                UserInfo userInfoB;
                boolean third_pay_compliance_switch;
                UserInfo userInfoB2;
                String login_country;
                BillingClient billingClient;
                switch (i2) {
                    case 0:
                        boolean z = MainActivity.P;
                        eq8.i(eq8.a);
                        l lVar = xxa.a;
                        boolean zO0 = lVar.o0();
                        MainActivity mainActivity = this.b;
                        if (zO0) {
                            UserInfo userInfoB3 = lVar.B();
                            if ((userInfoB3 != null ? userInfoB3.getDisable_pop_ups() : null) != null) {
                                HashMap map3 = nk2.a;
                                b bVarA = nk2.a(TabType.HOME);
                                UserInfo userInfoB4 = lVar.B();
                                bVarA.a(new b5(mainActivity, userInfoB4 != null ? userInfoB4.getDisable_pop_ups() : null));
                                return;
                            }
                        }
                        com.newleaf.app.android.victor.paylib.iap.b bVar2 = na4.a;
                        bVar2.getClass();
                        boolean zE = a.e();
                        r36 r36Var = new r36();
                        bVar2.getClass();
                        if (lVar.c()) {
                            billingMode = BillingMode.ALT_BILLING;
                        } else {
                            UserInfo userInfoB5 = lVar.B();
                            if ((userInfoB5 != null ? userInfoB5.getThird_pay_compliance_switch() : false) || lVar.f0()) {
                                UserInfo userInfoB6 = lVar.B();
                                if (Intrinsics.b(userInfoB6 != null ? userInfoB6.getLogin_country() : null, "us")) {
                                    billingMode = BillingMode.US_CONTENT_PAY;
                                } else {
                                    userInfoB = lVar.B();
                                    if (userInfoB != null) {
                                        third_pay_compliance_switch = userInfoB.getThird_pay_compliance_switch();
                                    } else {
                                        third_pay_compliance_switch = false;
                                    }
                                    if (!third_pay_compliance_switch || lVar.f0()) {
                                        userInfoB2 = lVar.B();
                                        if (userInfoB2 != null) {
                                            login_country = userInfoB2.getLogin_country();
                                        } else {
                                            login_country = null;
                                        }
                                        if (Intrinsics.b(login_country, "jp")) {
                                            billingMode = BillingMode.JP_EXTERNAL_PAY;
                                        } else {
                                            billingMode = BillingMode.NORMAL;
                                        }
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                }
                            } else {
                                userInfoB = lVar.B();
                                if (userInfoB != null) {
                                    third_pay_compliance_switch = userInfoB.getThird_pay_compliance_switch();
                                } else {
                                    third_pay_compliance_switch = false;
                                }
                                if (third_pay_compliance_switch) {
                                    userInfoB2 = lVar.B();
                                    if (userInfoB2 != null) {
                                        login_country = userInfoB2.getLogin_country();
                                    } else {
                                        login_country = null;
                                    }
                                    if (Intrinsics.b(login_country, "jp")) {
                                        billingMode = BillingMode.JP_EXTERNAL_PAY;
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                } else {
                                    userInfoB2 = lVar.B();
                                    if (userInfoB2 != null) {
                                        login_country = userInfoB2.getLogin_country();
                                    } else {
                                        login_country = null;
                                    }
                                    if (Intrinsics.b(login_country, "jp")) {
                                        billingMode = BillingMode.JP_EXTERNAL_PAY;
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                }
                            }
                        }
                        int i4 = 1;
                        int i5 = 2;
                        if (bVar2.l != billingMode || (!a.f() && ((billingClient = com.newleaf.app.android.victor.paylib.iap.d.a) == null || !billingClient.isReady()))) {
                            if (billingMode == BillingMode.US_CONTENT_PAY) {
                                BillingClient billingClient2 = a.a;
                                if (billingClient2 != null) {
                                    billingClient2.endConnection();
                                    a.a = null;
                                    a.b = null;
                                }
                                zy5 zy5Var = zy5.a;
                                zy5Var.f("cms_pay", "init google us iap");
                                Application application = AppConfig.INSTANCE.getApplication();
                                pa4 pa4Var = new pa4(bVar2, r36Var, i4);
                                application.getClass();
                                com.newleaf.app.android.victor.paylib.iap.d.g = pa4Var;
                                if (com.newleaf.app.android.victor.paylib.iap.d.a == null) {
                                    com.newleaf.app.android.victor.paylib.iap.d.a = BillingClient.newBuilder(application).enableBillingProgram(1).build();
                                }
                                zy5Var.f("cms_pay", " begin Google Play US pay connect 111");
                                BillingClient billingClient3 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                billingClient3.getClass();
                                if (billingClient3.getConnectionState() != 2) {
                                    BillingClient billingClient4 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                    billingClient4.getClass();
                                    if (billingClient4.getConnectionState() != 1) {
                                        BillingClient billingClient5 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                        billingClient5.getClass();
                                        billingClient5.startConnection(new k53(11));
                                    }
                                }
                            } else {
                                BillingClient billingClient6 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                if (billingClient6 != null) {
                                    billingClient6.endConnection();
                                    com.newleaf.app.android.victor.paylib.iap.d.a = null;
                                }
                                bVar2.q(billingMode, r36Var);
                            }
                        }
                        int i6 = 3;
                        if (zE && bVar2.l != BillingMode.US_CONTENT_PAY) {
                            if (a.e()) {
                                a.k(false, new oa4(bVar2, i5));
                                a.k(true, new oa4(bVar2, i6));
                            } else {
                                rv.S("cms_pay", "queryAndRepairUnconsumedOrders: billing not connected, skip");
                            }
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority = MainActivityStartupTaskOrchestrator$Priority.P0;
                        MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy = MainActivityStartupTaskOrchestrator$StartPolicy.IMMEDIATE;
                        MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode = MainActivityStartupTaskOrchestrator$RunMode.MAIN_POST;
                        MainActivity.C(mainActivity, "getForYouNetData", mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode, mainActivityStartupTaskOrchestrator$StartPolicy, null, new jx5(6), 16);
                        MainActivity.C(mainActivity, "requestNotice", mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode, null, null, new n36(mainActivity, 3), 24);
                        MainActivity.C(mainActivity, "getPopConfig", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(10), 28);
                        MainActivity.C(mainActivity, "getLotteryPopupConfig", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(11), 28);
                        com.newleaf.app.android.victor.deeplink.b bVar3 = com.newleaf.app.android.victor.deeplink.b.I;
                        if (bVar3.z) {
                            bVar3.x();
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority2 = MainActivityStartupTaskOrchestrator$Priority.P1;
                        MainActivity.C(mainActivity, "requestPushConfig", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity, 4), 28);
                        MainActivity.C(mainActivity, "RSIMLogin", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(12), 28);
                        g gVar2 = g.a;
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        if (g58Var.a("sequential_switches", false).booleanValue() && mainActivity.G.compareAndSet(false, true)) {
                            MainActivity.C(mainActivity, "reportAdPerf", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity, 5), 28);
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority3 = MainActivityStartupTaskOrchestrator$Priority.P2;
                        MainActivity.C(mainActivity, "RewardWebManager.checkUpdate", mainActivityStartupTaskOrchestrator$Priority3, null, null, new n36(mainActivity, 6), new n36(mainActivity, 7), 12);
                        ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
                        com.newleaf.app.android.victor.ad.backup.a.b();
                        boolean z2 = MainActivity.P;
                        if (xj6.d()) {
                            MainActivity.C(mainActivity, "RsAdManager.initAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new n36(mainActivity, 8), 28);
                            MainActivity.C(mainActivity, "initInterstitialAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new jx5(7), 28);
                            MainActivity.C(mainActivity, "loadMapleAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new n36(mainActivity, 2), 28);
                        } else {
                            AdFromChannel adFromChannel = c.a;
                            c.f(mainActivity);
                            Lazy lazy = com.newleaf.app.android.victor.ad.g.u;
                            if (n39.o().g == n39.o().f && !n39.o().f1907i) {
                                n39.o().k(false);
                            }
                            com.newleaf.app.android.victor.ad.mapleAd.a aVar2 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                            com.newleaf.app.android.victor.ad.mapleAd.a.l(mainActivity);
                        }
                        MainActivity.C(mainActivity, "getForegroundServiceConfig", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(8), 28);
                        MainActivity.C(mainActivity, "retrySavedPreferenceByNet", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new jx5(9), 28);
                        return;
                    case 1:
                        boolean z3 = MainActivity.P;
                        boolean zD = xj6.d();
                        MainActivity mainActivity2 = this.b;
                        if (zD) {
                            MainActivity.C(mainActivity2, "RsAdManager.initAd", MainActivityStartupTaskOrchestrator$Priority.P2, null, null, null, new n36(mainActivity2, 12), 28);
                            return;
                        } else {
                            AdFromChannel adFromChannel2 = c.a;
                            c.f(mainActivity2);
                            return;
                        }
                    default:
                        boolean z4 = MainActivity.P;
                        com.newleaf.app.android.victor.paylib.iap.b bVar4 = na4.a;
                        if (bVar4.r()) {
                            rv.S("cms_pay", "SkuDetail after system config update");
                            k kVar = k.k;
                            com.newleaf.app.android.victor.paylib.iap.b.t(bVar4, kVar.e(), "inapp");
                            com.newleaf.app.android.victor.paylib.iap.b.t(bVar4, kVar.h(), "subs");
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority4 = MainActivityStartupTaskOrchestrator$Priority.P2;
                        MainActivity mainActivity3 = this.b;
                        MainActivity.C(mainActivity3, "requestIMA", mainActivityStartupTaskOrchestrator$Priority4, null, null, null, new n36(mainActivity3, 9), 28);
                        return;
                }
            }
        });
        final int i4 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_TIMEOUT).observe(this, new jc7(this) { // from class: o36
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
            /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
            /* JADX WARN: Code duplicated, block: B:51:0x0102  */
            /* JADX WARN: Code duplicated, block: B:52:0x0107  */
            /* JADX WARN: Code duplicated, block: B:55:0x0110  */
            /* JADX WARN: Code duplicated, block: B:56:0x0113  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                BillingMode billingMode;
                UserInfo userInfoB;
                boolean third_pay_compliance_switch;
                UserInfo userInfoB2;
                String login_country;
                BillingClient billingClient;
                switch (i4) {
                    case 0:
                        boolean z = MainActivity.P;
                        eq8.i(eq8.a);
                        l lVar = xxa.a;
                        boolean zO0 = lVar.o0();
                        MainActivity mainActivity = this.b;
                        if (zO0) {
                            UserInfo userInfoB3 = lVar.B();
                            if ((userInfoB3 != null ? userInfoB3.getDisable_pop_ups() : null) != null) {
                                HashMap map3 = nk2.a;
                                b bVarA = nk2.a(TabType.HOME);
                                UserInfo userInfoB4 = lVar.B();
                                bVarA.a(new b5(mainActivity, userInfoB4 != null ? userInfoB4.getDisable_pop_ups() : null));
                                return;
                            }
                        }
                        com.newleaf.app.android.victor.paylib.iap.b bVar2 = na4.a;
                        bVar2.getClass();
                        boolean zE = a.e();
                        r36 r36Var = new r36();
                        bVar2.getClass();
                        if (lVar.c()) {
                            billingMode = BillingMode.ALT_BILLING;
                        } else {
                            UserInfo userInfoB5 = lVar.B();
                            if ((userInfoB5 != null ? userInfoB5.getThird_pay_compliance_switch() : false) || lVar.f0()) {
                                UserInfo userInfoB6 = lVar.B();
                                if (Intrinsics.b(userInfoB6 != null ? userInfoB6.getLogin_country() : null, "us")) {
                                    billingMode = BillingMode.US_CONTENT_PAY;
                                } else {
                                    userInfoB = lVar.B();
                                    if (userInfoB != null) {
                                        third_pay_compliance_switch = userInfoB.getThird_pay_compliance_switch();
                                    } else {
                                        third_pay_compliance_switch = false;
                                    }
                                    if (!third_pay_compliance_switch || lVar.f0()) {
                                        userInfoB2 = lVar.B();
                                        if (userInfoB2 != null) {
                                            login_country = userInfoB2.getLogin_country();
                                        } else {
                                            login_country = null;
                                        }
                                        if (Intrinsics.b(login_country, "jp")) {
                                            billingMode = BillingMode.JP_EXTERNAL_PAY;
                                        } else {
                                            billingMode = BillingMode.NORMAL;
                                        }
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                }
                            } else {
                                userInfoB = lVar.B();
                                if (userInfoB != null) {
                                    third_pay_compliance_switch = userInfoB.getThird_pay_compliance_switch();
                                } else {
                                    third_pay_compliance_switch = false;
                                }
                                if (third_pay_compliance_switch) {
                                    userInfoB2 = lVar.B();
                                    if (userInfoB2 != null) {
                                        login_country = userInfoB2.getLogin_country();
                                    } else {
                                        login_country = null;
                                    }
                                    if (Intrinsics.b(login_country, "jp")) {
                                        billingMode = BillingMode.JP_EXTERNAL_PAY;
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                } else {
                                    userInfoB2 = lVar.B();
                                    if (userInfoB2 != null) {
                                        login_country = userInfoB2.getLogin_country();
                                    } else {
                                        login_country = null;
                                    }
                                    if (Intrinsics.b(login_country, "jp")) {
                                        billingMode = BillingMode.JP_EXTERNAL_PAY;
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                }
                            }
                        }
                        int i5 = 1;
                        int i6 = 2;
                        if (bVar2.l != billingMode || (!a.f() && ((billingClient = com.newleaf.app.android.victor.paylib.iap.d.a) == null || !billingClient.isReady()))) {
                            if (billingMode == BillingMode.US_CONTENT_PAY) {
                                BillingClient billingClient2 = a.a;
                                if (billingClient2 != null) {
                                    billingClient2.endConnection();
                                    a.a = null;
                                    a.b = null;
                                }
                                zy5 zy5Var = zy5.a;
                                zy5Var.f("cms_pay", "init google us iap");
                                Application application = AppConfig.INSTANCE.getApplication();
                                pa4 pa4Var = new pa4(bVar2, r36Var, i5);
                                application.getClass();
                                com.newleaf.app.android.victor.paylib.iap.d.g = pa4Var;
                                if (com.newleaf.app.android.victor.paylib.iap.d.a == null) {
                                    com.newleaf.app.android.victor.paylib.iap.d.a = BillingClient.newBuilder(application).enableBillingProgram(1).build();
                                }
                                zy5Var.f("cms_pay", " begin Google Play US pay connect 111");
                                BillingClient billingClient3 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                billingClient3.getClass();
                                if (billingClient3.getConnectionState() != 2) {
                                    BillingClient billingClient4 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                    billingClient4.getClass();
                                    if (billingClient4.getConnectionState() != 1) {
                                        BillingClient billingClient5 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                        billingClient5.getClass();
                                        billingClient5.startConnection(new k53(11));
                                    }
                                }
                            } else {
                                BillingClient billingClient6 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                if (billingClient6 != null) {
                                    billingClient6.endConnection();
                                    com.newleaf.app.android.victor.paylib.iap.d.a = null;
                                }
                                bVar2.q(billingMode, r36Var);
                            }
                        }
                        int i7 = 3;
                        if (zE && bVar2.l != BillingMode.US_CONTENT_PAY) {
                            if (a.e()) {
                                a.k(false, new oa4(bVar2, i6));
                                a.k(true, new oa4(bVar2, i7));
                            } else {
                                rv.S("cms_pay", "queryAndRepairUnconsumedOrders: billing not connected, skip");
                            }
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority = MainActivityStartupTaskOrchestrator$Priority.P0;
                        MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy = MainActivityStartupTaskOrchestrator$StartPolicy.IMMEDIATE;
                        MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode = MainActivityStartupTaskOrchestrator$RunMode.MAIN_POST;
                        MainActivity.C(mainActivity, "getForYouNetData", mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode, mainActivityStartupTaskOrchestrator$StartPolicy, null, new jx5(6), 16);
                        MainActivity.C(mainActivity, "requestNotice", mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode, null, null, new n36(mainActivity, 3), 24);
                        MainActivity.C(mainActivity, "getPopConfig", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(10), 28);
                        MainActivity.C(mainActivity, "getLotteryPopupConfig", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(11), 28);
                        com.newleaf.app.android.victor.deeplink.b bVar3 = com.newleaf.app.android.victor.deeplink.b.I;
                        if (bVar3.z) {
                            bVar3.x();
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority2 = MainActivityStartupTaskOrchestrator$Priority.P1;
                        MainActivity.C(mainActivity, "requestPushConfig", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity, 4), 28);
                        MainActivity.C(mainActivity, "RSIMLogin", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(12), 28);
                        g gVar2 = g.a;
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        if (g58Var.a("sequential_switches", false).booleanValue() && mainActivity.G.compareAndSet(false, true)) {
                            MainActivity.C(mainActivity, "reportAdPerf", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity, 5), 28);
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority3 = MainActivityStartupTaskOrchestrator$Priority.P2;
                        MainActivity.C(mainActivity, "RewardWebManager.checkUpdate", mainActivityStartupTaskOrchestrator$Priority3, null, null, new n36(mainActivity, 6), new n36(mainActivity, 7), 12);
                        ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
                        com.newleaf.app.android.victor.ad.backup.a.b();
                        boolean z2 = MainActivity.P;
                        if (xj6.d()) {
                            MainActivity.C(mainActivity, "RsAdManager.initAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new n36(mainActivity, 8), 28);
                            MainActivity.C(mainActivity, "initInterstitialAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new jx5(7), 28);
                            MainActivity.C(mainActivity, "loadMapleAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new n36(mainActivity, 2), 28);
                        } else {
                            AdFromChannel adFromChannel = c.a;
                            c.f(mainActivity);
                            Lazy lazy = com.newleaf.app.android.victor.ad.g.u;
                            if (n39.o().g == n39.o().f && !n39.o().f1907i) {
                                n39.o().k(false);
                            }
                            com.newleaf.app.android.victor.ad.mapleAd.a aVar2 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                            com.newleaf.app.android.victor.ad.mapleAd.a.l(mainActivity);
                        }
                        MainActivity.C(mainActivity, "getForegroundServiceConfig", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(8), 28);
                        MainActivity.C(mainActivity, "retrySavedPreferenceByNet", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new jx5(9), 28);
                        return;
                    case 1:
                        boolean z3 = MainActivity.P;
                        boolean zD = xj6.d();
                        MainActivity mainActivity2 = this.b;
                        if (zD) {
                            MainActivity.C(mainActivity2, "RsAdManager.initAd", MainActivityStartupTaskOrchestrator$Priority.P2, null, null, null, new n36(mainActivity2, 12), 28);
                            return;
                        } else {
                            AdFromChannel adFromChannel2 = c.a;
                            c.f(mainActivity2);
                            return;
                        }
                    default:
                        boolean z4 = MainActivity.P;
                        com.newleaf.app.android.victor.paylib.iap.b bVar4 = na4.a;
                        if (bVar4.r()) {
                            rv.S("cms_pay", "SkuDetail after system config update");
                            k kVar = k.k;
                            com.newleaf.app.android.victor.paylib.iap.b.t(bVar4, kVar.e(), "inapp");
                            com.newleaf.app.android.victor.paylib.iap.b.t(bVar4, kVar.h(), "subs");
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority4 = MainActivityStartupTaskOrchestrator$Priority.P2;
                        MainActivity mainActivity3 = this.b;
                        MainActivity.C(mainActivity3, "requestIMA", mainActivityStartupTaskOrchestrator$Priority4, null, null, null, new n36(mainActivity3, 9), 28);
                        return;
                }
            }
        });
        final int i5 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_SYS_CONFIG_UPDATE).observe(this, new jc7(this) { // from class: o36
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
            /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
            /* JADX WARN: Code duplicated, block: B:51:0x0102  */
            /* JADX WARN: Code duplicated, block: B:52:0x0107  */
            /* JADX WARN: Code duplicated, block: B:55:0x0110  */
            /* JADX WARN: Code duplicated, block: B:56:0x0113  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                BillingMode billingMode;
                UserInfo userInfoB;
                boolean third_pay_compliance_switch;
                UserInfo userInfoB2;
                String login_country;
                BillingClient billingClient;
                switch (i5) {
                    case 0:
                        boolean z = MainActivity.P;
                        eq8.i(eq8.a);
                        l lVar = xxa.a;
                        boolean zO0 = lVar.o0();
                        MainActivity mainActivity = this.b;
                        if (zO0) {
                            UserInfo userInfoB3 = lVar.B();
                            if ((userInfoB3 != null ? userInfoB3.getDisable_pop_ups() : null) != null) {
                                HashMap map3 = nk2.a;
                                b bVarA = nk2.a(TabType.HOME);
                                UserInfo userInfoB4 = lVar.B();
                                bVarA.a(new b5(mainActivity, userInfoB4 != null ? userInfoB4.getDisable_pop_ups() : null));
                                return;
                            }
                        }
                        com.newleaf.app.android.victor.paylib.iap.b bVar2 = na4.a;
                        bVar2.getClass();
                        boolean zE = a.e();
                        r36 r36Var = new r36();
                        bVar2.getClass();
                        if (lVar.c()) {
                            billingMode = BillingMode.ALT_BILLING;
                        } else {
                            UserInfo userInfoB5 = lVar.B();
                            if ((userInfoB5 != null ? userInfoB5.getThird_pay_compliance_switch() : false) || lVar.f0()) {
                                UserInfo userInfoB6 = lVar.B();
                                if (Intrinsics.b(userInfoB6 != null ? userInfoB6.getLogin_country() : null, "us")) {
                                    billingMode = BillingMode.US_CONTENT_PAY;
                                } else {
                                    userInfoB = lVar.B();
                                    if (userInfoB != null) {
                                        third_pay_compliance_switch = userInfoB.getThird_pay_compliance_switch();
                                    } else {
                                        third_pay_compliance_switch = false;
                                    }
                                    if (!third_pay_compliance_switch || lVar.f0()) {
                                        userInfoB2 = lVar.B();
                                        if (userInfoB2 != null) {
                                            login_country = userInfoB2.getLogin_country();
                                        } else {
                                            login_country = null;
                                        }
                                        if (Intrinsics.b(login_country, "jp")) {
                                            billingMode = BillingMode.JP_EXTERNAL_PAY;
                                        } else {
                                            billingMode = BillingMode.NORMAL;
                                        }
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                }
                            } else {
                                userInfoB = lVar.B();
                                if (userInfoB != null) {
                                    third_pay_compliance_switch = userInfoB.getThird_pay_compliance_switch();
                                } else {
                                    third_pay_compliance_switch = false;
                                }
                                if (third_pay_compliance_switch) {
                                    userInfoB2 = lVar.B();
                                    if (userInfoB2 != null) {
                                        login_country = userInfoB2.getLogin_country();
                                    } else {
                                        login_country = null;
                                    }
                                    if (Intrinsics.b(login_country, "jp")) {
                                        billingMode = BillingMode.JP_EXTERNAL_PAY;
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                } else {
                                    userInfoB2 = lVar.B();
                                    if (userInfoB2 != null) {
                                        login_country = userInfoB2.getLogin_country();
                                    } else {
                                        login_country = null;
                                    }
                                    if (Intrinsics.b(login_country, "jp")) {
                                        billingMode = BillingMode.JP_EXTERNAL_PAY;
                                    } else {
                                        billingMode = BillingMode.NORMAL;
                                    }
                                }
                            }
                        }
                        int i6 = 1;
                        int i7 = 2;
                        if (bVar2.l != billingMode || (!a.f() && ((billingClient = com.newleaf.app.android.victor.paylib.iap.d.a) == null || !billingClient.isReady()))) {
                            if (billingMode == BillingMode.US_CONTENT_PAY) {
                                BillingClient billingClient2 = a.a;
                                if (billingClient2 != null) {
                                    billingClient2.endConnection();
                                    a.a = null;
                                    a.b = null;
                                }
                                zy5 zy5Var = zy5.a;
                                zy5Var.f("cms_pay", "init google us iap");
                                Application application = AppConfig.INSTANCE.getApplication();
                                pa4 pa4Var = new pa4(bVar2, r36Var, i6);
                                application.getClass();
                                com.newleaf.app.android.victor.paylib.iap.d.g = pa4Var;
                                if (com.newleaf.app.android.victor.paylib.iap.d.a == null) {
                                    com.newleaf.app.android.victor.paylib.iap.d.a = BillingClient.newBuilder(application).enableBillingProgram(1).build();
                                }
                                zy5Var.f("cms_pay", " begin Google Play US pay connect 111");
                                BillingClient billingClient3 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                billingClient3.getClass();
                                if (billingClient3.getConnectionState() != 2) {
                                    BillingClient billingClient4 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                    billingClient4.getClass();
                                    if (billingClient4.getConnectionState() != 1) {
                                        BillingClient billingClient5 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                        billingClient5.getClass();
                                        billingClient5.startConnection(new k53(11));
                                    }
                                }
                            } else {
                                BillingClient billingClient6 = com.newleaf.app.android.victor.paylib.iap.d.a;
                                if (billingClient6 != null) {
                                    billingClient6.endConnection();
                                    com.newleaf.app.android.victor.paylib.iap.d.a = null;
                                }
                                bVar2.q(billingMode, r36Var);
                            }
                        }
                        int i8 = 3;
                        if (zE && bVar2.l != BillingMode.US_CONTENT_PAY) {
                            if (a.e()) {
                                a.k(false, new oa4(bVar2, i7));
                                a.k(true, new oa4(bVar2, i8));
                            } else {
                                rv.S("cms_pay", "queryAndRepairUnconsumedOrders: billing not connected, skip");
                            }
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority = MainActivityStartupTaskOrchestrator$Priority.P0;
                        MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy = MainActivityStartupTaskOrchestrator$StartPolicy.IMMEDIATE;
                        MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode = MainActivityStartupTaskOrchestrator$RunMode.MAIN_POST;
                        MainActivity.C(mainActivity, "getForYouNetData", mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode, mainActivityStartupTaskOrchestrator$StartPolicy, null, new jx5(6), 16);
                        MainActivity.C(mainActivity, "requestNotice", mainActivityStartupTaskOrchestrator$Priority, mainActivityStartupTaskOrchestrator$RunMode, null, null, new n36(mainActivity, 3), 24);
                        MainActivity.C(mainActivity, "getPopConfig", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(10), 28);
                        MainActivity.C(mainActivity, "getLotteryPopupConfig", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(11), 28);
                        com.newleaf.app.android.victor.deeplink.b bVar3 = com.newleaf.app.android.victor.deeplink.b.I;
                        if (bVar3.z) {
                            bVar3.x();
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority2 = MainActivityStartupTaskOrchestrator$Priority.P1;
                        MainActivity.C(mainActivity, "requestPushConfig", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity, 4), 28);
                        MainActivity.C(mainActivity, "RSIMLogin", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(12), 28);
                        g gVar2 = g.a;
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        if (g58Var.a("sequential_switches", false).booleanValue() && mainActivity.G.compareAndSet(false, true)) {
                            MainActivity.C(mainActivity, "reportAdPerf", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity, 5), 28);
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority3 = MainActivityStartupTaskOrchestrator$Priority.P2;
                        MainActivity.C(mainActivity, "RewardWebManager.checkUpdate", mainActivityStartupTaskOrchestrator$Priority3, null, null, new n36(mainActivity, 6), new n36(mainActivity, 7), 12);
                        ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
                        com.newleaf.app.android.victor.ad.backup.a.b();
                        boolean z2 = MainActivity.P;
                        if (xj6.d()) {
                            MainActivity.C(mainActivity, "RsAdManager.initAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new n36(mainActivity, 8), 28);
                            MainActivity.C(mainActivity, "initInterstitialAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new jx5(7), 28);
                            MainActivity.C(mainActivity, "loadMapleAd", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new n36(mainActivity, 2), 28);
                        } else {
                            AdFromChannel adFromChannel = c.a;
                            c.f(mainActivity);
                            Lazy lazy = com.newleaf.app.android.victor.ad.g.u;
                            if (n39.o().g == n39.o().f && !n39.o().f1907i) {
                                n39.o().k(false);
                            }
                            com.newleaf.app.android.victor.ad.mapleAd.a aVar2 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                            com.newleaf.app.android.victor.ad.mapleAd.a.l(mainActivity);
                        }
                        MainActivity.C(mainActivity, "getForegroundServiceConfig", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(8), 28);
                        MainActivity.C(mainActivity, "retrySavedPreferenceByNet", mainActivityStartupTaskOrchestrator$Priority3, null, null, null, new jx5(9), 28);
                        return;
                    case 1:
                        boolean z3 = MainActivity.P;
                        boolean zD = xj6.d();
                        MainActivity mainActivity2 = this.b;
                        if (zD) {
                            MainActivity.C(mainActivity2, "RsAdManager.initAd", MainActivityStartupTaskOrchestrator$Priority.P2, null, null, null, new n36(mainActivity2, 12), 28);
                            return;
                        } else {
                            AdFromChannel adFromChannel2 = c.a;
                            c.f(mainActivity2);
                            return;
                        }
                    default:
                        boolean z4 = MainActivity.P;
                        com.newleaf.app.android.victor.paylib.iap.b bVar4 = na4.a;
                        if (bVar4.r()) {
                            rv.S("cms_pay", "SkuDetail after system config update");
                            k kVar = k.k;
                            com.newleaf.app.android.victor.paylib.iap.b.t(bVar4, kVar.e(), "inapp");
                            com.newleaf.app.android.victor.paylib.iap.b.t(bVar4, kVar.h(), "subs");
                        }
                        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority4 = MainActivityStartupTaskOrchestrator$Priority.P2;
                        MainActivity mainActivity3 = this.b;
                        MainActivity.C(mainActivity3, "requestIMA", mainActivityStartupTaskOrchestrator$Priority4, null, null, null, new n36(mainActivity3, 9), 28);
                        return;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.UPDATE_USER_ACCOUNT).observe(this, new fr5(6));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new fr5(7));
        lt8.a.s1("splash_screen");
        this.B.set(2);
        WeakReference weakReference = u36.a;
        u36.a = new WeakReference(this);
        u36.b.set(false);
        py5 py5Var = dx.p;
        dx dxVarQ = r32.q(this);
        ki1.C(androidx.lifecycle.b.a(this), null, CoroutineStart.UNDISPATCHED, new MainActivity$startMainActivityStartupTasks$1(this, dxVarQ, null), 1);
        ki1.C(androidx.lifecycle.b.a(this), null, null, new MainActivity$startPlayerStartupInitializer$1(ki1.C(androidx.lifecycle.b.a(this), null, null, new MainActivity$startPlayerStartupInitializer$playerJob$1(this, dxVarQ, null), 3), this, null), 3);
        rv.S("HomePage", "MainActivity initOnCreate=su");
    }
}

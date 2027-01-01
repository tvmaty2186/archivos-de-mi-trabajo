package com.vungle.ads.internal.ui;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.AdCantPlayWithoutWebView;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.s3;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.v0;
import defpackage.abc;
import defpackage.cp;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.eya;
import defpackage.jl5;
import defpackage.js1;
import defpackage.ktb;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.ntb;
import defpackage.px8;
import defpackage.qp9;
import defpackage.r6b;
import defpackage.rv;
import defpackage.wy4;
import defpackage.yb;
import defpackage.yz0;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class l extends Activity {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile v0 f2554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile com.vungle.ads.internal.presenter.a f2555i;
    public com.vungle.ads.internal.presenter.r a;
    public s3 b;
    public Object c;
    public com.vungle.ads.internal.util.s e;
    public final com.vungle.ads.internal.util.w d = new com.vungle.ads.internal.util.w();
    public final b f = new b(this);
    public final AtomicBoolean g = new AtomicBoolean(false);

    static {
        new a();
    }

    public static final ktb a(l lVar, View view, ktb ktbVar) {
        lVar.getClass();
        view.getClass();
        ktbVar.getClass();
        if (!lVar.g.get()) {
            wy4 wy4VarF = ktbVar.a.f(135);
            wy4VarF.getClass();
            view.setPadding(wy4VarF.a, wy4VarF.b, wy4VarF.c, wy4VarF.d);
        }
        return ktbVar;
    }

    public static final void b(l lVar) {
        lVar.getClass();
        com.vungle.ads.internal.presenter.r rVar = lVar.a;
        if (rVar != null) {
            rVar.d();
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) throws Throwable {
        super.onActivityResult(i2, i3, intent);
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("AdActivity", new c(i2, i3, intent));
        if (i2 == 10001) {
            this.g.set(false);
            com.vungle.ads.internal.presenter.r rVar = this.a;
            if (rVar != null) {
                String strH = dv9.h("onActivityResultCode=", i3);
                k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
                k2Var.c = 1L;
                AnalyticsClient.INSTANCE.a(k2Var, rVar.b(), strH);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            rVar.d();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        try {
            super.onConfigurationChanged(configuration);
            int i2 = configuration.orientation;
            if (i2 == 2) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdActivity", TJAdUnitConstants.String.LANDSCAPE);
            } else if (i2 == 1) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdActivity", TJAdUnitConstants.String.PORTRAIT);
            }
            com.vungle.ads.internal.presenter.r rVar = this.a;
            if (rVar != null) {
                rVar.g();
            }
        } catch (Exception e) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onConfigurationChanged: ");
            sbA.append(e.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("AdActivity", sbA.toString());
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        rv mtbVar;
        String watermark$vungle_ads_release;
        View decorView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(16777216, 16777216);
        v0 v0Var = f2554h;
        com.vungle.ads.internal.presenter.a aVar = f2555i;
        if (v0Var == null) {
            Intent intent = getIntent();
            intent.getClass();
            String strB = a.b(intent);
            if (strB == null) {
                strB = "";
            }
            if (aVar != null) {
                aVar.a(new AdNotLoadedCantPlay(yz0.h("Can not play fullscreen ad. placement=", strB, " pendingData is null")).setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release(), strB);
            }
            finish();
            return;
        }
        i0 i0VarA = v0Var.a();
        j3 j3VarB = v0Var.b();
        com.vungle.ads.internal.presenter.z zVarC = v0Var.c();
        this.e = i0VarA.q();
        try {
            com.vungle.ads.internal.ui.view.j jVar = new com.vungle.ads.internal.ui.view.j(this, i0VarA.h());
            abc.H(getWindow(), false);
            long j = getIntent().getBooleanExtra("ad_invisible_logged", false) ? 3L : 2L;
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
            k2Var.a(Long.valueOf(j));
            AnalyticsClient.a(analyticsClient, k2Var, this.e, 4);
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdActivity", "Log metric AD_VISIBILITY: " + j);
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            Lazy lazyA = kotlin.a.a(lazyThreadSafetyMode, new d(this));
            Intent intent2 = getIntent();
            intent2.getClass();
            String strA = a.a(intent2);
            FrameLayout frameLayout = null;
            s3 s3Var = strA != null ? new s3(strA) : null;
            this.b = s3Var;
            if (s3Var != null) {
                ((com.vungle.ads.internal.signals.j) lazyA.getValue()).a(s3Var);
            }
            jVar.setCloseDelegate(new h(this, lazyA));
            jVar.setOnViewTouchListener(new i(this));
            jVar.setOrientationDelegate(new j(this));
            Lazy lazyA2 = kotlin.a.a(lazyThreadSafetyMode, new e(this));
            Lazy lazyA3 = kotlin.a.a(lazyThreadSafetyMode, new f(this));
            com.vungle.ads.internal.executor.j jVarF = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) lazyA2.getValue())).f();
            ReentrantLock reentrantLock = f0.a;
            z zVarA = f0.a(i0VarA, j3VarB, jVarF, (com.vungle.ads.internal.platform.f) lazyA3.getValue());
            com.vungle.ads.internal.omsdk.d dVar = (com.vungle.ads.internal.omsdk.d) kotlin.a.a(lazyThreadSafetyMode, new g(this)).getValue();
            boolean zC = i0VarA.C();
            dVar.getClass();
            com.vungle.ads.internal.omsdk.e eVarA = com.vungle.ads.internal.omsdk.d.a(zC);
            com.vungle.ads.internal.executor.j jVarD = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) lazyA2.getValue())).d();
            zVarA.a(eVarA);
            this.d.a(zVarA);
            com.vungle.ads.internal.presenter.r rVar = new com.vungle.ads.internal.presenter.r(jVar, i0VarA, j3VarB, zVarA, jVarD, eVarA, (com.vungle.ads.internal.platform.f) lazyA3.getValue());
            rVar.a(aVar);
            rVar.a(zVarC);
            rVar.a(new k(this));
            rVar.h();
            setContentView(jVar, jVar.getLayoutParams());
            try {
                px8 px8Var = Result.Companion;
                getWindow().getDecorView().setBackgroundColor(-16777216);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            eya eyaVar = new eya(this, 22);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(jVar, eyaVar);
            Window window = getWindow();
            qp9 qp9Var = new qp9(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar = new ntb(window, qp9Var);
            } else {
                mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar.m0();
            mtbVar.R(7);
            AdConfig adConfigJ = i0VarA.j();
            if (adConfigJ != null && (watermark$vungle_ads_release = adConfigJ.getWatermark$vungle_ads_release()) != null) {
                Window window2 = getWindow();
                if (window2 != null && (decorView = window2.getDecorView()) != null) {
                    frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
                }
                if (frameLayout != null) {
                    a0 a0Var = new a0(this, watermark$vungle_ads_release);
                    frameLayout.addView(a0Var);
                    a0Var.bringToFront();
                }
            }
            this.a = rVar;
            if (Build.VERSION.SDK_INT >= 33) {
                a();
            }
            com.vungle.ads.internal.util.d dVar2 = com.vungle.ads.internal.util.d.f;
            com.vungle.ads.internal.util.a.a(this.f);
            try {
                Result.m806constructorimpl(registerReceiver(this.d, new IntentFilter("android.media.RINGER_MODE_CHANGED")));
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                js1.u(th2);
            }
        } catch (InstantiationException e) {
            if (aVar != null) {
                aVar.a(new AdCantPlayWithoutWebView(e.getMessage()).setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release(), j3VarB.b());
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object obj = this.c;
            OnBackInvokedCallback onBackInvokedCallbackD = obj instanceof OnBackInvokedCallback ? cp.d(obj) : null;
            if (onBackInvokedCallbackD != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(onBackInvokedCallbackD);
            }
            this.c = null;
        }
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            rVar.a((isChangingConfigurations() ? 1 : 0) | 2);
        }
        com.vungle.ads.internal.presenter.r rVar2 = this.a;
        if (rVar2 != null) {
            rVar2.a((k) null);
        }
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.b(this.f);
        try {
            px8 px8Var = Result.Companion;
            unregisterReceiver(this.d);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        this.a = null;
        f2555i = null;
        f2554h = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Intent intent2 = getIntent();
        intent2.getClass();
        Pair pair = new Pair(a.b(intent2), a.b(intent));
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        Intent intent3 = getIntent();
        intent3.getClass();
        Pair pair2 = new Pair(a.a(intent3), a.a(intent));
        String str3 = (String) pair2.component1();
        String str4 = (String) pair2.component2();
        if ((str == null || str2 == null || str.equals(str2)) && (str3 == null || str4 == null || str3.equals(str4))) {
            return;
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("AdActivity", "Tried to play another placement " + str2 + " while playing " + str);
        VungleError vungleErrorLogError$vungle_ads_release = new ConcurrentPlaybackUnsupported(jl5.i("Trying to show ", str2, " but ", str, " is already showing")).setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release();
        com.vungle.ads.internal.presenter.a aVar = f2555i;
        if (aVar != null) {
            aVar.a(vungleErrorLogError$vungle_ads_release, str2);
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onConcurrentPlaybackError: ");
        sbA.append(vungleErrorLogError$vungle_ads_release.getLocalizedMessage());
        com.vungle.ads.internal.util.t.b("AdActivity", sbA.toString());
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "stop()");
            rVar.a.b();
            rVar.d.b(false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "start()");
            rVar.a.d();
            rVar.d.b(true);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        rv mtbVar;
        super.onWindowFocusChanged(z);
        if (z) {
            Window window = getWindow();
            qp9 qp9Var = new qp9(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar = new ntb(window, qp9Var);
            } else {
                mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar.m0();
            mtbVar.R(7);
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i2) {
        super.setRequestedOrientation(i2);
    }

    public static final com.vungle.ads.internal.signals.j a(Lazy lazy) {
        return (com.vungle.ads.internal.signals.j) lazy.getValue();
    }

    public final void a() {
        yb ybVar = new yb(this, 7);
        this.c = ybVar;
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, ybVar);
    }
}

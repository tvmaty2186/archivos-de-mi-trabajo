package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.k4;
import com.applovin.impl.k6;
import com.applovin.impl.l6;
import com.applovin.impl.m8;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.o3;
import com.applovin.impl.p5;
import com.applovin.impl.q3;
import com.applovin.impl.q5;
import com.applovin.impl.r2;
import com.applovin.impl.r8;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.m;
import com.applovin.impl.v0;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJUser;
import com.vungle.ads.internal.util.p;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.kf;
import io.adjoe.core.net.o1;
import io.adjoe.executor.q;
import io.adjoe.foundation.x1;
import io.adjoe.foundation.y1;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.internal.o;
import io.bidmachine.Debugger;
import io.bidmachine.DeviceInfo;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.internal.h;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.t;
import io.bidmachine.x;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d5c(int i2, Context context, Object obj) {
        this.a = i2;
        this.c = context;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t tVar = (t) this.b;
                Context context = (Context) this.c;
                try {
                    Debugger.setup(context);
                    w7c w7cVar = tVar.f;
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                    defaultSharedPreferences.getClass();
                    wt9 wt9Var = new wt9(defaultSharedPreferences);
                    w7cVar.getClass();
                    w7cVar.a = wt9Var;
                    pz pzVar = tVar.k;
                    pzVar.getClass();
                    SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
                    defaultSharedPreferences2.registerOnSharedPreferenceChangeListener((r6c) pzVar.a);
                    String[] strArr = pz.f;
                    int i2 = 0;
                    for (int i3 = 0; i3 < 7; i3++) {
                        pzVar.m(defaultSharedPreferences2, strArr[i3]);
                    }
                    h93 h93Var = tVar.n;
                    int i4 = 1;
                    if (((AtomicBoolean) h93Var.b).compareAndSet(false, true)) {
                        try {
                            f6c.d().a.execute(new fz4(i4, context, h93Var));
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    x xVar = tVar.C;
                    ppb ppbVar = xVar.c;
                    Objects.requireNonNull(ppbVar);
                    xVar.a(new z6c(ppbVar, i2));
                    if (tVar.z == 0) {
                        SharedPreferences sharedPreferencesA = gf8.a(context);
                        long jG = gf8.G(sharedPreferencesA, "first_app_launch_ms", 0L);
                        if (jG == 0) {
                            jG = System.currentTimeMillis();
                            gf8.K(sharedPreferencesA, "first_app_launch_ms", Long.valueOf(jG));
                        }
                        tVar.z = jG;
                    }
                    tVar.r.initialize(context);
                    NetworkRegistry.registerCoreNetworks();
                    NetworkRegistry.initializeNetworksAsync(context, null);
                    tVar.i();
                    tVar.C.c();
                    h.a();
                } catch (Throwable th) {
                    az5.i(th);
                    return;
                }
                break;
            case 1:
                ((k4) this.b).a((String) this.c);
                break;
            case 2:
                ((k4) this.b).b((WebView) this.c);
                break;
            case 3:
                ((k6) this.b).b((MaxErrorImpl) this.c);
                break;
            case 4:
                kf.b((Context) this.c, (View) this.b);
                break;
            case 5:
                ((l) this.b).a((AppLovinSdkInitializationConfiguration) this.c);
                break;
            case 6:
                ((l) this.b).b((String) this.c);
                break;
            case 7:
                ((l6) this.b).b((MaxErrorImpl) this.c);
                break;
            case 8:
                ((m) this.b).b((AppLovinBidTokenCollectionListener) this.c);
                break;
            case 9:
                ((m8) this.b).a((WeakReference) this.c);
                break;
            case 10:
                o.a((Context) this.c, (PlaytimeInitialisationListener) this.b);
                break;
            case 11:
                ((com.applovin.impl.sdk.o) this.b).a((Long) this.c);
                break;
            case 12:
                o.a((Context) this.c, (cf) this.b);
                break;
            case 13:
                o1.a((Map) this.b, (Context) this.c);
                break;
            case 14:
                p.a((String) this.b, (Function1) this.c);
                break;
            case 15:
                ((p5) this.b).a((o3) this.c);
                break;
            case 16:
                q.a((Runnable) this.b, (q) this.c);
                break;
            case 17:
                q.a((Function0) this.b, (q) this.c);
                break;
            case 18:
                ((q3) this.b).a((Context) this.c);
                break;
            case 19:
                ((q5) this.b).a((AppLovinAdLoadListener) this.c);
                break;
            case 20:
                ((r2) this.b).a((Context) this.c);
                break;
            case 21:
                ((r2) this.b).a((AppLovinAd) this.c);
                break;
            case 22:
                ((r2) this.b).b((b) this.c);
                break;
            case 23:
                ((r8) this.b).b((WebView) this.c);
                break;
            case 24:
                ((r8) this.b).c((String) this.c);
                break;
            case 25:
                TJUser.INSTANCE.setUserIdRequest((String) this.b, (TJSetUserIDListener) this.c);
                break;
            case 26:
                DeviceInfo deviceInfo = (DeviceInfo) this.b;
                InitRequest.Builder builder = (InitRequest.Builder) this.c;
                String model = deviceInfo.getModel();
                if (model != null) {
                    builder.setModel(model);
                }
                String hwv = deviceInfo.getHWV();
                if (hwv != null) {
                    builder.setHwv(hwv);
                }
                break;
            case 27:
                ((WebView) this.b).loadUrl((String) this.c);
                break;
            case 28:
                ((v0) this.b).a((Activity) this.c);
                break;
            default:
                x1.a((y1) this.b, (l7c) this.c);
                break;
        }
    }

    public /* synthetic */ d5c(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}

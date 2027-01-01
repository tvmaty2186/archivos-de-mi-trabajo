package com.newleaf.app.android.victor;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.applovin.sdk.AppLovinEventTypes;
import com.cicada.player.utils.Logger;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.util.g;
import defpackage.aa4;
import defpackage.bx;
import defpackage.dv9;
import defpackage.dx;
import defpackage.fi4;
import defpackage.g58;
import defpackage.g8;
import defpackage.gd8;
import defpackage.im0;
import defpackage.j2b;
import defpackage.jp;
import defpackage.js5;
import defpackage.ld3;
import defpackage.n2b;
import defpackage.o00;
import defpackage.ox7;
import defpackage.p2b;
import defpackage.pu9;
import defpackage.py5;
import defpackage.r32;
import defpackage.rv;
import defpackage.sm1;
import defpackage.tt8;
import defpackage.w3a;
import defpackage.xxa;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/VictorApplication;", "Landroid/app/Application;", "Lsm1;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VictorApplication extends Application implements sm1 {
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public final n2b a = new Thread.UncaughtExceptionHandler() { // from class: n2b
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            AtomicBoolean atomicBoolean = VictorApplication.b;
            zy5.a.g("crash", th);
            os6.a.j();
            Process.killProcess(Process.myPid());
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    };

    public final void a() {
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getInitAliPlayerSDK() != 0) {
            rv.S("PlayerCore", "initAliYunVideo again");
            return;
        }
        int i2 = 1;
        appConfig.setInitAliPlayerSDK(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Logger.getInstance(appConfig.getApplication()).enableConsoleLog(false);
        AliPlayerGlobalSettings.setUseHttp2(true);
        AliPlayerGlobalSettings.enableLocalCache(true, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, new File(getCacheDir(), "video").getPath());
        if (r32.f() == 0) {
            AliPlayerGlobalSettings.setCacheFileClearConfig(30L, 300L, 0L);
        } else {
            AliPlayerGlobalSettings.setCacheFileClearConfig(30L, 1024L, 0L);
        }
        AliPlayerGlobalSettings.setCacheUrlHashCallback(new j2b(i2));
        appConfig.setInitAliPlayerSDK(2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        dv9.s(jCurrentTimeMillis2, "initAliYun end ", "PlayerCore");
        aa4 aa4Var = tt8.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("AliYunSDK", Long.valueOf(jCurrentTimeMillis2));
        linkedHashMap.put("AliYunInit", "1");
        linkedHashMap.put("logIn", Boolean.valueOf(xxa.a.f2145h));
        linkedHashMap.put("engine", appConfig.getPlayerEngine());
        linkedHashMap.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, r32.z());
        linkedHashMap.put("memory", js5.b().toString());
        linkedHashMap.put("totalMemory", Long.valueOf(js5.c));
        Unit unit = Unit.a;
        aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
        js5.f = false;
        ox7.b = 0;
        if (g.T()) {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var.h(0, "player_oom_count_");
        }
        rv.S("PlayerDeviceBlacklist", "resetProcessOOMCount");
        ox7.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(context);
        AppConfig.INSTANCE.init(this);
        jp.e(this);
        py5 py5Var = dx.p;
        boolean zEquals = false;
        p2b p2bVar = new p2b((int) (0 == true ? 1 : 0));
        bx bxVar = new bx();
        bxVar.a = w3a.n;
        bxVar.b = o00.j;
        p2bVar.invoke(bxVar);
        dx.p = new py5(1, bxVar.a, bxVar.b);
        fi4 fi4Var = pu9.a;
        pu9.a = fi4.j;
        String str = jp.b;
        if (str != null) {
            VictorApplication victorApplication = jp.a;
            if (victorApplication == null) {
                Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
                throw null;
            }
            zEquals = str.equals(victorApplication.getPackageName() + ":push_worker_remote");
        }
        if (zEquals) {
            gd8.b(this);
            return;
        }
        g8 g8Var = g8.a;
        unregisterActivityLifecycleCallbacks(g8Var);
        registerActivityLifecycleCallbacks(g8Var);
        h.a.e(this);
        n2b n2bVar = this.a;
        n2bVar.getClass();
        Thread.setDefaultUncaughtExceptionHandler(new ld3(n2bVar));
    }

    @Override // android.app.Application
    public final void onCreate() {
        boolean zEquals;
        super.onCreate();
        String str = jp.b;
        if (str == null) {
            zEquals = false;
        } else {
            VictorApplication victorApplication = jp.a;
            if (victorApplication == null) {
                Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
                throw null;
            }
            zEquals = str.equals(victorApplication.getPackageName() + ":push_worker_remote");
        }
        if (zEquals) {
            return;
        }
        com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
        bVar.getClass();
        g gVar = g.a;
        bVar.z = g.R();
        new Thread(new im0(23, this, bVar), "deeplink-init").start();
    }
}

package com.newleaf.app.android.victor.cmsrn;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.crazymaple.common.base.AppConfig;
import com.facebook.react.common.ReleaseLevel;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.soloader.SoLoader;
import com.newleaf.app.android.victor.util.c;
import defpackage.d12;
import defpackage.f6c;
import defpackage.k05;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.s;
import defpackage.sa2;
import defpackage.sj8;
import defpackage.tj8;
import defpackage.uj8;
import defpackage.w92;
import defpackage.x92;
import defpackage.xc0;
import defpackage.xo;
import defpackage.yx3;
import defpackage.yzb;
import defpackage.zg0;
import defpackage.zy5;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static volatile boolean a;

    public static final synchronized void a() {
        if (a) {
            return;
        }
        SystemClock.elapsedRealtime();
        c();
        b();
        yzb.m = new xo(8);
        f6c.g = new xo(9);
        Lazy lazy = c.a;
        c.a(new CMSReactSdk$initBundleStorage$1(null));
        a = true;
        SystemClock.elapsedRealtime();
        zy5 zy5Var = zy5.a;
    }

    public static void b() {
        xc0 xc0Var = new xc0(16);
        if (k05.f != null) {
            return;
        }
        synchronized (k05.e) {
            if (k05.f != null) {
                return;
            }
            k05.f = xc0Var;
            s sVar = new s(19);
            if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                sVar.run();
            } else {
                new Handler(Looper.getMainLooper()).post(sVar);
            }
            Unit unit = Unit.a;
        }
    }

    public static void c() {
        try {
            Application application = AppConfig.INSTANCE.getApplication();
            OpenSourceMergedSoMapping openSourceMergedSoMapping = OpenSourceMergedSoMapping.a;
            boolean z = SoLoader.a;
            synchronized (SoLoader.class) {
                SoLoader.o = openSourceMergedSoMapping;
            }
            SoLoader.init(application, 0);
            ReleaseLevel releaseLevel = x92.a;
            Pair pair = new Pair(Boolean.TRUE, "");
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            String str = (String) pair.component2();
            if (!zBooleanValue) {
                zg0.u(str);
                return;
            }
            int i2 = w92.$EnumSwitchMapping$0[x92.a.ordinal()];
            if (i2 == 1) {
                tj8 tj8Var = new tj8(19);
                d12.c.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(tj8Var);
            } else if (i2 == 2) {
                sj8 sj8Var = new sj8(19);
                d12.c.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(sj8Var);
            } else if (i2 != 3) {
                l2c.g();
                return;
            } else {
                uj8 uj8Var = new uj8(19);
                d12.c.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(uj8Var);
            }
            sa2.J();
            yx3.b = false;
        } catch (IOException e) {
            kd4.k(e);
        }
    }
}

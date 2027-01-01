package defpackage;

import com.crazymaple.apm.crash.b;
import com.crazymaple.apm.crash.internal.engine.AnrPlugin;
import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.crazymaple.apm.crash.internal.engine.NdkPlugin;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import com.newleaf.app.android.victor.VictorApplication;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 {
    public final b a;
    public final vq b;
    public final b0 c;
    public final mq d;
    public volatile boolean e;
    public final Object f = new Object();
    public volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f3844h;

    public ot1(b bVar, vq vqVar, b0 b0Var, mq mqVar) {
        this.a = bVar;
        this.b = vqVar;
        this.c = b0Var;
        this.d = mqVar;
    }

    public final void a(xg6 xg6Var) {
        NdkPlugin ndkPlugin;
        NativeBridge bridge;
        xg6Var.getClass();
        b bVar = this.a;
        Unit unit = null;
        if (!(bVar instanceof b)) {
            bVar = null;
        }
        if (bVar != null) {
            bVar.c(xg6Var.j);
            boolean z = xg6Var.d;
            String str = xg6Var.a;
            NativeInterface.INSTANCE.setLowMemory(z, str);
            try {
                px8 px8Var = Result.Companion;
                yq yqVar = bVar.e;
                if (yqVar != null && (ndkPlugin = yqVar.f) != null && (bridge = ndkPlugin.getBridge()) != null) {
                    bridge.updateLowMemory(z, ez9.K(128, str));
                    unit = Unit.a;
                }
                Result.m806constructorimpl(unit);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    public final void b() {
        if (this.e || this.a == null) {
            return;
        }
        vq vqVar = this.b;
        uq uqVar = vqVar.b.a;
        ar arVar = new ar(uqVar.a, vqVar.j.d, ((fr) uqVar.e.invoke()).b);
        b bVar = this.a;
        qd0 qd0Var = new qd0(this, 29);
        bVar.f = qd0Var;
        yq yqVar = bVar.e;
        if (yqVar != null) {
            yqVar.c.d = qd0Var;
        }
        b bVar2 = this.a;
        boolean z = bVar2 instanceof b;
        vq vqVar2 = this.b;
        if (z) {
            bVar2.d(vqVar2.a, arVar);
        } else {
            VictorApplication victorApplication = vqVar2.a;
            bVar2.getClass();
            bVar2.d(victorApplication, arVar);
            bVar2.f();
            bVar2.e();
        }
        this.e = true;
        this.c.invoke(Boolean.TRUE);
    }

    public final void c(boolean z) {
        yq yqVar;
        b bVar;
        int i2 = 1;
        if (z) {
            this.g = true;
        } else {
            this.f3844h = true;
        }
        synchronized (this.f) {
            b bVar2 = this.a;
            try {
                if (z) {
                    if (!(bVar2 instanceof b)) {
                        bVar2 = null;
                    }
                    if (bVar2 != null) {
                        bVar2.g();
                    }
                } else {
                    if (!(bVar2 instanceof b)) {
                        bVar2 = null;
                    }
                    if (bVar2 != null && (yqVar = bVar2.e) != null) {
                        synchronized (yqVar) {
                            try {
                                yqVar.j = true;
                                AnrPlugin anrPlugin = yqVar.p;
                                if (anrPlugin != null) {
                                    anrPlugin.stop();
                                }
                                if (!bVar2.a.b() || yqVar.n) {
                                    yqVar.l = true;
                                    os osVar = yqVar.k;
                                    if (osVar == null) {
                                        Intrinsics.h("screens");
                                        throw null;
                                    }
                                    xq xqVar = yqVar.m;
                                    xqVar.getClass();
                                    osVar.c(new ks(osVar, xqVar, i2));
                                }
                                Unit unit = Unit.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                if ((!this.b.c.e.b() || this.g) && ((!this.b.c.e.c || this.f3844h) && (bVar = this.a) != null)) {
                    bVar.f = null;
                    yq yqVar2 = bVar.e;
                    if (yqVar2 != null) {
                        yqVar2.c.d = null;
                    }
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        NdkPlugin ndkPlugin;
        NativeBridge bridge;
        Unit unit;
        NdkPlugin ndkPlugin2;
        NativeBridge bridge2;
        AnrPlugin anrPlugin;
        b bVar = this.a;
        Unit unit2 = null;
        if (!(bVar instanceof b)) {
            bVar = null;
        }
        if (bVar == null) {
            return;
        }
        as5 as5Var = this.b.l.g;
        boolean z = as5Var.a;
        String str = as5Var.c;
        NativeInterface.INSTANCE.setForeground(z, str);
        yq yqVar = bVar.e;
        if (yqVar != null && (anrPlugin = yqVar.p) != null) {
            anrPlugin.onForegroundChanged(z);
        }
        try {
            px8 px8Var = Result.Companion;
            yq yqVar2 = bVar.e;
            if (yqVar2 == null || (ndkPlugin2 = yqVar2.f) == null || (bridge2 = ndkPlugin2.getBridge()) == null) {
                unit = null;
            } else {
                bridge2.updateInForeground(z, ez9.K(256, str));
                bridge2.updateContext(ez9.K(256, str));
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        try {
            String str2 = as5Var.c;
            String str3 = ((fr) this.b.b.a.j.invoke()).d;
            NativeInterface nativeInterface = NativeInterface.INSTANCE;
            nativeInterface.setContext(str2);
            nativeInterface.setUserId(str3);
            try {
                px8 px8Var3 = Result.Companion;
                yq yqVar3 = bVar.e;
                if (yqVar3 != null && (ndkPlugin = yqVar3.f) != null && (bridge = ndkPlugin.getBridge()) != null) {
                    bridge.updateContext(ez9.K(256, str2));
                    unit2 = Unit.a;
                }
                Result.m806constructorimpl(unit2);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                js1.u(th2);
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th3) {
            px8 px8Var5 = Result.Companion;
            js1.u(th3);
        }
        bVar.c(this.b.a.getResources().getConfiguration().orientation);
    }
}

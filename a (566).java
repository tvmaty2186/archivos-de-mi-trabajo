package com.crazymaple.apm.runtime.internal;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.AtomicFile;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.cr;
import defpackage.fi4;
import defpackage.gq;
import defpackage.iq;
import defpackage.is;
import defpackage.jg8;
import defpackage.js1;
import defpackage.ls;
import defpackage.mr;
import defpackage.oc;
import defpackage.os;
import defpackage.pq;
import defpackage.px8;
import defpackage.r32;
import defpackage.t97;
import defpackage.uq;
import defpackage.vs;
import defpackage.ws;
import defpackage.xj6;
import defpackage.xz8;
import defpackage.y02;
import defpackage.yb7;
import defpackage.zg0;
import defpackage.zs;
import java.io.File;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final VictorApplication a;
    public final yb7 b;
    public final fi4 c;
    public final cr d;
    public final Lazy e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f741i;
    public final Lazy j;
    public final Lazy k;
    public gq l;
    public volatile pq m;
    public boolean n;
    public boolean o;
    public ws p;
    public volatile iq q;
    public volatile ClientAPMConfig r;
    public boolean s;

    public a(VictorApplication victorApplication, yb7 yb7Var) {
        fi4 fi4Var = fi4.b;
        this.a = victorApplication;
        this.b = yb7Var;
        this.c = fi4Var;
        this.d = new cr(victorApplication);
        this.e = kotlin.a.b(new is(this, 0));
        this.f740h = kotlin.a.b(new is(this, 2));
        this.f741i = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new is(this, 3));
        this.j = kotlin.a.b(new is(this, 4));
        this.k = kotlin.a.b(new is(this, 5));
        this.q = new iq();
    }

    public final synchronized void a(ClientAPMConfig clientAPMConfig) {
        Object objM806constructorimpl;
        clientAPMConfig.getClass();
        if (!this.o && !this.s) {
            gq gqVar = this.l;
            if (gqVar == null) {
                return;
            }
            this.o = true;
            this.r = clientAPMConfig;
            iq iqVarJ = r32.J(clientAPMConfig);
            this.q = iqVarJ;
            zs zsVarQ = clientAPMConfig.getEnabled() ? zs.n.q(this.a, ((uq) this.f740h.getValue()).a, iqVarJ, ((uq) this.f740h.getValue()).j) : null;
            try {
                px8 px8Var = Result.Companion;
                Regex regex = c.n;
                File noBackupFilesDir = this.a.getNoBackupFilesDir();
                StringBuilder sb = new StringBuilder("apm-stability/");
                byte[] bytes = ((uq) this.f740h.getValue()).a.getBytes(Charsets.UTF_8);
                bytes.getClass();
                sb.append(UUID.nameUUIDFromBytes(bytes));
                xj6.r(new File(noBackupFilesDir, sb.toString()));
                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (clientAPMConfig.getEnabled() && !this.f) {
                this.f = true;
                this.g = this.q.a();
                os osVar = (os) this.e.getValue();
                boolean z = this.g;
                osVar.getClass();
                osVar.c(new ls(osVar, z));
            }
            if (clientAPMConfig.getEnabled()) {
                VictorApplication victorApplication = this.a;
                yb7 yb7Var = this.b;
                ApmRuntime$applyStartupConfig$next$1 apmRuntime$applyStartupConfig$next$1 = new ApmRuntime$applyStartupConfig$next$1((b) this.k.getValue());
                fi4 fi4Var = this.c;
                if (zsVarQ == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                pq pqVarA = com.crazymaple.apm.runtime.a.a(victorApplication, gqVar, yb7Var, iqVarJ, apmRuntime$applyStartupConfig$next$1, fi4Var, zsVarQ);
                this.m = pqVarA;
                pqVarA.h();
                if (this.n) {
                    pqVarA.d();
                }
            }
            if (this.n) {
                gqVar.r();
            } else {
                ws wsVar = new ws(this.b.f, new is(this, 6));
                vs vsVar = new vs(wsVar, 0);
                if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                    vsVar.invoke();
                } else {
                    wsVar.c.post(new oc(7, vsVar));
                }
                this.p = wsVar;
            }
        }
    }

    public final synchronized void b() {
        gq gqVar;
        try {
            if (!this.s && !this.n) {
                int i2 = 1;
                this.n = true;
                ws wsVar = this.p;
                if (wsVar != null) {
                    vs vsVar = new vs(wsVar, i2);
                    if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                        vsVar.invoke();
                    } else {
                        wsVar.c.post(new oc(7, vsVar));
                    }
                }
                this.p = null;
                if (this.d.a) {
                    try {
                        xz8.G("startup.complete");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                    } catch (Throwable unused) {
                    }
                }
                pq pqVar = this.m;
                if (pqVar != null) {
                    pqVar.d();
                }
                if (this.o && (gqVar = this.l) != null) {
                    gqVar.r();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        int i2 = 1;
        try {
            this.s = true;
            ws wsVar = this.p;
            if (wsVar != null) {
                vs vsVar = new vs(wsVar, i2);
                if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                    vsVar.invoke();
                } else {
                    wsVar.c.post(new oc(7, vsVar));
                }
            }
            this.p = null;
            pq pqVar = this.m;
            if (pqVar != null) {
                pqVar.c();
            }
            this.m = null;
            gq gqVar = this.l;
            if (gqVar != null) {
                gqVar.c();
            }
            this.l = null;
            if (this.f) {
                this.f = false;
                os osVar = (os) this.e.getValue();
                boolean z = this.g;
                osVar.getClass();
                osVar.c(new ls(z, osVar));
                this.g = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(final t97 t97Var) {
        if (!Intrinsics.b(((uq) this.f740h.getValue()).a, this.b.a)) {
            zg0.p("APM appId must match installation appId");
            return;
        }
        final gq gqVar = new gq(this.a, (uq) this.f740h.getValue());
        this.l = gqVar;
        synchronized (gqVar) {
            if (!gqVar.j && !gqVar.k) {
                gqVar.u = SystemClock.elapsedRealtime() + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                gqVar.k = true;
                if (gqVar.b.a) {
                    try {
                        xz8.G("transport.start");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                    } catch (Throwable unused) {
                    }
                }
                gqVar.f2881h.execute(new Runnable() { // from class: com.crazymaple.apm.transport.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objH;
                        Object objH2;
                        gq gqVar2 = gqVar;
                        t97 t97Var2 = t97Var;
                        try {
                            px8 px8Var = Result.Companion;
                            objH = Result.m806constructorimpl(ClientAPMConfig.parseFrom(new AtomicFile(gqVar2.e).readFully()));
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objH = y02.h(th);
                        }
                        ClientAPMConfig clientAPMConfig = (ClientAPMConfig) (Result.m812isFailureimpl(objH) ? null : objH);
                        if (clientAPMConfig != null) {
                            gqVar2.l = clientAPMConfig;
                            gqVar2.q = clientAPMConfig;
                            gqVar2.l(clientAPMConfig, "cache");
                        }
                        if (gqVar2.l == null && gqVar2.b.a) {
                            try {
                                xz8.G("config.cache");
                                Process.myPid();
                                SystemClock.elapsedRealtime();
                                gqVar2.e.exists();
                                Result.m809exceptionOrNullimpl(objH);
                            } catch (Throwable unused2) {
                            }
                        }
                        try {
                            px8 px8Var3 = Result.Companion;
                            byte[] fully = new AtomicFile(gqVar2.f).readFully();
                            fully.getClass();
                            objH2 = Result.m806constructorimpl(new JSONObject(new String(fully, Charsets.UTF_8)));
                        } catch (Throwable th2) {
                            px8 px8Var4 = Result.Companion;
                            objH2 = y02.h(th2);
                        }
                        if (Result.m812isFailureimpl(objH2)) {
                            objH2 = null;
                        }
                        JSONObject jSONObject = (JSONObject) objH2;
                        if (jSONObject != null) {
                            String strOptString = jSONObject.optString("version");
                            ClientAPMConfig clientAPMConfig2 = gqVar2.q;
                            String configVersion = clientAPMConfig2 != null ? clientAPMConfig2.getConfigVersion() : null;
                            if (configVersion == null) {
                                configVersion = "";
                            }
                            if (Intrinsics.b(strOptString, configVersion)) {
                                long jOptLong = jSONObject.optLong("delay_ms");
                                long j = jOptLong < 0 ? 0L : jOptLong;
                                gqVar2.s = SystemClock.elapsedRealtime() + jg8.e((jSONObject.optLong("fetched_at_ms") + j) - System.currentTimeMillis(), 0L, j);
                            }
                        }
                        try {
                            ClientAPMConfig defaultInstance = gqVar2.l;
                            if (defaultInstance == null) {
                                defaultInstance = ClientAPMConfig.getDefaultInstance();
                            }
                            defaultInstance.getClass();
                            t97Var2.invoke(defaultInstance);
                            Result.m806constructorimpl(Unit.a);
                        } catch (Throwable th3) {
                            px8 px8Var5 = Result.Companion;
                            js1.u(th3);
                        }
                        try {
                            ClientAPMConfig clientAPMConfig3 = gqVar2.l;
                            if (clientAPMConfig3 != null && clientAPMConfig3.getEnabled()) {
                                gqVar2.k().e.n(gqVar2.a.g);
                                gqVar2.k().e.q(new ApmClient$start$2$4(gqVar2));
                            }
                            if (gqVar2.b.a) {
                                try {
                                    xz8.G("event.recovery");
                                    Process.myPid();
                                    SystemClock.elapsedRealtime();
                                } catch (Throwable unused3) {
                                }
                            }
                        } finally {
                            gqVar2.o();
                        }
                    }
                });
                mr mrVar = gqVar.z;
                if (!mrVar.d && !mrVar.e) {
                    mrVar.e = true;
                    mrVar.b.a(mrVar.f);
                }
            }
        }
    }
}

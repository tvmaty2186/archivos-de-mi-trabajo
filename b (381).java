package com.crazymaple.apm.crash;

import android.util.AtomicFile;
import com.crazymaple.apm.crash.internal.engine.AnrPlugin;
import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.crazymaple.apm.crash.internal.engine.NdkPlugin;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.ar;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.fe;
import defpackage.iq;
import defpackage.iw6;
import defpackage.jm;
import defpackage.jq;
import defpackage.js1;
import defpackage.ks;
import defpackage.nw4;
import defpackage.os;
import defpackage.pt1;
import defpackage.px8;
import defpackage.qh5;
import defpackage.rt1;
import defpackage.wq;
import defpackage.xn5;
import defpackage.xq;
import defpackage.ya;
import defpackage.yq;
import defpackage.zr;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final Object g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static yq f737h;
    public final iq a;
    public final jq b;
    public final Function0 c;
    public final Function2 d;
    public volatile yq e;
    public volatile Function0 f;

    public b(iq iqVar, jq jqVar, Function0 function0, Function2 function2) {
        this.a = iqVar;
        this.b = jqVar;
        this.c = function0;
        this.d = function2;
    }

    public final void a(String str) {
        str.getClass();
        yq yqVar = this.e;
        if (yqVar != null) {
            rt1 rt1Var = yqVar.c;
            synchronized (rt1Var) {
                if (!new Regex("[0-9a-f]{64}").matches(str)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                byte[] bArr = {1};
                AtomicFile atomicFile = new AtomicFile(new File(rt1Var.a, str.concat(".ack")));
                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    fileOutputStreamStartWrite.write(bArr);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    new AtomicFile(new File(rt1Var.a, str.concat(".json"))).delete();
                } catch (Throwable th) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    throw th;
                }
            }
        }
    }

    public final void b(long j, String str) {
        yq yqVar;
        str.getClass();
        if (!this.a.c || (yqVar = this.e) == null) {
            return;
        }
        a aVar = yqVar.r;
        if (aVar == null) {
            Intrinsics.h("candidates");
            throw null;
        }
        synchronized (aVar) {
            JSONObject jSONObjectF = a.f(aVar.c(str));
            if (jSONObjectF == null) {
                return;
            }
            jm jmVar = nw4.a;
            long jB = nw4.b(jSONObjectF);
            if (Intrinsics.b(a.d(jSONObjectF), str) && ((Number) aVar.c.invoke()).longValue() - jB <= 604800000 && j >= jB && j - jB <= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
                jSONObjectF.getJSONObject("metaData").getJSONObject("anr").put("confirmation", "application_exit_info").put("system_exit_at_ms", j);
                aVar.b(jSONObjectF);
            }
        }
    }

    public final void c(int i2) {
        Unit unit;
        NdkPlugin ndkPlugin;
        NativeBridge bridge;
        String orientation = NativeInterface.INSTANCE.setOrientation(i2);
        try {
            px8 px8Var = Result.Companion;
            yq yqVar = this.e;
            if (yqVar == null || (ndkPlugin = yqVar.f) == null || (bridge = ndkPlugin.getBridge()) == null) {
                unit = null;
            } else {
                bridge.updateOrientation(orientation);
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void d(VictorApplication victorApplication, ar arVar) {
        yq yqVar;
        Throwable th;
        b bVar;
        synchronized (g) {
            try {
                if (this.a.c()) {
                    yq yqVar2 = f737h;
                    if (yqVar2 == null) {
                        File noBackupFilesDir = victorApplication.getNoBackupFilesDir();
                        StringBuilder sb = new StringBuilder("apm-crash/");
                        byte[] bytes = arVar.a.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        sb.append(UUID.nameUUIDFromBytes(bytes));
                        File file = new File(noBackupFilesDir, sb.toString());
                        if (!file.mkdirs() && !file.isDirectory()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        rt1 rt1Var = new rt1(new File(file, "inbox"));
                        zr zrVar = new zr(new File(file, "apm/last-run-info"));
                        xn5 xn5VarB = zrVar.b();
                        int i2 = 0;
                        zrVar.e(new xn5(0, false, false));
                        NativeInterface.INSTANCE.configure(victorApplication, arVar, ((Boolean) this.b.invoke()).booleanValue());
                        yq yqVar3 = new yq(arVar, this.a, rt1Var, zrVar, xn5VarB);
                        yqVar3.r = new a(new File(file, "anr-candidates"), rt1Var);
                        List listI = cd1.i(new File(file, "apm/native"), new File(file, "native"), new File(file, "apm/errors"));
                        Function2 function2 = this.d;
                        List listI2 = cd1.i("apm/sessions", "apm-exit-reasons", "device-id", "internal-device-id", "user-info", "apm/device-id", "apm/internal-device-id", "apm/user-info");
                        ArrayList arrayList = new ArrayList(dd1.o(listI2, 10));
                        Iterator it = listI2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new File(file, (String) it.next()));
                        }
                        yqVar3.q = new c(listI, rt1Var, function2, arrayList);
                        iq iqVar = this.a;
                        int i3 = 1;
                        if (iqVar.b || iqVar.d || iqVar.c) {
                            NdkPlugin ndkPlugin = yqVar3.f;
                            File file2 = new File(file, "apm/native");
                            File file3 = zrVar.a;
                            int i4 = xn5VarB.c;
                            iq iqVar2 = this.a;
                            ndkPlugin.start(file2, file3, i4, false, iqVar2.b || iqVar2.d, arVar);
                            yqVar3.f.getFailure();
                        }
                        os osVarX = os.r.x(victorApplication);
                        yqVar3.k = osVarX;
                        xq xqVar = yqVar3.m;
                        xqVar.getClass();
                        osVarX.c(new ks(osVarX, xqVar, i2));
                        NativeInterface nativeInterface = NativeInterface.INSTANCE;
                        nativeInterface.setOnBreadcrumb(new ya(yqVar3, i3));
                        nativeInterface.setOnUserChanged(new fe(i3, yqVar3, this));
                        nativeInterface.setOnNativeNotice(null);
                        if (this.a.c) {
                            pt1 pt1Var = yqVar3.t;
                            a aVar = yqVar3.r;
                            if (aVar == null) {
                                Intrinsics.h("candidates");
                                throw null;
                            }
                            th = null;
                            yqVar = yqVar3;
                            yqVar.p = new AnrPlugin(victorApplication, pt1Var, new ApmCrashCollectorImpl$prepare$1$7(aVar), this.c, this.b, null, null, null, null, null, null, null, new xq(yqVar3, i3), null, 12256, null);
                        } else {
                            yqVar = yqVar3;
                            th = null;
                        }
                        f737h = yqVar;
                        bVar = this;
                        bVar.e = yqVar;
                        c cVar = yqVar.q;
                        if (cVar == null) {
                            Intrinsics.h("importer");
                            throw th;
                        }
                        cVar.a();
                    } else {
                        if (!yqVar2.a.equals(arVar)) {
                            throw new IllegalStateException("Crash collector already belongs to another launch");
                        }
                        if (!yqVar2.b.equals(this.a)) {
                            throw new IllegalStateException("Collection options are immutable within a process");
                        }
                        this.e = yqVar2;
                        bVar = this;
                    }
                    yq yqVar4 = bVar.e;
                    if (yqVar4 != null) {
                        yqVar4.c.d = bVar.f;
                    }
                    Function0 function0 = bVar.f;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        yq yqVar = this.e;
        if (yqVar == null) {
            return;
        }
        synchronized (yqVar) {
            if (yqVar.f4652i) {
                return;
            }
            yqVar.f4652i = true;
            AnrPlugin anrPlugin = yqVar.p;
            if (anrPlugin != null) {
                anrPlugin.start(yqVar.f.getUnwindFunction());
                Unit unit = Unit.a;
            }
        }
    }

    public final void f() {
        yq yqVar = this.e;
        if (yqVar == null) {
            return;
        }
        synchronized (yqVar) {
            try {
                if (!yqVar.f4651h && !yqVar.n) {
                    yqVar.f4651h = true;
                    if (this.a.b) {
                        yqVar.f.enableNativeCapture();
                    }
                    iq iqVar = this.a;
                    if (iqVar.a || iqVar.d) {
                        ThreadLocal threadLocal = qh5.e;
                        iw6.G(new ApmCrashCollectorImpl$startCrashCapture$1$1(yqVar), yqVar.g, new wq(yqVar, 0), new xq(yqVar, 0));
                    }
                    Unit unit = Unit.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        int i2;
        yq yqVar = this.e;
        if (yqVar == null) {
            return;
        }
        synchronized (yqVar) {
            try {
                synchronized (yqVar.g) {
                    i2 = 1;
                    yqVar.n = true;
                    qh5 qh5Var = yqVar.o;
                    if (qh5Var != null) {
                        qh5Var.a();
                        Unit unit = Unit.a;
                    }
                }
                if (this.a.b) {
                    yqVar.f.stopNativeCapture();
                }
                if (!this.a.c || yqVar.j) {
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
                Unit unit2 = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package com.crazymaple.apm.crash;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ez9;
import defpackage.iq;
import defpackage.js1;
import defpackage.ki1;
import defpackage.ms;
import defpackage.oya;
import defpackage.oz;
import defpackage.pt1;
import defpackage.px8;
import defpackage.rt1;
import defpackage.xn5;
import defpackage.yq;
import defpackage.zr;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmCrashCollectorImpl$startCrashCapture$1$1 extends FunctionReferenceImpl implements Function2<Thread, Throwable, Unit> {
    public ApmCrashCollectorImpl$startCrashCapture$1$1(Object obj) {
        super(2, obj, yq.class, "saveJavaCrash", "saveJavaCrash(Ljava/lang/Thread;Ljava/lang/Throwable;)V", 0);
    }

    public final void invoke(Thread thread, Throwable th) throws JSONException, NoSuchAlgorithmException {
        boolean z;
        int i2;
        Throwable cause = th;
        thread.getClass();
        cause.getClass();
        yq yqVar = (yq) this.receiver;
        yqVar.getClass();
        if (yqVar.n) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NativeInterface nativeInterface = NativeInterface.INSTANCE;
        ms msVarCurrentScreen = nativeInterface.currentScreen();
        boolean z2 = cause instanceof OutOfMemoryError;
        iq iqVar = yqVar.b;
        if (z2) {
            if (iqVar.d) {
                OutOfMemoryError outOfMemoryError = (OutOfMemoryError) cause;
                if (yqVar.f.reportOutOfMemory(outOfMemoryError)) {
                    return;
                }
                JSONObject jSONObjectPut = new JSONObject().put("occurred_at_ms", jCurrentTimeMillis).put("unhandled", true).put("severity", "error").put("metaData", new JSONObject().put("cms_apm", new JSONObject().put(MBridgeConstans.APP_ID, yqVar.a.a).put("launch_id", yqVar.a.b)).put("screen", new JSONObject().put("current", new JSONObject().put("activity", msVarCurrentScreen.a).put("fragment", msVarCurrentScreen.b))));
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObjectPut2 = new JSONObject().put("errorClass", "java.lang.OutOfMemoryError").put("type", "android");
                StackTraceElement[] stackTrace = outOfMemoryError.getStackTrace();
                stackTrace.getClass();
                JSONObject jSONObjectPut3 = jSONObjectPut.put("exceptions", jSONArray.put(jSONObjectPut2.put("stacktrace", ki1.N((StackTraceElement[]) oz.K(32, stackTrace).toArray(new StackTraceElement[0])))));
                try {
                    px8 px8Var = Result.Companion;
                    boolean launching = nativeInterface.getLaunching();
                    yqVar.d.e(new xn5(launching ? yqVar.e.c + 1 : 0, true, launching));
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th2);
                }
                rt1 rt1Var = yqVar.c;
                jSONObjectPut3.getClass();
                if (rt1Var.b.compareAndSet(false, true)) {
                    rt1Var.b(jSONObjectPut3, null, null, null, true);
                    return;
                }
                return;
            }
            return;
        }
        if (iqVar.a) {
            try {
                px8 px8Var3 = Result.Companion;
                boolean launching2 = nativeInterface.getLaunching();
                zr zrVar = yqVar.d;
                if (launching2) {
                    try {
                        z = true;
                        i2 = yqVar.e.c + 1;
                    } catch (Throwable th3) {
                        th = th3;
                        px8 px8Var4 = Result.Companion;
                        js1.u(th);
                    }
                } else {
                    z = true;
                    i2 = 0;
                }
                zrVar.e(new xn5(i2, z, launching2));
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th4) {
                th = th4;
            }
            rt1 rt1Var2 = yqVar.c;
            pt1 pt1Var = yqVar.t;
            pt1Var.getClass();
            msVarCurrentScreen.getClass();
            JSONObject jSONObjectA = pt1Var.a(jCurrentTimeMillis, msVarCurrentScreen);
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            stackTrace2.getClass();
            JSONArray jSONArrayF = oya.f(thread, stackTrace2);
            JSONArray jSONArray2 = new JSONArray();
            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            while (cause != null && jSONArray2.length() < 8 && setNewSetFromMap.add(cause)) {
                JSONObject jSONObjectPut4 = new JSONObject().put("errorClass", cause.getClass().getName());
                String message = cause.getMessage();
                JSONObject jSONObjectPut5 = jSONObjectPut4.put("message", message != null ? ez9.K(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, message) : null).put("type", "android");
                StackTraceElement[] stackTrace3 = cause.getStackTrace();
                stackTrace3.getClass();
                jSONArray2.put(jSONObjectPut5.put("stacktrace", ki1.N(stackTrace3)));
                cause = cause.getCause();
            }
            JSONObject jSONObjectPut6 = jSONObjectA.put("exceptions", jSONArray2).put("severityReason", new JSONObject().put("type", "unhandledException")).put("threads", jSONArrayF);
            jSONObjectPut6.getClass();
            if (rt1Var2.b.compareAndSet(false, true)) {
                rt1Var2.b(jSONObjectPut6, null, null, null, true);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException, NoSuchAlgorithmException {
        invoke((Thread) obj, (Throwable) obj2);
        return Unit.a;
    }
}

package defpackage;

import android.app.Activity;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.applovin.shadow.okio.Utf8;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.tasks.Task;
import com.google.protobuf.InvalidProtocolBufferException;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.c;
import kotlinx.coroutines.flow.f0;
import okhttp3.internal.Util;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class abc {
    public static ClassLoader a = null;
    public static Thread b = null;
    public static final int[] c = new int[0];
    public static final long[] d = new long[0];
    public static final Object[] e = new Object[0];
    public static final xo f = new xo(27);
    public static final ra2 g = new ra2("NONE");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ra2 f46h = new ra2("PENDING");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile zg0 f47i = null;
    public static float j = -1.0f;
    public static int k = -1;
    public static boolean l;

    public static final int A(g29 g29Var) {
        n29 n29VarO = g29Var.O("SELECT changes()");
        try {
            n29VarO.N();
            int i2 = (int) n29VarO.getLong(0);
            t(n29VarO, null);
            return i2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t(n29VarO, th);
                throw th2;
            }
        }
    }

    public static l34 B(aa4 aa4Var, SQLiteDatabase sQLiteDatabase) {
        aa4Var.getClass();
        sQLiteDatabase.getClass();
        l34 l34Var = (l34) aa4Var.b;
        if (l34Var != null && Intrinsics.b(l34Var.a, sQLiteDatabase)) {
            return l34Var;
        }
        l34 l34Var2 = new l34(sQLiteDatabase);
        aa4Var.b = l34Var2;
        return l34Var2;
    }

    public static final boolean C(ws1 ws1Var) {
        xh5 xh5Var = (xh5) ws1Var.getB().get(xj6.f4567h);
        if (xh5Var != null) {
            return xh5Var.isActive();
        }
        return true;
    }

    public static boolean D(byte b2) {
        return b2 > -65;
    }

    public static final void E(String str, String str2, String str3, Runnable runnable) {
        if (f47i == null) {
            runnable.run();
        } else {
            zg0.x(str, str2, str3, runnable);
        }
    }

    public static zh4 F(String... strArr) {
        if (strArr.length % 2 != 0) {
            zg0.p("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr2[i3];
            if (str == null) {
                zg0.p("Headers cannot be null");
                return null;
            }
            strArr2[i3] = StringsKt.x0(str).toString();
        }
        int iT = ki1.t(0, strArr2.length - 1, 2);
        if (iT >= 0) {
            while (true) {
                String str2 = strArr2[i2];
                String str3 = strArr2[i2 + 1];
                p(str2);
                s(str3, str2);
                if (i2 == iT) {
                    break;
                }
                i2 += 2;
            }
        }
        return new zh4(strArr2);
    }

    public static final uq1 G(ws1 ws1Var, CoroutineContext coroutineContext) {
        return new uq1(ws1Var.getB().plus(coroutineContext));
    }

    public static void H(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            hsb.a(window, z);
        } else {
            f6c.N(window, z);
        }
    }

    public static final void I(Activity activity) {
        if (activity == null || l) {
            return;
        }
        if (Build.VERSION.SDK_INT < 31 || !activity.isInPictureInPictureMode()) {
            l = true;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = activity.getWindowManager();
            if (windowManager == null) {
                l = false;
                return;
            }
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            if (j == -1.0f) {
                j = displayMetrics.density;
            }
            if (k == -1) {
                k = displayMetrics.densityDpi;
            }
            float f2 = i2;
            float f3 = i3;
            if (f2 > f3) {
                f2 = f3;
            }
            float fMin = z69.l(i2, activity, i3) ? (float) Math.min(f2 / 375.0f, 3.0d) : f2 / 375.0f;
            int i4 = (int) (160.0f * fMin);
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            float f4 = displayMetrics2.density;
            if (f4 != fMin) {
                if (z69.c && f4 < fMin) {
                    AppConfig appConfig = AppConfig.INSTANCE;
                    appConfig.setDensity(f4);
                    appConfig.setDensityDpi(displayMetrics2.densityDpi);
                    l = false;
                    return;
                }
                displayMetrics2.density = fMin;
                displayMetrics2.densityDpi = i4;
                displayMetrics2.scaledDensity = fMin;
            }
            AppConfig appConfig2 = AppConfig.INSTANCE;
            appConfig2.setDensity(fMin);
            appConfig2.setDensityDpi(i4);
            l = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a4 A[Catch: all -> 0x00a0, PHI: r1
      0x00a4: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v18 java.lang.Thread) binds: [B:7:0x000a, B:47:0x009d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:46:0x009b, B:61:0x00c3, B:12:0x001f, B:52:0x00a3, B:53:0x00a4, B:64:0x00c7, B:65:0x00c8, B:54:0x00a5, B:60:0x00c2, B:59:0x00af, B:13:0x0020, B:15:0x002d, B:25:0x0047, B:26:0x004e, B:28:0x0059, B:34:0x006e, B:35:0x0075, B:43:0x0086, B:44:0x0099, B:18:0x003c), top: B:70:0x0003, inners: #3, #6 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader J() {
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        if (a == null) {
            Thread thread2 = b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = b.getContextClassLoader();
                    } catch (SecurityException e3) {
                        new StringBuilder(String.valueOf(e3.getMessage()).length() + 41);
                    }
                }
                a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i2 = 0;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i3];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i3++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i2 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i2];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (thread == null) {
                                    try {
                                        x00 x00Var = new x00(threadGroup, "GmsDynamite");
                                        try {
                                            x00Var.setContextClassLoader(null);
                                            x00Var.start();
                                            thread = x00Var;
                                        } catch (SecurityException e4) {
                                            e2 = e4;
                                            thread = x00Var;
                                            new StringBuilder(String.valueOf(e2.getMessage()).length() + 39);
                                        }
                                    } catch (SecurityException e5) {
                                        e2 = e5;
                                    }
                                }
                            } catch (SecurityException e6) {
                                e2 = e6;
                                thread = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    thread2 = thread;
                }
                b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = b.getContextClassLoader();
                    }
                }
                a = contextClassLoader;
            }
        }
        return a;
    }

    public static zh4 a(Map map) {
        String[] strArr = new String[map.size() * 2];
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String string = StringsKt.x0(str).toString();
            String string2 = StringsKt.x0(str2).toString();
            p(string);
            s(string2, string);
            strArr[i2] = string;
            strArr[i2 + 1] = string2;
            i2 += 2;
        }
        return new zh4(strArr);
    }

    public static final uq1 b(CoroutineContext coroutineContext) {
        if (coroutineContext.get(xj6.f4567h) == null) {
            coroutineContext = coroutineContext.plus(c.a());
        }
        return new uq1(coroutineContext);
    }

    public static final uq1 c() {
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        return new uq1(f.plus(j2aVarB, b46.a));
    }

    public static final f0 d(Object obj) {
        if (obj == null) {
            obj = r32.f4007i;
        }
        return new f0(obj);
    }

    public static void e(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (!D(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !D(b4) && !D(b5)) {
                int i3 = ((b2 & 7) << 18) | ((b3 & Utf8.REPLACEMENT_BYTE) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE);
                cArr[i2] = (char) ((i3 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i2 + 1] = (char) ((i3 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public static void f(byte b2, byte b3, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (b2 < -62 || D(b3)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i2] = (char) (((b2 & 31) << 6) | (b3 & Utf8.REPLACEMENT_BYTE));
    }

    public static void g(byte b2, byte b3, byte b4, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (D(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || D(b4)))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i2] = (char) (((b2 & 15) << 12) | ((b3 & Utf8.REPLACEMENT_BYTE) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    public static void h(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Object objOpt = jSONObject.opt("lag_monitor_active");
        if (objOpt == null) {
            objOpt = JSONObject.NULL;
        }
        jSONObject2.put("lag_monitor_active", objOpt);
        if (jSONObject.optBoolean("lag_monitor_active")) {
            for (String str : cd1.i("lag_count", "lag_total_ms", "lag_report_count", "lag_report_total_ms", "freeze_recovered_count", "repeat_suppressed_count")) {
                jSONObject2.put(str, jSONObject.optLong(str));
            }
            for (String str2 : cd1.i("lag_notify_ms", "lag_report_ms", "lag_freeze_ms")) {
                if (jSONObject.has(str2)) {
                    jSONObject2.put(str2, jSONObject.getLong(str2));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suppressed_stacks");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObject2.put("suppressed_stacks", jSONObjectOptJSONObject);
        }
    }

    public static final Object i(Task task, Continuation continuation) throws Exception {
        if (!task.isComplete()) {
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
            zz0Var.v();
            task.addOnCompleteListener(wn2.b, new qp9(zz0Var));
            Object objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objS;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static final int j(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int k(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static void l(w2a w2aVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i2 = 0;
        while (i2 < length) {
            Object obj = objArr[i2];
            i2++;
            if (obj == null) {
                w2aVar.g(i2);
            } else if (obj instanceof byte[]) {
                w2aVar.f(i2, (byte[]) obj);
            } else if (obj instanceof Float) {
                w2aVar.V(i2, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                w2aVar.V(i2, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                w2aVar.e(i2, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                w2aVar.e(i2, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                w2aVar.e(i2, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                w2aVar.e(i2, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                w2aVar.t(i2, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i2 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                w2aVar.e(i2, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static final void m(ws1 ws1Var, CancellationException cancellationException) {
        xh5 xh5Var = (xh5) ws1Var.getB().get(xj6.f4567h);
        if (xh5Var != null) {
            xh5Var.h(cancellationException);
        } else {
            o52.g(ws1Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static void n(String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(str);
    }

    public static void o(int i2) {
        if (i2 >= 0) {
            return;
        }
        gx8.c();
    }

    public static void p(String str) {
        if (str.length() <= 0) {
            zg0.p("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                gha.i(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
    }

    public static void q(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static final void r(int i2) {
        if (i2 >= 1) {
            return;
        }
        gha.i(dv9.h("Expected positive parallelism level, but got ", i2));
    }

    public static void s(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i2), str2));
                sb.append(Util.isSensitiveHeader(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final void t(AutoCloseable autoCloseable, Throwable th) {
        if (autoCloseable != null) {
            if (th == null) {
                dv9.u(autoCloseable);
                return;
            }
            try {
                dv9.u(autoCloseable);
            } catch (Throwable th2) {
                nd3.a(th, th2);
            }
        }
    }

    public static void u(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(CampaignEx.JSON_KEY_AD_K);
                String strOptString2 = jSONObjectOptJSONObject.optString("v");
                strOptString.getClass();
                if (strOptString.length() != 0) {
                    CopyOnWriteArraySet copyOnWriteArraySetA = fk6.a();
                    next.getClass();
                    List listSplit$default = StringsKt__StringsKt.split$default(strOptString, new String[]{","}, false, 0, 6, null);
                    strOptString2.getClass();
                    copyOnWriteArraySetA.add(new fk6(next, listSplit$default, strOptString2));
                }
            }
        }
    }

    public static final Object v(Function2 function2, Continuation continuation) {
        u69 u69Var = new u69(continuation, continuation.getContext());
        Object objN = xz8.N(u69Var, true, u69Var, function2);
        if (objN == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objN;
    }

    public static wd7 w(Function1 function1, Function1 function2, Function0 function0, Function0 function3) {
        return new wd7(function1, function2, function0, function3);
    }

    public static final void x(ws1 ws1Var) {
        c.e(ws1Var.getB());
    }

    public static final long y(g29 g29Var) {
        if (A(g29Var) == 0) {
            return -1L;
        }
        n29 n29VarO = g29Var.O("SELECT last_insert_rowid()");
        try {
            n29VarO.N();
            long j2 = n29VarO.getLong(0);
            t(n29VarO, null);
            return j2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t(n29VarO, th);
                throw th2;
            }
        }
    }

    public static final zz0 z(Continuation continuation) {
        if (!(continuation instanceof kw2)) {
            return new zz0(1, continuation);
        }
        zz0 zz0VarK = ((kw2) continuation).k();
        if (zz0VarK != null) {
            if (!zz0VarK.E()) {
                zz0VarK = null;
            }
            if (zz0VarK != null) {
                return zz0VarK;
            }
        }
        return new zz0(2, continuation);
    }
}

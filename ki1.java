package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Debug;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.room.a;
import com.applovin.shadow.okio.Utf8;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.facebook.AccessToken;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.di.ServiceProvider;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.c;
import kotlinx.coroutines.channels.BufferOverflow;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ki1 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final a c = new a();
    public static final ra2 d = new ra2("COMPLETING_ALREADY");
    public static final ra2 e = new ra2("COMPLETING_WAITING_CHILDREN");
    public static final ra2 f = new ra2("COMPLETING_RETRY");
    public static final ra2 g = new ra2("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ra2 f3498h = new ra2("SEALED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f83 f3499i = new f83(false);
    public static final f83 j = new f83(true);
    public static final String[] k = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", AccessToken.USER_ID_KEY, "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] l = {"_ln", "_fot", "_fvt", "_ldl", DynamicRoomEventStore.ID_COLUMN, "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    public static boolean A() {
        boolean zX = x();
        String str = Build.TAGS;
        if ((zX || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zX && new File("/system/xbin/su").exists();
        }
        return true;
    }

    public static final yt9 B(ws1 ws1Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextB = ks1.b(ws1Var, coroutineContext);
        yt9 fq5Var = coroutineStart.isLazy() ? new fq5(coroutineContextB, function2) : new yt9(coroutineContextB, true);
        coroutineStart.invoke(function2, fq5Var, fq5Var);
        return fq5Var;
    }

    public static /* synthetic */ yt9 C(ws1 ws1Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return B(ws1Var, coroutineContext, coroutineStart, function2);
    }

    public static final rn1 D(BufferedReader bufferedReader) {
        return new rn1(new lt5(bufferedReader, 0));
    }

    public static String E(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            zg0.p("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(str.charAt(i2));
            if (str2.length() > i2) {
                sb.append(str2.charAt(i2));
            }
        }
        return sb.toString();
    }

    public static final Object F(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final String G(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        l(reader, stringWriter);
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static final void H(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static fr I(JSONObject jSONObject, fr frVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("identity");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String strOptString = jSONObjectOptJSONObject.optString("install_id");
        if (StringsKt.V(strOptString)) {
            strOptString = frVar.a;
        }
        String str = strOptString;
        str.getClass();
        String strOptString2 = jSONObjectOptJSONObject.optString(AccessToken.USER_ID_KEY);
        strOptString2.getClass();
        String strOptString3 = jSONObjectOptJSONObject.optString("device_id");
        strOptString3.getClass();
        String strOptString4 = jSONObjectOptJSONObject.optString("channel_id");
        strOptString4.getClass();
        String strOptString5 = jSONObjectOptJSONObject.optString("activate_id");
        strOptString5.getClass();
        String strOptString6 = jSONObjectOptJSONObject.optString("ad_id");
        strOptString6.getClass();
        long jOptLong = jSONObjectOptJSONObject.optLong("identifier");
        String strOptString7 = jSONObjectOptJSONObject.optString("host_install_id");
        strOptString7.getClass();
        String strOptString8 = jSONObjectOptJSONObject.optString(Keys.Auth.LANGUAGE);
        strOptString8.getClass();
        String strOptString9 = jSONObjectOptJSONObject.optString("timezone_offset");
        strOptString9.getClass();
        String strOptString10 = jSONObject.optString("app_version");
        strOptString10.getClass();
        String strOptString11 = jSONObject.optString("os_version");
        strOptString11.getClass();
        Long lValueOf = jSONObject.has("build_id") ? Long.valueOf(jSONObject.optLong("build_id")) : null;
        String strOptString12 = jSONObject.optString("page");
        strOptString12.getClass();
        return fr.a(frVar, str, strOptString10, strOptString4, strOptString2, strOptString3, strOptString11, strOptString8, strOptString9, strOptString12, lValueOf, strOptString5, strOptString6, jOptLong, strOptString7, EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE);
    }

    public static final void J(zz0 zz0Var, Continuation continuation, boolean z) {
        Object objM806constructorimpl;
        Object objT = zz0Var.t();
        Throwable thF = zz0Var.f(objT);
        if (thF != null) {
            px8 px8Var = Result.Companion;
            objM806constructorimpl = y02.h(thF);
        } else {
            px8 px8Var2 = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(zz0Var.g(objT));
        }
        if (!z) {
            continuation.resumeWith(objM806constructorimpl);
            return;
        }
        continuation.getClass();
        kw2 kw2Var = (kw2) continuation;
        Continuation continuation2 = kw2Var.e;
        Object obj = kw2Var.g;
        CoroutineContext context = continuation2.getContext();
        Object objC = tba.c(context, obj);
        kra kraVarC = objC != tba.a ? ks1.c(continuation2, context, objC) : null;
        try {
            continuation2.resumeWith(objM806constructorimpl);
            Unit unit = Unit.a;
        } finally {
            if (kraVarC == null || kraVarC.A0()) {
                tba.a(context, objC);
            }
        }
    }

    public static final Object K(CoroutineContext coroutineContext, Function2 function2) throws Throwable {
        pc3 pc3VarA;
        CoroutineContext coroutineContextA;
        long jZ0;
        Thread threadCurrentThread = Thread.currentThread();
        g gVar = d.o9;
        if (((d) coroutineContext.get(gVar)) == null) {
            pc3VarA = xba.a();
            coroutineContextA = ks1.a(EmptyCoroutineContext.INSTANCE, coroutineContext.plus(pc3VarA), true);
            pa2 pa2Var = ow2.a;
            if (coroutineContextA != pa2Var && coroutineContextA.get(gVar) == null) {
                coroutineContextA = coroutineContextA.plus(pa2Var);
            }
        } else {
            pc3VarA = (pc3) xba.a.get();
            coroutineContextA = ks1.a(EmptyCoroutineContext.INSTANCE, coroutineContext, true);
            pa2 pa2Var2 = ow2.a;
            if (coroutineContextA != pa2Var2 && coroutineContextA.get(gVar) == null) {
                coroutineContextA = coroutineContextA.plus(pa2Var2);
            }
        }
        fo0 fo0Var = new fo0(coroutineContextA, threadCurrentThread, pc3VarA);
        CoroutineStart.DEFAULT.invoke(function2, fo0Var, fo0Var);
        pc3 pc3Var = fo0Var.g;
        if (pc3Var != null) {
            int i2 = pc3.e;
            pc3Var.v0(false);
        }
        while (true) {
            if (pc3Var != null) {
                try {
                    jZ0 = pc3Var.z0();
                } catch (Throwable th) {
                    if (pc3Var != null) {
                        int i3 = pc3.e;
                        pc3Var.n0(false);
                    }
                    throw th;
                }
            } else {
                jZ0 = Long.MAX_VALUE;
            }
            if (fo0Var.g0()) {
                break;
            }
            LockSupport.parkNanos(fo0Var, jZ0);
            if (Thread.interrupted()) {
                fo0Var.D(new InterruptedException());
            }
        }
        if (pc3Var != null) {
            int i4 = pc3.e;
            pc3Var.n0(false);
        }
        Object objR = R(fo0Var.V());
        sj1 sj1Var = objR instanceof sj1 ? (sj1) objR : null;
        if (sj1Var == null) {
            return objR;
        }
        throw sj1Var.a;
    }

    public static String M(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(bytes);
            return v(messageDigest.digest());
        } catch (NoSuchAlgorithmException e2) {
            Log.e("FirebaseCrashlytics", "Could not create hashing algorithm: SHA-1, returning empty string.", e2);
            return "";
        }
    }

    public static JSONArray N(StackTraceElement[] stackTraceElementArr) throws JSONException {
        stackTraceElementArr.getClass();
        JSONArray jSONArray = new JSONArray();
        for (StackTraceElement stackTraceElement : oz.K(128, stackTraceElementArr)) {
            JSONObject jSONObjectPut = new JSONObject().put(TJAdUnitConstants.String.METHOD, ez9.K(512, stackTraceElement.getClassName() + '.' + stackTraceElement.getMethodName()));
            String fileName = stackTraceElement.getFileName();
            jSONArray.put(jSONObjectPut.put("file", fileName != null ? ez9.K(256, fileName) : null).put("lineNumber", stackTraceElement.getLineNumber()).put("type", "android").put("isNative", stackTraceElement.isNativeMethod()));
        }
        return jSONArray;
    }

    public static final void O(Continuation continuation, l0 l0Var) throws Throwable {
        try {
            Continuation continuationIntercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
            px8 px8Var = Result.Companion;
            xz8.J(Result.m806constructorimpl(Unit.a), continuationIntercepted);
        } catch (Throwable th) {
            m(l0Var, th);
            throw null;
        }
    }

    public static final void P(Function2 function2, Object obj, Continuation continuation) throws Throwable {
        try {
            Continuation continuationIntercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(function2, obj, continuation));
            px8 px8Var = Result.Companion;
            xz8.J(Result.m806constructorimpl(Unit.a), continuationIntercepted);
        } catch (Throwable th) {
            m(continuation, th);
            throw null;
        }
    }

    public static String Q(FileInputStream fileInputStream) {
        Scanner scannerUseDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    public static final Object R(Object obj) {
        yw4 yw4Var;
        zw4 zw4Var = obj instanceof zw4 ? (zw4) obj : null;
        return (zw4Var == null || (yw4Var = zw4Var.a) == null) ? obj : yw4Var;
    }

    public static final Object S(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        Object objR;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(Boolean.FALSE, new xo(16))).booleanValue() ? context.plus(coroutineContext) : ks1.a(context, coroutineContext, false);
        c.e(coroutineContextPlus);
        if (coroutineContextPlus == context) {
            u69 u69Var = new u69(continuation, coroutineContextPlus);
            objR = xz8.N(u69Var, true, u69Var, function2);
        } else {
            dr1 dr1Var = d.o9;
            if (Intrinsics.b(coroutineContextPlus.get(dr1Var), context.get(dr1Var))) {
                kra kraVar = new kra(continuation, coroutineContextPlus);
                CoroutineContext coroutineContext2 = kraVar.e;
                Object objC = tba.c(coroutineContext2, null);
                try {
                    Object objN = xz8.N(kraVar, true, kraVar, function2);
                    tba.a(coroutineContext2, objC);
                    objR = objN;
                } catch (Throwable th) {
                    tba.a(coroutineContext2, objC);
                    throw th;
                }
            } else {
                kotlinx.coroutines.a aVar = new kotlinx.coroutines.a(continuation, coroutineContextPlus);
                P(function2, aVar, aVar);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = kotlinx.coroutines.a.g;
                while (true) {
                    int i2 = atomicIntegerFieldUpdater.get(aVar);
                    if (i2 != 0) {
                        if (i2 != 2) {
                            j2b.h("Already suspended");
                            return null;
                        }
                        objR = R(aVar.V());
                        if (!(objR instanceof sj1)) {
                            break;
                        }
                        throw ((sj1) objR).a;
                    }
                    if (atomicIntegerFieldUpdater.compareAndSet(aVar, 0, 1)) {
                        objR = m55.getCOROUTINE_SUSPENDED();
                        break;
                    }
                }
            }
        }
        if (objR == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objR;
    }

    public static void T(JSONObject jSONObject, fr frVar) throws JSONException {
        jSONObject.getClass();
        frVar.getClass();
        jSONObject.put("identity", new JSONObject().put("install_id", frVar.a).put(AccessToken.USER_ID_KEY, frVar.d).put("device_id", frVar.e).put("channel_id", frVar.c).put("activate_id", frVar.o).put("ad_id", frVar.p).put("identifier", frVar.q).put("host_install_id", frVar.r).put(Keys.Auth.LANGUAGE, frVar.k).put("timezone_offset", frVar.l));
    }

    public static void a(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (!z(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !z(b4) && !z(b5)) {
                int i3 = ((b2 & 7) << 18) | ((b3 & Utf8.REPLACEMENT_BYTE) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE);
                cArr[i2] = (char) ((i3 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i2 + 1] = (char) ((i3 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public static void b(byte b2, byte b3, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (b2 < -62 || z(b3)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i2] = (char) (((b2 & 31) << 6) | (b3 & Utf8.REPLACEMENT_BYTE));
    }

    public static void c(byte b2, byte b3, byte b4, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (z(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || z(b4)))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i2] = (char) (((b2 & 15) << 12) | ((b3 & Utf8.REPLACEMENT_BYTE) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    public static final int d(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        zg0.p(ij6.n("Unexpected hex digit: ", c2));
        return 0;
    }

    public static final String e(Object[] objArr, int i2, int i3, b2 b2Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == b2Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final nc2 f(ws1 ws1Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextB = ks1.b(ws1Var, coroutineContext);
        nc2 rp5Var = coroutineStart.isLazy() ? new rp5(coroutineContextB, function2) : new nc2(coroutineContextB, true);
        coroutineStart.invoke(function2, rp5Var, rp5Var);
        return rp5Var;
    }

    public static /* synthetic */ nc2 g(ws1 ws1Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return f(ws1Var, coroutineContext, coroutineStart, function2);
    }

    public static synchronized long h(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static void i(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                Log.e("FirebaseCrashlytics", str, e2);
            }
        }
    }

    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static final int k(n29 n29Var, String str) {
        n29Var.getClass();
        int columnCount = n29Var.getColumnCount();
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(n29Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strH = ij6.h('`', "`", str);
        int columnCount2 = n29Var.getColumnCount();
        int i3 = 0;
        while (true) {
            if (i3 >= columnCount2) {
                i3 = -1;
                break;
            }
            if (strH.equals(n29Var.getColumnName(i3))) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return i3;
        }
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount3 = n29Var.getColumnCount();
            String strConcat = ".".concat(str);
            String strH2 = ij6.h('`', ".", str);
            for (int i4 = 0; i4 < columnCount3; i4++) {
                String columnName = n29Var.getColumnName(i4);
                if (columnName.length() >= str.length() + 2 && (kotlin.text.d.o(columnName, strConcat, false) || (columnName.charAt(0) == '`' && kotlin.text.d.o(columnName, strH2, false)))) {
                    return i4;
                }
            }
        }
        return -1;
    }

    public static void l(Reader reader, Writer writer) throws IOException {
        reader.getClass();
        writer.getClass();
        char[] cArr = new char[8192];
        int i2 = reader.read(cArr);
        while (i2 >= 0) {
            writer.write(cArr, 0, i2);
            i2 = reader.read(cArr);
        }
    }

    public static final void m(Continuation continuation, Throwable th) throws Throwable {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getCause();
        }
        px8 px8Var = Result.Companion;
        continuation.resumeWith(Result.m806constructorimpl(b.a(th)));
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0020  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[EDGE_INSN: B:45:0x0092->B:41:0x0092 BREAK  A[LOOP:0: B:11:0x0014->B:49:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0073 A[SYNTHETIC] */
    public static final List n(vz8 vz8Var, int i2, int i3) {
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        vz8Var.getClass();
        if (i2 == i3) {
            return EmptyList.INSTANCE;
        }
        boolean z2 = i3 > i2;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z2) {
                if (i2 <= i3) {
                    return arrayList;
                }
                linkedHashMap = vz8Var.a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map = (Map) pair.component1();
                    it = ((Iterable) pair.component2()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i2 + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i3 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i2 >= i3) {
                    return arrayList;
                }
                linkedHashMap = vz8Var.a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map2 = (Map) pair.component1();
                    it = ((Iterable) pair.component2()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i3 <= iIntValue && iIntValue < i2) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                obj.getClass();
                                arrayList.add(obj);
                                z = true;
                                i2 = iIntValue;
                                break;
                                break;
                            }
                        } else if (i2 + 1 <= iIntValue && iIntValue <= i3) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            obj2.getClass();
                            arrayList.add(obj2);
                            z = true;
                            i2 = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0106  */
    /* JADX WARN: Code duplicated, block: B:42:0x011c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0155  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x016a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0180  */
    /* JADX WARN: Code duplicated, block: B:63:0x0187  */
    /* JADX WARN: Code duplicated, block: B:65:0x0194  */
    /* JADX WARN: Code duplicated, block: B:68:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c3  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b9, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.b(r10, r1) == false) goto L82;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0124, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList o(android.view.View r7, java.util.List r8, int r9, int r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.o(android.view.View, java.util.List, int, int, java.lang.String):java.util.ArrayList");
    }

    public static ArrayList p(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ gr3 q(g54 g54Var, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow, int i3) {
        if ((i3 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i3 & 2) != 0) {
            i2 = -3;
        }
        if ((i3 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return g54Var.a(coroutineContext, i2, bufferOverflow);
    }

    public static final int r(n29 n29Var, String str) {
        n29Var.getClass();
        int iK = k(n29Var, str);
        if (iK >= 0) {
            return iK;
        }
        int columnCount = n29Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(n29Var.getColumnName(i2));
        }
        zg0.j(93, "Column '", str, "' does not exist. Available columns: [", CollectionsKt.U(arrayList, null, null, null, null, 63));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int s() {
        boolean zX = x();
        ?? r0 = zX;
        if (A()) {
            r0 = (zX ? 1 : 0) | 2;
        }
        return (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) ? r0 | 4 : r0;
    }

    public static final int t(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                if (i5 < 0) {
                    i5 += i4;
                }
                int i6 = i2 % i4;
                if (i6 < 0) {
                    i6 += i4;
                }
                int i7 = (i5 - i6) % i4;
                if (i7 < 0) {
                    i7 += i4;
                }
                return i3 - i7;
            }
        } else {
            if (i4 >= 0) {
                zg0.p("Step is zero.");
                return 0;
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i3 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i11 + i3;
            }
        }
        return i3;
    }

    public static int u(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i2 = context.getApplicationContext().getApplicationInfo().icon;
        if (i2 > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i2);
                if ("android".equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    public static String v(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = a;
            cArr[i3] = cArr2[(b2 & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static int w(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        zg0.p(dv9.h("type needs to be >= FIRST and <= LAST, type=", i2));
        return 0;
    }

    public static boolean x() {
        if (Build.PRODUCT.contains(ServiceProvider.NAMED_SDK)) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    public static final boolean y(n22 n22Var, int i2, int i3) {
        n22Var.getClass();
        if (i2 > i3 && n22Var.l) {
            return false;
        }
        Set set = n22Var.m;
        return n22Var.k && (set == null || !set.contains(Integer.valueOf(i2)));
    }

    public static boolean z(byte b2) {
        return b2 > -65;
    }
}

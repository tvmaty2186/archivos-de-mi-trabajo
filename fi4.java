package defpackage;

import android.app.Application;
import android.os.Process;
import android.os.SystemClock;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.PreferencesProto$Value$ValueCase;
import androidx.datastore.preferences.core.a;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.k;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.n;
import com.facebook.j0;
import com.google.firebase.components.ComponentRegistrar;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.g;
import kotlin.text.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fi4 implements sk1, kc9, g, xv0, wr1, fx6, mx2, tj3, xl3, ut9, pg9 {
    public static volatile zb7 g;
    public final /* synthetic */ int a;
    public static final fi4 b = new fi4(1);
    public static final fi4 c = new fi4(2);
    public static final fi4 d = new fi4(3);
    public static final fi4 e = new fi4(4);
    public static final fi4 f = new fi4(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final fi4 f2773h = new fi4(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final fi4 f2774i = new fi4(7);
    public static final fi4 j = new fi4(8);

    public /* synthetic */ fi4(int i2) {
        this.a = i2;
    }

    public static final z61 s(fi4 fi4Var, String str) {
        z61 z61Var = new z61(str);
        z61.d.put(str, z61Var);
        return z61Var;
    }

    @Override // defpackage.fx6
    public File C() {
        return null;
    }

    @Override // defpackage.fx6
    public File a() {
        return null;
    }

    @Override // defpackage.xl3
    public byte[] b() {
        return null;
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        switch (this.a) {
            case 2:
                Object objC = trVar.c(new xd8(ks5.class, Executor.class));
                objC.getClass();
                return xz8.B((Executor) objC);
            default:
                Object objC2 = trVar.c(new xd8(dra.class, Executor.class));
                objC2.getClass();
                return xz8.B((Executor) objC2);
        }
    }

    @Override // defpackage.xv0
    public byte[] copyFrom(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    @Override // defpackage.fx6
    public fu1 e() {
        return null;
    }

    @Override // defpackage.fx6
    public File f() {
        return null;
    }

    @Override // defpackage.pg9
    public ng9 g(a4a a4aVar, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        vy5 vy5Var = jSONObject.has("session") ? new vy5(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new vy5(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        lg9 lg9Var = new lg9(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j2 = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            jCurrentTimeMillis = (j2 * 1000) + System.currentTimeMillis();
        }
        return new ng9(jCurrentTimeMillis, vy5Var, lg9Var, dOptDouble, dOptDouble2, iOptInt2);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new f49(Executors.newSingleThreadExecutor(), 0);
    }

    @Override // defpackage.kc9
    public Object getDefaultValue() {
        return new a(true);
    }

    @Override // defpackage.fx6
    public File h() {
        return null;
    }

    @Override // defpackage.wr1
    public List i(vm4 vm4Var) {
        vm4Var.getClass();
        return EmptyList.INSTANCE;
    }

    @Override // defpackage.fx6
    public File k() {
        return null;
    }

    @Override // defpackage.mx2
    public List lookup(String str) throws UnknownHostException {
        str.getClass();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return oz.N(allByName);
        } catch (NullPointerException e2) {
            UnknownHostException unknownHostException = new UnknownHostException(jl5.h("Broken system behaviour for dns lookup of ", str));
            unknownHostException.initCause(e2);
            throw unknownHostException;
        }
    }

    @Override // defpackage.fx6
    public File m() {
        return null;
    }

    @Override // defpackage.xl3
    public String o() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    @Override // defpackage.ut9
    public StackTraceElement[] p(StackTraceElement[] stackTraceElementArr) {
        int i2;
        switch (this.a) {
            case 24:
                if (stackTraceElementArr.length <= 1024) {
                    return stackTraceElementArr;
                }
                StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
                System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
                System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
                return stackTraceElementArr2;
            default:
                HashMap map = new HashMap();
                StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[stackTraceElementArr.length];
                int i3 = 0;
                int i4 = 0;
                int i5 = 1;
                while (i3 < stackTraceElementArr.length) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i3];
                    Integer num = (Integer) map.get(stackTraceElement);
                    if (num == null) {
                        stackTraceElementArr3[i4] = stackTraceElementArr[i3];
                        i4++;
                        i5 = 1;
                        i2 = i3;
                        break;
                        break;
                    }
                    int iIntValue = num.intValue();
                    int i6 = i3 - iIntValue;
                    if (i3 + i6 <= stackTraceElementArr.length) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                int iIntValue2 = i3 - num.intValue();
                                if (i5 < 10) {
                                    System.arraycopy(stackTraceElementArr, i3, stackTraceElementArr3, i4, iIntValue2);
                                    i4 += iIntValue2;
                                    i5++;
                                }
                                i2 = (iIntValue2 - 1) + i3;
                                break;
                            }
                            if (!stackTraceElementArr[iIntValue + i7].equals(stackTraceElementArr[i3 + i7])) {
                                stackTraceElementArr3[i4] = stackTraceElementArr[i3];
                                i4++;
                                i5 = 1;
                                i2 = i3;
                                break;
                                break;
                            }
                            i7++;
                        }
                    } else {
                        stackTraceElementArr3[i4] = stackTraceElementArr[i3];
                        i4++;
                        i5 = 1;
                        i2 = i3;
                        break;
                    }
                    map.put(stackTraceElement, Integer.valueOf(i3));
                    i3 = i2 + 1;
                }
                StackTraceElement[] stackTraceElementArr4 = new StackTraceElement[i4];
                System.arraycopy(stackTraceElementArr3, 0, stackTraceElementArr4, 0, i4);
                return i4 < stackTraceElementArr.length ? stackTraceElementArr4 : stackTraceElementArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kc9
    public Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
        try {
            m58 m58VarO = m58.o((FileInputStream) inputStream);
            a aVar = new a(false);
            z48[] z48VarArr = (z48[]) Arrays.copyOf(new z48[0], 0);
            aVar.c();
            Throwable th = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (z48VarArr.length > 0) {
                z48 z48Var = z48VarArr[0];
                throw null;
            }
            Map mapM = m58VarO.m();
            mapM.getClass();
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                q58 q58Var = (q58) entry.getValue();
                str.getClass();
                q58Var.getClass();
                PreferencesProto$Value$ValueCase preferencesProto$Value$ValueCaseC = q58Var.C();
                int i2 = 2;
                switch (preferencesProto$Value$ValueCaseC == null ? -1 : h58.$EnumSwitchMapping$0[preferencesProto$Value$ValueCaseC.ordinal()]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                    case 0:
                    default:
                        l2c.g();
                        return null;
                    case 1:
                        aVar.d(new y48(str), Boolean.valueOf(q58Var.t()));
                        break;
                    case 2:
                        aVar.d(new y48(str), Float.valueOf(q58Var.x()));
                        break;
                    case 3:
                        aVar.d(new y48(str), Double.valueOf(q58Var.w()));
                        break;
                    case 4:
                        aVar.d(new y48(str), Integer.valueOf(q58Var.y()));
                        break;
                    case 5:
                        aVar.d(new y48(str), Long.valueOf(q58Var.z()));
                        break;
                    case 6:
                        y48 y48Var = new y48(str);
                        String strA = q58Var.A();
                        strA.getClass();
                        aVar.d(y48Var, strA);
                        break;
                    case 7:
                        y48 y48Var2 = new y48(str);
                        g45 g45VarN = q58Var.B().n();
                        g45VarN.getClass();
                        aVar.d(y48Var2, CollectionsKt.t0(g45VarN));
                        break;
                    case 8:
                        y48 y48Var3 = new y48(str);
                        byte[] byteArray = q58Var.u().toByteArray();
                        byteArray.getClass();
                        aVar.d(y48Var3, byteArray);
                        break;
                    case 9:
                        throw new CorruptionException("Value not set.", th, i2, objArr3 == true ? 1 : 0);
                }
            }
            return new a(new LinkedHashMap(aVar.a()), true);
        } catch (InvalidProtocolBufferException e2) {
            throw new CorruptionException("Unable to parse preferences proto.", e2);
        }
    }

    public synchronized z61 t(String str) {
        z61 z61Var;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = z61.d;
            z61Var = (z61) linkedHashMap.get(str);
            if (z61Var == null) {
                if (d.y(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = d.y(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                z61Var = (z61) linkedHashMap.get(strConcat);
                if (z61Var == null) {
                    z61Var = new z61(str);
                }
                linkedHashMap.put(str, z61Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return z61Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {, blocks: (B:11:0x0018, B:15:0x0022, B:23:0x0036, B:29:0x004a, B:21:0x0031, B:18:0x002d, B:26:0x0046), top: B:44:0x0018, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public com.facebook.appevents.internal.a u() {
        com.facebook.appevents.internal.a aVar;
        com.facebook.appevents.internal.a aVar2 = null;
        if (st1.a.contains(com.facebook.appevents.internal.a.class)) {
            aVar = null;
        } else {
            try {
                aVar = com.facebook.appevents.internal.a.c;
            } catch (Throwable th) {
                st1.a(com.facebook.appevents.internal.a.class, th);
                aVar = null;
            }
        }
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (!j0.p.get()) {
                return null;
            }
            if (st1.a.contains(com.facebook.appevents.internal.a.class)) {
                if (aVar2 == null) {
                    aVar2 = new com.facebook.appevents.internal.a();
                    if (!st1.a.contains(com.facebook.appevents.internal.a.class)) {
                        try {
                            com.facebook.appevents.internal.a.c = aVar2;
                        } catch (Throwable th2) {
                            st1.a(com.facebook.appevents.internal.a.class, th2);
                        }
                    }
                }
                return aVar2;
            }
            try {
                aVar2 = com.facebook.appevents.internal.a.c;
            } catch (Throwable th3) {
                st1.a(com.facebook.appevents.internal.a.class, th3);
            }
            if (aVar2 == null) {
                aVar2 = new com.facebook.appevents.internal.a();
                if (!st1.a.contains(com.facebook.appevents.internal.a.class)) {
                    com.facebook.appevents.internal.a.c = aVar2;
                }
            }
            return aVar2;
            throw th;
        }
    }

    public synchronized void v(VictorApplication victorApplication, yb7 yb7Var) {
        cr crVar = new cr(victorApplication);
        if (crVar.a) {
            try {
                xz8.G("install.begin");
                Process.myPid();
                SystemClock.elapsedRealtime();
                boolean z = yb7Var.d.f;
            } catch (Throwable unused) {
            }
        }
        zb7 zb7Var = g;
        zb7 zb7Var2 = new zb7();
        g = zb7Var2;
        try {
            ts2 ts2Var = new ts2(crVar, zb7Var, zb7Var2, victorApplication, yb7Var, 5);
            kr.a().execute(new oi5(27, ts2Var, "install"));
        } catch (Throwable th) {
            g = zb7Var;
            throw th;
        }
    }

    public List w(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (bk1 bk1Var : componentRegistrar.getComponents()) {
            String str = bk1Var.a;
            if (str != null) {
                bk1Var = new bk1(str, bk1Var.b, bk1Var.c, bk1Var.d, bk1Var.e, new j(15, str, bk1Var), bk1Var.g);
            }
            arrayList.add(bk1Var);
        }
        return arrayList;
    }

    @Override // defpackage.kc9
    public Object writeTo(Object obj, OutputStream outputStream, Continuation continuation) {
        n nVarA;
        Map mapA = ((a58) obj).a();
        k58 k58VarN = m58.n();
        for (Map.Entry entry : mapA.entrySet()) {
            y48 y48Var = (y48) entry.getKey();
            Object value = entry.getValue();
            String str = y48Var.a;
            if (value instanceof Boolean) {
                p58 p58VarD = q58.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                p58VarD.c();
                q58.q((q58) p58VarD.b, zBooleanValue);
                nVarA = p58VarD.a();
            } else if (value instanceof Float) {
                p58 p58VarD2 = q58.D();
                float fFloatValue = ((Number) value).floatValue();
                p58VarD2.c();
                q58.r((q58) p58VarD2.b, fFloatValue);
                nVarA = p58VarD2.a();
            } else if (value instanceof Double) {
                p58 p58VarD3 = q58.D();
                double dDoubleValue = ((Number) value).doubleValue();
                p58VarD3.c();
                q58.o((q58) p58VarD3.b, dDoubleValue);
                nVarA = p58VarD3.a();
            } else if (value instanceof Integer) {
                p58 p58VarD4 = q58.D();
                int iIntValue = ((Number) value).intValue();
                p58VarD4.c();
                q58.s((q58) p58VarD4.b, iIntValue);
                nVarA = p58VarD4.a();
            } else if (value instanceof Long) {
                p58 p58VarD5 = q58.D();
                long jLongValue = ((Number) value).longValue();
                p58VarD5.c();
                q58.l((q58) p58VarD5.b, jLongValue);
                nVarA = p58VarD5.a();
            } else if (value instanceof String) {
                p58 p58VarD6 = q58.D();
                p58VarD6.c();
                q58.m((q58) p58VarD6.b, (String) value);
                nVarA = p58VarD6.a();
            } else if (value instanceof Set) {
                p58 p58VarD7 = q58.D();
                n58 n58VarO = o58.o();
                n58VarO.e((Set) value);
                p58VarD7.c();
                q58.n((q58) p58VarD7.b, (o58) n58VarO.a());
                nVarA = p58VarD7.a();
            } else {
                if (!(value instanceof byte[])) {
                    j2b.h("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                p58 p58VarD8 = q58.D();
                ByteString byteStringCopyFrom = ByteString.copyFrom((byte[]) value);
                p58VarD8.c();
                q58.p((q58) p58VarD8.b, byteStringCopyFrom);
                nVarA = p58VarD8.a();
            }
            k58VarN.getClass();
            str.getClass();
            k58VarN.c();
            m58.l((m58) k58VarN.b).put(str, (q58) nVarA);
        }
        m58 m58Var = (m58) k58VarN.a();
        int iA = m58Var.a(null);
        Logger logger = l.b;
        if (iA > 4096) {
            iA = 4096;
        }
        k kVar = new k((ira) outputStream, iA);
        m58Var.k(kVar);
        if (kVar.f > 0) {
            kVar.J();
        }
        return Unit.a;
    }

    public synchronized os x(Application application) {
        Object osVar;
        try {
            application.getClass();
            WeakHashMap weakHashMap = os.s;
            osVar = weakHashMap.get(application);
            if (osVar == null) {
                osVar = new os(application);
                weakHashMap.put(application, osVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (os) osVar;
    }

    @Override // defpackage.xl3
    public void d() {
    }

    @Override // defpackage.xl3
    public void l() {
    }

    public void q(String str) {
    }

    @Override // defpackage.xl3
    public void j(long j2, String str) {
    }

    @Override // defpackage.wr1
    public void n(vm4 vm4Var, List list) {
    }

    public void r(String str, Throwable th) {
    }
}

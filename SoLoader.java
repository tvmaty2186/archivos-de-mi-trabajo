package com.facebook.soloader;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import defpackage.ck6;
import defpackage.hc7;
import defpackage.ia2;
import defpackage.ij6;
import defpackage.iw6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.kc7;
import defpackage.m10;
import defpackage.yo8;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class SoLoader {
    public static com.facebook.l b;
    public static int m;
    public static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    public static Context d = null;
    public static volatile u[] e = null;
    public static final AtomicInteger f = new AtomicInteger(0);
    public static ia2 g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set f953h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f954i = new HashMap();
    public static final Set j = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final HashMap k = new HashMap();
    public static boolean l = true;
    public static int n = 0;
    public static OpenSourceMergedSoMapping o = null;
    public static final boolean a = true;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class WrongAbiError extends UnsatisfiedLinkError {
        public WrongAbiError(Throwable th, String str) {
            super(ij6.q(new StringBuilder("APK was built for a different platform. Supported ABIs: "), Arrays.toString(SysUtil$MarshmallowSysdeps.getSupportedAbis()), " error: ", str));
            initCause(th);
        }
    }

    public static void a(ArrayList arrayList) {
        String strI = SysUtil$MarshmallowSysdeps.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str = System.getenv("LD_LIBRARY_PATH");
        if (str != null && !str.equals("")) {
            strI = js1.i(str, ":", strI);
        }
        for (String str2 : new HashSet(Arrays.asList(strI.split(":")))) {
            q.e(3, "SoLoader");
            arrayList.add(new e(new File(str2), 2));
        }
    }

    public static void b(String str, String str2, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (e == null) {
                Log.e("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (a) {
                if (str2 != null) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (u uVar : e) {
                            if (m(uVar, str, i2, threadPolicy)) {
                                c.readLock().unlock();
                                if (a) {
                                    if (str2 != null) {
                                        Trace.endSection();
                                    }
                                    Trace.endSection();
                                }
                                if (z) {
                                    StrictMode.setThreadPolicy(threadPolicy);
                                    return;
                                }
                                return;
                            }
                        }
                        throw SoLoaderDSONotFoundError.create(str, d, e);
                    } catch (IOException e2) {
                        SoLoaderULError soLoaderULError = new SoLoaderULError(str, e2.toString());
                        soLoaderULError.initCause(e2);
                        throw soLoaderULError;
                    }
                } catch (Throwable th) {
                    c.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                if (a) {
                    if (str2 != null) {
                        Trace.endSection();
                    }
                    Trace.endSection();
                }
                if (z) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            c.readLock().unlock();
            throw th3;
        }
    }

    public static synchronized m10 c() {
        ia2 ia2Var;
        ia2Var = g;
        return ia2Var == null ? null : ia2Var.a();
    }

    public static void d() {
        if (e != null) {
            return;
        }
        c.writeLock().lock();
        try {
            if (e == null) {
                e = new u[0];
            }
        } finally {
            c.writeLock().unlock();
        }
    }

    public static synchronized void e(int i2, Context context) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    String str = context.getApplicationInfo().nativeLibraryDir;
                } else {
                    context = applicationContext;
                }
                d = context;
                g = new ia2(context, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 1 : 0);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b != null) {
            return;
        }
        b = new com.facebook.l(new com.facebook.l(10), 8);
    }

    public static void f(int i2, Context context) {
        int i3;
        int i4;
        ReentrantReadWriteLock.WriteLock writeLock;
        if (e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (e != null) {
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                m = i2;
                ArrayList arrayList = new ArrayList();
                boolean z = (i2 & 512) != 0;
                boolean z2 = (i2 & 1024) != 0;
                if (z) {
                    w wVar = new w();
                    wVar.toString();
                    q.e(3, "SoLoader");
                    arrayList.add(0, wVar);
                } else if (z2) {
                    a(arrayList);
                    d dVar = new d();
                    dVar.a = null;
                    dVar.b = null;
                    arrayList.add(0, dVar);
                } else {
                    a(arrayList);
                    if (context != null) {
                        if ((i2 & 1) != 0) {
                            int i5 = n;
                            if (i5 != 1) {
                                if (i5 != 2 && i5 != 3) {
                                    throw new RuntimeException("Unsupported app type, we should not reach here");
                                }
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            a aVar = new a(d, i4);
                            aVar.toString();
                            q.e(3, "SoLoader");
                            arrayList.add(0, aVar);
                            q.e(3, "SoLoader");
                            arrayList.add(0, new l(context, "lib-main", true));
                        } else {
                            if (n == 2 || (context.getApplicationInfo().flags & 268435456) == 0) {
                                c cVar = new c(context);
                                cVar.toString();
                                q.e(3, "SoLoader");
                                if (!cVar.c.isEmpty()) {
                                    arrayList.add(0, cVar);
                                }
                            }
                            int i6 = n;
                            if (i6 != 1) {
                                if (i6 != 2 && i6 != 3) {
                                    throw new RuntimeException("Unsupported app type, we should not reach here");
                                }
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            a aVar2 = new a(d, i3);
                            aVar2.toString();
                            q.e(3, "SoLoader");
                            arrayList.add(0, aVar2);
                            boolean z3 = (i2 & 4096) != 0;
                            if ((m & 8) == 0) {
                                arrayList.add(0, new b(context, "lib-main", !z3));
                            }
                        }
                    }
                }
                u[] uVarArr = (u[]) arrayList.toArray(new u[arrayList.size()]);
                reentrantReadWriteLock.writeLock().lock();
                try {
                    int i7 = m;
                    int i8 = (i7 & 2) == 0 ? 0 : 1;
                    if ((i7 & 256) != 0) {
                        i8 |= 4;
                    }
                    if ((i7 & 128) == 0) {
                        i8 |= 8;
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                    int length = uVarArr.length;
                    while (true) {
                        int i9 = length - 1;
                        if (length <= 0) {
                            break;
                        }
                        String str = "Preparing SO source: " + uVarArr[i9];
                        if (q.e(4, "SoLoader")) {
                            Log.i("SoLoader", str);
                        }
                        boolean z4 = a;
                        if (z4) {
                            Api18TraceUtils.a("SoLoader", "_", uVarArr[i9].getClass().getSimpleName());
                        }
                        uVarArr[i9].d(i8);
                        if (z4) {
                            Trace.endSection();
                        }
                        length = i9;
                    }
                    e = uVarArr;
                    f.getAndIncrement();
                    String str2 = "init finish: " + e.length + " SO sources prepared";
                    if (q.e(4, "SoLoader")) {
                        Log.i("SoLoader", str2);
                    }
                    writeLock = c.writeLock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            writeLock.unlock();
        } catch (Throwable th2) {
            c.writeLock().unlock();
            throw th2;
        }
    }

    public static boolean g() {
        if (e != null) {
            return true;
        }
        c.readLock().lock();
        try {
            return e != null;
        } finally {
            c.readLock().unlock();
        }
    }

    public static void h(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = kc7.a;
        hc7[] hc7VarArr = (hc7[]) atomicReference.get();
        if (hc7VarArr != null && hc7VarArr.length > 0) {
            hc7 hc7Var = hc7VarArr[0];
            throw null;
        }
        try {
            l(str, null, null, i2 | 1, threadPolicy);
            hc7[] hc7VarArr2 = (hc7[]) atomicReference.get();
            if (hc7VarArr2 == null || hc7VarArr2.length <= 0) {
                return;
            }
            hc7 hc7Var2 = hc7VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                hc7[] hc7VarArr3 = (hc7[]) kc7.a.get();
                if (hc7VarArr3 == null || hc7VarArr3.length <= 0) {
                    throw th2;
                }
                hc7 hc7Var3 = hc7VarArr3[0];
                throw null;
            }
        }
    }

    public static void i(String str) {
        if (l) {
            j(0, str);
        } else {
            iw6.H(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public static void init(Context context, int i2) throws IOException {
        Bundle bundle;
        boolean z;
        int i3;
        if (g()) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean z2 = false;
            if (o != null) {
                z = true;
            } else {
                try {
                    bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                } catch (Exception unused) {
                    bundle = null;
                }
                if (bundle == null || bundle.getBoolean("com.facebook.soloader.enabled", true)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            l = z;
            if (z) {
                int i4 = n;
                if (i4 == 0) {
                    if (context == null) {
                        q.e(3, "SoLoader");
                        i4 = 1;
                    } else {
                        int i5 = context.getApplicationInfo().flags;
                        if ((i5 & 1) == 0) {
                            i3 = 1;
                        } else {
                            i3 = (128 & i5) != 0 ? 3 : 2;
                        }
                        q.e(3, "SoLoader");
                        i4 = i3;
                    }
                }
                n = i4;
                if ((i2 & 128) == 0) {
                    if (i4 == 2 || (context != null && (context.getApplicationInfo().flags & 268435456) == 0)) {
                        z2 = true;
                    }
                    if (z2) {
                        i2 |= 8;
                    }
                }
                e(i2, context);
                f(i2, context);
                q.e(2, "SoLoader");
                iw6.F(new com.facebook.l(9));
            } else {
                d();
                q.e(2, "SoLoader");
                iw6.F(new ck6(17));
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    public static boolean j(int i2, String str) {
        Boolean boolValueOf;
        String str2;
        if (e == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = c;
            reentrantReadWriteLock.readLock().lock();
            try {
                if (e == null) {
                    if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        synchronized (SoLoader.class) {
                            try {
                                boolean zContains = f953h.contains(str);
                                boolean z = !zContains;
                                if (!zContains) {
                                    System.loadLibrary(str);
                                }
                                boolValueOf = Boolean.valueOf(z);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                    } else if (!g()) {
                        throw new IllegalStateException("SoLoader.init() not yet called");
                    }
                }
                reentrantReadWriteLock.readLock().unlock();
                boolValueOf = null;
            } catch (Throwable th2) {
                c.readLock().unlock();
                throw th2;
            }
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        if (!l) {
            return iw6.H(str);
        }
        if (n != 2) {
        }
        if (o != null) {
            switch (str) {
                case "mapbufferjni":
                case "rninstance":
                case "reactnativejni":
                case "reactnativeblob":
                case "react_featureflagsjni":
                case "reactnativejni_common":
                case "react_newarchdefaults":
                case "turbomodulejsijni":
                case "yoga":
                    str2 = "reactnative";
                    break;
                case "hermesinstancejni":
                case "jsijniprofiler":
                case "hermes_executor":
                    str2 = "hermestooling";
                    break;
                case "react_devsupportjni":
                case "uimanagerjni":
                case "jsinspector":
                case "fabricjni":
                    str2 = "reactnative";
                    break;
                default:
                    str2 = str;
                    break;
            }
        } else {
            str2 = null;
        }
        String str3 = str2 != null ? str2 : str;
        AtomicReference atomicReference = kc7.a;
        hc7[] hc7VarArr = (hc7[]) atomicReference.get();
        if (hc7VarArr != null && hc7VarArr.length > 0) {
            hc7 hc7Var = hc7VarArr[0];
            throw null;
        }
        try {
            boolean zK = k(i2, System.mapLibraryName(str3), str, str2);
            hc7[] hc7VarArr2 = (hc7[]) atomicReference.get();
            if (hc7VarArr2 == null || hc7VarArr2.length <= 0) {
                return zK;
            }
            hc7 hc7Var2 = hc7VarArr2[0];
            throw null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                hc7[] hc7VarArr3 = (hc7[]) kc7.a.get();
                if (hc7VarArr3 == null || hc7VarArr3.length <= 0) {
                    throw th4;
                }
                hc7 hc7Var3 = hc7VarArr3[0];
                throw null;
            }
        }
    }

    public static boolean k(int i2, String str, String str2, String str3) {
        m10 m10VarC = null;
        while (true) {
            try {
                return l(str, str2, str3, i2, null);
            } catch (UnsatisfiedLinkError e2) {
                e2.toString();
                ReentrantReadWriteLock reentrantReadWriteLock = c;
                reentrantReadWriteLock.writeLock().lock();
                if (m10VarC == null) {
                    try {
                        try {
                            try {
                                m10VarC = c();
                                if (m10VarC == null) {
                                    throw e2;
                                }
                            } catch (NoBaseApkException e3) {
                                Log.e("SoLoader", "Base APK not found during recovery", e3);
                                throw e3;
                            }
                        } catch (Exception e4) {
                            Log.e("SoLoader", "Got an exception during recovery, will throw the initial error instead", e4);
                            throw e2;
                        }
                    } catch (Throwable th) {
                        reentrantReadWriteLock.writeLock().unlock();
                        throw th;
                    }
                }
                if (!n(e2, m10VarC)) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw e2;
                }
                f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    public static boolean l(String str, String str2, String str3, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        Object obj;
        Object obj2;
        if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
            Set set = f953h;
            if (!set.contains(str) || str3 != null) {
                synchronized (SoLoader.class) {
                    try {
                        if (!set.contains(str)) {
                            z = false;
                        } else {
                            if (str3 == null) {
                                return false;
                            }
                            z = true;
                        }
                        HashMap map = f954i;
                        if (map.containsKey(str)) {
                            obj = map.get(str);
                        } else {
                            Object obj3 = new Object();
                            map.put(str, obj3);
                            obj = obj3;
                        }
                        HashMap map2 = k;
                        if (map2.containsKey(str2)) {
                            obj2 = map2.get(str2);
                        } else {
                            Object obj4 = new Object();
                            map2.put(str2, obj4);
                            obj2 = obj4;
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = c;
                        reentrantReadWriteLock.readLock().lock();
                        try {
                            synchronized (obj) {
                                if (!z) {
                                    if (set.contains(str)) {
                                        if (str3 == null) {
                                            reentrantReadWriteLock.readLock().unlock();
                                            return false;
                                        }
                                        z = true;
                                    }
                                    if (!z) {
                                        try {
                                            q.e(3, "SoLoader");
                                            b(str, str2, i2, threadPolicy);
                                            q.e(3, "SoLoader");
                                            set.add(str);
                                        } catch (UnsatisfiedLinkError e2) {
                                            String message = e2.getMessage();
                                            if (message == null || !message.contains("unexpected e_machine:")) {
                                                throw e2;
                                            }
                                            throw new WrongAbiError(e2, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                        }
                                    }
                                }
                                synchronized (obj2) {
                                    if ((i2 & 16) == 0 && str3 != null) {
                                        try {
                                            if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
                                                boolean z2 = a;
                                                if (z2 && o == null) {
                                                    Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                                }
                                                try {
                                                    try {
                                                        q.e(3, "SoLoader");
                                                        OpenSourceMergedSoMapping openSourceMergedSoMapping = o;
                                                        if (openSourceMergedSoMapping == null) {
                                                            throw new IllegalArgumentException(jl5.h("Unknown library: ", str2));
                                                        }
                                                        openSourceMergedSoMapping.a(str2);
                                                        j.add(str2);
                                                        if (z2 && o == null) {
                                                            Trace.endSection();
                                                        }
                                                    } catch (Throwable th) {
                                                        if (a && o == null) {
                                                            Trace.endSection();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (UnsatisfiedLinkError e3) {
                                                    throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e3);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                return !z;
                            }
                        } catch (Throwable th3) {
                            c.readLock().unlock();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public static boolean m(u uVar, String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = kc7.a;
        hc7[] hc7VarArr = (hc7[]) atomicReference.get();
        if (hc7VarArr != null && hc7VarArr.length > 0) {
            hc7 hc7Var = hc7VarArr[0];
            throw null;
        }
        try {
            boolean z = uVar.c(str, i2, threadPolicy) != 0;
            hc7[] hc7VarArr2 = (hc7[]) atomicReference.get();
            if (hc7VarArr2 == null || hc7VarArr2.length <= 0) {
                return z;
            }
            hc7 hc7Var2 = hc7VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                hc7[] hc7VarArr3 = (hc7[]) kc7.a.get();
                if (hc7VarArr3 == null || hc7VarArr3.length <= 0) {
                    throw th2;
                }
                hc7 hc7Var3 = hc7VarArr3[0];
                throw null;
            }
        }
    }

    public static boolean n(UnsatisfiedLinkError unsatisfiedLinkError, yo8 yo8Var) {
        AtomicReference atomicReference = kc7.a;
        hc7[] hc7VarArr = (hc7[]) atomicReference.get();
        if (hc7VarArr != null && hc7VarArr.length > 0) {
            hc7 hc7Var = hc7VarArr[0];
            throw null;
        }
        try {
            boolean zC = yo8Var.c(unsatisfiedLinkError, e);
            hc7[] hc7VarArr2 = (hc7[]) atomicReference.get();
            if (hc7VarArr2 == null || hc7VarArr2.length <= 0) {
                return zC;
            }
            hc7 hc7Var2 = hc7VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                hc7[] hc7VarArr3 = (hc7[]) kc7.a.get();
                if (hc7VarArr3 == null || hc7VarArr3.length <= 0) {
                    throw th2;
                }
                hc7 hc7Var3 = hc7VarArr3[0];
                throw null;
            }
        }
    }
}

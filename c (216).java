package com.newleaf.app.android.victor.download;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.az2;
import defpackage.bz2;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.gr1;
import defpackage.gz2;
import defpackage.i93;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.ll3;
import defpackage.ml3;
import defpackage.nd3;
import defpackage.nl3;
import defpackage.oy2;
import defpackage.s62;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final i93 a;
    public boolean g;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final Object c = new Object();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final LinkedHashSet e = new LinkedHashSet();
    public final Object f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f1990h = new AtomicInteger(0);

    public c(i93 i93Var) {
        this.a = i93Var;
    }

    public static String e(gz2 gz2Var) {
        String str = gz2Var.a;
        String absolutePath = gz2Var.c().getAbsolutePath();
        int i2 = gz2Var.d;
        Object obj = gz2Var.e;
        if (obj == null) {
            obj = "";
        }
        StringBuilder sbO = dv9.o("url=", str, " file=", absolutePath, " priority=");
        sbO.append(i2);
        sbO.append(" tag=");
        sbO.append(obj);
        return sbO.toString();
    }

    public static String f(nl3 nl3Var) {
        String message;
        if (nl3Var instanceof ml3) {
            return jl5.h("success file=", ((ml3) nl3Var).a.getAbsolutePath());
        }
        if (!(nl3Var instanceof ll3)) {
            l2c.g();
            return null;
        }
        ll3 ll3Var = (ll3) nl3Var;
        Throwable th = ll3Var.b;
        String str = ll3Var.a;
        String str2 = "";
        String simpleName = th != null ? th.getClass().getSimpleName() : "";
        if (th != null && (message = th.getMessage()) != null) {
            str2 = message;
        }
        StringBuilder sbO = dv9.o("failure code=", str, " cause=", simpleName, ":");
        sbO.append(str2);
        return sbO.toString();
    }

    public static void h(gz2 gz2Var, String str, String str2, Throwable th, int i2, int i3, Long l, Long l2) {
        zy5 zy5Var = zy5.a;
        StringBuilder sbO = dv9.o("reportCallbackException ", e(gz2Var), " stage=", str2, " error=");
        sbO.append(th);
        zy5Var.f("CMSRN-DownloadController", sbO.toString());
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        s62.D(gz2Var, str, "callback", null, "callback_error", message, th, null, null, l, l2, kotlin.collections.b.g(new Pair("android_stage", str2), new Pair("listener_index", Integer.valueOf(i2)), new Pair("listener_count", Integer.valueOf(i3))), 13074);
    }

    public static void k(gz2 gz2Var, String str, String str2, Function0 function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            zy5 zy5Var = zy5.a;
            String strE = gz2Var != null ? e(gz2Var) : "";
            StringBuilder sbO = dv9.o("runEngineAction exception phase=", str, " operation=", str2, " req=");
            sbO.append(strE);
            sbO.append(" error=");
            sbO.append(th);
            zy5Var.f("CMSRN-DownloadController", sbO.toString());
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            s62.D(gz2Var, str, str2, null, "engine_error", message, th, null, null, null, null, kotlin.collections.b.g(new Pair("android_stage", "controller_engine_api_exception")), 16146);
            throw th;
        }
    }

    public final boolean a(String str, gz2 gz2Var, String str2) {
        synchronized (this.f) {
            boolean zAdd = this.e.add(str);
            zy5.a.f("CMSRN-DownloadController", str2 + " acquireQueuePause owner=" + str + " added=" + zAdd + " owners=" + this.e.size());
            int i2 = 0;
            if (zAdd && this.g) {
                this.g = false;
                return true;
            }
            if (!zAdd || this.e.size() > 1) {
                return zAdd;
            }
            try {
                k(gz2Var, CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "pause_queue", new bz2(this, i2));
                return zAdd;
            } catch (Throwable th) {
                this.e.remove(str);
                throw th;
            }
        }
    }

    public final void b(String str) throws Throwable {
        List arrayList;
        gz2 gz2Var;
        gz2 gz2Var2;
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap.containsKey(str)) {
            arrayList = kotlin.collections.a.b(str);
        } else {
            Set setEntrySet = concurrentHashMap.entrySet();
            setEntrySet.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setEntrySet) {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                value.getClass();
                if (Intrinsics.b(((a) value).a.a, str)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(dd1.o(arrayList2, 10));
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Map.Entry entry2 = (Map.Entry) obj2;
                entry2.getClass();
                Object key = entry2.getKey();
                key.getClass();
                arrayList.add((String) key);
            }
        }
        List listB = arrayList;
        if (listB.isEmpty()) {
            listB = kotlin.collections.a.b(str);
        }
        List<String> list = listB;
        zy5.a.f("CMSRN-DownloadController", "cancel identifier=" + str + " taskCount=" + list.size());
        Throwable thJ = null;
        for (String str2 : list) {
            a aVar = (a) concurrentHashMap.remove(str2);
            this.d.remove((aVar == null || (gz2Var2 = aVar.a) == null) ? str : gz2Var2.b());
            if (aVar != null) {
                try {
                    gz2Var = aVar.a;
                } catch (Throwable th) {
                    if (thJ == null) {
                        thJ = th;
                    } else {
                        nd3.a(thJ, th);
                    }
                }
            } else {
                gz2Var = null;
            }
            k(gz2Var, "cancel", "cancel", new gr1(18, this, str2));
            if (aVar != null && aVar.e) {
                thJ = j(aVar.a, "cancel foregroundTask", thJ);
            }
        }
        if (thJ != null) {
            throw thJ;
        }
    }

    public final void c(gz2 gz2Var, nl3 nl3Var, a aVar) {
        List listQ0;
        int i2;
        String message;
        gz2 gz2Var2 = gz2Var;
        synchronized (this.c) {
            listQ0 = this.b.remove(gz2Var2.b(), aVar) ? CollectionsKt.q0(aVar.b) : null;
        }
        if (listQ0 == null) {
            zy5.a.f("CMSRN-DownloadController", "dispatchResult ignored staleState " + e(gz2Var2) + " mode=" + aVar.c + " result=" + f(nl3Var));
            return;
        }
        int size = listQ0.size();
        zy5 zy5Var = zy5.a;
        zy5Var.f("CMSRN-DownloadController", "dispatchResult " + e(gz2Var2) + " mode=" + aVar.c + " listeners=" + size + " result=" + f(nl3Var));
        if (aVar.e) {
            j(gz2Var2, "dispatchResult terminalResult", null);
        }
        if (nl3Var instanceof ll3) {
            ll3 ll3Var = (ll3) nl3Var;
            zy5Var.f("CMSRN-DownloadController", "reportTerminalFailure " + e(gz2Var2) + " mode=" + aVar.c + " code=" + ll3Var.a);
            String str = ll3Var.a;
            Throwable th = ll3Var.b;
            if (th == null || (message = th.getMessage()) == null) {
                message = ll3Var.a;
            }
            Throwable th2 = ll3Var.b;
            Integer numValueOf = Integer.valueOf(1 - aVar.d);
            Integer numValueOf2 = Integer.valueOf(aVar.d);
            Pair pair = new Pair("android_stage", "controller_terminal_failure");
            String lowerCase = aVar.c.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            i2 = size;
            s62.D(gz2Var2, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "callback", null, str, message, th2, numValueOf, numValueOf2, null, null, kotlin.collections.b.g(pair, new Pair("dispatch_mode", lowerCase), new Pair("auto_retry", Boolean.valueOf(d(gz2Var)))), 15378);
        } else {
            i2 = size;
        }
        this.d.remove(gz2Var2.b());
        int i3 = 0;
        for (Object obj : listQ0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw 0;
            }
            try {
                ((oy2) obj).b(gz2Var2, nl3Var);
            } catch (Throwable th3) {
                h(gz2Var2, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "controller_result_callback_exception", th3, i3, i2, null, null);
            }
            gz2Var2 = gz2Var;
            i3 = i4;
        }
    }

    public final boolean d(gz2 gz2Var) {
        String strB = gz2Var.b();
        ConcurrentHashMap concurrentHashMap = this.d;
        Boolean bool = (Boolean) concurrentHashMap.get(strB);
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) concurrentHashMap.get(gz2Var.a);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return true;
    }

    public final Throwable g(String str, gz2 gz2Var, String str2, Throwable th) {
        synchronized (this.f) {
            boolean zRemove = this.e.remove(str);
            zy5.a.f("CMSRN-DownloadController", str2 + " releaseQueuePause owner=" + str + " removed=" + zRemove + " owners=" + this.e.size());
            if (zRemove) {
                if (!this.e.isEmpty()) {
                    return th;
                }
                return i(gz2Var, str2, th);
            }
            if (!this.g || !this.e.isEmpty()) {
                return th;
            }
            return i(gz2Var, str2.concat(" retryPendingResume"), th);
        }
    }

    public final Throwable i(gz2 gz2Var, String str, Throwable th) {
        int i2 = 1;
        try {
            this.g = false;
            k(gz2Var, CampaignEx.JSON_NATIVE_VIDEO_RESUME, "resume_queue", new bz2(this, i2));
            return th;
        } catch (Throwable th2) {
            zy5.a.f("CMSRN-DownloadController", str + " resumeQueue pending error=" + th2);
            this.g = true;
            if (th == null) {
                return th2;
            }
            nd3.a(th, th2);
            return th;
        }
    }

    public final Throwable j(gz2 gz2Var, String str, Throwable th) {
        zy5.a.f("CMSRN-DownloadController", str + " resumeQueueForForegroundTask " + e(gz2Var) + " primary=" + th);
        return g("foreground:".concat(gz2Var.b()), gz2Var, str, th);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void l(gz2 gz2Var, oy2 oy2Var) throws Throwable {
        a aVar;
        boolean zA;
        boolean z;
        boolean z2;
        Throwable th;
        boolean zA2;
        gz2Var.getClass();
        gz2 gz2VarA = gz2.a(gz2Var, this.f1990h.incrementAndGet());
        zy5 zy5Var = zy5.a;
        String strE = e(gz2VarA);
        StringBuilder sb = new StringBuilder("startNow request ");
        sb.append(strE);
        sb.append(" listener=");
        int i2 = 1;
        sb.append(true);
        zy5Var.f("CMSRN-DownloadController", sb.toString());
        synchronized (this.c) {
            try {
                aVar = (a) this.b.get(gz2VarA.b());
                zA = false;
                if (aVar == null) {
                    aVar = new a(gz2VarA, DownloadQueueController$DispatchMode.IMMEDIATE, 10);
                    aVar.b.add(oy2Var);
                    this.b.put(gz2VarA.b(), aVar);
                    z2 = true;
                    z = false;
                } else {
                    aVar.b.add(oy2Var);
                    z = aVar.c == DownloadQueueController$DispatchMode.IMMEDIATE;
                    z2 = false;
                }
                Unit unit = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            zy5Var.f("CMSRN-DownloadController", "startNow attachImmediate " + e(gz2VarA) + " listeners=" + aVar.b.size());
            return;
        }
        if (!z2) {
            gz2 gz2Var2 = aVar.a;
            DownloadQueueController$DispatchMode downloadQueueController$DispatchMode = aVar.c;
            boolean z3 = aVar.e;
            zy5Var.f("CMSRN-DownloadController", "startNow promoteExisting " + e(gz2VarA) + " listeners=" + aVar.b.size());
            try {
                zA = a("foreground:".concat(gz2VarA.b()), gz2VarA, "startNow pauseQueueForPromote");
                synchronized (this.c) {
                    aVar.a = gz2VarA;
                    DownloadQueueController$DispatchMode downloadQueueController$DispatchMode2 = DownloadQueueController$DispatchMode.IMMEDIATE;
                    downloadQueueController$DispatchMode2.getClass();
                    aVar.c = downloadQueueController$DispatchMode2;
                    aVar.e = true;
                }
                k(gz2VarA, "queue", "promote", new az2(this, gz2VarA, i2));
                return;
            } catch (Throwable th3) {
                synchronized (this.c) {
                    aVar.b.remove(oy2Var);
                    gz2Var2.getClass();
                    aVar.a = gz2Var2;
                    downloadQueueController$DispatchMode.getClass();
                    aVar.c = downloadQueueController$DispatchMode;
                    aVar.e = z3;
                    Unit unit2 = Unit.a;
                    if (zA) {
                        j(gz2VarA, "startNow promoteExisting failed", th3);
                    }
                    throw th3;
                }
            }
        }
        try {
            try {
                zA2 = a("foreground:".concat(gz2VarA.b()), gz2VarA, "startNow pauseQueueForImmediate");
                try {
                    zy5Var.f("CMSRN-DownloadController", "startNow runImmediate ".concat(e(gz2VarA)));
                    k(gz2VarA, "start", "start_now", new az2(this, gz2VarA, 2));
                } catch (Throwable th4) {
                    th = th4;
                    synchronized (this.c) {
                        aVar.f = false;
                        this.b.remove(gz2VarA.b(), aVar);
                    }
                    if (zA2) {
                        j(gz2VarA, "startNow runImmediate failed", th);
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                zA2 = false;
                synchronized (this.c) {
                    aVar.f = false;
                    this.b.remove(gz2VarA.b(), aVar);
                    if (zA2) {
                        j(gz2VarA, "startNow runImmediate failed", th);
                    }
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}

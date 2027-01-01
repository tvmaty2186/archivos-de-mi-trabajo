package com.newleaf.app.android.victor.cmsrn.bundle;

import android.os.SystemClock;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.tapjoy.TJAdUnitConstants;
import defpackage.abc;
import defpackage.au0;
import defpackage.bh7;
import defpackage.gz2;
import defpackage.hb;
import defpackage.hz2;
import defpackage.hz4;
import defpackage.iz2;
import defpackage.j2a;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.jx6;
import defpackage.jz2;
import defpackage.jz4;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.ll3;
import defpackage.m55;
import defpackage.mc2;
import defpackage.ml3;
import defpackage.nc2;
import defpackage.nl3;
import defpackage.ow2;
import defpackage.oy2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.rv;
import defpackage.t76;
import defpackage.u44;
import defpackage.u82;
import defpackage.uq1;
import defpackage.vt0;
import defpackage.wt0;
import defpackage.xo;
import defpackage.xt0;
import defpackage.y02;
import defpackage.y44;
import defpackage.yo0;
import defpackage.yt0;
import defpackage.yzb;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static final c a = new c();
    public static final uq1 b;
    public static final ConcurrentHashMap c;
    public static final Object d;
    public static final ConcurrentHashMap e;
    public static final ConcurrentHashMap f;
    public static final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicLong f1917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicLong f1918i;
    public static volatile yo0 j;
    public static volatile u44 k;
    public static volatile xo l;
    public static volatile y44 m;
    public static volatile yo0 n;
    public static volatile xo o;
    public static volatile Function2 p;
    public static volatile yo0 q;
    public static volatile yo0 r;
    public static volatile xo s;

    static {
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        b = abc.b(kotlin.coroutines.f.plus(j2aVarB, u82.b));
        c = new ConcurrentHashMap();
        d = new Object();
        e = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
        g = new Object();
        f1917h = new AtomicLong(0L);
        f1918i = new AtomicLong(0L);
        j = new yo0(5);
        k = new BundleDownloader$downloadStarter$1(null);
        l = new xo(5);
        m = new BundleDownloader$asyncInstaller$1(null);
        n = new yo0(6);
        o = new xo(6);
        p = new BundleDownloader$retryDelayer$1(null);
        q = new yo0(7);
        r = new yo0(8);
        s = new xo(7);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f7 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:47:0x00f1, B:49:0x00f7, B:52:0x0117), top: B:87:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00f7, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final Object a(c cVar, au0 au0Var, gz2 gz2Var, long j2, File file, String str, String str2, long j3, ContinuationImpl continuationImpl) throws Throwable {
        BundleDownloader$handleAsyncSuccess$1 bundleDownloader$handleAsyncSuccess$1;
        boolean z;
        gz2 gz2Var2;
        Throwable th;
        au0 au0Var2;
        au0 au0Var3;
        au0 au0Var4;
        jz4 jz4Var;
        long j4 = j2;
        cVar.getClass();
        if (continuationImpl instanceof BundleDownloader$handleAsyncSuccess$1) {
            bundleDownloader$handleAsyncSuccess$1 = (BundleDownloader$handleAsyncSuccess$1) continuationImpl;
            int i2 = bundleDownloader$handleAsyncSuccess$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleDownloader$handleAsyncSuccess$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bundleDownloader$handleAsyncSuccess$1 = new BundleDownloader$handleAsyncSuccess$1(cVar, continuationImpl);
            }
        } else {
            bundleDownloader$handleAsyncSuccess$1 = new BundleDownloader$handleAsyncSuccess$1(cVar, continuationImpl);
        }
        BundleDownloader$handleAsyncSuccess$1 bundleDownloader$handleAsyncSuccess$2 = bundleDownloader$handleAsyncSuccess$1;
        Object objInvoke = bundleDownloader$handleAsyncSuccess$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleDownloader$handleAsyncSuccess$2.label;
        if (i3 == 0) {
            kotlin.b.b(objInvoke);
            synchronized (g) {
                try {
                    b bVar = (b) f.get(au0Var);
                    if ((bVar != null ? bVar.c : null) == BundleDownloader$OperationOwner.BACKGROUND && bVar.a == j4) {
                        bVar.e = true;
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z) {
                r.invoke("async success ignored stale key=" + au0Var + " taskId=" + gz2Var.b());
                return Unit.a;
            }
            try {
                jz2 jz2VarN = cVar.n(au0Var, file, str);
                if (jz2VarN instanceof iz2) {
                    l(au0Var, jz2VarN, j3, "background");
                    try {
                        y44 y44Var = m;
                        bundleDownloader$handleAsyncSuccess$2.L$0 = au0Var;
                        gz2Var2 = gz2Var;
                        try {
                            bundleDownloader$handleAsyncSuccess$2.L$1 = gz2Var2;
                            bundleDownloader$handleAsyncSuccess$2.L$2 = SpillingKt.nullOutSpilledVariable(file);
                            bundleDownloader$handleAsyncSuccess$2.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            bundleDownloader$handleAsyncSuccess$2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            bundleDownloader$handleAsyncSuccess$2.L$5 = SpillingKt.nullOutSpilledVariable(jz2VarN);
                            bundleDownloader$handleAsyncSuccess$2.J$0 = j4;
                            bundleDownloader$handleAsyncSuccess$2.J$1 = j3;
                            bundleDownloader$handleAsyncSuccess$2.label = 1;
                            objInvoke = y44Var.invoke(au0Var, file, str, str2, bundleDownloader$handleAsyncSuccess$2);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            au0Var3 = au0Var;
                            jz4Var = (jz4) objInvoke;
                            if (jz4Var instanceof hz4) {
                                r.invoke("async install failed " + au0Var3 + " code=" + ((hz4) jz4Var).a);
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th3) {
                            th = th3;
                            au0Var3 = au0Var;
                            au0Var4 = au0Var3;
                            g(cVar, au0Var4, "BUNDLE_EXTRACT_FAILED", "async install exception", th, 16);
                            e.remove(au0Var3, gz2Var2.b());
                            h(au0Var3, j4);
                            return Unit.a;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        gz2Var2 = gz2Var;
                    }
                } else {
                    gz2Var2 = gz2Var;
                    try {
                        if (!(jz2VarN instanceof hz2)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        l(au0Var, jz2VarN, j3, "background");
                        au0Var3 = au0Var;
                    } catch (Throwable th5) {
                        th = th5;
                        th = th;
                        au0Var2 = au0Var;
                        e.remove(au0Var2, gz2Var2.b());
                        h(au0Var2, j4);
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                gz2Var2 = gz2Var;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j5 = bundleDownloader$handleAsyncSuccess$2.J$0;
            gz2 gz2Var3 = (gz2) bundleDownloader$handleAsyncSuccess$2.L$1;
            au0 au0Var5 = (au0) bundleDownloader$handleAsyncSuccess$2.L$0;
            try {
                kotlin.b.b(objInvoke);
                j4 = j5;
                gz2Var2 = gz2Var3;
                au0Var3 = au0Var5;
                try {
                    jz4Var = (jz4) objInvoke;
                    if (jz4Var instanceof hz4) {
                        r.invoke("async install failed " + au0Var3 + " code=" + ((hz4) jz4Var).a);
                    }
                    Unit unit2 = Unit.a;
                } catch (Throwable th7) {
                    th = th7;
                    au0Var4 = au0Var3;
                    try {
                        g(cVar, au0Var4, "BUNDLE_EXTRACT_FAILED", "async install exception", th, 16);
                    } catch (Throwable th8) {
                        au0Var2 = au0Var4;
                        th = th8;
                        e.remove(au0Var2, gz2Var2.b());
                        h(au0Var2, j4);
                        throw th;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                j4 = j5;
                gz2Var2 = gz2Var3;
                au0Var3 = au0Var5;
                au0Var4 = au0Var3;
                g(cVar, au0Var4, "BUNDLE_EXTRACT_FAILED", "async install exception", th, 16);
                e.remove(au0Var3, gz2Var2.b());
                h(au0Var3, j4);
                return Unit.a;
            }
        }
        e.remove(au0Var3, gz2Var2.b());
        h(au0Var3, j4);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x027f A[Catch: all -> 0x033b, TRY_LEAVE, TryCatch #11 {all -> 0x033b, blocks: (B:100:0x027b, B:102:0x027f, B:124:0x02e6, B:129:0x02f2, B:136:0x033e, B:152:0x0394, B:153:0x0399), top: B:225:0x027b }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c0 A[PHI: r0 r1 r18
      0x02c0: PHI (r0v90 java.lang.Throwable) = (r0v86 java.lang.Throwable), (r0v107 java.lang.Throwable) binds: [B:114:0x02be, B:146:0x0388] A[DONT_GENERATE, DONT_INLINE]
      0x02c0: PHI (r1v25 hz2) = (r1v24 hz2), (r1v33 hz2) binds: [B:114:0x02be, B:146:0x0388] A[DONT_GENERATE, DONT_INLINE]
      0x02c0: PHI (r18v17 com.newleaf.app.android.victor.cmsrn.bundle.c) = (r18v14 com.newleaf.app.android.victor.cmsrn.bundle.c), (r18v19 com.newleaf.app.android.victor.cmsrn.bundle.c) binds: [B:114:0x02be, B:146:0x0388] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:132:0x0328  */
    /* JADX WARN: Code duplicated, block: B:152:0x0394 A[Catch: all -> 0x033b, TRY_ENTER, TryCatch #11 {all -> 0x033b, blocks: (B:100:0x027b, B:102:0x027f, B:124:0x02e6, B:129:0x02f2, B:136:0x033e, B:152:0x0394, B:153:0x0399), top: B:225:0x027b }] */
    /* JADX WARN: Code duplicated, block: B:211:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x028e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x020e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0230  */
    /* JADX WARN: Code duplicated, block: B:88:0x024f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:99:0x027a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0328 -> B:133:0x0333). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(com.newleaf.app.android.victor.cmsrn.bundle.c r19, defpackage.au0 r20, java.lang.String r21, java.lang.String r22, defpackage.ya r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 1115
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.bundle.c.b(com.newleaf.app.android.victor.cmsrn.bundle.c, au0, java.lang.String, java.lang.String, ya, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static wt0 c(au0 au0Var, vt0 vt0Var, String str) {
        wt0 wt0Var;
        synchronized (g) {
            long jIncrementAndGet = f1918i.incrementAndGet();
            ConcurrentHashMap concurrentHashMap = f;
            b bVar = (b) concurrentHashMap.get(au0Var);
            if (bVar == null) {
                concurrentHashMap.put(au0Var, new b(jIncrementAndGet, vt0Var, BundleDownloader$OperationOwner.FOREGROUND, str));
                return new wt0(jIncrementAndGet, vt0Var, str, null);
            }
            BundleDownloader$OperationOwner bundleDownloader$OperationOwner = bVar.c;
            BundleDownloader$OperationOwner bundleDownloader$OperationOwner2 = BundleDownloader$OperationOwner.FOREGROUND;
            if (bundleDownloader$OperationOwner != bundleDownloader$OperationOwner2 && !bVar.e) {
                e.remove(au0Var, bVar.d);
                if (bVar.b.equals(vt0Var)) {
                    concurrentHashMap.put(au0Var, new b(jIncrementAndGet, vt0Var, bundleDownloader$OperationOwner2, str));
                    wt0Var = new wt0(jIncrementAndGet, vt0Var, str, null);
                } else {
                    concurrentHashMap.put(au0Var, new b(jIncrementAndGet, vt0Var, bundleDownloader$OperationOwner2, str));
                    wt0Var = new wt0(jIncrementAndGet, vt0Var, str, bVar);
                }
                return wt0Var;
            }
            return null;
        }
    }

    public static hz2 f(au0 au0Var, String str, String str2, Throwable th, int i2) {
        au0Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)));
        String message = th != null ? th.getMessage() : null;
        if (message != null) {
            str2 = js1.i(str2, ": ", message);
        }
        linkedHashMap.put("cause", str2);
        if (th != null) {
            linkedHashMap.put("errorType", th.getClass().getName());
        }
        s.invoke(str, linkedHashMap);
        return new hz2(str, th, i2);
    }

    public static /* synthetic */ hz2 g(c cVar, au0 au0Var, String str, String str2, Throwable th, int i2) {
        if ((i2 & 8) != 0) {
            th = null;
        }
        cVar.getClass();
        return f(au0Var, str, str2, th, 0);
    }

    public static void h(au0 au0Var, long j2) {
        synchronized (g) {
            try {
                ConcurrentHashMap concurrentHashMap = f;
                b bVar = (b) concurrentHashMap.get(au0Var);
                if ((bVar != null ? bVar.c : null) == BundleDownloader$OperationOwner.BACKGROUND && bVar.a == j2) {
                    concurrentHashMap.remove(au0Var, bVar);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(au0 au0Var, wt0 wt0Var) {
        synchronized (g) {
            try {
                ConcurrentHashMap concurrentHashMap = f;
                b bVar = (b) concurrentHashMap.get(au0Var);
                if ((bVar != null ? bVar.c : null) == BundleDownloader$OperationOwner.FOREGROUND && bVar.a == wt0Var.a && bVar.b.equals(wt0Var.b)) {
                    concurrentHashMap.remove(au0Var, bVar);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void j(au0 au0Var, yt0 yt0Var) {
        synchronized (d) {
            try {
                yt0Var.getClass();
                int iDecrementAndGet = yt0Var.a.c.decrementAndGet();
                if (((kotlinx.coroutines.d) yt0Var.a.a()).g0() || iDecrementAndGet <= 0) {
                    c.remove(au0Var, yt0Var.a);
                }
                if (iDecrementAndGet <= 0 && !((kotlinx.coroutines.d) yt0Var.a.a()).g0()) {
                    ((kotlinx.coroutines.d) yt0Var.a.a()).h(null);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void k(au0 au0Var, String str) {
        au0Var.getClass();
        yzb.F("rn_bundle_download_count", kotlin.collections.b.k(kotlin.collections.b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)), t76.c(new Pair("scene", str))));
    }

    public static void l(au0 au0Var, jz2 jz2Var, long j2, String str) {
        Object objH;
        au0Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)));
        linkedHashMap.put("scene", str);
        linkedHashMap.put("cost", Long.valueOf(j2));
        if (jz2Var instanceof iz2) {
            linkedHashMap.put("success", 1);
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(Long.valueOf(((iz2) jz2Var).a.length()));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = 0L;
            }
            linkedHashMap.put(TJAdUnitConstants.String.SIZE, objH);
            linkedHashMap.put("retry", Integer.valueOf(((iz2) jz2Var).b));
        } else {
            if (!(jz2Var instanceof hz2)) {
                l2c.g();
                return;
            }
            linkedHashMap.put("success", 0);
            hz2 hz2Var = (hz2) jz2Var;
            linkedHashMap.put(ErrorResponseData.JSON_ERROR_CODE, hz2Var.a);
            linkedHashMap.put("retry", Integer.valueOf(hz2Var.c));
        }
        yzb.F("rn_bundle_download", linkedHashMap);
    }

    public static void m(au0 au0Var, wt0 wt0Var) {
        b bVar = wt0Var.d;
        if (bVar == null) {
            return;
        }
        synchronized (g) {
            try {
                ConcurrentHashMap concurrentHashMap = f;
                b bVar2 = (b) concurrentHashMap.get(au0Var);
                if ((bVar2 != null ? bVar2.c : null) == BundleDownloader$OperationOwner.FOREGROUND && bVar2.a == wt0Var.a) {
                    concurrentHashMap.put(au0Var, bVar);
                    e.put(au0Var, bVar.d);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(au0 au0Var, String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        BundleDownloader$download$1 bundleDownloader$download$1;
        yt0 yt0Var;
        yt0 yt0Var2;
        yt0 yt0Var3;
        if (continuationImpl instanceof BundleDownloader$download$1) {
            bundleDownloader$download$1 = (BundleDownloader$download$1) continuationImpl;
            int i2 = bundleDownloader$download$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleDownloader$download$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bundleDownloader$download$1 = new BundleDownloader$download$1(this, continuationImpl);
            }
        } else {
            bundleDownloader$download$1 = new BundleDownloader$download$1(this, continuationImpl);
        }
        Object objM = bundleDownloader$download$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleDownloader$download$1.label;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yt0Var3 = (yt0) bundleDownloader$download$1.L$4;
            au0Var = (au0) bundleDownloader$download$1.L$0;
            try {
                kotlin.b.b(objM);
                j(au0Var, yt0Var3);
                return objM;
            } catch (Throwable th) {
                th = th;
                j(au0Var, yt0Var3);
                throw th;
            }
        }
        kotlin.b.b(objM);
        if (!au0Var.a()) {
            return g(this, au0Var, "BUNDLE_DOWNLOAD_FAILED", "invalid bundle identity", null, 24);
        }
        String strL = jx6.L(str);
        if (strL != null) {
            return g(a, au0Var, "BUNDLE_DOWNLOAD_FAILED", strL, null, 24);
        }
        vt0 vt0Var = new vt0(str, str2);
        synchronized (d) {
            ConcurrentHashMap concurrentHashMap = c;
            xt0 xt0Var = (xt0) concurrentHashMap.get(au0Var);
            if (xt0Var == null || ((kotlinx.coroutines.d) xt0Var.a()).g0() || ((kotlinx.coroutines.d) xt0Var.a()).isCancelled()) {
                if (xt0Var != null) {
                    concurrentHashMap.remove(au0Var, xt0Var);
                }
                xt0 xt0Var2 = new xt0(vt0Var);
                xt0Var2.c.set(1);
                xt0Var2.b = ki1.g(b, null, null, new BundleDownloader$acquireInFlight$1$3(au0Var, str, str2, xt0Var2, null), 3);
                ((kotlinx.coroutines.d) xt0Var2.a()).r(new hb(13, au0Var, xt0Var2));
                concurrentHashMap.put(au0Var, xt0Var2);
                yt0Var = new yt0(xt0Var2);
            } else if (xt0Var.a.equals(vt0Var)) {
                xt0Var.c.incrementAndGet();
                yt0Var = new yt0(xt0Var);
            } else {
                yt0Var2 = null;
            }
            yt0Var2 = yt0Var;
        }
        if (yt0Var2 == null) {
            return g(this, au0Var, "BUNDLE_DOWNLOAD_FAILED", "conflicting foreground download", null, 24);
        }
        try {
            mc2 mc2VarA = yt0Var2.a.a();
            bundleDownloader$download$1.L$0 = au0Var;
            bundleDownloader$download$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            bundleDownloader$download$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            bundleDownloader$download$1.L$3 = SpillingKt.nullOutSpilledVariable(null);
            bundleDownloader$download$1.L$4 = yt0Var2;
            bundleDownloader$download$1.label = 1;
            try {
                objM = ((nc2) mc2VarA).m(bundleDownloader$download$1);
                if (objM == coroutine_suspended) {
                    return coroutine_suspended;
                }
                yt0Var3 = yt0Var2;
                j(au0Var, yt0Var3);
                return objM;
            } catch (Throwable th2) {
                th = th2;
                yt0Var3 = yt0Var2;
                j(au0Var, yt0Var3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void e(final au0 au0Var, String str, final String str2, final String str3) {
        Long lValueOf;
        final Long l2;
        final gz2 gz2Var;
        str.getClass();
        if (!au0Var.a()) {
            g(this, au0Var, "BUNDLE_DOWNLOAD_FAILED", "invalid bundle identity", null, 24);
            return;
        }
        String strL = jx6.L(str);
        if (strL != null) {
            g(a, au0Var, "BUNDLE_DOWNLOAD_FAILED", strL, null, 24);
            return;
        }
        if (!((Boolean) j.invoke(str)).booleanValue()) {
            g(this, au0Var, "BUNDLE_NO_SPACE", "no space", null, 24);
            return;
        }
        gz2 gz2Var2 = new gz2(str, (File) n.invoke(au0Var), "bundle.tmp", 0, au0Var);
        vt0 vt0Var = new vt0(str, str2);
        String strB = gz2Var2.b();
        synchronized (g) {
            ConcurrentHashMap concurrentHashMap = f;
            if (concurrentHashMap.containsKey(au0Var)) {
                lValueOf = null;
            } else {
                long jIncrementAndGet = f1918i.incrementAndGet();
                concurrentHashMap.put(au0Var, new b(jIncrementAndGet, vt0Var, BundleDownloader$OperationOwner.BACKGROUND, strB));
                lValueOf = Long.valueOf(jIncrementAndGet);
            }
        }
        if (lValueOf == null) {
            r.invoke("enqueueAsync skipped active operation key=" + au0Var + " taskId=" + gz2Var2.b());
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            String str4 = (String) e.putIfAbsent(au0Var, gz2Var2.b());
            if (str4 != null) {
                try {
                    h(au0Var, lValueOf.longValue());
                    r.invoke("enqueueAsync skipped duplicate key=" + au0Var + " taskId=" + str4);
                    return;
                } catch (Throwable th) {
                    th = th;
                    l2 = lValueOf;
                    gz2Var = gz2Var2;
                }
            } else {
                l2 = lValueOf;
                gz2Var = gz2Var2;
                try {
                    l.invoke(gz2Var, new oy2() { // from class: com.newleaf.app.android.victor.cmsrn.bundle.a
                        @Override // defpackage.oy2
                        public final void b(gz2 gz2Var3, nl3 nl3Var) throws Throwable {
                            boolean z;
                            au0 au0Var2 = au0Var;
                            gz2 gz2Var4 = gz2Var;
                            Long l3 = l2;
                            String str5 = str2;
                            String str6 = str3;
                            long j2 = jElapsedRealtime;
                            gz2Var3.getClass();
                            c cVar = c.a;
                            long jLongValue = l3.longValue();
                            synchronized (c.g) {
                                try {
                                    b bVar = (b) c.f.get(au0Var2);
                                    z = (bVar != null ? bVar.c : null) == BundleDownloader$OperationOwner.BACKGROUND && bVar.a == jLongValue;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (!z) {
                                c.r.invoke("async result ignored stale key=" + au0Var2 + " taskId=" + gz2Var4.b());
                                return;
                            }
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
                            if (nl3Var instanceof ml3) {
                                ki1.C(c.b, null, null, new BundleDownloader$handleAsyncResult$1(au0Var2, gz2Var4, jLongValue, nl3Var, str5, str6, jElapsedRealtime2, null), 3);
                                return;
                            }
                            if (!(nl3Var instanceof ll3)) {
                                l2c.g();
                                return;
                            }
                            c.e.remove(au0Var2, gz2Var4.b());
                            c.h(au0Var2, jLongValue);
                            ll3 ll3Var = (ll3) nl3Var;
                            if (Intrinsics.b(ll3Var.a, "NO_SPACE")) {
                                c.l(au0Var2, new hz2("BUNDLE_NO_SPACE", ll3Var.b, 0), jElapsedRealtime2, "background");
                                c.g(cVar, au0Var2, "BUNDLE_NO_SPACE", "file downloader no space", ll3Var.b, 16);
                            } else {
                                if (Intrinsics.b(ll3Var.a, "CANCELED")) {
                                    return;
                                }
                                c.l(au0Var2, new hz2("BUNDLE_DOWNLOAD_FAILED", ll3Var.b, 0), jElapsedRealtime2, "background");
                                c.g(cVar, au0Var2, "BUNDLE_DOWNLOAD_FAILED", jl5.h("async download failed: ", ll3Var.a), ll3Var.b, 16);
                            }
                        }
                    });
                    k(au0Var, "background");
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            l2 = lValueOf;
            gz2Var = gz2Var2;
        }
        Throwable th4 = th;
        e.remove(au0Var, gz2Var.b());
        h(au0Var, l2.longValue());
        g(this, au0Var, "BUNDLE_DOWNLOAD_FAILED", "async enqueue failed", th4, 16);
    }

    public final jz2 n(au0 au0Var, File file, String str) throws Throwable {
        if (str != null) {
            file.getClass();
            String strZ = bh7.z(file);
            if (strZ == null || !strZ.equalsIgnoreCase(str)) {
                file.delete();
                return g(this, au0Var, "BUNDLE_MD5_MISMATCH", "zip md5 mismatch", null, 24);
            }
        }
        r.invoke("download success " + au0Var + " <- " + file.getAbsolutePath());
        return new iz2(file, 0);
    }
}

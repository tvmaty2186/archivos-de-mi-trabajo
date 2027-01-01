package com.moloco.sdk.acm;

import defpackage.abc;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import defpackage.uq1;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static com.moloco.sdk.acm.eventprocessing.b b;
    public static com.moloco.sdk.acm.services.b c;
    public static k d;
    public static j e;
    public static final uq1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReference f1617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CopyOnWriteArrayList f1618i;
    public static final CopyOnWriteArrayList j;
    public static com.moloco.sdk.acm.eventprocessing.d k;
    public static final a a = new a();
    public static final kotlinx.coroutines.sync.a f = rv.a();

    static {
        pa2 pa2Var = ow2.a;
        g = abc.b(u82.b.plus(rv.b()));
        f1617h = new AtomicReference(f.UNINITIALIZED);
        f1618i = new CopyOnWriteArrayList();
        j = new CopyOnWriteArrayList();
    }

    public static void a(d dVar) {
        dVar.getClass();
        if (f1617h.get() == f.INITIALIZED) {
            ki1.C(g, null, null, new AndroidClientMetrics$c(dVar, null), 3);
        } else {
            j.add(dVar);
            Lazy lazy = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.b("AndroidClientMetrics", "Moloco Client Metrics not initialized");
        }
    }

    public static void b(i iVar) {
        iVar.getClass();
        if (iVar.b == 0) {
            iVar.b = System.currentTimeMillis() - ((AtomicLong) iVar.a.a).get();
        }
        if (f1617h.get() == f.INITIALIZED) {
            ki1.C(g, null, null, new AndroidClientMetrics$d(iVar, null), 3);
        } else {
            f1618i.add(iVar);
            Lazy lazy = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.b("AndroidClientMetrics", "Moloco Client Metrics not initialized");
        }
    }

    public static Object d(j jVar, ContinuationImpl continuationImpl) {
        String str = jVar.a;
        if (str != null) {
            k kVar = d;
            if (kVar == null) {
                Intrinsics.h("opsConfig");
                throw null;
            }
            kVar.b = str;
        }
        Long l = jVar.b;
        if (l != null) {
            long jLongValue = l.longValue();
            k kVar2 = d;
            if (kVar2 == null) {
                Intrinsics.h("opsConfig");
                throw null;
            }
            kVar2.c = jLongValue;
        }
        com.moloco.sdk.acm.eventprocessing.d dVar = k;
        if (dVar != null) {
            Object objA = dVar.a(continuationImpl);
            return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
        }
        Intrinsics.h("requestScheduler");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (r6.a(r0) == r8) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        if (d(r7, r0) == r8) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(com.moloco.sdk.acm.j r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.moloco.sdk.acm.AndroidClientMetrics$e
            if (r0 == 0) goto L13
            r0 = r8
            com.moloco.sdk.acm.AndroidClientMetrics$e r0 = (com.moloco.sdk.acm.AndroidClientMetrics$e) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            com.moloco.sdk.acm.AndroidClientMetrics$e r0 = new com.moloco.sdk.acm.AndroidClientMetrics$e
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.c
            java.lang.Object r8 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L41
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2d
            kotlin.b.b(r6)
            goto L85
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r4
        L33:
            java.lang.Object r7 = r0.b
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r0.a
            com.moloco.sdk.acm.j r8 = (com.moloco.sdk.acm.j) r8
            kotlin.b.b(r6)
            r6 = r7
            r7 = r8
            goto L68
        L41:
            kotlin.b.b(r6)
            java.util.concurrent.atomic.AtomicReference r6 = com.moloco.sdk.acm.a.f1617h
            java.lang.Object r6 = r6.get()
            com.moloco.sdk.acm.f r1 = com.moloco.sdk.acm.f.INITIALIZED
            java.lang.String r5 = "AndroidClientMetrics"
            if (r6 == r1) goto L75
            kotlin.Lazy r6 = com.moloco.sdk.acm.services.c.a
            java.lang.String r6 = "ACM updateConfig called when the SDK was not initialized. Initialize the SDK first."
            r1 = 12
            com.moloco.sdk.acm.services.c.g(r1, r5, r6)
            r0.a = r7
            kotlinx.coroutines.sync.a r6 = com.moloco.sdk.acm.a.f
            r0.b = r6
            r0.e = r3
            java.lang.Object r0 = r6.a(r0)
            if (r0 != r8) goto L68
            goto L84
        L68:
            com.moloco.sdk.acm.a.e = r7     // Catch: java.lang.Throwable -> L70
            kotlin.Unit r7 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L70
            r6.b(r4)
            return r7
        L70:
            r7 = move-exception
            r6.b(r4)
            throw r7
        L75:
            kotlin.Lazy r6 = com.moloco.sdk.acm.services.c.a
            java.lang.String r6 = "ACM update called. ACM initialized already, proceeding with update"
            com.moloco.sdk.acm.services.c.h(r5, r6)
            r0.e = r2
            java.lang.Object r6 = d(r7, r0)
            if (r6 != r8) goto L85
        L84:
            return r8
        L85:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.a.c(com.moloco.sdk.acm.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

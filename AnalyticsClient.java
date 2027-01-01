package com.vungle.ads.internal;

import android.os.Build;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.be;
import defpackage.sj;
import defpackage.tj;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\u0007"}, d2 = {"Lcom/vungle/ads/internal/AnalyticsClient;", "", "", "report", "<init>", "()V", "com/vungle/ads/internal/w", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class AnalyticsClient {
    public static VungleApiClient e;
    public static com.vungle.ads.internal.executor.j f;
    public static boolean g;

    @NotNull
    public static final AnalyticsClient INSTANCE = new AnalyticsClient();
    public static final LinkedBlockingQueue a = new LinkedBlockingQueue();
    public static final LinkedBlockingQueue b = new LinkedBlockingQueue();
    public static final LinkedBlockingQueue c = new LinkedBlockingQueue();
    public static final LinkedBlockingQueue d = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f2503h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f2504i = true;
    public static final AtomicBoolean j = new AtomicBoolean(false);

    private AnalyticsClient() {
    }

    public static Sdk.SDKError.Builder a(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.s sVar) {
        String strL;
        String strG;
        String strH;
        String strC;
        String strM;
        String strD;
        String string;
        String strI;
        Long lA;
        Boolean boolB;
        Boolean boolF;
        Boolean boolK;
        String strE;
        h hVarD;
        Sdk.SDKError.Builder builderNewBuilder = Sdk.SDKError.newBuilder();
        String str2 = Build.MANUFACTURER;
        Sdk.SDKError.Builder at = builderNewBuilder.setOs("Amazon".equals(str2) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(str2).setModel(Build.MODEL).setReason(reason).setMessage(str).setAt(System.currentTimeMillis());
        String str3 = "";
        if (sVar == null || (strL = sVar.l()) == null) {
            strL = "";
        }
        Sdk.SDKError.Builder placementReferenceId = at.setPlacementReferenceId(strL);
        if (sVar == null || (strG = sVar.g()) == null) {
            strG = "";
        }
        Sdk.SDKError.Builder creativeId = placementReferenceId.setCreativeId(strG);
        if (sVar == null || (strH = sVar.h()) == null) {
            strH = "";
        }
        Sdk.SDKError.Builder eventId = creativeId.setEventId(strH);
        if (sVar == null || (strC = sVar.c()) == null) {
            strC = "";
        }
        Sdk.SDKError.Builder adSource = eventId.setAdSource(strC);
        if (sVar == null || (strM = sVar.m()) == null) {
            strM = "";
        }
        Sdk.SDKError.Builder vmVersion = adSource.setVmVersion(strM);
        if (sVar == null || (strD = sVar.j()) == null) {
            strD = com.vungle.ads.internal.network.f0.d();
        }
        Sdk.SDKError.Builder mediationName = vmVersion.setMediationName(strD);
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        Sdk.SDKError.Builder appState = mediationName.setAppState(com.vungle.ads.internal.util.a.a() ? 0L : 2L);
        if (sVar == null || (hVarD = sVar.d()) == null || (string = hVarD.toString()) == null) {
            string = "";
        }
        Sdk.SDKError.Builder adState = appState.setAdState(string);
        if (sVar == null || (strI = sVar.i()) == null) {
            strI = "";
        }
        Sdk.SDKError.Builder experiments = adState.setExperiments(strI);
        if (sVar != null && (strE = sVar.e()) != null) {
            str3 = strE;
        }
        Sdk.SDKError.Builder adapterAdFormat = experiments.setAdapterAdFormat(str3);
        if (sVar != null && (boolK = sVar.k()) != null) {
            adapterAdFormat.setIsPartialDownloadEnabled(boolK.booleanValue());
        }
        if (sVar != null && (boolF = sVar.f()) != null) {
            adapterAdFormat.setIsAdoEnabled(boolF.booleanValue());
        }
        if (sVar != null && (boolB = sVar.b()) != null) {
            adapterAdFormat.setIsAdPodding(boolB.booleanValue());
        }
        if (sVar != null && (lA = sVar.a()) != null) {
            adapterAdFormat.setAdLoadType(lA.longValue());
        }
        adapterAdFormat.getClass();
        return adapterAdFormat;
    }

    public static final void b(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str) {
        sDKMetricType.getClass();
        AnalyticsClient analyticsClient = INSTANCE;
        synchronized (analyticsClient) {
            if (g) {
                try {
                    Sdk.SDKMetric.Builder builderA = a(sDKMetricType, j2, sVar, str);
                    LinkedBlockingQueue linkedBlockingQueue = b;
                    linkedBlockingQueue.put(builderA);
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", new a0(sDKMetricType, j2, sVar, builderA));
                    if (linkedBlockingQueue.size() >= 20) {
                        analyticsClient.report();
                    }
                } catch (Exception e2) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logMetrics", e2);
                }
            }
        }
    }

    private final synchronized void report() {
        VungleApiClient vungleApiClient;
        VungleApiClient vungleApiClient2;
        try {
            if (f2503h != 1) {
                LinkedBlockingQueue linkedBlockingQueue = a;
                if (linkedBlockingQueue.size() > 0) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending ");
                    sbA.append(linkedBlockingQueue.size());
                    sbA.append(" errors");
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", sbA.toString());
                    LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                    linkedBlockingQueue.drainTo(linkedBlockingQueue2);
                    if (!linkedBlockingQueue2.isEmpty() && (vungleApiClient2 = e) != null) {
                        vungleApiClient2.a(linkedBlockingQueue2, new x(linkedBlockingQueue2));
                    }
                }
            }
            if (g) {
                LinkedBlockingQueue linkedBlockingQueue3 = b;
                if (linkedBlockingQueue3.size() > 0) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Sending ");
                    sbA2.append(linkedBlockingQueue3.size());
                    sbA2.append(" metrics");
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", sbA2.toString());
                    LinkedBlockingQueue linkedBlockingQueue4 = new LinkedBlockingQueue();
                    linkedBlockingQueue3.drainTo(linkedBlockingQueue4);
                    if (!linkedBlockingQueue4.isEmpty() && (vungleApiClient = e) != null) {
                        vungleApiClient.a(linkedBlockingQueue4, new y(linkedBlockingQueue4));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str) {
        Sdk.SDKMetric.SDKMetricType sDKMetricType2;
        long j3;
        com.vungle.ads.internal.util.s sVar2;
        String str2;
        sDKMetricType.getClass();
        try {
            com.vungle.ads.internal.executor.j jVar = f;
            if (jVar == null) {
                d.put(a(sDKMetricType, j2, sVar, str));
                return;
            }
            sDKMetricType2 = sDKMetricType;
            j3 = j2;
            sVar2 = sVar;
            str2 = str;
            try {
                jVar.execute(new sj(sDKMetricType2, j3, sVar2, str2));
            } catch (Exception e2) {
                e = e2;
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logMetric " + sDKMetricType2 + ", " + j3 + ", " + sVar2 + ", " + str2, e);
            }
        } catch (Exception e3) {
            e = e3;
            sDKMetricType2 = sDKMetricType;
            j3 = j2;
            sVar2 = sVar;
            str2 = str;
        }
    }

    public static final void b(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.s sVar) {
        reason.getClass();
        str.getClass();
        AnalyticsClient analyticsClient = INSTANCE;
        synchronized (analyticsClient) {
            try {
                if (f2503h != 1) {
                    try {
                        Sdk.SDKError.Builder builderA = a(reason, str, sVar);
                        LinkedBlockingQueue linkedBlockingQueue = a;
                        linkedBlockingQueue.put(builderA);
                        boolean z = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.a("AnalyticsClient", new z(reason, str, builderA));
                        if (linkedBlockingQueue.size() >= 20) {
                            analyticsClient.report();
                        }
                    } catch (Exception e2) {
                        boolean z2 = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logError", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void c(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.s sVar) {
        try {
            reason.getClass();
            str.getClass();
            try {
                com.vungle.ads.internal.executor.j jVar = f;
                if (jVar == null) {
                    c.put(a(reason, str, sVar));
                } else {
                    jVar.execute(new be(reason, 3, str, sVar));
                }
            } catch (Exception e2) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logError " + reason + ", " + str + ", " + sVar, e2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.j jVar, int i2, boolean z) {
        try {
            vungleApiClient.getClass();
            jVar.getClass();
            f2503h = t.a(i2);
            g = z;
            if (i2 == u.a(3)) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.u.a = true;
            } else if (i2 == u.a(2) || i2 == u.a(1)) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.u.a = false;
            }
            e = vungleApiClient;
            if (j.getAndSet(true)) {
                boolean z4 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "AnalyticsClient already initialized");
                return;
            }
            f = jVar;
            try {
                LinkedBlockingQueue linkedBlockingQueue = c;
                if (!linkedBlockingQueue.isEmpty()) {
                    linkedBlockingQueue.drainTo(a);
                }
            } catch (Exception e2) {
                boolean z5 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Failed to add pendingErrors to errors queue.", e2);
            }
            try {
                LinkedBlockingQueue linkedBlockingQueue2 = d;
                if (!linkedBlockingQueue2.isEmpty()) {
                    linkedBlockingQueue2.drainTo(b);
                }
            } catch (Exception e3) {
                boolean z6 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Failed to add pendingMetrics to metrics queue.", e3);
            }
            if (f2504i) {
                Executors.newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new tj(jVar, 0), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void a(com.vungle.ads.internal.executor.j jVar) {
        jVar.getClass();
        jVar.execute(new defpackage.s(6));
    }

    public static final void a() {
        INSTANCE.report();
    }

    public static void a(AnalyticsClient analyticsClient, q1 q1Var, com.vungle.ads.internal.util.s sVar) throws Throwable {
        analyticsClient.a(q1Var, sVar, q1Var.b);
    }

    public static /* synthetic */ void a(AnalyticsClient analyticsClient, Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        analyticsClient.c(sDKMetricType, j2, (i2 & 4) != 0 ? null : sVar, (i2 & 8) != 0 ? null : str);
    }

    public static Sdk.SDKMetric.Builder a(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str) {
        String strL;
        String strG;
        String strH;
        String strD;
        String strC;
        String strM;
        String string;
        String strI;
        Long lA;
        Boolean boolB;
        Boolean boolF;
        Boolean boolK;
        String strE;
        h hVarD;
        Sdk.SDKMetric.Builder value = Sdk.SDKMetric.newBuilder().setType(sDKMetricType).setValue(j2);
        String str2 = Build.MANUFACTURER;
        Sdk.SDKMetric.Builder osVersion = value.setMake(str2).setModel(Build.MODEL).setOs("Amazon".equals(str2) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String str3 = "";
        if (sVar == null || (strL = sVar.l()) == null) {
            strL = "";
        }
        Sdk.SDKMetric.Builder placementReferenceId = osVersion.setPlacementReferenceId(strL);
        if (sVar == null || (strG = sVar.g()) == null) {
            strG = "";
        }
        Sdk.SDKMetric.Builder creativeId = placementReferenceId.setCreativeId(strG);
        if (sVar == null || (strH = sVar.h()) == null) {
            strH = "";
        }
        Sdk.SDKMetric.Builder eventId = creativeId.setEventId(strH);
        if (str == null) {
            str = "";
        }
        Sdk.SDKMetric.Builder meta = eventId.setMeta(str);
        if (sVar == null || (strD = sVar.j()) == null) {
            strD = com.vungle.ads.internal.network.f0.d();
        }
        Sdk.SDKMetric.Builder mediationName = meta.setMediationName(strD);
        if (sVar == null || (strC = sVar.c()) == null) {
            strC = "";
        }
        Sdk.SDKMetric.Builder adSource = mediationName.setAdSource(strC);
        if (sVar == null || (strM = sVar.m()) == null) {
            strM = "";
        }
        Sdk.SDKMetric.Builder vmVersion = adSource.setVmVersion(strM);
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        Sdk.SDKMetric.Builder appState = vmVersion.setAppState(com.vungle.ads.internal.util.a.a() ? 0L : 2L);
        if (sVar == null || (hVarD = sVar.d()) == null || (string = hVarD.toString()) == null) {
            string = "";
        }
        Sdk.SDKMetric.Builder adState = appState.setAdState(string);
        if (sVar == null || (strI = sVar.i()) == null) {
            strI = "";
        }
        Sdk.SDKMetric.Builder experiments = adState.setExperiments(strI);
        if (sVar != null && (strE = sVar.e()) != null) {
            str3 = strE;
        }
        Sdk.SDKMetric.Builder adapterAdFormat = experiments.setAdapterAdFormat(str3);
        if (sVar != null && (boolK = sVar.k()) != null) {
            adapterAdFormat.setIsPartialDownloadEnabled(boolK.booleanValue());
        }
        if (sVar != null && (boolF = sVar.f()) != null) {
            adapterAdFormat.setIsAdoEnabled(boolF.booleanValue());
        }
        if (sVar != null && (boolB = sVar.b()) != null) {
            adapterAdFormat.setIsAdPodding(boolB.booleanValue());
        }
        if (sVar != null && (lA = sVar.a()) != null) {
            adapterAdFormat.setAdLoadType(lA.longValue());
        }
        adapterAdFormat.getClass();
        return adapterAdFormat;
    }

    public static void a(AnalyticsClient analyticsClient, k2 k2Var, com.vungle.ads.internal.util.s sVar, int i2) throws Throwable {
        AnalyticsClient analyticsClient2;
        com.vungle.ads.internal.util.s sVar2 = (i2 & 2) != 0 ? null : sVar;
        String strA = (i2 & 4) != 0 ? k2Var.a() : null;
        synchronized (analyticsClient) {
            try {
                k2Var.getClass();
                analyticsClient2 = analyticsClient;
                try {
                    analyticsClient2.c(k2Var.b(), k2Var.c(), sVar2, strA);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                analyticsClient2 = analyticsClient;
            }
        }
    }

    public final synchronized void a(k2 k2Var, com.vungle.ads.internal.util.s sVar, String str) throws Throwable {
        try {
            try {
                k2Var.getClass();
                c(k2Var.b(), k2Var.c(), sVar, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public static void a(AnalyticsClient analyticsClient, p1 p1Var, com.vungle.ads.internal.util.s sVar) throws Throwable {
        AnalyticsClient analyticsClient2;
        String strA = p1Var.a();
        synchronized (analyticsClient) {
            try {
                if (p1Var.d()) {
                    analyticsClient2 = analyticsClient;
                } else {
                    try {
                        synchronized (analyticsClient) {
                            try {
                                analyticsClient2 = analyticsClient;
                                try {
                                    analyticsClient2.c(p1Var.b(), p1Var.c(), sVar, strA);
                                    p1Var.e();
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                analyticsClient2 = analyticsClient;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                return;
            } catch (Throwable th5) {
                th = th5;
            }
        }
        throw th;
    }

    public static void a(AnalyticsClient analyticsClient, l2 l2Var, com.vungle.ads.internal.util.s sVar, int i2) throws Throwable {
        AnalyticsClient analyticsClient2;
        com.vungle.ads.internal.util.s sVar2 = (i2 & 2) != 0 ? null : sVar;
        String strA = (i2 & 4) != 0 ? l2Var.a() : null;
        synchronized (analyticsClient) {
            try {
                l2Var.getClass();
                analyticsClient2 = analyticsClient;
                try {
                    analyticsClient2.c(l2Var.b(), l2Var.c(), sVar2, strA);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                analyticsClient2 = analyticsClient;
            }
        }
    }

    public final synchronized void a(l2 l2Var, com.vungle.ads.internal.util.s sVar, String str) throws Throwable {
        try {
            try {
                l2Var.getClass();
                c(l2Var.b(), l2Var.c(), sVar, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void a(q1 q1Var, com.vungle.ads.internal.util.s sVar, String str) throws Throwable {
        AnalyticsClient analyticsClient;
        try {
            try {
                q1Var.getClass();
                if (q1Var.f()) {
                    analyticsClient = this;
                } else {
                    synchronized (this) {
                        try {
                            analyticsClient = this;
                            try {
                                analyticsClient.c(q1Var.b(), q1Var.c(), sVar, str);
                                q1Var.g();
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            analyticsClient = this;
                        }
                    }
                }
                return;
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th;
    }
}

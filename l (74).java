package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.l2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l {
    public final k a;
    public final com.vungle.ads.internal.model.b b;
    public final com.vungle.ads.internal.util.s c;
    public final int d;
    public final AtomicBoolean e;
    public final AtomicInteger f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l2 f2507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l2 f2508i;

    public l(k kVar, com.vungle.ads.internal.model.b bVar, com.vungle.ads.internal.util.s sVar, int i2) {
        kVar.getClass();
        bVar.getClass();
        this.a = kVar;
        this.b = bVar;
        this.c = sVar;
        this.d = i2;
        this.e = new AtomicBoolean(false);
        this.f = new AtomicInteger(0);
        this.g = Collections.synchronizedList(new ArrayList());
    }

    public final void a(String str) {
        str.getClass();
        this.g.add(str);
    }

    public final int b() {
        return this.f.get();
    }

    public final com.vungle.ads.internal.util.s c() {
        return this.c;
    }

    public final List d() {
        List list = this.g;
        list.getClass();
        return CollectionsKt.q0(list);
    }

    public final boolean e() {
        return this.e.get();
    }

    public final void f() {
        if (this.f2508i != null) {
            return;
        }
        l2 l2Var = new l2(Sdk.SDKMetric.SDKMetricType.ASSET_PARTIAL_DOWNLOAD_DURATION_MS);
        this.f2508i = l2Var;
        l2Var.e();
    }

    public final void g() {
        l2 l2Var = new l2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.f2507h = l2Var;
        l2Var.e();
    }

    public final void h() throws Throwable {
        l2 l2Var = this.f2508i;
        if (l2Var != null) {
            l2Var.d();
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            com.vungle.ads.internal.util.s sVar = this.c;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("percentage=");
            sbA.append(this.b.e);
            sbA.append(" url=");
            sbA.append(this.b.b);
            analyticsClient.a(l2Var, sVar, sbA.toString());
        }
    }

    public final void i() throws Throwable {
        l2 l2Var = this.f2507h;
        if (l2Var != null) {
            l2Var.d();
            AnalyticsClient.INSTANCE.a(l2Var, this.c, this.b.b);
        }
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("DownloadRequest{priority=");
        sbA.append(this.a);
        sbA.append(", url='");
        sbA.append(this.b.b);
        sbA.append("', path='");
        sbA.append(this.b.c);
        sbA.append("', cancelled=");
        sbA.append(this.e);
        sbA.append(", retryAttempt=");
        sbA.append(this.f.get());
        sbA.append(", maxRetries=");
        sbA.append(this.d);
        sbA.append(", logEntry=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }

    public final com.vungle.ads.internal.model.b a() {
        return this.b;
    }

    public /* synthetic */ l(k kVar, com.vungle.ads.internal.model.b bVar) {
        this(kVar, bVar, null, 3);
    }
}

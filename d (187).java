package com.vungle.ads.internal.executor;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d implements a {
    public j a;
    public j b;
    public j c;
    public j d;
    public j e;
    public j f;
    public j g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f2511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f2512i;

    public d() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        c cVar = new c("vng_jr");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.c = new j(iAvailableProcessors, iAvailableProcessors, 5L, timeUnit, linkedBlockingQueue, cVar);
        this.a = new j(1, 1, 5L, timeUnit, new LinkedBlockingQueue(), new c("vng_io"));
        this.f2512i = new j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new c("vng_api"));
        this.d = new j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new c("vng_logger"));
        this.b = new j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new c("vng_background"));
        this.e = new j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new c("vng_ua"));
        this.f = new j(4, 4, 1L, timeUnit, new PriorityBlockingQueue(), new c("vng_down"));
        this.g = new j(2, 2, 1L, timeUnit, new PriorityBlockingQueue(), new c("vng_pre_down"));
        this.f2511h = new j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new c("vng_ol"));
    }

    public final j a() {
        return this.f2512i;
    }

    public final j b() {
        return this.b;
    }

    public final j c() {
        return this.a;
    }

    public final j d() {
        return this.c;
    }

    public final j e() {
        return this.d;
    }

    public final j f() {
        return this.f2511h;
    }
}

package com.moloco.sdk.acm.eventprocessing;

import com.moloco.sdk.acm.k;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final com.facebook.d a;
    public final k b;
    public final ScheduledExecutorService c;
    public final ws1 d;
    public ScheduledFuture e;
    public final kotlinx.coroutines.sync.a f;

    public d(com.facebook.d dVar, k kVar, ws1 ws1Var) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
        ws1Var.getClass();
        this.a = dVar;
        this.b = kVar;
        this.c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.d = ws1Var;
        this.f = rv.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        m$a m_a;
        Mutex mutex;
        if (continuationImpl instanceof m$a) {
            m_a = (m$a) continuationImpl;
            int i2 = m_a.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m_a.e = i2 - Integer.MIN_VALUE;
            } else {
                m_a = new m$a(this, continuationImpl);
            }
        } else {
            m_a = new m$a(this, continuationImpl);
        }
        Object obj = m_a.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = m_a.e;
        if (i3 == 0) {
            kotlin.b.b(obj);
            m_a.a = this;
            mutex = this.f;
            m_a.b = mutex;
            m_a.e = 1;
            if (mutex.a(m_a) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) m_a.b;
            d dVar = (d) m_a.a;
            kotlin.b.b(obj);
            mutex = mutex2;
            this = dVar;
        }
        try {
            ScheduledFuture scheduledFuture = this.e;
            if (scheduledFuture != null) {
                Boxing.boxBoolean(scheduledFuture.cancel(false));
            }
            this.b();
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    public final void b() {
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            com.appsflyer.a aVar = new com.appsflyer.a(this, 7);
            long j = this.b.c;
            this.e = this.c.scheduleWithFixedDelay(aVar, j, j, TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        m$c m_c;
        Mutex mutex;
        if (continuationImpl instanceof m$c) {
            m_c = (m$c) continuationImpl;
            int i2 = m_c.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m_c.e = i2 - Integer.MIN_VALUE;
            } else {
                m_c = new m$c(this, continuationImpl);
            }
        } else {
            m_c = new m$c(this, continuationImpl);
        }
        Object obj = m_c.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = m_c.e;
        if (i3 == 0) {
            kotlin.b.b(obj);
            m_c.a = this;
            mutex = this.f;
            m_c.b = mutex;
            m_c.e = 1;
            if (mutex.a(m_c) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) m_c.b;
            d dVar = (d) m_c.a;
            kotlin.b.b(obj);
            mutex = mutex2;
            this = dVar;
        }
        try {
            this.b();
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }
}

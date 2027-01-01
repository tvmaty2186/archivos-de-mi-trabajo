package io.adjoe.protection.core;

import defpackage.vc;
import defpackage.yrb;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private static volatile b b;
    private final m a = new c();

    private b() {
    }

    public final ExecutorService a(a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return ((c) this.a).c();
        }
        m mVar = this.a;
        return iOrdinal != 2 ? ((c) mVar).a() : ((c) mVar).b();
    }

    public final h<?> b(Runnable runnable) {
        a aVar = a.IO;
        h<?> hVar = new h<>(runnable);
        a(aVar).submit(hVar);
        return hVar;
    }

    public final void c(Runnable runnable) {
        a(a.MAIN).execute(runnable);
    }

    public static b a() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    public final h a(Runnable runnable) {
        a aVar = a.NETWORK;
        h hVar = new h(runnable);
        a(aVar).submit(hVar);
        return hVar;
    }

    public final h a(Callable callable, f fVar) {
        a aVar = a.NETWORK;
        a aVar2 = a.MAIN;
        h hVar = new h(callable);
        a(aVar).execute(new vc(this, hVar, aVar, aVar2, fVar, 8));
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, a aVar, a aVar2, f fVar) {
        try {
            hVar.run();
            a(aVar, aVar2, hVar.get(), (f<Object>) fVar);
        } catch (Exception e) {
            a(aVar, aVar2, e, fVar);
        }
    }

    public final void a(Runnable runnable, long j) {
        ((c) this.a).d().schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    private <T> void a(a aVar, a aVar2, T t, f<T> fVar) {
        if (fVar == null) {
            return;
        }
        if (aVar == aVar2) {
            fVar.a(t);
        }
        a(aVar2).execute(new yrb(16, fVar, t));
    }

    private <T> void a(a aVar, a aVar2, Exception exc, f<T> fVar) {
        if (fVar == null) {
            return;
        }
        if (aVar == aVar2) {
            fVar.onFailure(exc);
        }
        a(aVar2).execute(new yrb(17, fVar, exc));
    }
}

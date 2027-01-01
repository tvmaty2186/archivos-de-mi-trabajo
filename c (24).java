package io.adjoe.johttp;

import defpackage.t1c;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends Lambda implements Function1 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ JoHttp c;
    public final /* synthetic */ e d;
    public final /* synthetic */ CountDownLatch e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AtomicBoolean atomicBoolean, AtomicReference atomicReference, JoHttp joHttp, e eVar, CountDownLatch countDownLatch) {
        super(1);
        this.a = atomicBoolean;
        this.b = atomicReference;
        this.c = joHttp;
        this.d = eVar;
        this.e = countDownLatch;
    }

    public final void a(Request request) {
        request.getClass();
        if (this.a.compareAndSet(false, true)) {
            this.b.set(request);
            this.c.getExecutor().cpu.remove(new t1c(0, this.d));
            this.e.countDown();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Request) obj);
        return Unit.a;
    }

    public static final void a(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }
}

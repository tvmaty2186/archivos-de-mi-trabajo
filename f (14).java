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
public final class f extends Lambda implements Function1 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ JoHttp c;
    public final /* synthetic */ h d;
    public final /* synthetic */ CountDownLatch e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AtomicBoolean atomicBoolean, AtomicReference atomicReference, JoHttp joHttp, h hVar, CountDownLatch countDownLatch) {
        super(1);
        this.a = atomicBoolean;
        this.b = atomicReference;
        this.c = joHttp;
        this.d = hVar;
        this.e = countDownLatch;
    }

    public final void a(RawResponse rawResponse) {
        rawResponse.getClass();
        if (this.a.compareAndSet(false, true)) {
            this.b.set(rawResponse);
            this.c.getExecutor().cpu.remove(new t1c(2, this.d));
            this.e.countDown();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((RawResponse) obj);
        return Unit.a;
    }

    public static final void a(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }
}

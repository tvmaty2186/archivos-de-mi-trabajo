package io.adjoe.johttp;

import java.net.SocketTimeoutException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h extends Lambda implements Function0 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ s c;
    public final /* synthetic */ CountDownLatch d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AtomicBoolean atomicBoolean, AtomicReference atomicReference, s sVar, CountDownLatch countDownLatch) {
        super(0);
        this.a = atomicBoolean;
        this.b = atomicReference;
        this.c = sVar;
        this.d = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.a.compareAndSet(false, true)) {
            this.b.set(new SocketTimeoutException("Async response interceptor timed out after " + this.c.a.toMillis() + "ms"));
            this.d.countDown();
        }
        return Unit.a;
    }
}

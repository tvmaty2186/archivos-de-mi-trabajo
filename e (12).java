package io.adjoe.executor;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e extends Lambda implements Function1 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ AsyncCall b;
    public final /* synthetic */ Runnable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AtomicBoolean atomicBoolean, AsyncCall asyncCall, Runnable runnable) {
        super(1);
        this.a = atomicBoolean;
        this.b = asyncCall;
        this.c = runnable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        if (this.a.compareAndSet(false, true)) {
            this.b.a.cpu.remove(this.c);
            AsyncCall asyncCall = this.b;
            asyncCall.d.invoke(new d(asyncCall, exc));
        }
        return Unit.a;
    }
}

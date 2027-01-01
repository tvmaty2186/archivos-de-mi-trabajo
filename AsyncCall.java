package io.adjoe.executor;

import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.ae;
import io.adjoe.utils.Time;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002$\u0010\u0011\u001a \u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u000f0\u000ej\f\u0012\b\u0012\u00060\u0014j\u0002`\u0015`\u0010¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u000f0\u0017j\u0002`\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ[\u0010\u001c\u001a\u00020\u001d2L\u0010\u001c\u001aH\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u0010\u0012\"\u0012 \u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u000f0\u000ej\f\u0012\b\u0012\u00060\u0014j\u0002`\u0015`\u0010\u0012\u0004\u0012\u00020\u000f0\u001b¢\u0006\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lio/adjoe/executor/AsyncCall;", "R", "", "Lio/adjoe/executor/JoExecutorScope;", Keys.WebAuth.QUERY_SCOPE, "Lio/adjoe/utils/Time;", "timeout", "<init>", "(Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/utils/Time;)V", "Lio/adjoe/executor/JoExecutor;", "executor", "runOn", "(Lio/adjoe/executor/JoExecutor;)Lio/adjoe/executor/AsyncCall;", "dispatchOn", "Lkotlin/Function1;", "", "Lio/adjoe/utils/Action;", "cb", "onSuccess", "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/executor/AsyncCall;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onFailure", "Lkotlin/Function0;", "Lio/adjoe/utils/Task;", "onTimeout", "(Lkotlin/jvm/functions/Function0;)Lio/adjoe/executor/AsyncCall;", "Lkotlin/Function2;", "register", "Lio/adjoe/executor/Cancellable;", "(Lkotlin/jvm/functions/Function2;)Lio/adjoe/executor/Cancellable;", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AsyncCall<R> {
    public final JoExecutorScope a;
    public final Time b;
    public JoExecutor c;
    public JoExecutor d;
    public Function1 e;
    public Function1 f;
    public Function0 g;

    public AsyncCall(JoExecutorScope joExecutorScope, Time time) {
        joExecutorScope.getClass();
        time.getClass();
        this.a = joExecutorScope;
        this.b = time;
        this.c = joExecutorScope.io;
        this.d = joExecutorScope.cpu;
    }

    public static final void a(AtomicBoolean atomicBoolean, AsyncCall asyncCall) {
        atomicBoolean.getClass();
        asyncCall.getClass();
        if (atomicBoolean.compareAndSet(false, true)) {
            asyncCall.d.invoke(new h(asyncCall));
        }
    }

    public final AsyncCall<R> dispatchOn(JoExecutor executor) {
        executor.getClass();
        this.d = executor;
        return this;
    }

    public final AsyncCall<R> onFailure(Function1<? super Exception, Unit> cb) {
        cb.getClass();
        this.f = cb;
        return this;
    }

    public final AsyncCall<R> onSuccess(Function1<? super R, Unit> cb) {
        cb.getClass();
        this.e = cb;
        return this;
    }

    public final AsyncCall<R> onTimeout(Function0<Unit> cb) {
        cb.getClass();
        this.g = cb;
        return this;
    }

    public final Cancellable register(Function2<? super Function1<? super R, Unit>, ? super Function1<? super Exception, Unit>, Unit> register) {
        register.getClass();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ae aeVar = new ae(19, atomicBoolean, this);
        this.a.cpu.schedule(this.b, new a(aeVar));
        this.c.invoke(new b(register, new g(atomicBoolean, this, aeVar), new e(atomicBoolean, this, aeVar)));
        return new c(atomicBoolean, this, aeVar);
    }

    public final AsyncCall<R> runOn(JoExecutor executor) {
        executor.getClass();
        this.c = executor;
        return this;
    }
}

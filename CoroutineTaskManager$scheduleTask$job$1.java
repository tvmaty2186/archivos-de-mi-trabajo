package io.bidmachine.util.taskmanager.coroutine;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$job$1", f = "CoroutineTaskManager.kt", i = {0, 1}, l = {25, 29}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
final class CoroutineTaskManager$scheduleTask$job$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayMs;
    final /* synthetic */ Runnable $task;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineTaskManager$scheduleTask$job$1(long j, Runnable runnable, a aVar, Continuation<? super CoroutineTaskManager$scheduleTask$job$1> continuation) {
        super(2, continuation);
        this.$delayMs = j;
        this.$task = runnable;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        CoroutineTaskManager$scheduleTask$job$1 coroutineTaskManager$scheduleTask$job$1 = new CoroutineTaskManager$scheduleTask$job$1(this.$delayMs, this.$task, this.this$0, continuation);
        coroutineTaskManager$scheduleTask$job$1.L$0 = obj;
        return coroutineTaskManager$scheduleTask$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((CoroutineTaskManager$scheduleTask$job$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if (r9 == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r0 = r8.L$0
            ws1 r0 = (defpackage.ws1) r0
            kotlin.b.b(r9)     // Catch: java.lang.Throwable -> L72
            goto L70
        L16:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            r8 = 0
            return r8
        L1d:
            java.lang.Object r1 = r8.L$0
            ws1 r1 = (defpackage.ws1) r1
            kotlin.b.b(r9)     // Catch: java.lang.Throwable -> L25
            goto L42
        L25:
            r9 = move-exception
            goto L7e
        L27:
            kotlin.b.b(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            ws1 r1 = (defpackage.ws1) r1
            long r4 = r8.$delayMs     // Catch: java.lang.Throwable -> L25
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L42
            r8.L$0 = r1     // Catch: java.lang.Throwable -> L25
            r8.label = r3     // Catch: java.lang.Throwable -> L25
            java.lang.Object r9 = defpackage.l8c.e(r4, r8)     // Catch: java.lang.Throwable -> L25
            if (r9 != r0) goto L42
            goto L6c
        L42:
            java.lang.Runnable r9 = r8.$task     // Catch: java.lang.Throwable -> L25
            boolean r3 = r9 instanceof defpackage.h3a     // Catch: java.lang.Throwable -> L72
            if (r3 == 0) goto L6d
            h3a r9 = (defpackage.h3a) r9     // Catch: java.lang.Throwable -> L72
            kotlin.coroutines.CoroutineContext r3 = r1.getE()     // Catch: java.lang.Throwable -> L72
            r8.L$0 = r1     // Catch: java.lang.Throwable -> L72
            r8.label = r2     // Catch: java.lang.Throwable -> L72
            java.util.concurrent.atomic.AtomicBoolean r1 = r9.a     // Catch: java.lang.Throwable -> L72
            boolean r1 = r1.get()     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L5d
            kotlin.Unit r9 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L72
            goto L6a
        L5d:
            java.lang.Object r9 = r9.c(r3, r8)     // Catch: java.lang.Throwable -> L72
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L72
            if (r9 != r1) goto L68
            goto L6a
        L68:
            kotlin.Unit r9 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L72
        L6a:
            if (r9 != r0) goto L70
        L6c:
            return r0
        L6d:
            r9.run()     // Catch: java.lang.Throwable -> L72
        L70:
            kotlin.Unit r9 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L72
        L72:
            io.bidmachine.util.taskmanager.coroutine.a r9 = r8.this$0
            java.lang.Runnable r8 = r8.$task
            r9.d(r8)     // Catch: java.lang.Throwable -> L7b
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L7b
        L7b:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L7e:
            io.bidmachine.util.taskmanager.coroutine.a r0 = r8.this$0
            java.lang.Runnable r8 = r8.$task
            r0.d(r8)     // Catch: java.lang.Throwable -> L87
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L87
        L87:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

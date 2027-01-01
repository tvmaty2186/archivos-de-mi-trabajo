package androidx.compose.animation.core;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.fs6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.xj6;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"R", "Lws1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {171, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<ws1, Continuation<Object>, Object> {
    final /* synthetic */ Function1<Continuation<Object>, Object> $block;
    final /* synthetic */ MutatePriority $priority;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutatorMutex$mutate$2(MutatePriority mutatePriority, c cVar, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super MutatorMutex$mutate$2> continuation) {
        super(2, continuation);
        this.$priority = mutatePriority;
        this.this$0 = cVar;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.$priority, this.this$0, this.$block, continuation);
        mutatorMutex$mutate$2.L$0 = obj;
        return mutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<Object> continuation) {
        return ((MutatorMutex$mutate$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        fs6 fs6Var;
        c cVar;
        Mutex mutex;
        Function1<Continuation<Object>, Object> function1;
        c cVar2;
        Throwable th;
        fs6 fs6Var2;
        Mutex mutex2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            try {
                if (r1 == 0) {
                    kotlin.b.b(obj);
                    ws1 ws1Var = (ws1) this.L$0;
                    MutatePriority mutatePriority = this.$priority;
                    CoroutineContext.Element element = ws1Var.getB().get(xj6.f4567h);
                    element.getClass();
                    fs6Var = new fs6(mutatePriority, (xh5) element);
                    AtomicReference atomicReference3 = this.this$0.a;
                    loop2: while (true) {
                        fs6 fs6Var3 = (fs6) atomicReference3.get();
                        if (fs6Var3 != null && fs6Var.a.compareTo(fs6Var3.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(fs6Var3, fs6Var)) {
                                if (fs6Var3 != null) {
                                    fs6Var3.b.h(null);
                                }
                                cVar = this.this$0;
                                mutex = cVar.b;
                                Function1<Continuation<Object>, Object> function2 = this.$block;
                                this.L$0 = fs6Var;
                                this.L$1 = mutex;
                                this.L$2 = function2;
                                this.L$3 = cVar;
                                this.label = 1;
                                if (mutex.a(this) != coroutine_suspended) {
                                    function1 = function2;
                                    break loop2;
                                }
                                return coroutine_suspended;
                            }
                        } while (atomicReference3.get() == fs6Var3);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cVar2 = (c) this.L$2;
                        mutex2 = (Mutex) this.L$1;
                        fs6Var2 = (fs6) this.L$0;
                        try {
                            kotlin.b.b(obj);
                            atomicReference2 = cVar2.a;
                            while (!atomicReference2.compareAndSet(fs6Var2, null) && atomicReference2.get() == fs6Var2) {
                            }
                            mutex2.b(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = cVar2.a;
                            while (!atomicReference.compareAndSet(fs6Var2, null) && atomicReference.get() == fs6Var2) {
                            }
                            throw th;
                        }
                    }
                    c cVar3 = (c) this.L$3;
                    function1 = (Function1) this.L$2;
                    mutex = (Mutex) this.L$1;
                    fs6 fs6Var4 = (fs6) this.L$0;
                    kotlin.b.b(obj);
                    cVar = cVar3;
                    fs6Var = fs6Var4;
                }
                this.L$0 = fs6Var;
                this.L$1 = mutex;
                this.L$2 = cVar;
                this.L$3 = null;
                this.label = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != coroutine_suspended) {
                    cVar2 = cVar;
                    obj = objInvoke;
                    fs6Var2 = fs6Var;
                    mutex2 = mutex;
                    atomicReference2 = cVar2.a;
                    while (!atomicReference2.compareAndSet(fs6Var2, null)) {
                    }
                    mutex2.b(null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                cVar2 = cVar;
                th = th3;
                fs6Var2 = fs6Var;
                atomicReference = cVar2.a;
                while (!atomicReference.compareAndSet(fs6Var2, null)) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.b(null);
            throw th4;
        }
    }
}

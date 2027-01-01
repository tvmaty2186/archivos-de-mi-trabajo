package kotlin.coroutines.intrinsics;

import defpackage.j2b;
import defpackage.u44;
import defpackage.xla;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class IntrinsicsKt__IntrinsicsJvmKt {
    private static final <T> Continuation<Unit> createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(final Continuation<? super T> continuation, final Function1<? super Continuation<? super T>, ? extends Object> function1) {
        final CoroutineContext context = continuation.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(continuation, function1) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1
            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(continuation);
                this.$block = function1;
                continuation.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i2 = this.label;
                if (i2 == 0) {
                    this.label = 1;
                    b.b(result);
                    return this.$block.invoke(this);
                }
                if (i2 != 1) {
                    j2b.h("This coroutine had already completed");
                    return null;
                }
                this.label = 2;
                b.b(result);
                return result;
            }
        } : new ContinuationImpl(continuation, context, function1) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2
            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(continuation, context);
                this.$block = function1;
                continuation.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i2 = this.label;
                if (i2 == 0) {
                    this.label = 1;
                    b.b(result);
                    return this.$block.invoke(this);
                }
                if (i2 != 1) {
                    j2b.h("This coroutine had already completed");
                    return null;
                }
                this.label = 2;
                b.b(result);
                return result;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> Continuation<Unit> createCoroutineUnintercepted(@NotNull final Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        function1.getClass();
        continuation.getClass();
        final Continuation<?> continuationProbeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(continuation);
        if (function1 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function1).create(continuationProbeCoroutineCreated);
        }
        final CoroutineContext context = continuationProbeCoroutineCreated.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(continuationProbeCoroutineCreated, function1) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1
            final /* synthetic */ Function1 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuationProbeCoroutineCreated);
                this.$this_createCoroutineUnintercepted$inlined = function1;
                continuationProbeCoroutineCreated.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 != 1) {
                        j2b.h("This coroutine had already completed");
                        return null;
                    }
                    this.label = 2;
                    b.b(result);
                    return result;
                }
                this.label = 1;
                b.b(result);
                this.$this_createCoroutineUnintercepted$inlined.getClass();
                Function1 function2 = this.$this_createCoroutineUnintercepted$inlined;
                xla.e(1, function2);
                return function2.invoke(this);
            }
        } : new ContinuationImpl(continuationProbeCoroutineCreated, context, function1) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2
            final /* synthetic */ Function1 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuationProbeCoroutineCreated, context);
                this.$this_createCoroutineUnintercepted$inlined = function1;
                continuationProbeCoroutineCreated.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 != 1) {
                        j2b.h("This coroutine had already completed");
                        return null;
                    }
                    this.label = 2;
                    b.b(result);
                    return result;
                }
                this.label = 1;
                b.b(result);
                this.$this_createCoroutineUnintercepted$inlined.getClass();
                Function1 function2 = this.$this_createCoroutineUnintercepted$inlined;
                xla.e(1, function2);
                return function2.invoke(this);
            }
        };
    }

    private static final <T> Continuation<T> createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(final Continuation<? super T> continuation) {
        final CoroutineContext context = continuation.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(continuation) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuation);
                continuation.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                b.b(result);
                return result;
            }
        } : new ContinuationImpl(continuation, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuation, context);
                continuation.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                b.b(result);
                return result;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> Continuation<T> intercepted(@NotNull Continuation<? super T> continuation) {
        Continuation<T> continuation2;
        continuation.getClass();
        ContinuationImpl continuationImpl = continuation instanceof ContinuationImpl ? (ContinuationImpl) continuation : null;
        return (continuationImpl == null || (continuation2 = (Continuation<T>) continuationImpl.intercepted()) == null) ? continuation : continuation2;
    }

    private static final <T> Object startCoroutineUninterceptedOrReturn(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        function1.getClass();
        continuation.getClass();
        if (!(function1 instanceof BaseContinuationImpl)) {
            return wrapWithContinuationImpl(function1, continuation);
        }
        xla.e(1, function1);
        return function1.invoke(continuation);
    }

    @Nullable
    public static final <T> Object wrapWithContinuationImpl(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        function1.getClass();
        continuation.getClass();
        Continuation continuationCreateSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt = createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(DebugProbesKt.probeCoroutineCreated(continuation));
        xla.e(1, function1);
        return function1.invoke(continuationCreateSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt);
    }

    @Nullable
    public static <R, T> Object wrapWithContinuationImpl(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r, @NotNull Continuation<? super T> continuation) {
        function2.getClass();
        continuation.getClass();
        Continuation continuationCreateSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt = createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(DebugProbesKt.probeCoroutineCreated(continuation));
        xla.e(2, function2);
        return function2.invoke(r, continuationCreateSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt);
    }

    private static final <R, T> Object startCoroutineUninterceptedOrReturn(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r, Continuation<? super T> continuation) {
        function2.getClass();
        continuation.getClass();
        if (!(function2 instanceof BaseContinuationImpl)) {
            return wrapWithContinuationImpl(function2, r, continuation);
        }
        xla.e(2, function2);
        return function2.invoke(r, continuation);
    }

    @Nullable
    public static <R, P, T> Object wrapWithContinuationImpl(@NotNull u44 u44Var, R r, P p, @NotNull Continuation<? super T> continuation) {
        u44Var.getClass();
        continuation.getClass();
        Continuation continuationCreateSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt = createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(DebugProbesKt.probeCoroutineCreated(continuation));
        xla.e(3, u44Var);
        return u44Var.invoke(r, p, continuationCreateSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt);
    }

    private static final <R, P, T> Object startCoroutineUninterceptedOrReturn(u44 u44Var, R r, P p, Continuation<? super T> continuation) {
        u44Var.getClass();
        continuation.getClass();
        if (!(u44Var instanceof BaseContinuationImpl)) {
            return wrapWithContinuationImpl(u44Var, r, p, continuation);
        }
        xla.e(3, u44Var);
        return u44Var.invoke(r, p, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <R, T> Continuation<Unit> createCoroutineUnintercepted(@NotNull final Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, final R r, @NotNull Continuation<? super T> continuation) {
        function2.getClass();
        continuation.getClass();
        final Continuation<?> continuationProbeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(continuation);
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(r, continuationProbeCoroutineCreated);
        }
        final CoroutineContext context = continuationProbeCoroutineCreated.getContext();
        if (context == EmptyCoroutineContext.INSTANCE) {
            return new RestrictedContinuationImpl(continuationProbeCoroutineCreated, function2, r) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
                final /* synthetic */ Object $receiver$inlined;
                final /* synthetic */ Function2 $this_createCoroutineUnintercepted$inlined;
                private int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(continuationProbeCoroutineCreated);
                    this.$this_createCoroutineUnintercepted$inlined = function2;
                    this.$receiver$inlined = r;
                    continuationProbeCoroutineCreated.getClass();
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public Object invokeSuspend(Object result) {
                    int i2 = this.label;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            j2b.h("This coroutine had already completed");
                            return null;
                        }
                        this.label = 2;
                        b.b(result);
                        return result;
                    }
                    this.label = 1;
                    b.b(result);
                    this.$this_createCoroutineUnintercepted$inlined.getClass();
                    Function2 function3 = this.$this_createCoroutineUnintercepted$inlined;
                    xla.e(2, function3);
                    return function3.invoke(this.$receiver$inlined, this);
                }
            };
        }
        return new ContinuationImpl(continuationProbeCoroutineCreated, context, function2, r) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ Function2 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuationProbeCoroutineCreated, context);
                this.$this_createCoroutineUnintercepted$inlined = function2;
                this.$receiver$inlined = r;
                continuationProbeCoroutineCreated.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 != 1) {
                        j2b.h("This coroutine had already completed");
                        return null;
                    }
                    this.label = 2;
                    b.b(result);
                    return result;
                }
                this.label = 1;
                b.b(result);
                this.$this_createCoroutineUnintercepted$inlined.getClass();
                Function2 function3 = this.$this_createCoroutineUnintercepted$inlined;
                xla.e(2, function3);
                return function3.invoke(this.$receiver$inlined, this);
            }
        };
    }
}

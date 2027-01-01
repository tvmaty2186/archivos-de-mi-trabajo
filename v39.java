package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class v39 implements Continuation, CoroutineStackFrame {

    @NotNull
    private static final a b = new a(null);
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(v39.class, Object.class, "result");
    public static final /* synthetic */ long d = cy5.a.objectFieldOffset(v39.class.getDeclaredField("result"));
    public final Continuation a;

    @Nullable
    private volatile Object result;

    public v39(@NotNull Continuation<Object> continuation, @Nullable Object obj) {
        continuation.getClass();
        this.a = continuation;
        this.result = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.a.getContext();
    }

    @Nullable
    public final Object getOrThrow() {
        Object obj = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
        if (obj == coroutineSingletons) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = cy5.a;
                long j = d;
                v39 v39Var = this;
                if (unsafe.compareAndSwapObject(v39Var, j, coroutineSingletons, coroutine_suspended)) {
                    return m55.getCOROUTINE_SUSPENDED();
                }
                if (unsafe.getObjectVolatile(v39Var, j) != coroutineSingletons) {
                    obj = v39Var.result;
                    break;
                }
                this = v39Var;
            }
        }
        if (obj == CoroutineSingletons.RESUMED) {
            return m55.getCOROUTINE_SUSPENDED();
        }
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        v39 v39Var;
        Object obj2;
        Unsafe unsafe;
        long j;
        while (true) {
            Object obj3 = this.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
            if (obj3 == coroutineSingletons) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe2 = cy5.a;
                    long j2 = d;
                    v39Var = this;
                    obj2 = obj;
                    if (unsafe2.compareAndSwapObject(v39Var, j2, coroutineSingletons, obj2)) {
                        return;
                    }
                    if (unsafe2.getObjectVolatile(v39Var, j2) != coroutineSingletons) {
                        break;
                    }
                    this = v39Var;
                    obj = obj2;
                }
            } else {
                v39Var = this;
                obj2 = obj;
                if (obj3 != m55.getCOROUTINE_SUSPENDED()) {
                    j2b.h("Already resumed");
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.RESUMED;
                do {
                    atomicReferenceFieldUpdater2.getClass();
                    unsafe = cy5.a;
                    j = d;
                    if (unsafe.compareAndSwapObject(v39Var, j, coroutine_suspended, coroutineSingletons2)) {
                        v39Var.a.resumeWith(obj2);
                        return;
                    }
                } while (unsafe.getObjectVolatile(v39Var, j) == coroutine_suspended);
            }
            this = v39Var;
            obj = obj2;
        }
    }

    @NotNull
    public String toString() {
        return "SafeContinuation for " + this.a;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }

        private static /* synthetic */ void getRESULT$annotations() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v39(@NotNull Continuation<Object> continuation) {
        this(continuation, CoroutineSingletons.UNDECIDED);
        continuation.getClass();
    }
}

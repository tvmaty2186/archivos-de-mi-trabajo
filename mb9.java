package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mb9 extends nb9 implements Iterator, Continuation, bl5 {
    public int a;
    public Object b;
    public Iterator c;
    public Continuation d;

    @Override // defpackage.nb9
    public final Object b(Object obj, Continuation continuation) {
        this.b = obj;
        this.a = 3;
        this.d = continuation;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == m55.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.a;
    }

    @Override // defpackage.nb9
    public final Object c(Iterator it, Continuation continuation) {
        if (!it.hasNext()) {
            return Unit.a;
        }
        this.c = it;
        this.a = 2;
        this.d = continuation;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == m55.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.a;
    }

    public final RuntimeException e() {
        int i2 = this.a;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i2 = this.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2 || i2 == 3) {
                        return true;
                    }
                    if (i2 == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator it = this.c;
                it.getClass();
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            Continuation continuation = this.d;
            continuation.getClass();
            this.d = null;
            continuation.resumeWith(Result.m806constructorimpl(Unit.a));
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            gha.e();
            return null;
        }
        if (i2 == 2) {
            this.a = 1;
            Iterator it = this.c;
            it.getClass();
            return it.next();
        }
        if (i2 != 3) {
            throw e();
        }
        this.a = 0;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        b.b(obj);
        this.a = 4;
    }
}

package io.ktor.network.selector;

import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.r34;
import defpackage.ws1;
import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\f"}, d2 = {"Lio/ktor/network/selector/ActorSelectorManager;", "Lio/ktor/network/selector/SelectorManagerSupport;", "Ljava/io/Closeable;", "Lws1;", "Ljava/nio/channels/Selector;", "selectorRef", "Ljava/nio/channels/Selector;", "", "inSelect", "Z", "closed", "ContinuationHolder", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActorSelectorManager extends SelectorManagerSupport implements Closeable, ws1 {
    private volatile boolean closed;
    private volatile boolean inSelect;

    @Nullable
    private volatile Selector selectorRef;

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "io.ktor.network.selector.ActorSelectorManager$1", f = "ActorSelectorManager.kt", i = {0}, l = {44}, m = "invokeSuspend", n = {"currentSelector"}, s = {"L$2"})
    final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActorSelectorManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [io.ktor.network.selector.ActorSelectorManager$1, kotlin.coroutines.jvm.internal.ContinuationImpl] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v8, types: [java.io.Closeable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            ActorSelectorManager actorSelectorManager;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    actorSelectorManager = (ActorSelectorManager) this.L$1;
                    this = (Closeable) this.L$0;
                    try {
                        b.b(obj);
                        actorSelectorManager.closed = true;
                        throw null;
                    } catch (Throwable unused) {
                        try {
                            actorSelectorManager.closed = true;
                            throw null;
                        } catch (Throwable unused2) {
                            actorSelectorManager.closed = true;
                            throw null;
                        }
                    }
                }
                b.b(obj);
                AbstractSelector abstractSelectorOpenSelector = ActorSelectorManager.this.a.openSelector();
                if (abstractSelectorOpenSelector == null) {
                    j2b.h("openSelector() = null");
                    return null;
                }
                ActorSelectorManager.this.selectorRef = abstractSelectorOpenSelector;
                ActorSelectorManager actorSelectorManager2 = ActorSelectorManager.this;
                try {
                    actorSelectorManager2.getClass();
                    this.L$0 = abstractSelectorOpenSelector;
                    this.L$1 = actorSelectorManager2;
                    this.L$2 = abstractSelectorOpenSelector;
                    this.label = 1;
                    if (ActorSelectorManager.k(actorSelectorManager2, abstractSelectorOpenSelector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actorSelectorManager = actorSelectorManager2;
                    actorSelectorManager.closed = true;
                    throw null;
                } catch (Throwable unused3) {
                    this = abstractSelectorOpenSelector;
                    actorSelectorManager = actorSelectorManager2;
                    actorSelectorManager.closed = true;
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(this, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/network/selector/ActorSelectorManager$ContinuationHolder;", "R", "Lkotlin/coroutines/Continuation;", "C", "", "<init>", "()V", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContinuationHolder<R, C extends Continuation<? super R>> {
        public ContinuationHolder() {
            new AtomicReference(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f0 A[LOOP:1: B:21:0x0064->B:52:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x006c A[EDGE_INSN: B:65:0x006c->B:23:0x006c BREAK  A[LOOP:1: B:21:0x0064->B:52:0x00f0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0085 -> B:19:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009f -> B:19:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:19:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:65:0x006c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object k(io.ktor.network.selector.ActorSelectorManager r7, java.nio.channels.spi.AbstractSelector r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.selector.ActorSelectorManager.k(io.ktor.network.selector.ActorSelectorManager, java.nio.channels.spi.AbstractSelector, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object U(Selector selector, ContinuationImpl continuationImpl) {
        ActorSelectorManager$select$1 actorSelectorManager$select$1;
        if (continuationImpl instanceof ActorSelectorManager$select$1) {
            actorSelectorManager$select$1 = (ActorSelectorManager$select$1) continuationImpl;
            int i2 = actorSelectorManager$select$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                actorSelectorManager$select$1.label = i2 - Integer.MIN_VALUE;
            } else {
                actorSelectorManager$select$1 = new ActorSelectorManager$select$1(this, continuationImpl);
            }
        } else {
            actorSelectorManager$select$1 = new ActorSelectorManager$select$1(this, continuationImpl);
        }
        Object obj = actorSelectorManager$select$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = actorSelectorManager$select$1.label;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            throw null;
        }
        b.b(obj);
        this.inSelect = true;
        actorSelectorManager$select$1.L$0 = selector;
        actorSelectorManager$select$1.label = 1;
        if (r34.T(actorSelectorManager$select$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.closed = true;
        throw null;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return null;
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport
    public final void i(Selectable selectable) {
        selectable.getClass();
        try {
            throw null;
        } catch (Throwable th) {
            SelectorManagerSupport.b(selectable, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(LockFreeMPSCQueue lockFreeMPSCQueue, ContinuationImpl continuationImpl) {
        ActorSelectorManager$receiveOrNullSuspend$1 actorSelectorManager$receiveOrNullSuspend$1;
        Unit unit;
        if (continuationImpl instanceof ActorSelectorManager$receiveOrNullSuspend$1) {
            actorSelectorManager$receiveOrNullSuspend$1 = (ActorSelectorManager$receiveOrNullSuspend$1) continuationImpl;
            int i2 = actorSelectorManager$receiveOrNullSuspend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                actorSelectorManager$receiveOrNullSuspend$1.label = i2 - Integer.MIN_VALUE;
            } else {
                actorSelectorManager$receiveOrNullSuspend$1 = new ActorSelectorManager$receiveOrNullSuspend$1(this, continuationImpl);
            }
        } else {
            actorSelectorManager$receiveOrNullSuspend$1 = new ActorSelectorManager$receiveOrNullSuspend$1(this, continuationImpl);
        }
        Object obj = actorSelectorManager$receiveOrNullSuspend$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = actorSelectorManager$receiveOrNullSuspend$1.label;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lockFreeMPSCQueue = (LockFreeMPSCQueue) actorSelectorManager$receiveOrNullSuspend$1.L$0;
        }
        b.b(obj);
        do {
            Selectable selectable = (Selectable) lockFreeMPSCQueue.b();
            if (selectable != null) {
                return selectable;
            }
            if (this.closed) {
                return null;
            }
            actorSelectorManager$receiveOrNullSuspend$1.L$0 = lockFreeMPSCQueue;
            actorSelectorManager$receiveOrNullSuspend$1.label = 1;
            if (lockFreeMPSCQueue.a() && !this.closed) {
                throw null;
            }
            unit = Unit.a;
            if (unit == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(actorSelectorManager$receiveOrNullSuspend$1);
            }
        } while (unit != coroutine_suspended);
        return coroutine_suspended;
    }
}

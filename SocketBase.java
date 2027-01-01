package io.ktor.network.sockets;

import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nd3;
import defpackage.ss1;
import defpackage.ws1;
import defpackage.xh5;
import io.ktor.network.selector.SelectableBase;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt$NO_CALLBACK$1;
import io.ktor.utils.io.ChannelJob;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.WriterJob;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R#\u0010\t\u001a\u00020\u0006*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR%\u0010\r\u001a\u0004\u0018\u00010\n*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/ktor/network/sockets/SocketBase;", "Lio/ktor/network/sockets/ReadWriteSocket;", "Lio/ktor/network/selector/SelectableBase;", "Lws1;", "Lkotlinx/atomicfu/AtomicRef;", "Lio/ktor/utils/io/ChannelJob;", "", "getCompletedOrNotStarted", "(Lkotlinx/atomicfu/AtomicRef;)Z", "completedOrNotStarted", "", "getException", "(Lkotlinx/atomicfu/AtomicRef;)Ljava/lang/Throwable;", "exception", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SocketBase extends SelectableBase implements ReadWriteSocket, ws1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(SocketBase.class, "closeFlag");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(SocketBase.class, "actualCloseFlag");

    @NotNull
    private volatile /* synthetic */ int actualCloseFlag;

    @NotNull
    private volatile /* synthetic */ int closeFlag;

    @NotNull
    volatile /* synthetic */ Object readerJob;

    @NotNull
    volatile /* synthetic */ Object writerJob;

    /* JADX INFO: renamed from: io.ktor.network.sockets.SocketBase$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "io.ktor.network.sockets.SocketBase$close$1", f = "SocketBase.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocketBase.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                ReaderJob readerJob = (ReaderJob) SocketBase.this.readerJob;
                if (readerJob != null) {
                    this.label = 1;
                    if (readerJob.b(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            WriterJob writerJob = (WriterJob) SocketBase.this.writerJob;
            if (writerJob != null) {
                ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = ByteWriteChannelOperationsKt.a;
                writerJob.b.h(null);
            }
            SocketBase.this.k();
            return Unit.a;
        }
    }

    static {
        AtomicReferenceFieldUpdater.newUpdater(SocketBase.class, Object.class, "readerJob");
        AtomicReferenceFieldUpdater.newUpdater(SocketBase.class, Object.class, "writerJob");
    }

    @Override // io.ktor.network.sockets.ASocket
    public final xh5 K() {
        return null;
    }

    @Override // io.ktor.network.selector.SelectableBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (d.compareAndSet(this, 0, 1)) {
            ki1.C(this, new ss1("socket-close"), null, new AnonymousClass1(null), 2);
        }
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return null;
    }

    public abstract Throwable h();

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    public final void k() {
        Throwable cause;
        Throwable cause2;
        CancellationException cancellationExceptionZ;
        CancellationException cancellationExceptionZ2;
        if (this.closeFlag != 0) {
            ChannelJob channelJob = (ChannelJob) this.readerJob;
            if (channelJob != null) {
                ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = ByteWriteChannelOperationsKt.a;
                if (!channelJob.a().g0()) {
                    return;
                }
            }
            ChannelJob channelJob2 = (ChannelJob) this.writerJob;
            if (channelJob2 != null) {
                ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$2 = ByteWriteChannelOperationsKt.a;
                if (!channelJob2.a().g0()) {
                    return;
                }
            }
            if (e.compareAndSet(this, 0, 1)) {
                ChannelJob channelJob3 = (ChannelJob) this.readerJob;
                if (channelJob3 != null) {
                    ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$3 = ByteWriteChannelOperationsKt.a;
                    if (!channelJob3.a().isCancelled()) {
                        channelJob3 = null;
                    }
                    if (channelJob3 == null || (cancellationExceptionZ2 = channelJob3.a().Z()) == null) {
                        cause = null;
                    } else {
                        cause = cancellationExceptionZ2.getCause();
                    }
                } else {
                    cause = null;
                }
                ChannelJob channelJob4 = (ChannelJob) this.writerJob;
                if (channelJob4 != null) {
                    ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$4 = ByteWriteChannelOperationsKt.a;
                    if (!channelJob4.a().isCancelled()) {
                        channelJob4 = null;
                    }
                    if (channelJob4 == null || (cancellationExceptionZ = channelJob4.a().Z()) == null) {
                        cause2 = null;
                    } else {
                        cause2 = cancellationExceptionZ.getCause();
                    }
                } else {
                    cause2 = null;
                }
                Throwable thH = h();
                if (cause == null) {
                    cause = cause2;
                } else if (cause2 != null && cause != cause2) {
                    nd3.a(cause, cause2);
                }
                if (cause != null) {
                    if (thH != null && cause != thH) {
                        nd3.a(cause, thH);
                    }
                    thH = cause;
                }
                thH.getClass();
                throw null;
            }
        }
    }
}

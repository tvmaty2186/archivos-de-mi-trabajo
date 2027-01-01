package io.ktor.utils.io;

import android.support.v4.media.session.PlaybackStateCompat;
import defpackage.at0;
import defpackage.cy5;
import defpackage.j2b;
import defpackage.js1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.nd3;
import defpackage.px8;
import defpackage.y02;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/ByteChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/BufferedByteWriteChannel;", "", "flushBufferSize", "I", "Slot", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ByteChannel implements ByteReadChannel, BufferedByteWriteChannel {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "suspensionSlot");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ long f3309i;
    public static final /* synthetic */ long j;

    @NotNull
    volatile /* synthetic */ Object _closedCause;
    public final boolean b;
    public final at0 c;
    public final Object d;
    public final at0 e;
    public final at0 f;
    private volatile int flushBufferSize;

    @NotNull
    volatile /* synthetic */ Object suspensionSlot;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot;", "", "Companion", "Empty", "Closed", "Task", "Read", "Write", "Lio/ktor/utils/io/ByteChannel$Slot$Closed;", "Lio/ktor/utils/io/ByteChannel$Slot$Empty;", "Lio/ktor/utils/io/ByteChannel$Slot$Task;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Slot {
        public static final Companion a = Companion.a;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Closed;", "Lio/ktor/utils/io/ByteChannel$Slot;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Closed implements Slot {
            public final Throwable b;

            public Closed(Throwable th) {
                this.b = th;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Closed) && Intrinsics.b(this.b, ((Closed) obj).b);
            }

            public final int hashCode() {
                Throwable th = this.b;
                if (th == null) {
                    return 0;
                }
                return th.hashCode();
            }

            public final String toString() {
                return "Closed(cause=" + this.b + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Companion;", "", "<init>", "()V", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public static final /* synthetic */ Companion a = new Companion();
            public static final Closed b = new Closed(null);
            public static final Object c;

            static {
                px8 px8Var = Result.Companion;
                c = Result.m806constructorimpl(Unit.a);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Empty;", "Lio/ktor/utils/io/ByteChannel$Slot;", "<init>", "()V", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Empty implements Slot {
            public static final Empty b = new Empty();

            private Empty() {
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            public final int hashCode() {
                return -231472095;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Read;", "Lio/ktor/utils/io/ByteChannel$Slot$Task;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Read implements Task {
            public final zz0 b;
            public final Throwable c;

            public Read(zz0 zz0Var) {
                this.b = zz0Var;
                String property = System.getProperty("io.ktor.development");
                if (property == null || !Boolean.parseBoolean(property)) {
                    return;
                }
                String string = Integer.toString(zz0Var.hashCode(), CharsKt.checkRadix(16));
                string.getClass();
                Throwable th = new Throwable("ReadTask 0x".concat(string));
                nd3.b(th);
                this.c = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public final void a(Throwable th) {
                Object objH;
                Continuation continuationC = c();
                if (th != null) {
                    px8 px8Var = Result.Companion;
                    objH = y02.h(th);
                } else {
                    Slot.a.getClass();
                    objH = Companion.c;
                }
                ((zz0) continuationC).resumeWith(objH);
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            /* JADX INFO: renamed from: b, reason: from getter */
            public final Throwable getC() {
                return this.c;
            }

            public final Continuation c() {
                return this.b;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public final void resume() {
                Continuation continuationC = c();
                Slot.a.getClass();
                ((zz0) continuationC).resumeWith(Companion.c);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Task;", "Lio/ktor/utils/io/ByteChannel$Slot;", "Lio/ktor/utils/io/ByteChannel$Slot$Read;", "Lio/ktor/utils/io/ByteChannel$Slot$Write;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface Task extends Slot {

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class DefaultImpls {
            }

            void a(Throwable th);

            /* JADX INFO: renamed from: b */
            Throwable getC();

            void resume();
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Write;", "Lio/ktor/utils/io/ByteChannel$Slot$Task;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Write implements Task {
            public final zz0 b;
            public final Throwable c;

            public Write(zz0 zz0Var) {
                this.b = zz0Var;
                String property = System.getProperty("io.ktor.development");
                if (property == null || !Boolean.parseBoolean(property)) {
                    return;
                }
                String string = Integer.toString(zz0Var.hashCode(), CharsKt.checkRadix(16));
                string.getClass();
                Throwable th = new Throwable("WriteTask 0x".concat(string));
                nd3.b(th);
                this.c = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public final void a(Throwable th) {
                Object objH;
                Continuation continuationC = c();
                if (th != null) {
                    px8 px8Var = Result.Companion;
                    objH = y02.h(th);
                } else {
                    Slot.a.getClass();
                    objH = Companion.c;
                }
                ((zz0) continuationC).resumeWith(objH);
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            /* JADX INFO: renamed from: b, reason: from getter */
            public final Throwable getC() {
                return this.c;
            }

            public final Continuation c() {
                return this.b;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public final void resume() {
                Continuation continuationC = c();
                Slot.a.getClass();
                ((zz0) continuationC).resumeWith(Companion.c);
            }
        }
    }

    static {
        Unsafe unsafe = cy5.a;
        j = unsafe.objectFieldOffset(ByteChannel.class.getDeclaredField("suspensionSlot"));
        f3308h = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "_closedCause");
        f3309i = unsafe.objectFieldOffset(ByteChannel.class.getDeclaredField("_closedCause"));
    }

    public ByteChannel(boolean z) {
        this.b = z;
        this.c = new at0();
        this.d = new Object();
        this.suspensionSlot = Slot.Empty.b;
        this.e = new at0();
        this.f = new at0();
        this._closedCause = null;
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        ByteChannel byteChannel;
        if (this._closedCause != null) {
            return;
        }
        CloseToken closeToken = new CloseToken(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3308h;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = cy5.a;
            long j2 = f3309i;
            byteChannel = this;
            if (unsafe.compareAndSwapObject(byteChannel, j2, (Object) null, closeToken) || unsafe.getObjectVolatile(byteChannel, j2) != null) {
                break;
            } else {
                this = byteChannel;
            }
        }
        byteChannel.k(closeToken.a(CloseToken$wrapCause$1.INSTANCE));
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            return closeToken.a(CloseToken$wrapCause$1.INSTANCE);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object c(Continuation continuation) throws Throwable {
        ByteChannel$flush$1 byteChannel$flush$1;
        ByteChannel byteChannel;
        Slot slot;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Slot.Empty empty;
        Unsafe unsafe;
        long j2;
        if (continuation instanceof ByteChannel$flush$1) {
            byteChannel$flush$1 = (ByteChannel$flush$1) continuation;
            int i2 = byteChannel$flush$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteChannel$flush$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteChannel$flush$1 = new ByteChannel$flush$1(this, continuation);
            }
        } else {
            byteChannel$flush$1 = new ByteChannel$flush$1(this, continuation);
        }
        Object obj = byteChannel$flush$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteChannel$flush$1.label;
        if (i3 == 0) {
            b.b(obj);
            Throwable thB = b();
            if (thB != null) {
                throw thB;
            }
            l();
            if (this.flushBufferSize < 1048576) {
                return Unit.a;
            }
            byteChannel = this;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ByteChannel byteChannel2 = (ByteChannel) byteChannel$flush$1.L$0;
            b.b(obj);
            byteChannel = byteChannel2;
        }
        while (this.flushBufferSize >= 1048576 && this._closedCause == null) {
            byteChannel$flush$1.L$0 = byteChannel;
            byteChannel$flush$1.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(byteChannel$flush$1));
            zz0Var.v();
            Slot.Write write = new Slot.Write(zz0Var);
            Slot slot2 = (Slot) byteChannel.suspensionSlot;
            boolean z = slot2 instanceof Slot.Closed;
            if (z) {
                if (slot2 instanceof Slot.Write) {
                    Slot.Task task = (Slot.Task) slot2;
                    task.a(new ConcurrentIOException("write", task.getC()));
                } else if (slot2 instanceof Slot.Task) {
                    ((Slot.Task) slot2).resume();
                } else if (z) {
                    write.a(((Slot.Closed) slot2).b);
                } else if (!Intrinsics.b(slot2, Slot.Empty.b)) {
                    l2c.g();
                    return null;
                }
                if (this.flushBufferSize >= 1048576) {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Write) {
                        atomicReferenceFieldUpdater = g;
                        empty = Slot.Empty.b;
                        do {
                            atomicReferenceFieldUpdater.getClass();
                            unsafe = cy5.a;
                            j2 = j;
                            if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (unsafe.getObjectVolatile(byteChannel, j2) == slot);
                    }
                } else {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Write) {
                        atomicReferenceFieldUpdater = g;
                        empty = Slot.Empty.b;
                        do {
                            atomicReferenceFieldUpdater.getClass();
                            unsafe = cy5.a;
                            j2 = j;
                            if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (unsafe.getObjectVolatile(byteChannel, j2) == slot);
                    }
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = g;
                while (true) {
                    atomicReferenceFieldUpdater2.getClass();
                    Unsafe unsafe2 = cy5.a;
                    long j3 = j;
                    if (unsafe2.compareAndSwapObject(byteChannel, j3, slot2, write)) {
                        if (slot2 instanceof Slot.Write) {
                            Slot.Task task2 = (Slot.Task) slot2;
                            task2.a(new ConcurrentIOException("write", task2.getC()));
                        } else if (slot2 instanceof Slot.Task) {
                            ((Slot.Task) slot2).resume();
                        } else if (z) {
                            write.a(((Slot.Closed) slot2).b);
                        } else if (!Intrinsics.b(slot2, Slot.Empty.b)) {
                            l2c.g();
                            return null;
                        }
                        if (this.flushBufferSize >= 1048576 || this._closedCause != null) {
                            slot = (Slot) byteChannel.suspensionSlot;
                            if (slot instanceof Slot.Write) {
                                atomicReferenceFieldUpdater = g;
                                empty = Slot.Empty.b;
                                do {
                                    atomicReferenceFieldUpdater.getClass();
                                    unsafe = cy5.a;
                                    j2 = j;
                                    if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                                        ((Slot.Task) slot).resume();
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(byteChannel, j2) == slot);
                            }
                        }
                    } else if (unsafe2.getObjectVolatile(byteChannel, j3) != slot2) {
                        write.resume();
                    }
                }
            }
            Object objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(byteChannel$flush$1);
            }
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object d(Continuation continuation) {
        ByteChannel$flushAndClose$1 byteChannel$flushAndClose$1;
        if (continuation instanceof ByteChannel$flushAndClose$1) {
            byteChannel$flushAndClose$1 = (ByteChannel$flushAndClose$1) continuation;
            int i2 = byteChannel$flushAndClose$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteChannel$flushAndClose$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteChannel$flushAndClose$1 = new ByteChannel$flushAndClose$1(this, continuation);
            }
        } else {
            byteChannel$flushAndClose$1 = new ByteChannel$flushAndClose$1(this, continuation);
        }
        Object obj = byteChannel$flushAndClose$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteChannel$flushAndClose$1.label;
        try {
            if (i3 == 0) {
                b.b(obj);
                px8 px8Var = Result.Companion;
                byteChannel$flushAndClose$1.label = 1;
                if (c(byteChannel$flushAndClose$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            Result.m806constructorimpl(Unit.a);
            while (true) {
                f3308h.getClass();
                Unsafe unsafe = cy5.a;
                long j2 = f3309i;
                ByteChannel byteChannel = this;
                if (unsafe.compareAndSwapObject(byteChannel, j2, (Object) null, CloseTokenKt.a)) {
                    byteChannel.k(null);
                    return Unit.a;
                }
                if (unsafe.getObjectVolatile(byteChannel, j2) != null) {
                    return Unit.a;
                }
                this = byteChannel;
            }
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean e() {
        return this._closedCause != null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final at0 f() throws Throwable {
        if (!e()) {
            return this.f;
        }
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            ByteChannel$writeBuffer$1 byteChannel$writeBuffer$1 = ByteChannel$writeBuffer$1.INSTANCE;
            byteChannel$writeBuffer$1.getClass();
            Throwable thA = closeToken.a(byteChannel$writeBuffer$1);
            if (thA != null) {
                throw thA;
            }
        }
        throw new ClosedWriteChannelException(null, 1, null);
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: g */
    public final at0 getE() throws Throwable {
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            ByteChannel$readBuffer$1 byteChannel$readBuffer$1 = ByteChannel$readBuffer$1.INSTANCE;
            byteChannel$readBuffer$1.getClass();
            Throwable thA = closeToken.a(byteChannel$readBuffer$1);
            if (thA != null) {
                throw thA;
            }
        }
        if (this.e.exhausted()) {
            m();
        }
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd A[SYNTHETIC] */
    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object h(int i2, ContinuationImpl continuationImpl) throws Throwable {
        ByteChannel$awaitContent$1 byteChannel$awaitContent$1;
        int i3;
        ByteChannel byteChannel;
        Slot slot;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Slot.Empty empty;
        Unsafe unsafe;
        long j2;
        Object objS;
        if (continuationImpl instanceof ByteChannel$awaitContent$1) {
            byteChannel$awaitContent$1 = (ByteChannel$awaitContent$1) continuationImpl;
            int i4 = byteChannel$awaitContent$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannel$awaitContent$1.label = i4 - Integer.MIN_VALUE;
            } else {
                byteChannel$awaitContent$1 = new ByteChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            byteChannel$awaitContent$1 = new ByteChannel$awaitContent$1(this, continuationImpl);
        }
        Object obj = byteChannel$awaitContent$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = byteChannel$awaitContent$1.label;
        if (i5 == 0) {
            b.b(obj);
            Throwable thB = b();
            if (thB != null) {
                throw thB;
            }
            i3 = i2;
            if (this.e.c >= i3) {
                return Boxing.boxBoolean(true);
            }
            byteChannel = this;
        } else {
            if (i5 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = byteChannel$awaitContent$1.I$0;
            ByteChannel byteChannel2 = (ByteChannel) byteChannel$awaitContent$1.L$0;
            b.b(obj);
            i3 = i6;
            byteChannel = byteChannel2;
        }
        do {
            long j3 = i3;
            if (((long) this.flushBufferSize) + this.e.c >= j3 || this._closedCause != null) {
                if (this.e.c < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                    m();
                }
                return Boxing.boxBoolean(this.e.c >= j3);
            }
            byteChannel$awaitContent$1.L$0 = byteChannel;
            byteChannel$awaitContent$1.I$0 = i3;
            byteChannel$awaitContent$1.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(byteChannel$awaitContent$1));
            zz0Var.v();
            Slot.Read read = new Slot.Read(zz0Var);
            Slot slot2 = (Slot) byteChannel.suspensionSlot;
            boolean z = slot2 instanceof Slot.Closed;
            if (z) {
                if (slot2 instanceof Slot.Read) {
                    Slot.Task task = (Slot.Task) slot2;
                    task.a(new ConcurrentIOException("read", task.getC()));
                } else if (slot2 instanceof Slot.Task) {
                    ((Slot.Task) slot2).resume();
                } else if (z) {
                    read.a(((Slot.Closed) slot2).b);
                } else if (!Intrinsics.b(slot2, Slot.Empty.b)) {
                    l2c.g();
                    return null;
                }
                if (((long) this.flushBufferSize) + this.e.c < j3) {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Read) {
                        atomicReferenceFieldUpdater = g;
                        empty = Slot.Empty.b;
                        do {
                            atomicReferenceFieldUpdater.getClass();
                            unsafe = cy5.a;
                            j2 = j;
                            if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (unsafe.getObjectVolatile(byteChannel, j2) == slot);
                    }
                } else {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Read) {
                        atomicReferenceFieldUpdater = g;
                        empty = Slot.Empty.b;
                        do {
                            atomicReferenceFieldUpdater.getClass();
                            unsafe = cy5.a;
                            j2 = j;
                            if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (unsafe.getObjectVolatile(byteChannel, j2) == slot);
                    }
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = g;
                while (true) {
                    atomicReferenceFieldUpdater2.getClass();
                    Unsafe unsafe2 = cy5.a;
                    long j4 = j;
                    if (unsafe2.compareAndSwapObject(byteChannel, j4, slot2, read)) {
                        if (slot2 instanceof Slot.Read) {
                            Slot.Task task2 = (Slot.Task) slot2;
                            task2.a(new ConcurrentIOException("read", task2.getC()));
                        } else if (slot2 instanceof Slot.Task) {
                            ((Slot.Task) slot2).resume();
                        } else if (z) {
                            read.a(((Slot.Closed) slot2).b);
                        } else if (!Intrinsics.b(slot2, Slot.Empty.b)) {
                            l2c.g();
                            return null;
                        }
                        if (((long) this.flushBufferSize) + this.e.c < j3 || this._closedCause != null) {
                            slot = (Slot) byteChannel.suspensionSlot;
                            if (slot instanceof Slot.Read) {
                                atomicReferenceFieldUpdater = g;
                                empty = Slot.Empty.b;
                                do {
                                    atomicReferenceFieldUpdater.getClass();
                                    unsafe = cy5.a;
                                    j2 = j;
                                    if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                                        ((Slot.Task) slot).resume();
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(byteChannel, j2) == slot);
                            }
                        }
                    } else if (unsafe2.getObjectVolatile(byteChannel, j4) != slot2) {
                        read.resume();
                    }
                }
            }
            objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(byteChannel$awaitContent$1);
            }
        } while (objS != coroutine_suspended);
        return coroutine_suspended;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean i() {
        if (b() == null) {
            return e() && this.flushBufferSize == 0 && this.e.exhausted();
        }
        return true;
    }

    public final void j() {
        l();
        while (true) {
            f3308h.getClass();
            Unsafe unsafe = cy5.a;
            long j2 = f3309i;
            ByteChannel byteChannel = this;
            if (unsafe.compareAndSwapObject(byteChannel, j2, (Object) null, CloseTokenKt.a)) {
                byteChannel.k(null);
                return;
            } else if (unsafe.getObjectVolatile(byteChannel, j2) != null) {
                return;
            } else {
                this = byteChannel;
            }
        }
    }

    public final void k(Throwable th) {
        Slot.Closed closed;
        if (th != null) {
            closed = new Slot.Closed(th);
        } else {
            Slot.a.getClass();
            closed = Slot.Companion.b;
        }
        g.getClass();
        Slot slot = (Slot) cy5.a.getAndSetObject(this, j, closed);
        if (slot instanceof Slot.Task) {
            ((Slot.Task) slot).a(th);
        }
    }

    public final void l() {
        if (this.f.exhausted()) {
            return;
        }
        synchronized (this.d) {
            at0 at0Var = this.f;
            int i2 = (int) at0Var.c;
            this.c.k(at0Var);
            this.flushBufferSize += i2;
            Unit unit = Unit.a;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if (!(slot instanceof Slot.Read)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        Slot.Empty empty = Slot.Empty.b;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = cy5.a;
            long j2 = j;
            ByteChannel byteChannel = this;
            if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                ((Slot.Task) slot).resume();
                return;
            } else if (unsafe.getObjectVolatile(byteChannel, j2) != slot) {
                return;
            } else {
                this = byteChannel;
            }
        }
    }

    public final void m() {
        synchronized (this.d) {
            this.c.m(this.e);
            this.flushBufferSize = 0;
            Unit unit = Unit.a;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if (!(slot instanceof Slot.Write)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        Slot.Empty empty = Slot.Empty.b;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = cy5.a;
            long j2 = j;
            ByteChannel byteChannel = this;
            if (unsafe.compareAndSwapObject(byteChannel, j2, slot, empty)) {
                ((Slot.Task) slot).resume();
                return;
            } else if (unsafe.getObjectVolatile(byteChannel, j2) != slot) {
                return;
            } else {
                this = byteChannel;
            }
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }

    public ByteChannel() {
        this(false);
    }
}

package io.ktor.network.sockets;

import defpackage.cy5;
import defpackage.fb9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.ls1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.zg0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/network/sockets/DatagramSendChannel;", "Lfb9;", "Lio/ktor/network/sockets/Datagram;", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DatagramSendChannel implements fb9 {

    @NotNull
    private volatile /* synthetic */ int closed;

    @NotNull
    private volatile /* synthetic */ Object closedCause;

    @NotNull
    private volatile /* synthetic */ Object onCloseHandler;
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(DatagramSendChannel.class, Object.class, "onCloseHandler");
    public static final /* synthetic */ long c = cy5.a.objectFieldOffset(DatagramSendChannel.class.getDeclaredField("onCloseHandler"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(DatagramSendChannel.class, "closed");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.fb9
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object x(Datagram datagram, Continuation continuation) throws Throwable {
        DatagramSendChannel$send$1 datagramSendChannel$send$1;
        Throwable th;
        Mutex mutex;
        if (continuation instanceof DatagramSendChannel$send$1) {
            datagramSendChannel$send$1 = (DatagramSendChannel$send$1) continuation;
            int i2 = datagramSendChannel$send$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                datagramSendChannel$send$1.label = i2 - Integer.MIN_VALUE;
            } else {
                datagramSendChannel$send$1 = new DatagramSendChannel$send$1(this, continuation);
            }
        } else {
            datagramSendChannel$send$1 = new DatagramSendChannel$send$1(this, continuation);
        }
        Object obj = datagramSendChannel$send$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = datagramSendChannel$send$1.label;
        if (i3 == 0) {
            b.b(obj);
            datagramSendChannel$send$1.L$0 = datagram;
            datagramSendChannel$send$1.L$1 = null;
            datagramSendChannel$send$1.label = 1;
            throw null;
        }
        if (i3 == 1) {
            Mutex mutex2 = (Mutex) datagramSendChannel$send$1.L$1;
            Datagram datagram2 = (Datagram) datagramSendChannel$send$1.L$0;
            b.b(obj);
            try {
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                try {
                    DatagramSendChannel$send$2$1 datagramSendChannel$send$2$1 = new DatagramSendChannel$send$2$1(datagram2, this, null);
                    datagramSendChannel$send$1.L$0 = mutex2;
                    datagramSendChannel$send$1.L$1 = null;
                    datagramSendChannel$send$1.label = 2;
                    if (ki1.S(u82Var, datagramSendChannel$send$2$1, datagramSendChannel$send$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex2;
                } catch (Throwable th2) {
                    th = th2;
                    mutex = mutex2;
                    mutex.b(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) datagramSendChannel$send$1.L$0;
            try {
                b.b(obj);
            } catch (Throwable th4) {
                th = th4;
                mutex.b(null);
                throw th;
            }
        }
        Unit unit = Unit.a;
        mutex.b(null);
        return Unit.a;
    }

    @Override // defpackage.fb9
    public final void e(Function1 function1) {
        String str;
        ls1 ls1Var = DatagramSendChannelKt.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = cy5.a;
            long j = c;
            DatagramSendChannel datagramSendChannel = this;
            Function1 function2 = function1;
            if (unsafe.compareAndSwapObject(datagramSendChannel, j, (Object) null, function2)) {
                return;
            }
            if (unsafe.getObjectVolatile(datagramSendChannel, j) != null) {
                Object obj = datagramSendChannel.onCloseHandler;
                ls1 ls1Var2 = DatagramSendChannelKt.a;
                if (obj != ls1Var2) {
                    Function1 function3 = (Function1) datagramSendChannel.onCloseHandler;
                    if (function3 == ls1Var) {
                        str = "Another handler was already registered and successfully invoked";
                    } else {
                        str = "Another handler was already registered: " + function3;
                    }
                    j2b.h(str);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                while (true) {
                    atomicReferenceFieldUpdater2.getClass();
                    Unsafe unsafe2 = cy5.a;
                    long j2 = c;
                    if (unsafe2.compareAndSwapObject(datagramSendChannel, j2, ls1Var2, ls1Var)) {
                        function2.invoke(datagramSendChannel.closedCause);
                        return;
                    } else if (unsafe2.getObjectVolatile(datagramSendChannel, j2) != ls1Var2) {
                        zg0.p("Failed requirement.");
                        return;
                    }
                }
            } else {
                this = datagramSendChannel;
                function1 = function2;
            }
        }
    }

    @Override // defpackage.fb9
    public final Object f(Object obj) {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    @Override // defpackage.fb9
    public final boolean g() {
        return this.closed;
    }

    @Override // defpackage.fb9
    public final boolean v(Throwable th) {
        if (!b.compareAndSet(this, 0, 1)) {
            return false;
        }
        this.closedCause = null;
        throw null;
    }
}

package io.ktor.utils.io;

import defpackage.at0;
import defpackage.cy5;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/SinkByteWriteChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SinkByteWriteChannel implements ByteWriteChannel {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(SinkByteWriteChannel.class, Object.class, "closed");
    public static final /* synthetic */ long c = cy5.a.objectFieldOffset(SinkByteWriteChannel.class.getDeclaredField("closed"));

    @NotNull
    volatile /* synthetic */ Object closed;

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        CloseToken closeToken = th == null ? CloseTokenKt.a : new CloseToken(th);
        while (true) {
            b.getClass();
            Unsafe unsafe = cy5.a;
            long j = c;
            SinkByteWriteChannel sinkByteWriteChannel = this;
            if (unsafe.compareAndSwapObject(sinkByteWriteChannel, j, (Object) null, closeToken) || unsafe.getObjectVolatile(sinkByteWriteChannel, j) != null) {
                return;
            } else {
                this = sinkByteWriteChannel;
            }
        }
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        CloseToken closeToken = (CloseToken) this.closed;
        if (closeToken != null) {
            return closeToken.a(CloseToken$wrapCause$1.INSTANCE);
        }
        return null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object c(Continuation continuation) throws Throwable {
        f();
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object d(Continuation continuation) throws Throwable {
        f();
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean e() {
        return this.closed != null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final at0 f() throws Throwable {
        if (!e()) {
            return null;
        }
        Throwable thB = b();
        if (thB == null) {
            throw new IOException("Channel is closed for write");
        }
        throw thB;
    }
}

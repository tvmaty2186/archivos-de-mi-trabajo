package io.ktor.utils.io;

import defpackage.at0;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteWriteChannelKt {
    public static final void a(ByteWriteChannel byteWriteChannel) throws Throwable {
        byteWriteChannel.getClass();
        ByteWriteChannelOperationsKt.b(new ByteWriteChannelKt$close$1(byteWriteChannel));
    }

    public static final Object b(ByteWriteChannel byteWriteChannel, ContinuationImpl continuationImpl) {
        byteWriteChannel.getClass();
        Throwable thB = byteWriteChannel.b();
        if (thB != null) {
            throw thB;
        }
        ByteChannel byteChannel = byteWriteChannel instanceof ByteChannel ? (ByteChannel) byteWriteChannel : null;
        if (byteChannel == null || !byteChannel.b) {
            at0 at0VarF = byteWriteChannel.f();
            at0VarF.getClass();
            if (((int) at0VarF.c) < 1048576) {
                return Unit.a;
            }
        }
        Object objC = byteWriteChannel.c(continuationImpl);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }
}

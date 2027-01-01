package io.ktor.utils.io;

import defpackage.at0;
import defpackage.gf8;
import defpackage.m55;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteWriteChannelOperations_jvmKt {
    public static final Object a(ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, ContinuationImpl continuationImpl) {
        at0 at0VarF = byteWriteChannel.f();
        at0VarF.getClass();
        byteBuffer.getClass();
        gf8.V(at0VarF, byteBuffer);
        Object objC = byteWriteChannel.c(continuationImpl);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }
}

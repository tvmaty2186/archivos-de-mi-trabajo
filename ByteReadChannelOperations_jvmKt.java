package io.ktor.utils.io;

import defpackage.gha;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.qv0;
import defpackage.sa2;
import defpackage.y02;
import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadChannelOperations_jvmKt {
    /* JADX WARN: Code duplicated, block: B:40:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d2 -> B:38:0x00d9). Please report as a decompilation issue!!! */
    public static final Object a(ByteReadChannel byteReadChannel, FileChannel fileChannel, long j, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperations_jvmKt$copyTo$1 byteReadChannelOperations_jvmKt$copyTo$1;
        Ref$LongRef ref$LongRef;
        Function1 qv0Var;
        Throwable thB;
        ByteReadChannel byteReadChannel2;
        ByteReadChannel byteReadChannel3;
        Function1 function1;
        Ref$LongRef ref$LongRef2;
        long j2;
        if (continuationImpl instanceof ByteReadChannelOperations_jvmKt$copyTo$1) {
            byteReadChannelOperations_jvmKt$copyTo$1 = (ByteReadChannelOperations_jvmKt$copyTo$1) continuationImpl;
            int i2 = byteReadChannelOperations_jvmKt$copyTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperations_jvmKt$copyTo$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperations_jvmKt$copyTo$1 = new ByteReadChannelOperations_jvmKt$copyTo$1(continuationImpl);
            }
        } else {
            byteReadChannelOperations_jvmKt$copyTo$1 = new ByteReadChannelOperations_jvmKt$copyTo$1(continuationImpl);
        }
        Object obj = byteReadChannelOperations_jvmKt$copyTo$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperations_jvmKt$copyTo$1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                int i4 = byteReadChannelOperations_jvmKt$copyTo$1.I$0;
                long j3 = byteReadChannelOperations_jvmKt$copyTo$1.J$0;
                ByteReadChannel byteReadChannel4 = (ByteReadChannel) byteReadChannelOperations_jvmKt$copyTo$1.L$3;
                qv0Var = (Function1) byteReadChannelOperations_jvmKt$copyTo$1.L$2;
                Ref$LongRef ref$LongRef3 = (Ref$LongRef) byteReadChannelOperations_jvmKt$copyTo$1.L$1;
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) byteReadChannelOperations_jvmKt$copyTo$1.L$0;
                b.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    StringBuilder sbM = js1.m(i4, "Not enough bytes available: required ", " but ");
                    sbM.append(ByteReadChannelOperationsKt.f(byteReadChannel4));
                    sbM.append(" available");
                    throw new EOFException(sbM.toString());
                }
                ByteReadPacketExtensions_jvmKt.a(byteReadChannel4.getE(), qv0Var);
                j = j3;
                ref$LongRef = ref$LongRef3;
                byteReadChannel = byteReadChannel5;
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = byteReadChannelOperations_jvmKt$copyTo$1.J$0;
                byteReadChannel3 = (ByteReadChannel) byteReadChannelOperations_jvmKt$copyTo$1.L$3;
                function1 = (Function1) byteReadChannelOperations_jvmKt$copyTo$1.L$2;
                ref$LongRef2 = (Ref$LongRef) byteReadChannelOperations_jvmKt$copyTo$1.L$1;
                byteReadChannel2 = (ByteReadChannel) byteReadChannelOperations_jvmKt$copyTo$1.L$0;
                b.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                ByteReadPacketExtensions_jvmKt.a(byteReadChannel3.getE(), function1);
            }
            ref$LongRef = ref$LongRef2;
            qv0Var = function1;
            j = j2;
            byteReadChannel = byteReadChannel2;
        } else {
            b.b(obj);
            if (j < 0) {
                gha.i(y02.i(j, "Limit shouldn't be negative: "));
                return null;
            }
            if (byteReadChannel.i()) {
                Throwable thB2 = byteReadChannel.b();
                if (thB2 == null) {
                    return Boxing.boxLong(0L);
                }
                throw thB2;
            }
            ref$LongRef = new Ref$LongRef();
            qv0Var = new qv0(j, ref$LongRef, fileChannel);
        }
        if (ref$LongRef.element < j || byteReadChannel.i()) {
            thB = byteReadChannel.b();
            if (thB == null) {
                return Boxing.boxLong(ref$LongRef.element);
            }
            throw thB;
        }
        byteReadChannelOperations_jvmKt$copyTo$1.L$0 = byteReadChannel;
        byteReadChannelOperations_jvmKt$copyTo$1.L$1 = ref$LongRef;
        byteReadChannelOperations_jvmKt$copyTo$1.L$2 = qv0Var;
        byteReadChannelOperations_jvmKt$copyTo$1.L$3 = byteReadChannel;
        byteReadChannelOperations_jvmKt$copyTo$1.J$0 = j;
        byteReadChannelOperations_jvmKt$copyTo$1.label = 2;
        Object objH = byteReadChannel.h(1, byteReadChannelOperations_jvmKt$copyTo$1);
        if (objH == coroutine_suspended) {
            return coroutine_suspended;
        }
        byteReadChannel2 = byteReadChannel;
        long j4 = j;
        byteReadChannel3 = byteReadChannel2;
        function1 = qv0Var;
        ref$LongRef2 = ref$LongRef;
        obj = objH;
        j2 = j4;
        if (((Boolean) obj).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.a(byteReadChannel3.getE(), function1);
        }
        ref$LongRef = ref$LongRef2;
        qv0Var = function1;
        j = j2;
        byteReadChannel = byteReadChannel2;
        if (ref$LongRef.element < j) {
        }
        thB = byteReadChannel.b();
        if (thB == null) {
            return Boxing.boxLong(ref$LongRef.element);
        }
        throw thB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, ContinuationImpl continuationImpl) {
        ByteReadChannelOperations_jvmKt$readAvailable$1 byteReadChannelOperations_jvmKt$readAvailable$1;
        if (continuationImpl instanceof ByteReadChannelOperations_jvmKt$readAvailable$1) {
            byteReadChannelOperations_jvmKt$readAvailable$1 = (ByteReadChannelOperations_jvmKt$readAvailable$1) continuationImpl;
            int i2 = byteReadChannelOperations_jvmKt$readAvailable$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperations_jvmKt$readAvailable$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperations_jvmKt$readAvailable$1 = new ByteReadChannelOperations_jvmKt$readAvailable$1(continuationImpl);
            }
        } else {
            byteReadChannelOperations_jvmKt$readAvailable$1 = new ByteReadChannelOperations_jvmKt$readAvailable$1(continuationImpl);
        }
        Object obj = byteReadChannelOperations_jvmKt$readAvailable$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperations_jvmKt$readAvailable$1.label;
        if (i3 == 0) {
            b.b(obj);
            if (byteReadChannel.i()) {
                return Boxing.boxInt(-1);
            }
            if (byteReadChannel.getE().exhausted()) {
                byteReadChannelOperations_jvmKt$readAvailable$1.L$0 = byteReadChannel;
                byteReadChannelOperations_jvmKt$readAvailable$1.L$1 = byteBuffer;
                byteReadChannelOperations_jvmKt$readAvailable$1.label = 1;
                if (byteReadChannel.h(1, byteReadChannelOperations_jvmKt$readAvailable$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteBuffer = (ByteBuffer) byteReadChannelOperations_jvmKt$readAvailable$1.L$1;
            byteReadChannel = (ByteReadChannel) byteReadChannelOperations_jvmKt$readAvailable$1.L$0;
            b.b(obj);
        }
        return byteReadChannel.i() ? Boxing.boxInt(-1) : Boxing.boxInt(sa2.N(byteReadChannel.getE(), byteBuffer));
    }
}

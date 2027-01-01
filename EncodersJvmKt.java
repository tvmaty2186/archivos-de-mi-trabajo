package io.ktor.util;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EncodersJvmKt {
    public static final EncodersJvmKt$Deflate$1 a = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$Deflate$1
    };
    public static final EncodersJvmKt$GZip$1 b = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$GZip$1
    };

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Inflater inflater, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, CRC32 crc32, ContinuationImpl continuationImpl) throws DataFormatException {
        EncodersJvmKt$inflateTo$1 encodersJvmKt$inflateTo$1;
        int iInflate;
        if (continuationImpl instanceof EncodersJvmKt$inflateTo$1) {
            encodersJvmKt$inflateTo$1 = (EncodersJvmKt$inflateTo$1) continuationImpl;
            int i2 = encodersJvmKt$inflateTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                encodersJvmKt$inflateTo$1.label = i2 - Integer.MIN_VALUE;
            } else {
                encodersJvmKt$inflateTo$1 = new EncodersJvmKt$inflateTo$1(continuationImpl);
            }
        } else {
            encodersJvmKt$inflateTo$1 = new EncodersJvmKt$inflateTo$1(continuationImpl);
        }
        Object obj = encodersJvmKt$inflateTo$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = encodersJvmKt$inflateTo$1.label;
        if (i3 == 0) {
            b.b(obj);
            byteBuffer.clear();
            iInflate = inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + iInflate);
            byteBuffer.flip();
            DeflaterKt.e(crc32, byteBuffer);
            encodersJvmKt$inflateTo$1.I$0 = iInflate;
            encodersJvmKt$inflateTo$1.label = 1;
            if (ByteWriteChannelOperations_jvmKt.a(byteWriteChannel, byteBuffer, encodersJvmKt$inflateTo$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iInflate = encodersJvmKt$inflateTo$1.I$0;
            b.b(obj);
        }
        return Boxing.boxInt(iInflate);
    }
}

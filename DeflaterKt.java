package io.ktor.util;

import defpackage.j2b;
import defpackage.m55;
import defpackage.zg0;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import java.nio.ByteBuffer;
import java.util.zip.Checksum;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeflaterKt {
    public static final byte[] a = new byte[7];

    /* JADX WARN: Code duplicated, block: B:58:0x0170 A[Catch: all -> 0x01fc, TRY_LEAVE, TryCatch #6 {all -> 0x01fc, blocks: (B:85:0x022b, B:56:0x016a, B:58:0x0170, B:78:0x01ff, B:80:0x0205, B:92:0x0253), top: B:106:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x019e A[Catch: all -> 0x01e7, TryCatch #3 {all -> 0x01e7, blocks: (B:62:0x0196, B:64:0x019e, B:66:0x01aa, B:73:0x01ed, B:74:0x01f4), top: B:100:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01aa A[Catch: all -> 0x01e7, TryCatch #3 {all -> 0x01e7, blocks: (B:62:0x0196, B:64:0x019e, B:66:0x01aa, B:73:0x01ed, B:74:0x01f4), top: B:100:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01df  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ed A[Catch: all -> 0x01e7, TryCatch #3 {all -> 0x01e7, blocks: (B:62:0x0196, B:64:0x019e, B:66:0x01aa, B:73:0x01ed, B:74:0x01f4), top: B:100:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00e4: MOVE (r1 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:229), block:B:37:0x00e1 */
    /* JADX WARN: Path cross not found for [B:95:0x002e, B:41:0x010d], limit reached: 107 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v24, types: [io.ktor.utils.io.pool.ObjectPool] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r21v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01f5 -> B:106:0x016a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(io.ktor.utils.io.ByteReadChannel r19, io.ktor.utils.io.ByteWriteChannel r20, boolean r21, io.ktor.utils.io.pool.ObjectPool r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.a(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, boolean, io.ktor.utils.io.pool.ObjectPool, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(ByteWriteChannel byteWriteChannel, Deflater deflater, ByteBuffer byteBuffer, Function0 function0, ContinuationImpl continuationImpl) {
        DeflaterKt$deflateWhile$1 deflaterKt$deflateWhile$1;
        if (continuationImpl instanceof DeflaterKt$deflateWhile$1) {
            deflaterKt$deflateWhile$1 = (DeflaterKt$deflateWhile$1) continuationImpl;
            int i2 = deflaterKt$deflateWhile$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deflaterKt$deflateWhile$1.label = i2 - Integer.MIN_VALUE;
            } else {
                deflaterKt$deflateWhile$1 = new DeflaterKt$deflateWhile$1(continuationImpl);
            }
        } else {
            deflaterKt$deflateWhile$1 = new DeflaterKt$deflateWhile$1(continuationImpl);
        }
        Object obj = deflaterKt$deflateWhile$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = deflaterKt$deflateWhile$1.label;
        if (i3 == 0) {
            b.b(obj);
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function0 function1 = (Function0) deflaterKt$deflateWhile$1.L$3;
            ByteBuffer byteBuffer2 = (ByteBuffer) deflaterKt$deflateWhile$1.L$2;
            Deflater deflater2 = (Deflater) deflaterKt$deflateWhile$1.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) deflaterKt$deflateWhile$1.L$0;
            b.b(obj);
            function0 = function1;
            byteWriteChannel = byteWriteChannel2;
            byteBuffer = byteBuffer2;
            deflater = deflater2;
        }
        while (((Boolean) function0.invoke()).booleanValue()) {
            byteBuffer.clear();
            if (byteBuffer.hasRemaining()) {
                byteBuffer.position(byteBuffer.position() + deflater.deflate(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining()));
            }
            byteBuffer.flip();
            deflaterKt$deflateWhile$1.L$0 = byteWriteChannel;
            deflaterKt$deflateWhile$1.L$1 = deflater;
            deflaterKt$deflateWhile$1.L$2 = byteBuffer;
            deflaterKt$deflateWhile$1.L$3 = function0;
            deflaterKt$deflateWhile$1.label = 1;
            if (ByteWriteChannelOperations_jvmKt.a(byteWriteChannel, byteBuffer, deflaterKt$deflateWhile$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r7, io.ktor.util.DeflaterKt.a, 0, 7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(io.ktor.utils.io.ByteWriteChannel r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.util.DeflaterKt$putGzipHeader$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = (io.ktor.util.DeflaterKt$putGzipHeader$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = new io.ktor.util.DeflaterKt$putGzipHeader$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.b.b(r8)
            goto L76
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r3
        L36:
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r7 = (io.ktor.utils.io.ByteWriteChannel) r7
            kotlin.b.b(r8)
            goto L67
        L3e:
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r7 = (io.ktor.utils.io.ByteWriteChannel) r7
            kotlin.b.b(r8)
            goto L5a
        L46:
            kotlin.b.b(r8)
            r8 = -29921(0xffffffffffff8b1f, float:NaN)
            short r8 = java.lang.Short.reverseBytes(r8)
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r8 = io.ktor.utils.io.ByteWriteChannelOperationsKt.h(r7, r8, r0)
            if (r8 != r1) goto L5a
            goto L75
        L5a:
            r0.L$0 = r7
            r0.label = r5
            r8 = 8
            java.lang.Object r8 = io.ktor.utils.io.ByteWriteChannelOperationsKt.c(r7, r8, r0)
            if (r8 != r1) goto L67
            goto L75
        L67:
            r0.L$0 = r3
            r0.label = r4
            r8 = 0
            r2 = 7
            byte[] r3 = io.ktor.util.DeflaterKt.a
            java.lang.Object r7 = io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r7, r3, r8, r2, r0)
            if (r7 != r1) goto L76
        L75:
            return r1
        L76:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.c(io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r8, r9, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(io.ktor.utils.io.ByteWriteChannel r8, java.util.zip.CRC32 r9, java.util.zip.Deflater r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.util.DeflaterKt$putGzipTrailer$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = (io.ktor.util.DeflaterKt$putGzipTrailer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = new io.ktor.util.DeflaterKt$putGzipTrailer$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r11)
            goto L6e
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r3
        L33:
            java.lang.Object r8 = r0.L$1
            r10 = r8
            java.util.zip.Deflater r10 = (java.util.zip.Deflater) r10
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.io.ByteWriteChannel) r8
            kotlin.b.b(r11)
            goto L59
        L40:
            kotlin.b.b(r11)
            long r6 = r9.getValue()
            int r9 = (int) r6
            int r9 = java.lang.Integer.reverseBytes(r9)
            r0.L$0 = r8
            r0.L$1 = r10
            r0.label = r5
            java.lang.Object r9 = io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r8, r9, r0)
            if (r9 != r1) goto L59
            goto L6d
        L59:
            int r9 = r10.getTotalIn()
            int r9 = java.lang.Integer.reverseBytes(r9)
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r8 = io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r8, r9, r0)
            if (r8 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.d(io.ktor.utils.io.ByteWriteChannel, java.util.zip.CRC32, java.util.zip.Deflater, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void e(Checksum checksum, ByteBuffer byteBuffer) {
        checksum.getClass();
        byteBuffer.getClass();
        if (!byteBuffer.hasArray()) {
            zg0.p("buffer need to be array-backed");
            return;
        }
        checksum.update(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }
}

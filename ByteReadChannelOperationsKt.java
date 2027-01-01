package io.ktor.utils.io;

import defpackage.at0;
import defpackage.bw0;
import defpackage.fa4;
import defpackage.gq9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.pv0;
import defpackage.r34;
import defpackage.yt9;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadChannelOperationsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ByteReadChannel byteReadChannel, int i2, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$awaitUntilReadable$1 byteReadChannelOperationsKt$awaitUntilReadable$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$awaitUntilReadable$1) {
            byteReadChannelOperationsKt$awaitUntilReadable$1 = (ByteReadChannelOperationsKt$awaitUntilReadable$1) continuationImpl;
            int i3 = byteReadChannelOperationsKt$awaitUntilReadable$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$awaitUntilReadable$1.label = i3 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$awaitUntilReadable$1 = new ByteReadChannelOperationsKt$awaitUntilReadable$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$awaitUntilReadable$1 = new ByteReadChannelOperationsKt$awaitUntilReadable$1(continuationImpl);
        }
        Object objH = byteReadChannelOperationsKt$awaitUntilReadable$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = byteReadChannelOperationsKt$awaitUntilReadable$1.label;
        if (i4 == 0) {
            b.b(objH);
            byteReadChannelOperationsKt$awaitUntilReadable$1.label = 1;
            objH = byteReadChannel.h(i2, byteReadChannelOperationsKt$awaitUntilReadable$1);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objH);
        }
        if (((Boolean) objH).booleanValue()) {
            return Unit.a;
        }
        throw new EOFException("Not enough data available");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #0 {all -> 0x00a6, blocks: (B:27:0x0071, B:29:0x0077, B:38:0x00ac, B:46:0x00c7), top: B:55:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac A[Catch: all -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a6, blocks: (B:27:0x0071, B:29:0x0077, B:38:0x00ac, B:46:0x00c7), top: B:55:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[Catch: all -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a6, blocks: (B:27:0x0071, B:29:0x0077, B:38:0x00ac, B:46:0x00c7), top: B:55:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a3, code lost:
    
        if (r0 == r2) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a3 -> B:20:0x0054). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(io.ktor.utils.io.ByteReadChannel r14, io.ktor.utils.io.ByteWriteChannel r15, kotlin.coroutines.jvm.internal.ContinuationImpl r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.b(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (r1.h(r7, r13) == r2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        if (r0 == r2) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d6 -> B:20:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(io.ktor.utils.io.ByteReadChannel r17, io.ktor.utils.io.ByteWriteChannel r18, long r19, kotlin.coroutines.jvm.internal.ContinuationImpl r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.c(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004c -> B:26:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    public static final Object d(ByteReadChannel byteReadChannel, long j, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$discard$1 byteReadChannelOperationsKt$discard$1;
        long j2;
        ByteReadChannel byteReadChannel2;
        long j3;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$discard$1) {
            byteReadChannelOperationsKt$discard$1 = (ByteReadChannelOperationsKt$discard$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$discard$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$discard$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$discard$1 = new ByteReadChannelOperationsKt$discard$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$discard$1 = new ByteReadChannelOperationsKt$discard$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$discard$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$discard$1.label;
        if (i3 == 0) {
            b.b(obj);
            j2 = j;
            if (j > 0 || byteReadChannel.i()) {
                return Boxing.boxLong(j2 - j);
            }
            if (f(byteReadChannel) == 0) {
                byteReadChannelOperationsKt$discard$1.L$0 = byteReadChannel;
                byteReadChannelOperationsKt$discard$1.J$0 = j2;
                byteReadChannelOperationsKt$discard$1.J$1 = j;
                byteReadChannelOperationsKt$discard$1.label = 1;
                if (byteReadChannel.h(1, byteReadChannelOperationsKt$discard$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteReadChannel2 = byteReadChannel;
                j3 = j;
            }
            long jMin = Math.min(j, ByteReadPacketKt.b(byteReadChannel.getE()));
            ByteReadPacketKt.a(byteReadChannel.getE(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return Boxing.boxLong(j2 - j);
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = byteReadChannelOperationsKt$discard$1.J$1;
        j2 = byteReadChannelOperationsKt$discard$1.J$0;
        byteReadChannel2 = (ByteReadChannel) byteReadChannelOperationsKt$discard$1.L$0;
        b.b(obj);
        long j4 = j3;
        byteReadChannel = byteReadChannel2;
        j = j4;
        long jMin2 = Math.min(j, ByteReadPacketKt.b(byteReadChannel.getE()));
        ByteReadPacketKt.a(byteReadChannel.getE(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return Boxing.boxLong(j2 - j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(ByteReadChannel byteReadChannel, long j, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$discardExact$1 byteReadChannelOperationsKt$discardExact$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$discardExact$1) {
            byteReadChannelOperationsKt$discardExact$1 = (ByteReadChannelOperationsKt$discardExact$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$discardExact$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$discardExact$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$discardExact$1 = new ByteReadChannelOperationsKt$discardExact$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$discardExact$1 = new ByteReadChannelOperationsKt$discardExact$1(continuationImpl);
        }
        Object objD = byteReadChannelOperationsKt$discardExact$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$discardExact$1.label;
        if (i3 == 0) {
            b.b(objD);
            byteReadChannelOperationsKt$discardExact$1.J$0 = j;
            byteReadChannelOperationsKt$discardExact$1.label = 1;
            objD = d(byteReadChannel, j, byteReadChannelOperationsKt$discardExact$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = byteReadChannelOperationsKt$discardExact$1.J$0;
            b.b(objD);
        }
        if (((Number) objD).longValue() >= j) {
            return Unit.a;
        }
        throw new EOFException(ij6.l(j, "Unable to discard ", " bytes"));
    }

    public static final int f(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        at0 e = byteReadChannel.getE();
        e.getClass();
        return (int) e.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(ByteReadChannel byteReadChannel, int i2, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$peek$1 byteReadChannelOperationsKt$peek$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$peek$1) {
            byteReadChannelOperationsKt$peek$1 = (ByteReadChannelOperationsKt$peek$1) continuationImpl;
            int i3 = byteReadChannelOperationsKt$peek$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$peek$1.label = i3 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$peek$1 = new ByteReadChannelOperationsKt$peek$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$peek$1 = new ByteReadChannelOperationsKt$peek$1(continuationImpl);
        }
        Object objH = byteReadChannelOperationsKt$peek$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = byteReadChannelOperationsKt$peek$1.label;
        if (i4 == 0) {
            b.b(objH);
            if (!byteReadChannel.i()) {
                byteReadChannelOperationsKt$peek$1.L$0 = byteReadChannel;
                byteReadChannelOperationsKt$peek$1.I$0 = i2;
                byteReadChannelOperationsKt$peek$1.label = 1;
                objH = byteReadChannel.h(i2, byteReadChannelOperationsKt$peek$1);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        }
        if (i4 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = byteReadChannelOperationsKt$peek$1.I$0;
        byteReadChannel = (ByteReadChannel) byteReadChannelOperationsKt$peek$1.L$0;
        b.b(objH);
        if (((Boolean) objH).booleanValue()) {
            return new bw0(r34.B(byteReadChannel.getE().peek(), i2));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(ByteReadChannel byteReadChannel, byte[] bArr, int i2, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readAvailable$1 byteReadChannelOperationsKt$readAvailable$1;
        int i3;
        int i4;
        byte[] bArr2;
        int i5;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readAvailable$1) {
            byteReadChannelOperationsKt$readAvailable$1 = (ByteReadChannelOperationsKt$readAvailable$1) continuationImpl;
            int i6 = byteReadChannelOperationsKt$readAvailable$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readAvailable$1.label = i6 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readAvailable$1 = new ByteReadChannelOperationsKt$readAvailable$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readAvailable$1 = new ByteReadChannelOperationsKt$readAvailable$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readAvailable$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i7 = byteReadChannelOperationsKt$readAvailable$1.label;
        if (i7 == 0) {
            b.b(obj);
            if (byteReadChannel.i()) {
                return Boxing.boxInt(-1);
            }
            if (byteReadChannel.getE().exhausted()) {
                byteReadChannelOperationsKt$readAvailable$1.L$0 = byteReadChannel;
                byteReadChannelOperationsKt$readAvailable$1.L$1 = bArr;
                byteReadChannelOperationsKt$readAvailable$1.I$0 = 0;
                byteReadChannelOperationsKt$readAvailable$1.I$1 = i2;
                byteReadChannelOperationsKt$readAvailable$1.label = 1;
                if (byteReadChannel.h(1, byteReadChannelOperationsKt$readAvailable$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i2;
                bArr2 = bArr;
                i5 = 0;
            } else {
                i3 = i2;
                i4 = 0;
            }
            if (byteReadChannel.i()) {
                return Boxing.boxInt(-1);
            }
            at0 e = byteReadChannel.getE();
            e.getClass();
            bArr.getClass();
            int iP = e.P(i4, i3 + i4, bArr);
            return Boxing.boxInt(iP != -1 ? iP : 0);
        }
        if (i7 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i8 = byteReadChannelOperationsKt$readAvailable$1.I$1;
        int i9 = byteReadChannelOperationsKt$readAvailable$1.I$0;
        byte[] bArr3 = (byte[]) byteReadChannelOperationsKt$readAvailable$1.L$1;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) byteReadChannelOperationsKt$readAvailable$1.L$0;
        b.b(obj);
        i3 = i8;
        bArr2 = bArr3;
        i5 = i9;
        byteReadChannel = byteReadChannel2;
        byte[] bArr4 = bArr2;
        i4 = i5;
        bArr = bArr4;
        if (byteReadChannel.i()) {
            return Boxing.boxInt(-1);
        }
        at0 e2 = byteReadChannel.getE();
        e2.getClass();
        bArr.getClass();
        int iP2 = e2.P(i4, i3 + i4, bArr);
        return Boxing.boxInt(iP2 != -1 ? iP2 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$readBuffer$1 byteReadChannelOperationsKt$readBuffer$1;
        at0 at0Var;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readBuffer$1) {
            byteReadChannelOperationsKt$readBuffer$1 = (ByteReadChannelOperationsKt$readBuffer$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readBuffer$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readBuffer$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readBuffer$1 = new ByteReadChannelOperationsKt$readBuffer$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readBuffer$1 = new ByteReadChannelOperationsKt$readBuffer$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readBuffer$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readBuffer$1.label;
        if (i3 == 0) {
            b.b(obj);
            at0Var = new at0();
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            at0 at0Var2 = (at0) byteReadChannelOperationsKt$readBuffer$1.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) byteReadChannelOperationsKt$readBuffer$1.L$0;
            b.b(obj);
            at0Var = at0Var2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.i()) {
            at0Var.k(byteReadChannel.getE());
            byteReadChannelOperationsKt$readBuffer$1.L$0 = byteReadChannel;
            byteReadChannelOperationsKt$readBuffer$1.L$1 = at0Var;
            byteReadChannelOperationsKt$readBuffer$1.label = 1;
            if (byteReadChannel.h(1, byteReadChannelOperationsKt$readBuffer$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable thB = byteReadChannel.b();
        if (thB == null) {
            return at0Var;
        }
        throw thB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$readByte$1 byteReadChannelOperationsKt$readByte$1;
        gq9 e;
        gq9 gq9Var;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readByte$1) {
            byteReadChannelOperationsKt$readByte$1 = (ByteReadChannelOperationsKt$readByte$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readByte$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readByte$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readByte$1 = new ByteReadChannelOperationsKt$readByte$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readByte$1 = new ByteReadChannelOperationsKt$readByte$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readByte$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readByte$1.label;
        if (i3 == 0) {
            b.b(obj);
            e = byteReadChannel.getE();
            if (e.exhausted()) {
                byteReadChannelOperationsKt$readByte$1.L$0 = e;
                byteReadChannelOperationsKt$readByte$1.label = 1;
                Object objH = byteReadChannel.h(1, byteReadChannelOperationsKt$readByte$1);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objH;
                gq9Var = e;
            }
            return Boxing.boxByte(e.readByte());
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        gq9Var = (gq9) byteReadChannelOperationsKt$readByte$1.L$0;
        b.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        e = gq9Var;
        return Boxing.boxByte(e.readByte());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0060 -> B:30:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0073 -> B:29:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object k(io.ktor.utils.io.ByteReadChannel r8, byte[] r9, int r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "Channel is already closed"
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L37
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$1
            byte[] r10 = (byte[]) r10
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r2 = (io.ktor.utils.io.ByteReadChannel) r2
            kotlin.b.b(r11)
            goto L75
        L37:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            r8 = 0
            return r8
        L3e:
            kotlin.b.b(r11)
            if (r10 <= 0) goto L50
            boolean r11 = r8.i()
            if (r11 != 0) goto L4a
            goto L50
        L4a:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>(r3)
            throw r8
        L50:
            r11 = 0
            r7 = r9
            r9 = r8
            r8 = r11
            r11 = r10
            r10 = r7
        L56:
            if (r8 >= r11) goto L9c
            at0 r2 = r9.getE()
            boolean r2 = r2.exhausted()
            if (r2 == 0) goto L77
            r0.L$0 = r9
            r0.L$1 = r10
            r0.I$0 = r11
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r2 = r9.h(r4, r0)
            if (r2 != r1) goto L73
            return r1
        L73:
            r2 = r9
            r9 = r11
        L75:
            r11 = r9
            r9 = r2
        L77:
            boolean r2 = r9.i()
            if (r2 != 0) goto L96
            int r2 = r11 - r8
            at0 r5 = r9.getE()
            long r5 = io.ktor.utils.io.core.ByteReadPacketKt.b(r5)
            int r5 = (int) r5
            int r2 = java.lang.Math.min(r2, r5)
            at0 r5 = r9.getE()
            int r2 = r2 + r8
            defpackage.r34.E(r5, r10, r8, r2)
            r8 = r2
            goto L56
        L96:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>(r3)
            throw r8
        L9c:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.k(io.ktor.utils.io.ByteReadChannel, byte[], int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readInt$1 byteReadChannelOperationsKt$readInt$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readInt$1) {
            byteReadChannelOperationsKt$readInt$1 = (ByteReadChannelOperationsKt$readInt$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readInt$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readInt$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readInt$1 = new ByteReadChannelOperationsKt$readInt$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readInt$1 = new ByteReadChannelOperationsKt$readInt$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readInt$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readInt$1.label;
        if (i3 == 0) {
            b.b(obj);
            byteReadChannelOperationsKt$readInt$1.L$0 = byteReadChannel;
            byteReadChannelOperationsKt$readInt$1.label = 1;
            if (a(byteReadChannel, 4, byteReadChannelOperationsKt$readInt$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) byteReadChannelOperationsKt$readInt$1.L$0;
            b.b(obj);
        }
        return Boxing.boxInt(byteReadChannel.getE().readInt());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readLong$1 byteReadChannelOperationsKt$readLong$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readLong$1) {
            byteReadChannelOperationsKt$readLong$1 = (ByteReadChannelOperationsKt$readLong$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readLong$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readLong$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readLong$1 = new ByteReadChannelOperationsKt$readLong$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readLong$1 = new ByteReadChannelOperationsKt$readLong$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readLong$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readLong$1.label;
        if (i3 == 0) {
            b.b(obj);
            byteReadChannelOperationsKt$readLong$1.L$0 = byteReadChannel;
            byteReadChannelOperationsKt$readLong$1.label = 1;
            if (a(byteReadChannel, 8, byteReadChannelOperationsKt$readLong$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) byteReadChannelOperationsKt$readLong$1.L$0;
            b.b(obj);
        }
        return Boxing.boxLong(byteReadChannel.getE().readLong());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[PHI: r11 r12 r13
      0x0069: PHI (r11v5 io.ktor.utils.io.ByteReadChannel) = (r11v3 io.ktor.utils.io.ByteReadChannel), (r11v7 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x0054, B:23:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r12v6 at0) = (r12v5 at0), (r12v7 at0) binds: [B:18:0x0054, B:23:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r13v7 int) = (r13v6 int), (r13v8 int) binds: [B:18:0x0054, B:23:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0054 -> B:24:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0065 -> B:23:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object n(io.ktor.utils.io.ByteReadChannel r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.io.EOFException {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            int r11 = r0.I$0
            java.lang.Object r12 = r0.L$1
            at0 r12 = (defpackage.at0) r12
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r2 = (io.ktor.utils.io.ByteReadChannel) r2
            kotlin.b.b(r13)
            goto L67
        L33:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            r11 = 0
            return r11
        L3a:
            kotlin.b.b(r13)
            at0 r13 = new at0
            r13.<init>()
            r10 = r13
            r13 = r12
            r12 = r10
        L45:
            long r4 = r12.c
            long r6 = (long) r13
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L97
            at0 r2 = r11.getE()
            boolean r2 = r2.exhausted()
            if (r2 == 0) goto L69
            r0.L$0 = r11
            r0.L$1 = r12
            r0.I$0 = r13
            r0.label = r3
            java.lang.Object r2 = r11.h(r3, r0)
            if (r2 != r1) goto L65
            return r1
        L65:
            r2 = r11
            r11 = r13
        L67:
            r13 = r11
            r11 = r2
        L69:
            boolean r2 = r11.i()
            if (r2 != 0) goto L97
            at0 r2 = r11.getE()
            long r4 = io.ktor.utils.io.core.ByteReadPacketKt.b(r2)
            long r6 = (long) r13
            long r8 = r12.c
            long r8 = r6 - r8
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 <= 0) goto L8b
            at0 r2 = r11.getE()
            long r4 = r12.c
            long r6 = r6 - r4
            r2.a(r12, r6)
            goto L45
        L8b:
            at0 r2 = r11.getE()
            long r4 = r2.m(r12)
            kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            goto L45
        L97:
            long r0 = r12.c
            long r2 = (long) r13
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 < 0) goto L9f
            return r12
        L9f:
            java.io.EOFException r11 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r13 = defpackage.js1.m(r13, r0, r1)
            long r0 = r12.c
            java.lang.String r12 = " available"
            java.lang.String r12 = defpackage.jl5.g(r0, r12, r13)
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.n(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object o(ByteReadChannel byteReadChannel, long j, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$readRemaining$2 byteReadChannelOperationsKt$readRemaining$2;
        at0 at0Var;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readRemaining$2) {
            byteReadChannelOperationsKt$readRemaining$2 = (ByteReadChannelOperationsKt$readRemaining$2) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readRemaining$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readRemaining$2.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readRemaining$2 = new ByteReadChannelOperationsKt$readRemaining$2(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readRemaining$2 = new ByteReadChannelOperationsKt$readRemaining$2(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readRemaining$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readRemaining$2.label;
        if (i3 == 0) {
            b.b(obj);
            at0Var = new at0();
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = byteReadChannelOperationsKt$readRemaining$2.J$0;
            at0 at0Var2 = (at0) byteReadChannelOperationsKt$readRemaining$2.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) byteReadChannelOperationsKt$readRemaining$2.L$0;
            b.b(obj);
            at0Var = at0Var2;
            j = j2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.i()) {
            long jB = 0;
            if (j <= 0) {
                break;
            }
            if (j >= ByteReadPacketKt.b(byteReadChannel.getE())) {
                jB = j - ByteReadPacketKt.b(byteReadChannel.getE());
                Boxing.boxLong(byteReadChannel.getE().m(at0Var));
            } else {
                byteReadChannel.getE().a(at0Var, j);
            }
            byteReadChannelOperationsKt$readRemaining$2.L$0 = byteReadChannel;
            byteReadChannelOperationsKt$readRemaining$2.L$1 = at0Var;
            byteReadChannelOperationsKt$readRemaining$2.J$0 = jB;
            byteReadChannelOperationsKt$readRemaining$2.label = 1;
            if (byteReadChannel.h(1, byteReadChannelOperationsKt$readRemaining$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jB;
        }
        at0Var.getClass();
        return at0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$readRemaining$1 byteReadChannelOperationsKt$readRemaining$1;
        at0 at0Var;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readRemaining$1) {
            byteReadChannelOperationsKt$readRemaining$1 = (ByteReadChannelOperationsKt$readRemaining$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readRemaining$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readRemaining$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readRemaining$1 = new ByteReadChannelOperationsKt$readRemaining$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readRemaining$1 = new ByteReadChannelOperationsKt$readRemaining$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readRemaining$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readRemaining$1.label;
        if (i3 == 0) {
            b.b(obj);
            at0Var = new at0();
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            at0 at0Var2 = (at0) byteReadChannelOperationsKt$readRemaining$1.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) byteReadChannelOperationsKt$readRemaining$1.L$0;
            b.b(obj);
            at0Var = at0Var2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.i()) {
            at0Var.k(byteReadChannel.getE());
            byteReadChannelOperationsKt$readRemaining$1.L$0 = byteReadChannel;
            byteReadChannelOperationsKt$readRemaining$1.L$1 = at0Var;
            byteReadChannelOperationsKt$readRemaining$1.label = 1;
            if (byteReadChannel.h(1, byteReadChannelOperationsKt$readRemaining$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable thB = byteReadChannel.b();
        if (thB != null) {
            throw thB;
        }
        at0Var.getClass();
        return at0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readShort$1 byteReadChannelOperationsKt$readShort$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readShort$1) {
            byteReadChannelOperationsKt$readShort$1 = (ByteReadChannelOperationsKt$readShort$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readShort$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readShort$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readShort$1 = new ByteReadChannelOperationsKt$readShort$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readShort$1 = new ByteReadChannelOperationsKt$readShort$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readShort$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$readShort$1.label;
        if (i3 == 0) {
            b.b(obj);
            byteReadChannelOperationsKt$readShort$1.L$0 = byteReadChannel;
            byteReadChannelOperationsKt$readShort$1.label = 1;
            if (a(byteReadChannel, 2, byteReadChannelOperationsKt$readShort$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) byteReadChannelOperationsKt$readShort$1.L$0;
            b.b(obj);
        }
        return Boxing.boxShort(byteReadChannel.getE().readShort());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object r(ByteReadChannel byteReadChannel, int i2, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readUTF8Line$1 byteReadChannelOperationsKt$readUTF8Line$1;
        StringBuilder sb;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readUTF8Line$1) {
            byteReadChannelOperationsKt$readUTF8Line$1 = (ByteReadChannelOperationsKt$readUTF8Line$1) continuationImpl;
            int i3 = byteReadChannelOperationsKt$readUTF8Line$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readUTF8Line$1.label = i3 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readUTF8Line$1 = new ByteReadChannelOperationsKt$readUTF8Line$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readUTF8Line$1 = new ByteReadChannelOperationsKt$readUTF8Line$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readUTF8Line$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = byteReadChannelOperationsKt$readUTF8Line$1.label;
        if (i4 == 0) {
            b.b(obj);
            StringBuilder sb2 = new StringBuilder();
            byteReadChannelOperationsKt$readUTF8Line$1.L$0 = sb2;
            byteReadChannelOperationsKt$readUTF8Line$1.label = 1;
            LineEndingMode.b.getClass();
            Object objS = s(byteReadChannel, sb2, i2, LineEndingMode.f, byteReadChannelOperationsKt$readUTF8Line$1);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objS;
            sb = sb2;
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = (StringBuilder) byteReadChannelOperationsKt$readUTF8Line$1.L$0;
            b.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d1 A[Catch: all -> 0x004f, LOOP:0: B:37:0x00d1->B:63:0x018d, LOOP_START, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0122 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0136 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x014e A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x018c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0199 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d1 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01da  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #1 {all -> 0x004f, blocks: (B:14:0x0049, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00e7, B:43:0x00f1, B:48:0x010b, B:50:0x0118, B:53:0x0136, B:55:0x0158, B:54:0x014e, B:51:0x0122, B:59:0x016e, B:63:0x018d, B:64:0x0192, B:66:0x0199, B:70:0x01b5, B:71:0x01d0, B:72:0x01d1, B:76:0x01db, B:78:0x01e5, B:21:0x006e), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:
    
        if (r0.h(1, r2) == r3) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ac, code lost:
    
        if (r6.h(1, r2) == r3) goto L68;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01b5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01f5: INVOKE (r14 I:java.lang.AutoCloseable), (r1 I:java.lang.Throwable) STATIC call: abc.t(java.lang.AutoCloseable, java.lang.Throwable):void A[MD:(java.lang.AutoCloseable, java.lang.Throwable):void (m)] (LINE:502), block:B:83:0x01f5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01ac -> B:69:0x01af). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(io.ktor.utils.io.ByteReadChannel r18, java.lang.Appendable r19, int r20, int r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.s(io.ktor.utils.io.ByteReadChannel, java.lang.Appendable, int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void t(int i2, int i3) throws IOException {
        LineEndingMode.Companion companion = LineEndingMode.b;
        if ((i2 | i3) == i2) {
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected line ending ");
        sb.append((Object) LineEndingMode.a(i3));
        String strA = LineEndingMode.a(i2);
        sb.append(", while expected ");
        sb.append((Object) strA);
        throw new IOException(sb.toString());
    }

    public static final ReaderJob u(CoroutineContext coroutineContext, Function2 function2) {
        coroutineContext.getClass();
        ByteChannel byteChannel = new ByteChannel(false);
        yt9 yt9VarC = ki1.C(fa4.a, coroutineContext, null, new ByteReadChannelOperationsKt$reader$job$1(function2, byteChannel, null), 2);
        yt9VarC.r(new pv0(byteChannel, 0));
        return new ReaderJob(new CloseHookByteWriteChannel(byteChannel, new ByteReadChannelOperationsKt$reader$1(yt9VarC, null)), yt9VarC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (d(r6, r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object v(io.ktor.utils.io.ByteReadChannel r6, defpackage.bw0 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r8)
            goto L6a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L33:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            bw0 r7 = (defpackage.bw0) r7
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            kotlin.b.b(r8)
            goto L53
        L40:
            kotlin.b.b(r8)
            byte[] r8 = r7.a
            int r8 = r8.length
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = g(r6, r8, r0)
            if (r8 != r1) goto L53
            goto L69
        L53:
            boolean r8 = kotlin.jvm.internal.Intrinsics.b(r8, r7)
            if (r8 == 0) goto L6f
            byte[] r7 = r7.a
            int r7 = r7.length
            long r7 = (long) r7
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r6 = d(r6, r7, r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r6
        L6f:
            r6 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.v(io.ktor.utils.io.ByteReadChannel, bw0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object w(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$toByteArray$1 byteReadChannelOperationsKt$toByteArray$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$toByteArray$1) {
            byteReadChannelOperationsKt$toByteArray$1 = (ByteReadChannelOperationsKt$toByteArray$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$toByteArray$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$toByteArray$1.label = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$toByteArray$1 = new ByteReadChannelOperationsKt$toByteArray$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$toByteArray$1 = new ByteReadChannelOperationsKt$toByteArray$1(continuationImpl);
        }
        Object objI = byteReadChannelOperationsKt$toByteArray$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteReadChannelOperationsKt$toByteArray$1.label;
        if (i3 == 0) {
            b.b(objI);
            byteReadChannelOperationsKt$toByteArray$1.label = 1;
            objI = i(byteReadChannel, byteReadChannelOperationsKt$toByteArray$1);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objI);
        }
        at0 at0Var = (at0) objI;
        return r34.B(at0Var, (int) at0Var.c);
    }
}

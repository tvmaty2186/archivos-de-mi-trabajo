package io.ktor.network.sockets;

import defpackage.aa9;
import defpackage.at0;
import defpackage.d12;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.zg0;
import io.ktor.utils.io.ByteWriteChannel;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-network"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CIOReaderKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ByteWriteChannel byteWriteChannel, ReadableByteChannel readableByteChannel, ContinuationImpl continuationImpl) {
        CIOReaderKt$readFrom$1 cIOReaderKt$readFrom$1;
        Ref$IntRef ref$IntRef;
        if (continuationImpl instanceof CIOReaderKt$readFrom$1) {
            cIOReaderKt$readFrom$1 = (CIOReaderKt$readFrom$1) continuationImpl;
            int i2 = cIOReaderKt$readFrom$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cIOReaderKt$readFrom$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cIOReaderKt$readFrom$1 = new CIOReaderKt$readFrom$1(continuationImpl);
            }
        } else {
            cIOReaderKt$readFrom$1 = new CIOReaderKt$readFrom$1(continuationImpl);
        }
        Object obj = cIOReaderKt$readFrom$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cIOReaderKt$readFrom$1.label;
        if (i3 == 0) {
            b.b(obj);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            cIOReaderKt$readFrom$1.L$0 = ref$IntRef2;
            cIOReaderKt$readFrom$1.label = 1;
            at0 at0VarF = byteWriteChannel.f();
            at0VarF.getClass();
            aa9 aa9VarN = at0VarF.n(1);
            byte[] bArr = aa9VarN.a;
            int i4 = aa9VarN.c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i4, bArr.length - i4);
            byteBufferWrap.getClass();
            ref$IntRef2.element = readableByteChannel.read(byteBufferWrap);
            Unit unit = Unit.a;
            int iPosition = byteBufferWrap.position() - i4;
            if (iPosition == 1) {
                aa9VarN.c += iPosition;
                at0VarF.c += (long) iPosition;
            } else {
                if (iPosition < 0 || iPosition > aa9VarN.a()) {
                    zg0.l(aa9VarN.a(), js1.m(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iPosition != 0) {
                    aa9VarN.c += iPosition;
                    at0VarF.c += (long) iPosition;
                } else if (d12.H(aa9VarN)) {
                    at0VarF.h();
                }
            }
            Object objC = byteWriteChannel.c(cIOReaderKt$readFrom$1);
            if (objC != m55.getCOROUTINE_SUSPENDED()) {
                objC = Unit.a;
            }
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$IntRef = ref$IntRef2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$IntRef = (Ref$IntRef) cIOReaderKt$readFrom$1.L$0;
            b.b(obj);
        }
        return Boxing.boxInt(ref$IntRef.element);
    }
}

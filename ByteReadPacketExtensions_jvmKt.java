package io.ktor.utils.io.core;

import defpackage.aa9;
import defpackage.at0;
import defpackage.gq9;
import defpackage.j2b;
import defpackage.zg0;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadPacketExtensions_jvmKt {
    public static final void a(gq9 gq9Var, Function1 function1) {
        gq9Var.getClass();
        function1.getClass();
        at0 buffer = gq9Var.getBuffer();
        if (buffer.exhausted()) {
            zg0.p("Buffer is empty");
            return;
        }
        aa9 aa9Var = buffer.a;
        aa9Var.getClass();
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, aa9Var.c - i2);
        byteBufferWrap.getClass();
        function1.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        if (iPosition != 0) {
            if (iPosition < 0) {
                j2b.h("Returned negative read bytes count");
            } else if (iPosition <= aa9Var.b()) {
                buffer.skip(iPosition);
            } else {
                j2b.h("Returned too many bytes");
            }
        }
    }
}

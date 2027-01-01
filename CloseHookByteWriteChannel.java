package io.ktor.utils.io;

import defpackage.at0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/CloseHookByteWriteChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloseHookByteWriteChannel implements ByteWriteChannel {
    public final ByteChannel b;
    public final Function1 c;

    public CloseHookByteWriteChannel(ByteChannel byteChannel, Function1 function1) {
        this.b = byteChannel;
        this.c = function1;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        return this.b.b();
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object c(Continuation continuation) {
        return this.b.c(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (r5.c.invoke(r0) == r1) goto L21;
     */
    @Override // io.ktor.utils.io.ByteWriteChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.CloseHookByteWriteChannel$flushAndClose$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.utils.io.CloseHookByteWriteChannel$flushAndClose$1 r0 = (io.ktor.utils.io.CloseHookByteWriteChannel$flushAndClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.CloseHookByteWriteChannel$flushAndClose$1 r0 = new io.ktor.utils.io.CloseHookByteWriteChannel$flushAndClose$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.b.b(r6)
            goto L50
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L33:
            kotlin.b.b(r6)
            goto L45
        L37:
            kotlin.b.b(r6)
            r0.label = r4
            io.ktor.utils.io.ByteChannel r6 = r5.b
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L45
            goto L4f
        L45:
            r0.label = r3
            kotlin.jvm.functions.Function1 r5 = r5.c
            java.lang.Object r5 = r5.invoke(r0)
            if (r5 != r1) goto L50
        L4f:
            return r1
        L50:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.CloseHookByteWriteChannel.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean e() {
        return this.b.e();
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final at0 f() {
        return this.b.f();
    }
}

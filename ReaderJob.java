package io.ktor.utils.io;

import defpackage.xh5;
import defpackage.yt9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/ChannelJob;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReaderJob implements ChannelJob {
    public final CloseHookByteWriteChannel a;
    public final yt9 b;

    public ReaderJob(CloseHookByteWriteChannel closeHookByteWriteChannel, yt9 yt9Var) {
        this.a = closeHookByteWriteChannel;
        this.b = yt9Var;
    }

    @Override // io.ktor.utils.io.ChannelJob
    public final xh5 a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (r7.a.d(r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ReaderJob$flushAndClose$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ReaderJob$flushAndClose$1 r0 = (io.ktor.utils.io.ReaderJob$flushAndClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ReaderJob$flushAndClose$1 r0 = new io.ktor.utils.io.ReaderJob$flushAndClose$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2d
            kotlin.b.b(r8)
            goto L94
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r5
        L33:
            java.lang.Object r2 = r0.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.b.b(r8)
            goto L6d
        L3b:
            kotlin.b.b(r8)
            yt9 r8 = r7.b
            kotlin.sequences.Sequence r2 = r8.U()
            nz r2 = (defpackage.nz) r2
            java.lang.Object r2 = r2.b
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            mb9 r2 = defpackage.rb9.a(r2)
        L4e:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L5e
            java.lang.Object r6 = r2.next()
            xh5 r6 = (defpackage.xh5) r6
            r6.h(r5)
            goto L4e
        L5e:
            kotlin.sequences.Sequence r8 = r8.U()
            nz r8 = (defpackage.nz) r8
            java.lang.Object r8 = r8.b
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            mb9 r8 = defpackage.rb9.a(r8)
            r2 = r8
        L6d:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L87
            java.lang.Object r8 = r2.next()
            xh5 r8 = (defpackage.xh5) r8
            r8.h(r5)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r8.m0(r0)
            if (r8 != r1) goto L6d
            goto L93
        L87:
            r0.L$0 = r5
            r0.label = r3
            io.ktor.utils.io.CloseHookByteWriteChannel r7 = r7.a
            java.lang.Object r7 = r7.d(r0)
            if (r7 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReaderJob.b(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

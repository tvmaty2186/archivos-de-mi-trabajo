package io.ktor.utils.io.jvm.nio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", i = {0}, l = {43, 45, 45}, m = "writeSuspendSession", n = {"$this$writeSuspendSession"}, s = {"L$0"})
final class WriteSuspendSessionKt$writeSuspendSession$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public WriteSuspendSessionKt$writeSuspendSession$1(Continuation<? super WriteSuspendSessionKt$writeSuspendSession$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r1.c(r6) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            r6.result = r7
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r6.label = r0
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 3
            if (r1 == 0) goto L47
            r4 = 2
            r5 = 1
            if (r1 == r5) goto L2f
            if (r1 == r4) goto L2b
            if (r1 == r3) goto L23
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L23:
            java.lang.Object r6 = r6.L$0
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.b.b(r7)
            goto L58
        L2b:
            kotlin.b.b(r7)
            goto L41
        L2f:
            java.lang.Object r1 = r6.L$0
            io.ktor.utils.io.ByteWriteChannel r1 = (io.ktor.utils.io.ByteWriteChannel) r1
            kotlin.b.b(r7)     // Catch: java.lang.Throwable -> L44
            r6.L$0 = r2
            r6.label = r4
            java.lang.Object r6 = r1.c(r6)
            if (r6 != r0) goto L41
            goto L56
        L41:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L44:
            r7 = move-exception
            r2 = r1
            goto L4c
        L47:
            kotlin.b.b(r7)
            throw r2     // Catch: java.lang.Throwable -> L4b
        L4b:
            r7 = move-exception
        L4c:
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = r2.c(r6)
            if (r6 != r0) goto L57
        L56:
            return r0
        L57:
            r6 = r7
        L58:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

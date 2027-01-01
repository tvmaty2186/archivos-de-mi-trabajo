package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 0}, l = {209}, m = "readByteArray", n = {"$this$readByteArray", "builder$iv", "$this$readByteArray_u24lambda_u242", "count"}, s = {"L$0", "L$1", "L$2", "I$0"})
final class ByteReadChannelOperationsKt$readByteArray$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelOperationsKt$readByteArray$1(Continuation<? super ByteReadChannelOperationsKt$readByteArray$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0052 -> B:15:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            r8.result = r9
            int r0 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r8.label = r0
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            int r1 = r8.I$0
            java.lang.Object r2 = r8.L$2
            at0 r2 = (defpackage.at0) r2
            java.lang.Object r4 = r8.L$1
            at0 r4 = (defpackage.at0) r4
            java.lang.Object r5 = r8.L$0
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.io.ByteReadChannel) r5
            kotlin.b.b(r9)
            goto L55
        L28:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r2
        L2e:
            kotlin.b.b(r9)
            at0 r9 = new at0
            r9.<init>()
            r1 = 0
            r4 = r9
            r9 = r2
            r2 = r4
        L3a:
            long r5 = r2.c
            int r5 = (int) r5
            if (r5 >= r1) goto L62
            int r5 = r1 - r5
            r8.L$0 = r9
            r8.L$1 = r4
            r8.L$2 = r2
            r8.I$0 = r1
            r8.label = r3
            java.lang.Object r5 = io.ktor.utils.io.ByteReadChannelOperationsKt.n(r9, r5, r8)
            if (r5 != r0) goto L52
            return r0
        L52:
            r7 = r5
            r5 = r9
            r9 = r7
        L55:
            gq9 r9 = (defpackage.gq9) r9
            r2.getClass()
            r9.getClass()
            r2.k(r9)
            r9 = r5
            goto L3a
        L62:
            byte[] r8 = defpackage.r34.A(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

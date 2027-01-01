package io.ktor.utils.io;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 1, 1, 1, 2}, l = {171, 172, 179, 179}, m = "copyTo", n = {"$this$copyTo", AppsFlyerProperties.CHANNEL, "result", "$this$copyTo", AppsFlyerProperties.CHANNEL, "result", "result"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$0"})
final class ByteReadChannelOperationsKt$copyTo$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelOperationsKt$copyTo$1(Continuation<? super ByteReadChannelOperationsKt$copyTo$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[Catch: all -> 0x0051, PHI: r1 r7 r9
      0x0068: PHI (r1v5 ??) = (r1v3 ??), (r1v10 ??), (r1v11 ??) binds: [B:24:0x0061, B:31:0x0096, B:17:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r7v2 long) = (r7v0 long), (r7v1 long), (r7v5 long) binds: [B:24:0x0061, B:31:0x0096, B:17:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r9v3 io.ktor.utils.io.ByteReadChannel) = 
      (r9v1 io.ktor.utils.io.ByteReadChannel)
      (r9v2 io.ktor.utils.io.ByteReadChannel)
      (r9v7 io.ktor.utils.io.ByteReadChannel)
     binds: [B:24:0x0061, B:31:0x0096, B:17:0x004d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0051, blocks: (B:17:0x004d, B:25:0x0068, B:27:0x006e, B:30:0x008a, B:22:0x005d), top: B:47:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006e A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:17:0x004d, B:25:0x0068, B:27:0x006e, B:30:0x008a, B:22:0x005d), top: B:47:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a A[Catch: all -> 0x0051, PHI: r1 r7 r9
      0x008a: PHI (r1v4 ??) = (r1v12 ??), (r1v13 ??) binds: [B:28:0x0087, B:22:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r7v1 long) = (r7v3 long), (r7v4 long) binds: [B:28:0x0087, B:22:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r9v2 io.ktor.utils.io.ByteReadChannel) = (r9v3 io.ktor.utils.io.ByteReadChannel), (r9v5 io.ktor.utils.io.ByteReadChannel) binds: [B:28:0x0087, B:22:0x005d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:17:0x004d, B:25:0x0068, B:27:0x006e, B:30:0x008a, B:22:0x005d), top: B:47:0x0024 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0096 -> B:25:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            r12.result = r13
            int r13 = r12.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r13 = r13 | r0
            r12.label = r13
            r1 = r13 & r0
            if (r1 == 0) goto L11
            int r13 = r13 - r0
            r12.label = r13
            goto L17
        L11:
            io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1 r13 = new io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1
            r13.<init>(r12)
            r12 = r13
        L17:
            java.lang.Object r13 = r12.result
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L61
            if (r1 == r6) goto L53
            if (r1 == r5) goto L43
            if (r1 == r4) goto L3d
            if (r1 == r3) goto L34
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L34:
            java.lang.Object r12 = r12.L$0
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            kotlin.b.b(r13)
            goto Lc4
        L3d:
            long r0 = r12.J$0
            kotlin.b.b(r13)
            goto La9
        L43:
            long r7 = r12.J$0
            java.lang.Object r1 = r12.L$1
            io.ktor.utils.io.ByteWriteChannel r1 = (io.ktor.utils.io.ByteWriteChannel) r1
            java.lang.Object r9 = r12.L$0
            io.ktor.utils.io.ByteReadChannel r9 = (io.ktor.utils.io.ByteReadChannel) r9
            kotlin.b.b(r13)     // Catch: java.lang.Throwable -> L51
            goto L68
        L51:
            r13 = move-exception
            goto Lae
        L53:
            long r7 = r12.J$0
            java.lang.Object r1 = r12.L$1
            io.ktor.utils.io.ByteWriteChannel r1 = (io.ktor.utils.io.ByteWriteChannel) r1
            java.lang.Object r9 = r12.L$0
            io.ktor.utils.io.ByteReadChannel r9 = (io.ktor.utils.io.ByteReadChannel) r9
            kotlin.b.b(r13)     // Catch: java.lang.Throwable -> L51
            goto L8a
        L61:
            kotlin.b.b(r13)
            r7 = 0
            r1 = r2
            r9 = r1
        L68:
            boolean r13 = r9.i()     // Catch: java.lang.Throwable -> L51
            if (r13 != 0) goto L99
            at0 r13 = r9.getE()     // Catch: java.lang.Throwable -> L51
            at0 r10 = r1.f()     // Catch: java.lang.Throwable -> L51
            long r10 = r13.m(r10)     // Catch: java.lang.Throwable -> L51
            long r7 = r7 + r10
            r12.L$0 = r9     // Catch: java.lang.Throwable -> L51
            r12.L$1 = r1     // Catch: java.lang.Throwable -> L51
            r12.J$0 = r7     // Catch: java.lang.Throwable -> L51
            r12.label = r6     // Catch: java.lang.Throwable -> L51
            java.lang.Object r13 = r1.c(r12)     // Catch: java.lang.Throwable -> L51
            if (r13 != r0) goto L8a
            goto Lc2
        L8a:
            r12.L$0 = r9     // Catch: java.lang.Throwable -> L51
            r12.L$1 = r1     // Catch: java.lang.Throwable -> L51
            r12.J$0 = r7     // Catch: java.lang.Throwable -> L51
            r12.label = r5     // Catch: java.lang.Throwable -> L51
            java.lang.Object r13 = r9.h(r6, r12)     // Catch: java.lang.Throwable -> L51
            if (r13 != r0) goto L68
            goto Lc2
        L99:
            r12.L$0 = r2
            r12.L$1 = r2
            r12.J$0 = r7
            r12.label = r4
            java.lang.Object r12 = r1.c(r12)
            if (r12 != r0) goto La8
            goto Lc2
        La8:
            r0 = r7
        La9:
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            return r12
        Lae:
            r9.a(r13)     // Catch: java.lang.Throwable -> Lb5
            io.ktor.utils.io.ByteWriteChannelOperationsKt.a(r1, r13)     // Catch: java.lang.Throwable -> Lb5
            throw r13     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            r13 = move-exception
            r12.L$0 = r13
            r12.L$1 = r2
            r12.label = r3
            java.lang.Object r12 = r1.c(r12)
            if (r12 != r0) goto Lc3
        Lc2:
            return r0
        Lc3:
            r12 = r13
        Lc4:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package io.ktor.client.utils;

import io.ktor.client.content.ProgressListener;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.WriterScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.utils.ByteChannelUtilsKt$observable$1", f = "ByteChannelUtils.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3}, l = {22, 24, 26, 31}, m = "invokeSuspend", n = {"$this$writer", "$this$useInstance$iv", "instance$iv", "byteArray", "bytesSend", "$this$writer", "$this$useInstance$iv", "instance$iv", "byteArray", "bytesSend", "read", "$this$writer", "$this$useInstance$iv", "instance$iv", "byteArray", "bytesSend", "$this$useInstance$iv", "instance$iv"}, s = {"L$0", "L$1", "L$5", "L$6", "J$0", "L$0", "L$1", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$5", "L$6", "J$0", "L$0", "L$1"})
final class ByteChannelUtilsKt$observable$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $contentLength;
    final /* synthetic */ ProgressListener $listener;
    final /* synthetic */ ByteReadChannel $this_observable;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelUtilsKt$observable$1(ByteReadChannel byteReadChannel, ProgressListener progressListener, Long l, Continuation<? super ByteChannelUtilsKt$observable$1> continuation) {
        super(2, continuation);
        this.$this_observable = byteReadChannel;
        this.$listener = progressListener;
        this.$contentLength = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteChannelUtilsKt$observable$1 byteChannelUtilsKt$observable$1 = new ByteChannelUtilsKt$observable$1(this.$this_observable, this.$listener, this.$contentLength, continuation);
        byteChannelUtilsKt$observable$1.L$0 = obj;
        return byteChannelUtilsKt$observable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((ByteChannelUtilsKt$observable$1) create(writerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ec A[Catch: all -> 0x0155, TryCatch #4 {all -> 0x0155, blocks: (B:34:0x00e6, B:36:0x00ec, B:39:0x0107, B:41:0x010f, B:56:0x0159, B:60:0x0168), top: B:77:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107 A[Catch: all -> 0x0155, PHI: r2 r3 r4 r5 r6 r10 r11 r12 r14 r16
      0x0107: PHI (r2v8 io.ktor.utils.io.pool.ObjectPool) = (r2v10 io.ktor.utils.io.pool.ObjectPool), (r2v18 io.ktor.utils.io.pool.ObjectPool) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r3v3 java.lang.Object) = (r3v12 java.lang.Object), (r3v14 java.lang.Object) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r4v3 byte[]) = (r4v4 byte[]), (r4v9 byte[]) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r5v3 io.ktor.client.content.ProgressListener) = (r5v4 io.ktor.client.content.ProgressListener), (r5v8 io.ktor.client.content.ProgressListener) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r6v5 long) = (r6v6 long), (r6v10 long) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r10v1 java.lang.Long) = (r10v2 java.lang.Long), (r10v6 java.lang.Long) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r11v4 java.lang.Object) = (r11v5 java.lang.Object), (r11v10 java.lang.Object) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r12v4 io.ktor.utils.io.ByteReadChannel) = (r12v5 io.ktor.utils.io.ByteReadChannel), (r12v9 io.ktor.utils.io.ByteReadChannel) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r14v2 io.ktor.utils.io.WriterScope) = (r14v3 io.ktor.utils.io.WriterScope), (r14v7 io.ktor.utils.io.WriterScope) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r16v2 long) = (r16v3 long), (r16v6 long) binds: [B:37:0x0103, B:28:0x00ba] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0155, blocks: (B:34:0x00e6, B:36:0x00ec, B:39:0x0107, B:41:0x010f, B:56:0x0159, B:60:0x0168), top: B:77:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010f A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #4 {all -> 0x0155, blocks: (B:34:0x00e6, B:36:0x00ec, B:39:0x0107, B:41:0x010f, B:56:0x0159, B:60:0x0168), top: B:77:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0157  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x014b -> B:18:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0157 -> B:49:0x014e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.utils.ByteChannelUtilsKt$observable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

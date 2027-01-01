package io.ktor.http.cio;

import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bw0;
import defpackage.e88;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le88;", "Lio/ktor/http/cio/MultipartEvent;", "", "<anonymous>", "(Le88;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", f = "Multipart.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 9, 9, 9, 12}, l = {208, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 215, 218, 225, 229, 236, 248, 249, 256, 256, 259, 261}, m = "invokeSuspend", n = {"$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", TtmlNode.TAG_BODY, "headers", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", TtmlNode.TAG_BODY, "headers", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", TtmlNode.TAG_BODY, "headers", "headersMap", "readBeforeParse", "$this$produce", "countedInput", "readBeforeParse", "$this$produce", "countedInput", "readBeforeParse", "$this$produce"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0"})
final class MultipartKt$parseMultipart$1 extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    final /* synthetic */ bw0 $boundaryPrefixed;
    final /* synthetic */ ByteReadChannel $input;
    final /* synthetic */ long $maxPartSize;
    final /* synthetic */ Long $totalLength;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1(ByteReadChannel byteReadChannel, bw0 bw0Var, long j, Long l, Continuation<? super MultipartKt$parseMultipart$1> continuation) {
        super(2, continuation);
        this.$input = byteReadChannel;
        this.$boundaryPrefixed = bw0Var;
        this.$maxPartSize = j;
        this.$totalLength = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultipartKt$parseMultipart$1 multipartKt$parseMultipart$1 = new MultipartKt$parseMultipart$1(this.$input, this.$boundaryPrefixed, this.$maxPartSize, this.$totalLength, continuation);
        multipartKt$parseMultipart$1.L$0 = obj;
        return multipartKt$parseMultipart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((MultipartKt$parseMultipart$1) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x01a2 A[PHI: r0 r2 r3 r4 r8
      0x01a2: PHI (r0v33 long) = (r0v4 long), (r0v4 long), (r0v6 long), (r0v30 long), (r0v34 long) binds: [B:37:0x0183, B:39:0x019e, B:26:0x0104, B:55:0x01f8, B:75:0x0284] A[DONT_GENERATE, DONT_INLINE]
      0x01a2: PHI (r2v32 bw0) = (r2v2 bw0), (r2v2 bw0), (r2v6 bw0), (r2v28 bw0), (r2v33 bw0) binds: [B:37:0x0183, B:39:0x019e, B:26:0x0104, B:55:0x01f8, B:75:0x0284] A[DONT_GENERATE, DONT_INLINE]
      0x01a2: PHI (r3v37 io.ktor.utils.io.CountedByteReadChannel) = 
      (r3v2 io.ktor.utils.io.CountedByteReadChannel)
      (r3v2 io.ktor.utils.io.CountedByteReadChannel)
      (r3v6 io.ktor.utils.io.CountedByteReadChannel)
      (r3v33 io.ktor.utils.io.CountedByteReadChannel)
      (r3v40 io.ktor.utils.io.CountedByteReadChannel)
     binds: [B:37:0x0183, B:39:0x019e, B:26:0x0104, B:55:0x01f8, B:75:0x0284] A[DONT_GENERATE, DONT_INLINE]
      0x01a2: PHI (r4v33 e88) = (r4v1 e88), (r4v1 e88), (r4v5 e88), (r4v29 e88), (r4v35 e88) binds: [B:37:0x0183, B:39:0x019e, B:26:0x0104, B:55:0x01f8, B:75:0x0284] A[DONT_GENERATE, DONT_INLINE]
      0x01a2: PHI (r8v6 int) = (r8v0 int), (r8v0 int), (r8v0 int), (r8v3 int), (r8v8 int) binds: [B:37:0x0183, B:39:0x019e, B:26:0x0104, B:55:0x01f8, B:75:0x0284] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c2 A[PHI: r0 r2 r3 r4 r5 r8
      0x01c2: PHI (r0v32 long) = (r0v7 long), (r0v33 long) binds: [B:25:0x00ef, B:44:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r2v31 bw0) = (r2v8 bw0), (r2v32 bw0) binds: [B:25:0x00ef, B:44:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r3v36 io.ktor.utils.io.CountedByteReadChannel) = (r3v8 io.ktor.utils.io.CountedByteReadChannel), (r3v37 io.ktor.utils.io.CountedByteReadChannel) binds: [B:25:0x00ef, B:44:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r4v32 e88) = (r4v7 e88), (r4v33 e88) binds: [B:25:0x00ef, B:44:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r5v32 java.lang.Object) = (r5v15 java.lang.Object), (r5v39 java.lang.Object) binds: [B:25:0x00ef, B:44:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r8v5 int) = (r8v0 int), (r8v6 int) binds: [B:25:0x00ef, B:44:0x01be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x01df A[PHI: r0 r2 r3 r4 r8
      0x01df: PHI (r0v31 long) = (r0v8 long), (r0v32 long) binds: [B:24:0x00dc, B:49:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r2v30 bw0) = (r2v10 bw0), (r2v31 bw0) binds: [B:24:0x00dc, B:49:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r3v35 io.ktor.utils.io.CountedByteReadChannel) = (r3v10 io.ktor.utils.io.CountedByteReadChannel), (r3v36 io.ktor.utils.io.CountedByteReadChannel) binds: [B:24:0x00dc, B:49:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r4v31 e88) = (r4v9 e88), (r4v32 e88) binds: [B:24:0x00dc, B:49:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r8v4 int) = (r8v0 int), (r8v5 int) binds: [B:24:0x00dc, B:49:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x01f2 A[PHI: r0 r2 r3 r4 r5 r8
      0x01f2: PHI (r0v30 long) = (r0v9 long), (r0v31 long) binds: [B:23:0x00c7, B:52:0x01ee] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r2v28 bw0) = (r2v12 bw0), (r2v30 bw0) binds: [B:23:0x00c7, B:52:0x01ee] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r3v33 io.ktor.utils.io.CountedByteReadChannel) = (r3v12 io.ktor.utils.io.CountedByteReadChannel), (r3v35 io.ktor.utils.io.CountedByteReadChannel) binds: [B:23:0x00c7, B:52:0x01ee] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r4v29 e88) = (r4v11 e88), (r4v31 e88) binds: [B:23:0x00c7, B:52:0x01ee] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r5v26 java.lang.Object) = (r5v16 java.lang.Object), (r5v31 java.lang.Object) binds: [B:23:0x00c7, B:52:0x01ee] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:23:0x00c7, B:52:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x01f8 -> B:41:0x01a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x027c -> B:136:0x0281). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 902
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

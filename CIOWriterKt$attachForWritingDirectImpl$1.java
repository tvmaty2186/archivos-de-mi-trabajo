package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.vungle.ads.internal.protos.Sdk;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ReaderScope;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", f = "CIOWriter.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3}, l = {33, Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE, 79, 50}, m = "invokeSuspend", n = {"timeout", "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "$this$read_u24default$iv", "consumer$iv", "min$iv", "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "$this$read_u24default$iv", "consumer$iv", "timeout"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0"})
final class CIOWriterKt$attachForWritingDirectImpl$1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ByteChannel $channel;
    final /* synthetic */ WritableByteChannel $nioChannel;
    final /* synthetic */ Selectable $selectable;
    final /* synthetic */ SelectorManager $selector;
    final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CIOWriterKt$attachForWritingDirectImpl$1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, SelectorManager selectorManager, WritableByteChannel writableByteChannel, Continuation<? super CIOWriterKt$attachForWritingDirectImpl$1> continuation) {
        super(2, continuation);
        this.$selectable = selectable;
        this.$socketOptions = tCPClientSocketOptions;
        this.$channel = byteChannel;
        this.$selector = selectorManager;
        this.$nioChannel = writableByteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CIOWriterKt$attachForWritingDirectImpl$1 cIOWriterKt$attachForWritingDirectImpl$1 = new CIOWriterKt$attachForWritingDirectImpl$1(this.$selectable, this.$socketOptions, this.$channel, this.$selector, this.$nioChannel, continuation);
        cIOWriterKt$attachForWritingDirectImpl$1.L$0 = obj;
        return cIOWriterKt$attachForWritingDirectImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
        return ((CIOWriterKt$attachForWritingDirectImpl$1) create(readerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[Catch: all -> 0x001e, TryCatch #2 {all -> 0x001e, blocks: (B:10:0x001a, B:35:0x009b, B:37:0x00a3, B:39:0x00ab, B:42:0x00be, B:46:0x00e2, B:48:0x00ea, B:49:0x00f2, B:51:0x00f6, B:54:0x0112, B:55:0x0139, B:57:0x013c, B:59:0x0140, B:17:0x0037, B:19:0x0042, B:22:0x005e, B:27:0x0078, B:29:0x007c, B:32:0x0086), top: B:83:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab A[Catch: all -> 0x001e, TryCatch #2 {all -> 0x001e, blocks: (B:10:0x001a, B:35:0x009b, B:37:0x00a3, B:39:0x00ab, B:42:0x00be, B:46:0x00e2, B:48:0x00ea, B:49:0x00f2, B:51:0x00f6, B:54:0x0112, B:55:0x0139, B:57:0x013c, B:59:0x0140, B:17:0x0037, B:19:0x0042, B:22:0x005e, B:27:0x0078, B:29:0x007c, B:32:0x0086), top: B:83:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[EDGE_INSN: B:44:0x00de->B:53:0x0111 BREAK  A[LOOP:0: B:35:0x009b->B:88:?]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea A[Catch: all -> 0x001e, TryCatch #2 {all -> 0x001e, blocks: (B:10:0x001a, B:35:0x009b, B:37:0x00a3, B:39:0x00ab, B:42:0x00be, B:46:0x00e2, B:48:0x00ea, B:49:0x00f2, B:51:0x00f6, B:54:0x0112, B:55:0x0139, B:57:0x013c, B:59:0x0140, B:17:0x0037, B:19:0x0042, B:22:0x005e, B:27:0x0078, B:29:0x007c, B:32:0x0086), top: B:83:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6 A[Catch: all -> 0x001e, TryCatch #2 {all -> 0x001e, blocks: (B:10:0x001a, B:35:0x009b, B:37:0x00a3, B:39:0x00ab, B:42:0x00be, B:46:0x00e2, B:48:0x00ea, B:49:0x00f2, B:51:0x00f6, B:54:0x0112, B:55:0x0139, B:57:0x013c, B:59:0x0140, B:17:0x0037, B:19:0x0042, B:22:0x005e, B:27:0x0078, B:29:0x007c, B:32:0x0086), top: B:83:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[PHI: r10
      PHI (r10v3 io.ktor.network.util.Timeout) = 
      (r10v0 io.ktor.network.util.Timeout)
      (r10v1 io.ktor.network.util.Timeout)
      (r10v1 io.ktor.network.util.Timeout)
      (r10v4 io.ktor.network.util.Timeout)
     binds: [B:34:0x009a, B:50:0x00f4, B:52:0x010f, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f4 -> B:35:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x010f -> B:35:0x009b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", f = "CIOReader.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4}, l = {42, 44, 42, 44, 55}, m = "invokeSuspend", n = {"timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "$this$withTimeout$iv", "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "$this$withTimeout$iv", "timeout"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
final class CIOReaderKt$attachForReadingImpl$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ByteBuffer $buffer;
    final /* synthetic */ ByteChannel $channel;
    final /* synthetic */ ReadableByteChannel $nioChannel;
    final /* synthetic */ ObjectPool<ByteBuffer> $pool;
    final /* synthetic */ Selectable $selectable;
    final /* synthetic */ SelectorManager $selector;
    final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CIOReaderKt$attachForReadingImpl$1(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, Selectable selectable, ByteBuffer byteBuffer, ObjectPool<ByteBuffer> objectPool, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super CIOReaderKt$attachForReadingImpl$1> continuation) {
        super(2, continuation);
        this.$socketOptions = tCPClientSocketOptions;
        this.$channel = byteChannel;
        this.$selectable = selectable;
        this.$buffer = byteBuffer;
        this.$pool = objectPool;
        this.$nioChannel = readableByteChannel;
        this.$selector = selectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CIOReaderKt$attachForReadingImpl$1 cIOReaderKt$attachForReadingImpl$1 = new CIOReaderKt$attachForReadingImpl$1(this.$socketOptions, this.$channel, this.$selectable, this.$buffer, this.$pool, this.$nioChannel, this.$selector, continuation);
        cIOReaderKt$attachForReadingImpl$1.L$0 = obj;
        return cIOReaderKt$attachForReadingImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((CIOReaderKt$attachForReadingImpl$1) create(writerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x015c A[Catch: all -> 0x0051, PHI: r2 r9 r10 r11 r12 r13 r14 r15
      0x015c: PHI (r2v12 io.ktor.network.util.Timeout) = (r2v8 io.ktor.network.util.Timeout), (r2v22 io.ktor.network.util.Timeout) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r9v10 kotlin.jvm.internal.Ref$IntRef) = (r9v6 kotlin.jvm.internal.Ref$IntRef), (r9v22 kotlin.jvm.internal.Ref$IntRef) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r10v6 java.nio.channels.ReadableByteChannel) = (r10v2 java.nio.channels.ReadableByteChannel), (r10v15 java.nio.channels.ReadableByteChannel) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r11v4 java.nio.ByteBuffer) = (r11v1 java.nio.ByteBuffer), (r11v9 java.nio.ByteBuffer) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r12v4 io.ktor.utils.io.ByteChannel) = (r12v0 io.ktor.utils.io.ByteChannel), (r12v12 io.ktor.utils.io.ByteChannel) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r13v4 io.ktor.network.util.Timeout) = (r13v1 io.ktor.network.util.Timeout), (r13v12 io.ktor.network.util.Timeout) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r14v4 io.ktor.network.selector.Selectable) = (r14v0 io.ktor.network.selector.Selectable), (r14v13 io.ktor.network.selector.Selectable) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r15v4 io.ktor.network.selector.SelectorManager) = (r15v0 io.ktor.network.selector.SelectorManager), (r15v11 io.ktor.network.selector.SelectorManager) binds: [B:66:0x01bd, B:54:0x0159] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0051, blocks: (B:55:0x015c, B:57:0x0164, B:61:0x018d, B:65:0x01bb, B:67:0x01bf, B:17:0x004c, B:22:0x0074), top: B:99:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0164 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:55:0x015c, B:57:0x0164, B:61:0x018d, B:65:0x01bb, B:67:0x01bf, B:17:0x004c, B:22:0x0074), top: B:99:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x017c  */
    /* JADX WARN: Code duplicated, block: B:60:0x017e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac A[PHI: r2 r9 r10 r11 r12 r13 r14 r15
      0x01ac: PHI (r2v9 io.ktor.network.selector.SelectorManager) = (r2v11 io.ktor.network.selector.SelectorManager), (r2v31 io.ktor.network.selector.SelectorManager) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r9v7 io.ktor.network.selector.Selectable) = (r9v9 io.ktor.network.selector.Selectable), (r9v30 io.ktor.network.selector.Selectable) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r10v3 io.ktor.utils.io.ByteChannel) = (r10v5 io.ktor.utils.io.ByteChannel), (r10v23 io.ktor.utils.io.ByteChannel) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r11v2 java.nio.ByteBuffer) = (r11v3 java.nio.ByteBuffer), (r11v17 java.nio.ByteBuffer) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r12v1 java.nio.channels.ReadableByteChannel) = (r12v3 java.nio.channels.ReadableByteChannel), (r12v20 java.nio.channels.ReadableByteChannel) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r13v2 io.ktor.network.util.Timeout) = (r13v3 io.ktor.network.util.Timeout), (r13v20 io.ktor.network.util.Timeout) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r14v1 kotlin.jvm.internal.Ref$IntRef) = (r14v3 kotlin.jvm.internal.Ref$IntRef), (r14v21 kotlin.jvm.internal.Ref$IntRef) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r15v1 io.ktor.network.util.Timeout) = (r15v3 io.ktor.network.util.Timeout), (r15v15 io.ktor.network.util.Timeout) binds: [B:62:0x01a8, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x01bf A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:55:0x015c, B:57:0x0164, B:61:0x018d, B:65:0x01bb, B:67:0x01bf, B:17:0x004c, B:22:0x0074), top: B:99:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9 A[Catch: all -> 0x0023, TryCatch #1 {all -> 0x0023, blocks: (B:10:0x001e, B:87:0x0224, B:38:0x00e4, B:40:0x00f5, B:42:0x00fd, B:46:0x0124, B:50:0x0150, B:69:0x01c4, B:71:0x01c9, B:73:0x01d0, B:75:0x01d4, B:84:0x01fa, B:53:0x0156, B:68:0x01c1, B:88:0x022c, B:89:0x022f, B:25:0x0095, B:28:0x00b6, B:31:0x00c2, B:33:0x00c6, B:36:0x00d0, B:55:0x015c, B:57:0x0164, B:61:0x018d, B:65:0x01bb, B:67:0x01bf, B:17:0x004c, B:22:0x0074), top: B:99:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d0 A[Catch: all -> 0x0023, TryCatch #1 {all -> 0x0023, blocks: (B:10:0x001e, B:87:0x0224, B:38:0x00e4, B:40:0x00f5, B:42:0x00fd, B:46:0x0124, B:50:0x0150, B:69:0x01c4, B:71:0x01c9, B:73:0x01d0, B:75:0x01d4, B:84:0x01fa, B:53:0x0156, B:68:0x01c1, B:88:0x022c, B:89:0x022f, B:25:0x0095, B:28:0x00b6, B:31:0x00c2, B:33:0x00c6, B:36:0x00d0, B:55:0x015c, B:57:0x0164, B:61:0x018d, B:65:0x01bb, B:67:0x01bf, B:17:0x004c, B:22:0x0074), top: B:99:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e8 A[Catch: ClosedChannelException -> 0x01f7, TryCatch #2 {ClosedChannelException -> 0x01f7, blocks: (B:78:0x01e4, B:80:0x01e8, B:81:0x01ee), top: B:102:0x01e4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee A[Catch: ClosedChannelException -> 0x01f7, TRY_LEAVE, TryCatch #2 {ClosedChannelException -> 0x01f7, blocks: (B:78:0x01e4, B:80:0x01e8, B:81:0x01ee), top: B:102:0x01e4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #1 {all -> 0x0023, blocks: (B:10:0x001e, B:87:0x0224, B:38:0x00e4, B:40:0x00f5, B:42:0x00fd, B:46:0x0124, B:50:0x0150, B:69:0x01c4, B:71:0x01c9, B:73:0x01d0, B:75:0x01d4, B:84:0x01fa, B:53:0x0156, B:68:0x01c1, B:88:0x022c, B:89:0x022f, B:25:0x0095, B:28:0x00b6, B:31:0x00c2, B:33:0x00c6, B:36:0x00d0, B:55:0x015c, B:57:0x0164, B:61:0x018d, B:65:0x01bb, B:67:0x01bf, B:17:0x004c, B:22:0x0074), top: B:99:0x000e, inners: #0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0152 -> B:40:0x00f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01bd -> B:55:0x015c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0221 -> B:87:0x0224). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package io.ktor.network.sockets;

import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.WriterScope;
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
@DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", f = "CIOReader.kt", i = {0, 1, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7}, l = {96, 105, 108, 109, 96, 105, 108, 109}, m = "invokeSuspend", n = {"timeout", "timeout", "timeout", "timeout", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
final class CIOReaderKt$attachForReadingDirectImpl$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ByteChannel $channel;
    final /* synthetic */ ReadableByteChannel $nioChannel;
    final /* synthetic */ Selectable $selectable;
    final /* synthetic */ SelectorManager $selector;
    final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CIOReaderKt$attachForReadingDirectImpl$1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super CIOReaderKt$attachForReadingDirectImpl$1> continuation) {
        super(2, continuation);
        this.$selectable = selectable;
        this.$socketOptions = tCPClientSocketOptions;
        this.$channel = byteChannel;
        this.$nioChannel = readableByteChannel;
        this.$selector = selectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CIOReaderKt$attachForReadingDirectImpl$1 cIOReaderKt$attachForReadingDirectImpl$1 = new CIOReaderKt$attachForReadingDirectImpl$1(this.$selectable, this.$socketOptions, this.$channel, this.$nioChannel, this.$selector, continuation);
        cIOReaderKt$attachForReadingDirectImpl$1.L$0 = obj;
        return cIOReaderKt$attachForReadingDirectImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((CIOReaderKt$attachForReadingDirectImpl$1) create(writerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0172 A[Catch: all -> 0x00a2, PHI: r1 r5 r6 r7 r8
      0x0172: PHI (r1v24 io.ktor.network.selector.SelectorManager) = 
      (r1v10 io.ktor.network.selector.SelectorManager)
      (r1v22 io.ktor.network.selector.SelectorManager)
      (r1v25 io.ktor.network.selector.SelectorManager)
     binds: [B:29:0x00d2, B:68:0x01b0, B:56:0x016e] A[DONT_GENERATE, DONT_INLINE]
      0x0172: PHI (r5v21 io.ktor.network.selector.Selectable) = 
      (r5v7 io.ktor.network.selector.Selectable)
      (r5v19 io.ktor.network.selector.Selectable)
      (r5v22 io.ktor.network.selector.Selectable)
     binds: [B:29:0x00d2, B:68:0x01b0, B:56:0x016e] A[DONT_GENERATE, DONT_INLINE]
      0x0172: PHI (r6v19 java.nio.channels.ReadableByteChannel) = 
      (r6v5 java.nio.channels.ReadableByteChannel)
      (r6v17 java.nio.channels.ReadableByteChannel)
      (r6v20 java.nio.channels.ReadableByteChannel)
     binds: [B:29:0x00d2, B:68:0x01b0, B:56:0x016e] A[DONT_GENERATE, DONT_INLINE]
      0x0172: PHI (r7v17 io.ktor.utils.io.ByteChannel) = (r7v3 io.ktor.utils.io.ByteChannel), (r7v15 io.ktor.utils.io.ByteChannel), (r7v18 io.ktor.utils.io.ByteChannel) binds: [B:29:0x00d2, B:68:0x01b0, B:56:0x016e] A[DONT_GENERATE, DONT_INLINE]
      0x0172: PHI (r8v19 io.ktor.network.util.Timeout) = (r8v5 io.ktor.network.util.Timeout), (r8v17 io.ktor.network.util.Timeout), (r8v20 io.ktor.network.util.Timeout) binds: [B:29:0x00d2, B:68:0x01b0, B:56:0x016e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:94:0x023e, B:43:0x0121, B:45:0x0129, B:47:0x0133, B:51:0x014f, B:53:0x0157, B:55:0x015d, B:58:0x0172, B:64:0x0195, B:67:0x01aa, B:61:0x018f, B:70:0x01b4, B:98:0x024a, B:100:0x024e, B:101:0x0251, B:103:0x0259, B:112:0x027a, B:95:0x0244, B:96:0x0247, B:21:0x009d, B:26:0x00b9, B:29:0x00d2, B:32:0x00eb, B:35:0x00f6, B:37:0x0102, B:40:0x010c, B:7:0x002a, B:91:0x0234, B:82:0x01f9, B:88:0x021d, B:85:0x0218, B:93:0x023c, B:71:0x01b7, B:75:0x01d5, B:77:0x01dd, B:79:0x01e3, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:122:0x0009, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x018e  */
    /* JADX WARN: Code duplicated, block: B:61:0x018f A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:94:0x023e, B:43:0x0121, B:45:0x0129, B:47:0x0133, B:51:0x014f, B:53:0x0157, B:55:0x015d, B:58:0x0172, B:64:0x0195, B:67:0x01aa, B:61:0x018f, B:70:0x01b4, B:98:0x024a, B:100:0x024e, B:101:0x0251, B:103:0x0259, B:112:0x027a, B:95:0x0244, B:96:0x0247, B:21:0x009d, B:26:0x00b9, B:29:0x00d2, B:32:0x00eb, B:35:0x00f6, B:37:0x0102, B:40:0x010c, B:7:0x002a, B:91:0x0234, B:82:0x01f9, B:88:0x021d, B:85:0x0218, B:93:0x023c, B:71:0x01b7, B:75:0x01d5, B:77:0x01dd, B:79:0x01e3, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:122:0x0009, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0193  */
    /* JADX WARN: Code duplicated, block: B:64:0x0195 A[Catch: all -> 0x00a2, PHI: r1 r5 r6 r7 r8
      0x0195: PHI (r1v23 io.ktor.network.selector.SelectorManager) = (r1v12 io.ktor.network.selector.SelectorManager), (r1v24 io.ktor.network.selector.SelectorManager) binds: [B:26:0x00b9, B:62:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r5v20 io.ktor.network.selector.Selectable) = (r5v9 io.ktor.network.selector.Selectable), (r5v21 io.ktor.network.selector.Selectable) binds: [B:26:0x00b9, B:62:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r6v18 java.nio.channels.ReadableByteChannel) = (r6v7 java.nio.channels.ReadableByteChannel), (r6v19 java.nio.channels.ReadableByteChannel) binds: [B:26:0x00b9, B:62:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r7v16 io.ktor.utils.io.ByteChannel) = (r7v5 io.ktor.utils.io.ByteChannel), (r7v17 io.ktor.utils.io.ByteChannel) binds: [B:26:0x00b9, B:62:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r8v18 io.ktor.network.util.Timeout) = (r8v7 io.ktor.network.util.Timeout), (r8v19 io.ktor.network.util.Timeout) binds: [B:26:0x00b9, B:62:0x0191] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:94:0x023e, B:43:0x0121, B:45:0x0129, B:47:0x0133, B:51:0x014f, B:53:0x0157, B:55:0x015d, B:58:0x0172, B:64:0x0195, B:67:0x01aa, B:61:0x018f, B:70:0x01b4, B:98:0x024a, B:100:0x024e, B:101:0x0251, B:103:0x0259, B:112:0x027a, B:95:0x0244, B:96:0x0247, B:21:0x009d, B:26:0x00b9, B:29:0x00d2, B:32:0x00eb, B:35:0x00f6, B:37:0x0102, B:40:0x010c, B:7:0x002a, B:91:0x0234, B:82:0x01f9, B:88:0x021d, B:85:0x0218, B:93:0x023c, B:71:0x01b7, B:75:0x01d5, B:77:0x01dd, B:79:0x01e3, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:122:0x0009, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa A[Catch: all -> 0x00a2, PHI: r1 r5 r6 r7 r8 r13
      0x01aa: PHI (r1v22 io.ktor.network.selector.SelectorManager) = (r1v14 io.ktor.network.selector.SelectorManager), (r1v23 io.ktor.network.selector.SelectorManager) binds: [B:21:0x009d, B:65:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r5v19 io.ktor.network.selector.Selectable) = (r5v11 io.ktor.network.selector.Selectable), (r5v20 io.ktor.network.selector.Selectable) binds: [B:21:0x009d, B:65:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r6v17 java.nio.channels.ReadableByteChannel) = (r6v9 java.nio.channels.ReadableByteChannel), (r6v18 java.nio.channels.ReadableByteChannel) binds: [B:21:0x009d, B:65:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r7v15 io.ktor.utils.io.ByteChannel) = (r7v7 io.ktor.utils.io.ByteChannel), (r7v16 io.ktor.utils.io.ByteChannel) binds: [B:21:0x009d, B:65:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r8v17 io.ktor.network.util.Timeout) = (r8v9 io.ktor.network.util.Timeout), (r8v18 io.ktor.network.util.Timeout) binds: [B:21:0x009d, B:65:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r13v13 java.lang.Object) = (r13v0 java.lang.Object), (r13v17 java.lang.Object) binds: [B:21:0x009d, B:65:0x01a6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:94:0x023e, B:43:0x0121, B:45:0x0129, B:47:0x0133, B:51:0x014f, B:53:0x0157, B:55:0x015d, B:58:0x0172, B:64:0x0195, B:67:0x01aa, B:61:0x018f, B:70:0x01b4, B:98:0x024a, B:100:0x024e, B:101:0x0251, B:103:0x0259, B:112:0x027a, B:95:0x0244, B:96:0x0247, B:21:0x009d, B:26:0x00b9, B:29:0x00d2, B:32:0x00eb, B:35:0x00f6, B:37:0x0102, B:40:0x010c, B:7:0x002a, B:91:0x0234, B:82:0x01f9, B:88:0x021d, B:85:0x0218, B:93:0x023c, B:71:0x01b7, B:75:0x01d5, B:77:0x01dd, B:79:0x01e3, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:122:0x0009, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0157 -> B:43:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x015b -> B:43:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01b0 -> B:58:0x0172). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01b2 -> B:43:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01dd -> B:93:0x023c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01e1 -> B:93:0x023c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0231 -> B:91:0x0234). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

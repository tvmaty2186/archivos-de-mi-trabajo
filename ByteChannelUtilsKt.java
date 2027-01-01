package io.ktor.client.utils;

import defpackage.fa4;
import io.ktor.client.content.ProgressListener;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelUtilsKt {
    public static final ByteReadChannel a(ByteReadChannel byteReadChannel, CoroutineContext coroutineContext, Long l, ProgressListener progressListener) {
        byteReadChannel.getClass();
        coroutineContext.getClass();
        progressListener.getClass();
        return ByteWriteChannelOperationsKt.j(fa4.a, coroutineContext, new ByteChannelUtilsKt$observable$1(byteReadChannel, progressListener, l, null)).a;
    }
}

package io.ktor.utils.io.jvm.javaio;

import defpackage.ki1;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/utils/io/jvm/javaio/BlockingKt$toInputStream$1", "Ljava/io/InputStream;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlockingKt$toInputStream$1 extends InputStream {
    public final /* synthetic */ ByteReadChannel a;

    public BlockingKt$toInputStream$1(ByteReadChannel byteReadChannel) {
        this.a = byteReadChannel;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ByteReadChannelKt.a(this.a);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws Throwable {
        bArr.getClass();
        ByteReadChannel byteReadChannel = this.a;
        if (byteReadChannel.i()) {
            return -1;
        }
        if (byteReadChannel.getE().exhausted()) {
            ki1.K(EmptyCoroutineContext.INSTANCE, new BlockingKt$toInputStream$1$blockingWait$1(byteReadChannel, null));
        }
        int iP = byteReadChannel.getE().P(i2, Math.min(ByteReadChannelOperationsKt.f(byteReadChannel), i3) + i2, bArr);
        if (iP >= 0) {
            return iP;
        }
        return byteReadChannel.i() ? -1 : 0;
    }

    @Override // java.io.InputStream
    public final int read() throws Throwable {
        ByteReadChannel byteReadChannel = this.a;
        if (byteReadChannel.i()) {
            return -1;
        }
        if (byteReadChannel.getE().exhausted()) {
            ki1.K(EmptyCoroutineContext.INSTANCE, new BlockingKt$toInputStream$1$blockingWait$1(byteReadChannel, null));
        }
        if (byteReadChannel.i()) {
            return -1;
        }
        return byteReadChannel.getE().readByte() & 255;
    }
}

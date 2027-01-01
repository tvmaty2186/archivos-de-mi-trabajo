package io.ktor.utils.io.jvm.javaio;

import defpackage.ki1;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/utils/io/jvm/javaio/BlockingKt$toOutputStream$1", "Ljava/io/OutputStream;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlockingKt$toOutputStream$1 extends OutputStream {
    public final /* synthetic */ ByteWriteChannel a;

    public BlockingKt$toOutputStream$1(ByteWriteChannel byteWriteChannel) {
        this.a = byteWriteChannel;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        ki1.K(EmptyCoroutineContext.INSTANCE, new BlockingKt$toOutputStream$1$close$1(this.a, null));
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws Throwable {
        ki1.K(EmptyCoroutineContext.INSTANCE, new BlockingKt$toOutputStream$1$flush$1(this.a, null));
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws Throwable {
        bArr.getClass();
        ki1.K(EmptyCoroutineContext.INSTANCE, new BlockingKt$toOutputStream$1$write$2(this.a, bArr, i2, i3, null));
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws Throwable {
        ki1.K(EmptyCoroutineContext.INSTANCE, new BlockingKt$toOutputStream$1$write$1(this.a, i2, null));
    }
}

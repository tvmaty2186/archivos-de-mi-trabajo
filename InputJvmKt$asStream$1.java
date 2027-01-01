package io.ktor.util;

import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/util/InputJvmKt$asStream$1", "Ljava/io/InputStream;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InputJvmKt$asStream$1 extends InputStream {
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        throw null;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        ByteReadPacketKt.a(null, j);
        throw null;
    }

    @Override // java.io.InputStream
    public final int read() {
        throw null;
    }
}

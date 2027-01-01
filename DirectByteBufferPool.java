package io.ktor.utils.io.pool;

import defpackage.j2b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/utils/io/pool/DirectByteBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Ljava/nio/ByteBuffer;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DirectByteBufferPool extends DefaultPool<ByteBuffer> {
    public final int f;

    public DirectByteBufferPool() {
        this(2000, 4096);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public final Object a(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.clear();
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        return byteBuffer;
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public final Object d() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f);
        byteBufferAllocateDirect.getClass();
        return byteBufferAllocateDirect;
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public final void i(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.getClass();
        if (byteBuffer.capacity() != this.f) {
            j2b.h("Check failed.");
        } else {
            if (byteBuffer.isDirect()) {
                return;
            }
            j2b.h("Check failed.");
        }
    }

    public DirectByteBufferPool(int i2, int i3) {
        super(i2);
        this.f = i3;
    }
}

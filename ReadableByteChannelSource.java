package io.ktor.utils.io.jvm.nio;

import defpackage.aa9;
import defpackage.at0;
import defpackage.sg8;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/jvm/nio/ReadableByteChannelSource;", "Lsg8;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
class ReadableByteChannelSource implements sg8 {
    @Override // java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // defpackage.sg8
    public final long q(at0 at0Var, long j) {
        if (j <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j, 2147483647L);
        aa9 aa9VarN = at0Var.n(1);
        byte[] bArr = aa9VarN.a;
        int i2 = aa9VarN.c;
        ByteBuffer.wrap(bArr, i2, Math.min(iMin, bArr.length - i2));
        throw null;
    }

    public final String toString() {
        return "ReadableByteChannelSource(null)";
    }
}

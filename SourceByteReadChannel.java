package io.ktor.utils.io;

import defpackage.at0;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/utils/io/SourceByteReadChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/CloseToken;", "closed", "Lio/ktor/utils/io/CloseToken;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SourceByteReadChannel implements ByteReadChannel {
    public final at0 b;

    @Nullable
    private volatile CloseToken closed;

    public SourceByteReadChannel(at0 at0Var) {
        this.b = at0Var;
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        if (this.closed != null) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "Channel was cancelled";
        }
        this.closed = new CloseToken(new IOException(message, th));
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        CloseToken closeToken = this.closed;
        if (closeToken != null) {
            return closeToken.a(CloseToken$wrapCause$1.INSTANCE);
        }
        return null;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: g */
    public final at0 getB() throws Throwable {
        Throwable thB = b();
        if (thB == null) {
            return this.b;
        }
        throw thB;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object h(int i2, ContinuationImpl continuationImpl) throws Throwable {
        Throwable thB = b();
        if (thB == null) {
            return Boxing.boxBoolean(this.b.request(i2));
        }
        throw thB;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean i() {
        return this.b.exhausted();
    }
}

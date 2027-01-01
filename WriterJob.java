package io.ktor.utils.io;

import defpackage.xh5;
import defpackage.yt9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ChannelJob;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WriterJob implements ChannelJob {
    public final ByteChannel a;
    public final yt9 b;

    public WriterJob(ByteChannel byteChannel, yt9 yt9Var) {
        this.a = byteChannel;
        this.b = yt9Var;
    }

    @Override // io.ktor.utils.io.ChannelJob
    public final xh5 a() {
        return this.b;
    }
}

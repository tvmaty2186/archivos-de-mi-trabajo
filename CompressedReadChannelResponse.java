package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/CompressedReadChannelResponse;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CompressedReadChannelResponse extends OutgoingContent.ReadChannelContent {
    @Override // io.ktor.http.content.OutgoingContent
    public final Long a() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final ContentType b() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Headers c() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    public final ByteReadChannel d() {
        throw null;
    }
}

package io.ktor.client.content;

import defpackage.fa4;
import defpackage.j2a;
import defpackage.l2c;
import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.client.utils.ByteChannelUtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/content/ObservableContent;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ObservableContent extends OutgoingContent.ReadChannelContent {
    public final OutgoingContent a;
    public final CoroutineContext b;
    public final ProgressListener c;

    public ObservableContent(OutgoingContent outgoingContent, j2a j2aVar, ProgressListener progressListener) {
        outgoingContent.getClass();
        j2aVar.getClass();
        this.a = outgoingContent;
        this.b = j2aVar;
        this.c = progressListener;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Long a() {
        return this.a.a();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b */
    public final ContentType getB() {
        return this.a.getB();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Headers c() {
        return this.a.c();
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    public final ByteReadChannel d() {
        OutgoingContent outgoingContent = this.a;
        return ByteChannelUtilsKt.a(e(outgoingContent), this.b, outgoingContent.a(), this.c);
    }

    public final ByteReadChannel e(OutgoingContent outgoingContent) {
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return e(((OutgoingContent.ContentWrapper) outgoingContent).a);
        }
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return ByteChannelCtorKt.a(((OutgoingContent.ByteArrayContent) outgoingContent).getC());
        }
        if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
            throw new UnsupportedContentTypeException(outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            ByteReadChannel.a.getClass();
            return ByteReadChannel.Companion.b;
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return ((OutgoingContent.ReadChannelContent) outgoingContent).d();
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return ByteWriteChannelOperationsKt.j(fa4.a, this.b, new ObservableContent$getContent$1(outgoingContent, null)).a;
        }
        l2c.g();
        return null;
    }
}

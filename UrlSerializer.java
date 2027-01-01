package io.ktor.http;

import defpackage.p68;
import defpackage.w34;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/http/UrlSerializer;", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/http/Url;", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlSerializer implements KSerializer {
    public static final UrlSerializer a = new UrlSerializer();
    public static final p68 b = w34.b("io.ktor.http.Url");

    private UrlSerializer() {
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return URLUtilsKt.a(decoder.o());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Url url = (Url) obj;
        url.getClass();
        encoder.t(url.getUrlString());
    }
}

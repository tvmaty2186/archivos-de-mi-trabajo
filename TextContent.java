package io.ktor.http.content;

import defpackage.ez9;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/TextContent;", "Lio/ktor/http/content/OutgoingContent$ByteArrayContent;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextContent extends OutgoingContent.ByteArrayContent {
    public final String a;
    public final ContentType b;
    public final byte[] c;

    public TextContent(String str, ContentType contentType) {
        str.getClass();
        contentType.getClass();
        this.a = str;
        this.b = contentType;
        Charset charsetA = ContentTypesKt.a(contentType);
        this.c = StringsKt.b(str, charsetA == null ? Charsets.UTF_8 : charsetA);
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Long a() {
        return Long.valueOf(this.c.length);
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ContentType getB() {
        return this.b;
    }

    @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getC() {
        return this.c;
    }

    public final String toString() {
        return "TextContent[" + this.b + "] \"" + ez9.K(30, this.a) + '\"';
    }
}

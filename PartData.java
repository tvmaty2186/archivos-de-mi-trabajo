package io.ktor.http.content;

import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValue;
import io.ktor.http.HeaderValueWithParameters;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.cio.CIOHeaders;
import io.ktor.http.content.PartData;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lio/ktor/http/content/PartData;", "", "FormItem", "FileItem", "BinaryItem", "BinaryChannelItem", "Lio/ktor/http/content/PartData$BinaryChannelItem;", "Lio/ktor/http/content/PartData$BinaryItem;", "Lio/ktor/http/content/PartData$FileItem;", "Lio/ktor/http/content/PartData$FormItem;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PartData {
    public final Function0 a;
    public final CIOHeaders b;
    public final Lazy c;
    public final Lazy d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$BinaryChannelItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BinaryChannelItem extends PartData {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$BinaryItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BinaryItem extends PartData {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$FileItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FileItem extends PartData {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/PartData$FormItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FormItem extends PartData {
    }

    public PartData(Function0 function0, CIOHeaders cIOHeaders) {
        this.a = function0;
        this.b = cIOHeaders;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i2 = 0;
        this.c = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ml7
            public final /* synthetic */ PartData b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                PartData partData = this.b;
                switch (i3) {
                    case 0:
                        CIOHeaders cIOHeaders2 = partData.b;
                        HttpHeaders.a.getClass();
                        String str = cIOHeaders2.get(HttpHeaders.g);
                        if (str == null) {
                            return null;
                        }
                        ContentDisposition.d.getClass();
                        int i4 = HeaderValueWithParameters.c;
                        HeaderValue headerValue = (HeaderValue) CollectionsKt.V(HttpHeaderValueParserKt.a(str));
                        return new ContentDisposition(headerValue.a, headerValue.b);
                    default:
                        CIOHeaders cIOHeaders3 = partData.b;
                        HttpHeaders.a.getClass();
                        String str2 = cIOHeaders3.get(HttpHeaders.k);
                        if (str2 == null) {
                            return null;
                        }
                        ContentType.f.getClass();
                        return ContentType.Companion.a(str2);
                }
            }
        });
        final int i3 = 1;
        this.d = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ml7
            public final /* synthetic */ PartData b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                PartData partData = this.b;
                switch (i4) {
                    case 0:
                        CIOHeaders cIOHeaders2 = partData.b;
                        HttpHeaders.a.getClass();
                        String str = cIOHeaders2.get(HttpHeaders.g);
                        if (str == null) {
                            return null;
                        }
                        ContentDisposition.d.getClass();
                        int i5 = HeaderValueWithParameters.c;
                        HeaderValue headerValue = (HeaderValue) CollectionsKt.V(HttpHeaderValueParserKt.a(str));
                        return new ContentDisposition(headerValue.a, headerValue.b);
                    default:
                        CIOHeaders cIOHeaders3 = partData.b;
                        HttpHeaders.a.getClass();
                        String str2 = cIOHeaders3.get(HttpHeaders.k);
                        if (str2 == null) {
                            return null;
                        }
                        ContentType.f.getClass();
                        return ContentType.Companion.a(str2);
                }
            }
        });
    }
}

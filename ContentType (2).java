package io.ktor.http;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.apache.http.HttpHost;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lio/ktor/http/ContentType;", "Lio/ktor/http/HeaderValueWithParameters;", "Companion", "Application", "Audio", "Image", "Message", "MultiPart", "Text", "Video", "Font", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentType extends HeaderValueWithParameters {
    public static final Companion f = new Companion(0);
    public static final ContentType g = new ContentType(Marker.ANY_MARKER, Marker.ANY_MARKER);
    public final String d;
    public final String e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Application;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Application {
        public static final Application a = new Application();
        public static final ContentType b;
        public static final ContentType c;
        public static final ContentType d;

        static {
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, Marker.ANY_MARKER);
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "atom+xml");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "cbor");
            b = new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "json");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "hal+json");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "javascript");
            c = new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "octet-stream");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "rss+xml");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "soap+xml");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "xml");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "xml-dtd");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "yaml");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "zip");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "gzip");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "x-www-form-urlencoded");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "pdf");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.wordprocessingml.document");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.presentationml.presentation");
            d = new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "protobuf");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "wasm");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "problem+json");
            new ContentType(MimeTypes.BASE_TYPE_APPLICATION, "problem+xml");
        }

        private Application() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Audio;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Audio {
        static {
            new Audio();
            new ContentType("audio", Marker.ANY_MARKER);
            new ContentType("audio", "mp4");
            new ContentType("audio", "mpeg");
            new ContentType("audio", "ogg");
        }

        private Audio() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Font;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Font {
        static {
            new Font();
            new ContentType("font", Marker.ANY_MARKER);
            new ContentType("font", "collection");
            new ContentType("font", "otf");
            new ContentType("font", "sfnt");
            new ContentType("font", "ttf");
            new ContentType("font", "woff");
            new ContentType("font", "woff2");
        }

        private Font() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Image;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Image {
        static {
            new Image();
            new ContentType("image", Marker.ANY_MARKER);
            new ContentType("image", "gif");
            new ContentType("image", "jpeg");
            new ContentType("image", "png");
            new ContentType("image", "svg+xml");
            new ContentType("image", "x-icon");
        }

        private Image() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Message;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Message {
        static {
            new Message();
            new ContentType("message", Marker.ANY_MARKER);
            new ContentType("message", HttpHost.DEFAULT_SCHEME_NAME);
        }

        private Message() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$MultiPart;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MultiPart {
        public static final MultiPart a = new MultiPart();
        public static final ContentType b;

        static {
            new ContentType("multipart", Marker.ANY_MARKER);
            new ContentType("multipart", "mixed");
            new ContentType("multipart", "alternative");
            new ContentType("multipart", "related");
            b = new ContentType("multipart", "form-data");
            new ContentType("multipart", "signed");
            new ContentType("multipart", "encrypted");
            new ContentType("multipart", "byteranges");
        }

        private MultiPart() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Text;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Text {
        public static final Text a = new Text();
        public static final ContentType b;
        public static final ContentType c;

        static {
            new ContentType("text", Marker.ANY_MARKER);
            b = new ContentType("text", "plain");
            new ContentType("text", "css");
            new ContentType("text", "csv");
            new ContentType("text", TJAdUnitConstants.String.HTML);
            new ContentType("text", "javascript");
            new ContentType("text", "vcard");
            new ContentType("text", "xml");
            c = new ContentType("text", "event-stream");
        }

        private Text() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Video;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Video {
        static {
            new Video();
            new ContentType("video", Marker.ANY_MARKER);
            new ContentType("video", "mpeg");
            new ContentType("video", "mp4");
            new ContentType("video", "ogg");
            new ContentType("video", "quicktime");
        }

        private Video() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentType(String str, String str2, List list) {
        super(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ContentType)) {
            return false;
        }
        ContentType contentType = (ContentType) obj;
        return d.q(this.d, contentType.d, true) && d.q(this.e, contentType.e, true) && Intrinsics.b(this.b, contentType.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.d.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.e.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/ContentType$Companion;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static ContentType a(String str) throws BadContentTypeFormatException {
            str.getClass();
            if (StringsKt.V(str)) {
                return ContentType.g;
            }
            int i2 = HeaderValueWithParameters.c;
            HeaderValue headerValue = (HeaderValue) CollectionsKt.V(HttpHeaderValueParserKt.a(str));
            String str2 = headerValue.a;
            List list = headerValue.b;
            int iS = StringsKt.S(str2, '/', 0, 6);
            if (iS == -1) {
                if (!Intrinsics.b(StringsKt.x0(str2).toString(), Marker.ANY_MARKER)) {
                    throw new BadContentTypeFormatException(str);
                }
                ContentType.f.getClass();
                return ContentType.g;
            }
            String string = StringsKt.x0(str2.substring(0, iS)).toString();
            if (string.length() == 0) {
                throw new BadContentTypeFormatException(str);
            }
            String string2 = StringsKt.x0(str2.substring(iS + 1)).toString();
            if (StringsKt.N(string, ' ') || StringsKt.N(string2, ' ')) {
                throw new BadContentTypeFormatException(str);
            }
            if (string2.length() == 0 || StringsKt.N(string2, '/')) {
                throw new BadContentTypeFormatException(str);
            }
            return new ContentType(string, string2, list);
        }

        private Companion() {
        }
    }

    public ContentType(String str, String str2, String str3, ArrayList arrayList) {
        super(str3, arrayList);
        this.d = str;
        this.e = str2;
    }

    public ContentType(String str, String str2) {
        this(str, str2, EmptyList.INSTANCE);
    }
}

package io.ktor.http.header;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.http.HeaderValueWithParameters;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/header/AcceptEncoding;", "Lio/ktor/http/HeaderValueWithParameters;", "Companion", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AcceptEncoding extends HeaderValueWithParameters {
    public final String d;

    static {
        new Companion(0);
        new AcceptEncoding("gzip");
        new AcceptEncoding("compress");
        new AcceptEncoding("deflate");
        new AcceptEncoding(TtmlNode.TAG_BR);
        new AcceptEncoding("zstd");
        new AcceptEncoding("identity");
        new AcceptEncoding(Marker.ANY_MARKER);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AcceptEncoding(String str) {
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        super(str, emptyList);
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AcceptEncoding)) {
            return false;
        }
        AcceptEncoding acceptEncoding = (AcceptEncoding) obj;
        return d.q(this.d, acceptEncoding.d, true) && Intrinsics.b(this.b, acceptEncoding.b);
    }

    public final int hashCode() {
        String lowerCase = this.d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return (this.b.hashCode() * 31) + lowerCase.hashCode();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/header/AcceptEncoding$Companion;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

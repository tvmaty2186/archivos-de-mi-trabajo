package io.adjoe.johttp;

import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.util.UrlConst;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/johttp/BaseUrl;", "", "", "raw", "<init>", "(Ljava/lang/String;)V", "Lio/adjoe/johttp/Url;", "url", "resolve", "(Lio/adjoe/johttp/Url;)Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BaseUrl {
    public final String a;

    public BaseUrl(String str) {
        str.getClass();
        this.a = StringsKt.A0(StringsKt.x0(str).toString(), '/');
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final String resolve(Url url) {
        url.getClass();
        String str = url.base;
        if (str == null) {
            str = this.a;
        } else {
            if (!kotlin.text.d.y(str, "http://", false) && !kotlin.text.d.y(str, UrlConst.HTTPS, false)) {
                str = null;
            }
            if (str == null) {
                str = this.a;
            }
        }
        return url.encodedBaseAndPath$johttp_productionRelease(str).concat(url.encodedQuery$johttp_productionRelease());
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final String resolve(String path) {
        path.getClass();
        if (!kotlin.text.d.y(path, "/", false)) {
            path = "/".concat(path);
        }
        return dv9.l(new StringBuilder(), this.a, path);
    }
}

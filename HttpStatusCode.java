package io.ktor.http;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.t76;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/HttpStatusCode;", "", "Companion", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HttpStatusCode implements Comparable<HttpStatusCode> {
    public static final Companion c = new Companion(0);
    public static final HttpStatusCode d;
    public static final HttpStatusCode e;
    public static final HttpStatusCode f;
    public static final HttpStatusCode g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HttpStatusCode f3301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HttpStatusCode f3302i;
    public static final HttpStatusCode j;
    public static final HttpStatusCode k;
    public static final HttpStatusCode l;
    public static final HttpStatusCode m;
    public static final HttpStatusCode n;
    public static final HttpStatusCode o;
    public static final HttpStatusCode p;
    public static final HttpStatusCode q;
    public static final HttpStatusCode r;
    public static final List s;
    public static final LinkedHashMap t;
    public final int a;
    public final String b;

    static {
        HttpStatusCode httpStatusCode = new HttpStatusCode(100, "Continue");
        HttpStatusCode httpStatusCode2 = new HttpStatusCode(101, "Switching Protocols");
        d = httpStatusCode2;
        HttpStatusCode httpStatusCode3 = new HttpStatusCode(102, "Processing");
        HttpStatusCode httpStatusCode4 = new HttpStatusCode(200, "OK");
        e = httpStatusCode4;
        HttpStatusCode httpStatusCode5 = new HttpStatusCode(201, "Created");
        HttpStatusCode httpStatusCode6 = new HttpStatusCode(202, "Accepted");
        HttpStatusCode httpStatusCode7 = new HttpStatusCode(203, "Non-Authoritative Information");
        HttpStatusCode httpStatusCode8 = new HttpStatusCode(204, "No Content");
        f = httpStatusCode8;
        HttpStatusCode httpStatusCode9 = new HttpStatusCode(205, "Reset Content");
        HttpStatusCode httpStatusCode10 = new HttpStatusCode(206, "Partial Content");
        HttpStatusCode httpStatusCode11 = new HttpStatusCode(207, "Multi-Status");
        HttpStatusCode httpStatusCode12 = new HttpStatusCode(300, "Multiple Choices");
        HttpStatusCode httpStatusCode13 = new HttpStatusCode(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, "Moved Permanently");
        g = httpStatusCode13;
        HttpStatusCode httpStatusCode14 = new HttpStatusCode(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, "Found");
        f3301h = httpStatusCode14;
        HttpStatusCode httpStatusCode15 = new HttpStatusCode(303, "See Other");
        f3302i = httpStatusCode15;
        HttpStatusCode httpStatusCode16 = new HttpStatusCode(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, "Not Modified");
        j = httpStatusCode16;
        HttpStatusCode httpStatusCode17 = new HttpStatusCode(Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, "Use Proxy");
        HttpStatusCode httpStatusCode18 = new HttpStatusCode(306, "Switch Proxy");
        HttpStatusCode httpStatusCode19 = new HttpStatusCode(307, "Temporary Redirect");
        k = httpStatusCode19;
        HttpStatusCode httpStatusCode20 = new HttpStatusCode(308, "Permanent Redirect");
        l = httpStatusCode20;
        HttpStatusCode httpStatusCode21 = new HttpStatusCode(400, "Bad Request");
        m = httpStatusCode21;
        HttpStatusCode httpStatusCode22 = new HttpStatusCode(TTAdConstant.MATE_IS_NULL_CODE, "Unauthorized");
        HttpStatusCode httpStatusCode23 = new HttpStatusCode(TTAdConstant.AD_ID_IS_NULL_CODE, "Payment Required");
        HttpStatusCode httpStatusCode24 = new HttpStatusCode(TTAdConstant.DEEPLINK_UNAVAILABLE_CODE, "Forbidden");
        HttpStatusCode httpStatusCode25 = new HttpStatusCode(404, "Not Found");
        n = httpStatusCode25;
        HttpStatusCode httpStatusCode26 = new HttpStatusCode(TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE, "Method Not Allowed");
        HttpStatusCode httpStatusCode27 = new HttpStatusCode(TTAdConstant.LANDING_PAGE_TYPE_CODE, "Not Acceptable");
        HttpStatusCode httpStatusCode28 = new HttpStatusCode(TTAdConstant.DOWNLOAD_APP_INFO_CODE, "Proxy Authentication Required");
        HttpStatusCode httpStatusCode29 = new HttpStatusCode(TTAdConstant.DOWNLOAD_URL_CODE, "Request Timeout");
        o = httpStatusCode29;
        HttpStatusCode httpStatusCode30 = new HttpStatusCode(TTAdConstant.IMAGE_LIST_CODE, "Conflict");
        HttpStatusCode httpStatusCode31 = new HttpStatusCode(TTAdConstant.IMAGE_LIST_SIZE_CODE, "Gone");
        HttpStatusCode httpStatusCode32 = new HttpStatusCode(TTAdConstant.IMAGE_CODE, "Length Required");
        HttpStatusCode httpStatusCode33 = new HttpStatusCode(TTAdConstant.IMAGE_URL_CODE, "Precondition Failed");
        p = httpStatusCode33;
        HttpStatusCode httpStatusCode34 = new HttpStatusCode(TTAdConstant.VIDEO_INFO_CODE, "Payload Too Large");
        HttpStatusCode httpStatusCode35 = new HttpStatusCode(TTAdConstant.VIDEO_URL_CODE, "Request-URI Too Long");
        HttpStatusCode httpStatusCode36 = new HttpStatusCode(TTAdConstant.VIDEO_COVER_URL_CODE, "Unsupported Media Type");
        HttpStatusCode httpStatusCode37 = new HttpStatusCode(TTAdConstant.PACKAGE_NAME_CODE, "Requested Range Not Satisfiable");
        HttpStatusCode httpStatusCode38 = new HttpStatusCode(TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, "Expectation Failed");
        HttpStatusCode httpStatusCode39 = new HttpStatusCode(422, "Unprocessable Entity");
        HttpStatusCode httpStatusCode40 = new HttpStatusCode(423, "Locked");
        HttpStatusCode httpStatusCode41 = new HttpStatusCode(424, "Failed Dependency");
        HttpStatusCode httpStatusCode42 = new HttpStatusCode(425, "Too Early");
        HttpStatusCode httpStatusCode43 = new HttpStatusCode(426, "Upgrade Required");
        HttpStatusCode httpStatusCode44 = new HttpStatusCode(CommonGatewayClient.CODE_TOO_MANY_REQUESTS, "Too Many Requests");
        q = httpStatusCode44;
        HttpStatusCode httpStatusCode45 = new HttpStatusCode(431, "Request Header Fields Too Large");
        HttpStatusCode httpStatusCode46 = new HttpStatusCode(500, "Internal Server Error");
        HttpStatusCode httpStatusCode47 = new HttpStatusCode(501, "Not Implemented");
        HttpStatusCode httpStatusCode48 = new HttpStatusCode(502, "Bad Gateway");
        HttpStatusCode httpStatusCode49 = new HttpStatusCode(503, "Service Unavailable");
        HttpStatusCode httpStatusCode50 = new HttpStatusCode(504, "Gateway Timeout");
        r = httpStatusCode50;
        List listI = cd1.i(httpStatusCode, httpStatusCode2, httpStatusCode3, httpStatusCode4, httpStatusCode5, httpStatusCode6, httpStatusCode7, httpStatusCode8, httpStatusCode9, httpStatusCode10, httpStatusCode11, httpStatusCode12, httpStatusCode13, httpStatusCode14, httpStatusCode15, httpStatusCode16, httpStatusCode17, httpStatusCode18, httpStatusCode19, httpStatusCode20, httpStatusCode21, httpStatusCode22, httpStatusCode23, httpStatusCode24, httpStatusCode25, httpStatusCode26, httpStatusCode27, httpStatusCode28, httpStatusCode29, httpStatusCode30, httpStatusCode31, httpStatusCode32, httpStatusCode33, httpStatusCode34, httpStatusCode35, httpStatusCode36, httpStatusCode37, httpStatusCode38, httpStatusCode39, httpStatusCode40, httpStatusCode41, httpStatusCode42, httpStatusCode43, httpStatusCode44, httpStatusCode45, httpStatusCode46, httpStatusCode47, httpStatusCode48, httpStatusCode49, httpStatusCode50, new HttpStatusCode(505, "HTTP Version Not Supported"), new HttpStatusCode(506, "Variant Also Negotiates"), new HttpStatusCode(507, "Insufficient Storage"));
        s = listI;
        List list = listI;
        int iB = t76.b(dd1.o(list, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((HttpStatusCode) obj).a), obj);
        }
        t = linkedHashMap;
    }

    public HttpStatusCode(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(HttpStatusCode httpStatusCode) {
        HttpStatusCode httpStatusCode2 = httpStatusCode;
        httpStatusCode2.getClass();
        return this.a - httpStatusCode2.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpStatusCode) && ((HttpStatusCode) obj).a == this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return this.a + ' ' + this.b;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/http/HttpStatusCode$Companion;", "", "<init>", "()V", "", "", "Lio/ktor/http/HttpStatusCode;", "statusCodesMap", "Ljava/util/Map;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

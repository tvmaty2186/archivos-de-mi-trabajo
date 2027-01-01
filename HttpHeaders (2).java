package io.ktor.http;

import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/HttpHeaders;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpHeaders {
    public static final List H;
    public static final HttpHeaders a = new HttpHeaders();
    public static final String b = ApmOkHttpEventUploader.HEADER_ACCEPT;
    public static final String c = "Accept-Charset";
    public static final String d = "Authorization";
    public static final String e = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CACHE_CONTROL;
    public static final String f = "Connection";
    public static final String g = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_DISPOSITION;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f3299h = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_ENCODING;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f3300i = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH;
    public static final String j = "Content-Range";
    public static final String k = "Content-Type";
    public static final String l = "Cookie";
    public static final String m = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.DATE;
    public static final String n = "ETag";
    public static final String o = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.EXPIRES;
    public static final String p = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.HOST;
    public static final String q = "If-Modified-Since";
    public static final String r = "If-None-Match";
    public static final String s = "If-Range";
    public static final String t = "If-Unmodified-Since";
    public static final String u = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.LAST_MODIFIED;
    public static final String v = com.alibaba.sdk.android.oss.common.utils.HttpHeaders.LOCATION;
    public static final String w = "Range";
    public static final String x = CommonGatewayClient.HEADER_RETRY_AFTER;
    public static final String y = "Sec-WebSocket-Extensions";
    public static final String z = "Sec-WebSocket-Key";
    public static final String A = "Sec-WebSocket-Version";
    public static final String B = "Set-Cookie";
    public static final String C = "Transfer-Encoding";
    public static final String D = "Upgrade";
    public static final String E = "User-Agent";
    public static final String F = "Vary";
    public static final String G = "Warning";

    static {
        List listAsList = Arrays.asList("Transfer-Encoding", "Upgrade");
        listAsList.getClass();
        H = listAsList;
    }

    private HttpHeaders() {
    }
}

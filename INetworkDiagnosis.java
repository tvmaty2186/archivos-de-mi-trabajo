package com.aliyun.sls.android.network_diagnosis;

import defpackage.at3;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.sdk.trace.SdkTracerProviderBuilder;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface INetworkDiagnosis {
    public static final int DEFAULT_HTTP_DOWNLOAD_BYTES_LIMIT = 65536;
    public static final boolean DEFAULT_HTTP_HEADER_ONLY = false;
    public static final int DEFAULT_MAX_TIMES = 10;
    public static final int DEFAULT_MTR_MAX_PATH = 1;
    public static final int DEFAULT_MTR_MAX_TTL = 30;
    public static final int DEFAULT_PING_SIZE = 64;
    public static final int DEFAULT_TIMEOUT = 2000;
    public static final String DNS_TYPE_IPv4 = "A";
    public static final String DNS_TYPE_IPv6 = "AAAA";
    public static final int INVALID = -1;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Callback {
        void onComplete(Type type, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Callback2 {
        void onComplete(Response response);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class DnsRequest extends PingRequest {
        public String nameServer;
        public String type = INetworkDiagnosis.DNS_TYPE_IPv4;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class HttpCredential {
        private SSLContext sslContext;
        private X509TrustManager trustManager;

        public HttpCredential(SSLContext sSLContext, X509TrustManager x509TrustManager) {
            this.sslContext = sSLContext;
            this.trustManager = x509TrustManager;
        }

        public SSLContext getSslContext() {
            return this.sslContext;
        }

        public X509TrustManager getTrustManager() {
            return this.trustManager;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface HttpCredentialCallback {
        HttpCredential getCredential(String str, Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class HttpRequest extends PingRequest {
        public HttpCredential credential;
        public String ip;
        public boolean headerOnly = false;
        public int downloadBytesLimit = 65536;

        public HttpRequest() {
            this.timeout = 30000;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class MtrRequest extends PingRequest {
        public int maxTTL = 30;
        public int maxPaths = 1;
        public int proto = 1;
        public Protocol protocol = Protocol.ALL;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum Protocol {
            ALL("all"),
            ICMP("icmp"),
            UDP("udp");

            public final String protocol;

            Protocol(String str) {
                this.protocol = str;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class PingRequest extends Request {
        public int size = 64;
        public int maxTimes = 10;
        public int timeout = 2000;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Request {
        public Object context;
        public String domain;
        public Map<String, String> extension;
        public at3 flowNode;
        public boolean multiplePortsDetect = true;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Response {
        public String content;
        public Object context;
        public String error;
        public Type type;

        public static Response error(String str, Type type) {
            Response response = new Response();
            response.error = str;
            response.type = type;
            return response;
        }

        public static Response response(Object obj, Type type, String str) {
            Response response = new Response();
            response.context = obj;
            response.type = type;
            response.content = str;
            return response;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class TcpPingRequest extends PingRequest {
        public String payload;
        public int port = -1;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Type {
        HTTP(HttpHost.DEFAULT_SCHEME_NAME),
        PING("ping"),
        TCPPING("tcpping"),
        UDP("udp"),
        MTR("mtr"),
        DNS("dns"),
        TAG("tag"),
        UNKNOWN("unknown");

        private static final Map<String, Type> ENUM_MAP = new HashMap<String, Type>(5) { // from class: com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis.Type.1
            {
                Type type = Type.HTTP;
                put(type.value, type);
                Type type2 = Type.PING;
                put(type2.value, type2);
                Type type3 = Type.TCPPING;
                put(type3.value, type3);
                Type type4 = Type.UDP;
                put(type4.value, type4);
                Type type5 = Type.MTR;
                put(type5.value, type5);
                Type type6 = Type.DNS;
                put(type6.value, type6);
                Type type7 = Type.TAG;
                put(type7.value, type7);
            }
        };
        public final String value;

        Type(String str) {
            this.value = str;
        }

        public static Type of(String str) {
            Map<String, Type> map = ENUM_MAP;
            return map.containsKey(str.toLowerCase()) ? map.get(str) : UNKNOWN;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class UdpRequest extends TcpPingRequest {
    }

    void disableExNetworkInfo();

    void dns(DnsRequest dnsRequest);

    void dns(DnsRequest dnsRequest, Callback2 callback2);

    @Deprecated
    void dns(String str);

    @Deprecated
    void dns(String str, Callback callback);

    @Deprecated
    void dns(String str, String str2, Callback callback);

    @Deprecated
    void dns(String str, String str2, String str3, int i2, Callback callback);

    @Deprecated
    void dns(String str, String str2, String str3, Callback callback);

    void http(HttpRequest httpRequest);

    void http(HttpRequest httpRequest, Callback2 callback2);

    @Deprecated
    void http(String str);

    @Deprecated
    void http(String str, Callback callback);

    @Deprecated
    void http(String str, Callback callback, HttpCredential httpCredential);

    void mtr(MtrRequest mtrRequest);

    void mtr(MtrRequest mtrRequest, Callback2 callback2);

    @Deprecated
    void mtr(String str);

    @Deprecated
    void mtr(String str, int i2, int i3, int i4, int i5, Callback callback);

    @Deprecated
    void mtr(String str, int i2, int i3, int i4, Callback callback);

    @Deprecated
    void mtr(String str, int i2, int i3, Callback callback);

    @Deprecated
    void mtr(String str, int i2, Callback callback);

    @Deprecated
    void mtr(String str, Callback callback);

    void ping(PingRequest pingRequest);

    void ping(PingRequest pingRequest, Callback2 callback2);

    @Deprecated
    void ping(String str);

    @Deprecated
    void ping(String str, int i2, int i3, int i4, Callback callback);

    @Deprecated
    void ping(String str, int i2, int i3, Callback callback);

    @Deprecated
    void ping(String str, int i2, Callback callback);

    @Deprecated
    void ping(String str, Callback callback);

    void registerCallback(Callback2 callback2);

    @Deprecated
    void registerCallback(Callback callback);

    void registerHttpCredentialCallback(HttpCredentialCallback httpCredentialCallback);

    void setMultiplePortsDetect(boolean z);

    void setOpenTelemetrySdk(OpenTelemetry openTelemetry);

    void setPolicyDomain(String str);

    void setUserTags(String[] strArr);

    void setupTracer(SdkTracerProviderBuilder sdkTracerProviderBuilder);

    void startWithTag(String str, Callback2 callback2);

    void tag(String str);

    void tag(String str, Callback2 callback2);

    void tcpPing(TcpPingRequest tcpPingRequest);

    void tcpPing(TcpPingRequest tcpPingRequest, Callback2 callback2);

    @Deprecated
    void tcpPing(String str, int i2);

    @Deprecated
    void tcpPing(String str, int i2, int i3, int i4, Callback callback);

    @Deprecated
    void tcpPing(String str, int i2, int i3, Callback callback);

    @Deprecated
    void tcpPing(String str, int i2, Callback callback);

    void udp(UdpRequest udpRequest);

    void udp(UdpRequest udpRequest, Callback2 callback2);

    void updateExtensions(Map<String, String> map);
}

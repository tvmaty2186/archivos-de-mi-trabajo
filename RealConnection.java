package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.bn1;
import defpackage.dd1;
import defpackage.ex8;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.gg;
import defpackage.h19;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.jn1;
import defpackage.kd4;
import defpackage.kt0;
import defpackage.lt0;
import defpackage.mu8;
import defpackage.nb8;
import defpackage.nc3;
import defpackage.o52;
import defpackage.ou8;
import defpackage.pda;
import defpackage.rv;
import defpackage.sa2;
import defpackage.vm4;
import defpackage.yz0;
import defpackage.zy9;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.b;
import okhttp3.c;
import okhttp3.d;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000  \u00012\u00020\u00012\u00020\u0002:\u0002 \u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u000bJE\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010$\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 H\u0000¢\u0006\u0004\b\"\u0010#J\u001f\u0010,\u001a\u00020)2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u00102\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b0\u00101J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u00103J\r\u00104\u001a\u00020\t¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010C\u001a\u00020\t2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bF\u0010GJ'\u0010M\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\u0006\u0010H\u001a\u00020\u00052\u0006\u0010J\u001a\u00020IH\u0000¢\u0006\u0004\bK\u0010LJ!\u0010R\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010IH\u0000¢\u0006\u0004\bP\u0010QJ\u000f\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XJ7\u0010Y\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bY\u0010ZJ/\u0010[\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b[\u0010\\J/\u0010_\u001a\u00020\t2\u0006\u0010^\u001a\u00020]2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\t2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\bc\u0010dJ1\u0010i\u001a\u0004\u0018\u00010e2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020eH\u0002¢\u0006\u0004\bk\u0010lJ\u001d\u0010n\u001a\u00020\u00162\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00050 H\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u00162\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\u00162\u0006\u0010h\u001a\u00020g2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\br\u0010sR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010t\u001a\u0004\bu\u0010vR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010wR\u0018\u0010x\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010yR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010zR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\f\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\f\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u000e\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010\u0084\u0001R(\u0010\u0089\u0001\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0005\b\u008d\u0001\u0010bR\u0019\u0010\u008e\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008a\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008a\u0001R*\u0010\u0093\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0\u0092\u00010\u0091\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010\u009f\u0001\u001a\u00020\u00168@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u0086\u0001¨\u0006¡\u0001"}, d2 = {"Lokhttp3/internal/connection/RealConnection;", "Lokhttp3/internal/http2/Http2Connection$Listener;", "Lbn1;", "Lokhttp3/internal/connection/RealConnectionPool;", "connectionPool", "Lh19;", "route", "<init>", "(Lokhttp3/internal/connection/RealConnectionPool;Lh19;)V", "", "noNewExchanges$okhttp", "()V", "noNewExchanges", "noCoalescedConnections$okhttp", "noCoalescedConnections", "incrementSuccessCount$okhttp", "incrementSuccessCount", "", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "", "connectionRetryEnabled", "Lfy0;", NotificationCompat.CATEGORY_CALL, "Lnc3;", "eventListener", "connect", "(IIIIZLfy0;Lnc3;)V", "Lgg;", "address", "", "routes", "isEligible$okhttp", "(Lgg;Ljava/util/List;)Z", "isEligible", "Ljd7;", "client", "Lokhttp3/internal/http/RealInterceptorChain;", "chain", "Lokhttp3/internal/http/ExchangeCodec;", "newCodec$okhttp", "(Ljd7;Lokhttp3/internal/http/RealInterceptorChain;)Lokhttp3/internal/http/ExchangeCodec;", "newCodec", "Lokhttp3/internal/connection/Exchange;", "exchange", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "newWebSocketStreams$okhttp", "(Lokhttp3/internal/connection/Exchange;)Lokhttp3/internal/ws/RealWebSocket$Streams;", "newWebSocketStreams", "()Lh19;", "cancel", "Ljava/net/Socket;", "socket", "()Ljava/net/Socket;", "doExtensiveChecks", "isHealthy", "(Z)Z", "Lokhttp3/internal/http2/Http2Stream;", "stream", "onStream", "(Lokhttp3/internal/http2/Http2Stream;)V", "Lokhttp3/internal/http2/Http2Connection;", "connection", "Lokhttp3/internal/http2/Settings;", "settings", "onSettings", "(Lokhttp3/internal/http2/Http2Connection;Lokhttp3/internal/http2/Settings;)V", "Lokhttp3/d;", "handshake", "()Lokhttp3/d;", "failedRoute", "Ljava/io/IOException;", "failure", "connectFailed$okhttp", "(Ljd7;Lh19;Ljava/io/IOException;)V", "connectFailed", "Lokhttp3/internal/connection/RealCall;", "e", "trackFailure$okhttp", "(Lokhttp3/internal/connection/RealCall;Ljava/io/IOException;)V", "trackFailure", "Lokhttp3/Protocol;", "protocol", "()Lokhttp3/Protocol;", "", "toString", "()Ljava/lang/String;", "connectTunnel", "(IIILfy0;Lnc3;)V", "connectSocket", "(IILfy0;Lnc3;)V", "Lokhttp3/internal/connection/ConnectionSpecSelector;", "connectionSpecSelector", "establishProtocol", "(Lokhttp3/internal/connection/ConnectionSpecSelector;ILfy0;Lnc3;)V", "startHttp2", "(I)V", "connectTls", "(Lokhttp3/internal/connection/ConnectionSpecSelector;)V", "Lou8;", "tunnelRequest", "Lvm4;", "url", "createTunnel", "(IILou8;Lvm4;)Lou8;", "createTunnelRequest", "()Lou8;", "candidates", "routeMatchesAny", "(Ljava/util/List;)Z", "supportsUrl", "(Lvm4;)Z", "certificateSupportHost", "(Lvm4;Lokhttp3/d;)Z", "Lokhttp3/internal/connection/RealConnectionPool;", "getConnectionPool", "()Lokhttp3/internal/connection/RealConnectionPool;", "Lh19;", "rawSocket", "Ljava/net/Socket;", "Lokhttp3/d;", "Lokhttp3/Protocol;", "http2Connection", "Lokhttp3/internal/http2/Http2Connection;", "Llt0;", "source", "Llt0;", "Lkt0;", "sink", "Lkt0;", "Z", "getNoNewExchanges", "()Z", "setNoNewExchanges", "(Z)V", "routeFailureCount", "I", "getRouteFailureCount$okhttp", "()I", "setRouteFailureCount$okhttp", "successCount", "refusedStreamCount", "allocationLimit", "", "Ljava/lang/ref/Reference;", "calls", "Ljava/util/List;", "getCalls", "()Ljava/util/List;", "", "idleAtNs", "J", "getIdleAtNs$okhttp", "()J", "setIdleAtNs$okhttp", "(J)V", "isMultiplexed$okhttp", "isMultiplexed", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RealConnection extends Http2Connection.Listener implements bn1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
    private static final int MAX_TUNNEL_ATTEMPTS = 21;

    @NotNull
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    private int allocationLimit;

    @NotNull
    private final List<Reference<RealCall>> calls;

    @NotNull
    private final RealConnectionPool connectionPool;

    @Nullable
    private d handshake;

    @Nullable
    private Http2Connection http2Connection;
    private long idleAtNs;
    private boolean noCoalescedConnections;
    private boolean noNewExchanges;

    @Nullable
    private Protocol protocol;

    @Nullable
    private Socket rawSocket;
    private int refusedStreamCount;

    @NotNull
    private final h19 route;
    private int routeFailureCount;

    @Nullable
    private kt0 sink;

    @Nullable
    private Socket socket;

    @Nullable
    private lt0 source;
    private int successCount;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RealConnection(@NotNull RealConnectionPool realConnectionPool, @NotNull h19 h19Var) {
        realConnectionPool.getClass();
        h19Var.getClass();
        this.connectionPool = realConnectionPool;
        this.route = h19Var;
        this.allocationLimit = 1;
        this.calls = new ArrayList();
        this.idleAtNs = Long.MAX_VALUE;
    }

    private final boolean certificateSupportHost(vm4 url, d handshake) {
        List listC = handshake.c();
        if (!listC.isEmpty()) {
            OkHostnameVerifier okHostnameVerifier = OkHostnameVerifier.INSTANCE;
            String str = url.d;
            Object obj = listC.get(0);
            obj.getClass();
            if (okHostnameVerifier.verify(str, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void connectSocket(int connectTimeout, int readTimeout, fy0 call, nc3 eventListener) throws IOException {
        Socket socketCreateSocket;
        h19 h19Var = this.route;
        Proxy proxy = h19Var.b;
        gg ggVar = h19Var.a;
        Proxy.Type type = proxy.type();
        int i2 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i2 == 1 || i2 == 2) {
            socketCreateSocket = ggVar.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.rawSocket = socketCreateSocket;
        eventListener.connectStart(call, this.route.c, proxy);
        socketCreateSocket.setSoTimeout(readTimeout);
        try {
            Platform.INSTANCE.get().connectSocket(socketCreateSocket, this.route.c, connectTimeout);
            try {
                this.source = sa2.d(sa2.U(socketCreateSocket));
                this.sink = sa2.c(sa2.Q(socketCreateSocket));
            } catch (NullPointerException e) {
                if (Intrinsics.b(e.getMessage(), NPE_THROW_WITH_NULL)) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.route.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private final void connectTls(ConnectionSpecSelector connectionSpecSelector) throws Throwable {
        Protocol protocolA;
        final gg ggVar = this.route.a;
        SSLSocketFactory sSLSocketFactory = ggVar.c;
        vm4 vm4Var = ggVar.f2863i;
        SSLSocket sSLSocket = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket = this.rawSocket;
            String str = vm4Var.d;
            String str2 = vm4Var.d;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, str, vm4Var.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                jn1 jn1VarConfigureSecureSocket = connectionSpecSelector.configureSecureSocket(sSLSocket2);
                if (jn1VarConfigureSecureSocket.b) {
                    Platform.INSTANCE.get().configureTlsExtensions(sSLSocket2, str2, ggVar.j);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                final d dVarA = c.a(session);
                HostnameVerifier hostnameVerifier = ggVar.d;
                hostnameVerifier.getClass();
                if (hostnameVerifier.verify(str2, session)) {
                    final b bVar = ggVar.e;
                    bVar.getClass();
                    this.handshake = new d(dVarA.d(), dVarA.a(), dVarA.b(), new Function0<List<? extends Certificate>>() { // from class: okhttp3.internal.connection.RealConnection.connectTls.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final List<Certificate> invoke() {
                            CertificateChainCleaner certificateChainCleaner = bVar.b;
                            certificateChainCleaner.getClass();
                            return certificateChainCleaner.clean(dVarA.c(), ggVar.f2863i.d);
                        }
                    });
                    bVar.b(str2, new Function0<List<? extends X509Certificate>>() { // from class: okhttp3.internal.connection.RealConnection.connectTls.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final List<X509Certificate> invoke() {
                            d dVar = RealConnection.this.handshake;
                            dVar.getClass();
                            List<Certificate> listC = dVar.c();
                            ArrayList arrayList = new ArrayList(dd1.o(listC, 10));
                            for (Certificate certificate : listC) {
                                certificate.getClass();
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    String selectedProtocol = jn1VarConfigureSecureSocket.b ? Platform.INSTANCE.get().getSelectedProtocol(sSLSocket2) : null;
                    this.socket = sSLSocket2;
                    this.source = sa2.d(sa2.U(sSLSocket2));
                    this.sink = sa2.c(sa2.Q(sSLSocket2));
                    if (selectedProtocol != null) {
                        Protocol.Companion.getClass();
                        protocolA = nb8.a(selectedProtocol);
                    } else {
                        protocolA = Protocol.HTTP_1_1;
                    }
                    this.protocol = protocolA;
                    Platform.INSTANCE.get().afterHandshake(sSLSocket2);
                    return;
                }
                List listC = dVarA.c();
                if (listC.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + str2 + " not verified (no certificates)");
                }
                Object obj = listC.get(0);
                obj.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(str2);
                sb.append(" not verified:\n              |    certificate: ");
                b bVar2 = b.c;
                sb.append(rv.e0(x509Certificate));
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(OkHostnameVerifier.INSTANCE.allSubjectAltNames(x509Certificate));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(zy9.d(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    Platform.INSTANCE.get().afterHandshake(sSLSocket);
                }
                if (sSLSocket != null) {
                    Util.closeQuietly((Socket) sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void connectTunnel(int connectTimeout, int readTimeout, int writeTimeout, fy0 call, nc3 eventListener) throws IOException {
        ou8 ou8VarCreateTunnelRequest = createTunnelRequest();
        vm4 vm4Var = ou8VarCreateTunnelRequest.a;
        for (int i2 = 0; i2 < 21; i2++) {
            connectSocket(connectTimeout, readTimeout, call, eventListener);
            ou8VarCreateTunnelRequest = createTunnel(readTimeout, writeTimeout, ou8VarCreateTunnelRequest, vm4Var);
            if (ou8VarCreateTunnelRequest == null) {
                return;
            }
            Socket socket = this.rawSocket;
            if (socket != null) {
                Util.closeQuietly(socket);
            }
            this.rawSocket = null;
            this.sink = null;
            this.source = null;
            h19 h19Var = this.route;
            eventListener.connectEnd(call, h19Var.c, h19Var.b, null);
        }
    }

    private final ou8 createTunnel(int readTimeout, int writeTimeout, ou8 tunnelRequest, vm4 url) throws IOException {
        String str = "CONNECT " + Util.toHostHeader(url, true) + " HTTP/1.1";
        while (true) {
            lt0 lt0Var = this.source;
            lt0Var.getClass();
            kt0 kt0Var = this.sink;
            kt0Var.getClass();
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, lt0Var, kt0Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            lt0Var.timeout().timeout(readTimeout, timeUnit);
            kt0Var.timeout().timeout(writeTimeout, timeUnit);
            http1ExchangeCodec.writeRequest(tunnelRequest.c, str);
            http1ExchangeCodec.finishRequest();
            ex8 responseHeaders = http1ExchangeCodec.readResponseHeaders(false);
            responseHeaders.getClass();
            responseHeaders.p(tunnelRequest);
            fx8 fx8VarC = responseHeaders.c();
            http1ExchangeCodec.skipConnectBody(fx8VarC);
            int iM = fx8VarC.m();
            if (iM == 200) {
                if (lt0Var.getBuffer().exhausted() && kt0Var.getBuffer().exhausted()) {
                    return null;
                }
                ho3.h("TLS tunnel buffered too many bytes!");
                return null;
            }
            if (iM != 407) {
                kd4.e(fx8VarC.m(), "Unexpected response code for CONNECT: ");
                return null;
            }
            h19 h19Var = this.route;
            ou8 ou8VarAuthenticate = h19Var.a.f.authenticate(h19Var, fx8VarC);
            if (ou8VarAuthenticate == null) {
                ho3.h("Failed to authenticate with proxy");
                return null;
            }
            if ("close".equalsIgnoreCase(fx8.p(fx8VarC, "Connection"))) {
                return ou8VarAuthenticate;
            }
            tunnelRequest = ou8VarAuthenticate;
        }
    }

    private final ou8 createTunnelRequest() throws IOException {
        mu8 mu8Var = new mu8();
        vm4 vm4Var = this.route.a.f2863i;
        vm4Var.getClass();
        mu8Var.a = vm4Var;
        mu8Var.f(null, "CONNECT");
        mu8Var.e(HttpHeaders.HOST, Util.toHostHeader(this.route.a.f2863i, true));
        mu8Var.e("Proxy-Connection", "Keep-Alive");
        mu8Var.e("User-Agent", "okhttp/4.12.0");
        ou8 ou8VarB = mu8Var.b();
        ex8 ex8Var = new ex8();
        ex8Var.p(ou8VarB);
        ex8Var.m(Protocol.HTTP_1_1);
        ex8Var.f(TTAdConstant.DOWNLOAD_APP_INFO_CODE);
        ex8Var.j("Preemptive Authenticate");
        ex8Var.b(Util.EMPTY_RESPONSE);
        ex8Var.q(-1L);
        ex8Var.n(-1L);
        ex8Var.h();
        fx8 fx8VarC = ex8Var.c();
        h19 h19Var = this.route;
        ou8 ou8VarAuthenticate = h19Var.a.f.authenticate(h19Var, fx8VarC);
        return ou8VarAuthenticate == null ? ou8VarB : ou8VarAuthenticate;
    }

    private final void establishProtocol(ConnectionSpecSelector connectionSpecSelector, int pingIntervalMillis, fy0 call, nc3 eventListener) throws Throwable {
        gg ggVar = this.route.a;
        if (ggVar.c != null) {
            eventListener.secureConnectStart(call);
            connectTls(connectionSpecSelector);
            eventListener.secureConnectEnd(call, this.handshake);
            if (this.protocol == Protocol.HTTP_2) {
                startHttp2(pingIntervalMillis);
                return;
            }
            return;
        }
        List list = ggVar.j;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        boolean zContains = list.contains(protocol);
        Socket socket = this.rawSocket;
        if (!zContains) {
            this.socket = socket;
            this.protocol = Protocol.HTTP_1_1;
        } else {
            this.socket = socket;
            this.protocol = protocol;
            startHttp2(pingIntervalMillis);
        }
    }

    private final boolean routeMatchesAny(List<h19> candidates) {
        List<h19> list = candidates;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (h19 h19Var : list) {
            Proxy.Type type = h19Var.b.type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.route.b.type() == type2 && Intrinsics.b(this.route.c, h19Var.c)) {
                return true;
            }
        }
        return false;
    }

    private final void startHttp2(int pingIntervalMillis) throws IOException {
        Socket socket = this.socket;
        socket.getClass();
        lt0 lt0Var = this.source;
        lt0Var.getClass();
        kt0 kt0Var = this.sink;
        kt0Var.getClass();
        socket.setSoTimeout(0);
        Http2Connection http2ConnectionBuild = new Http2Connection.Builder(true, TaskRunner.INSTANCE).socket(socket, this.route.a.f2863i.d, lt0Var, kt0Var).listener(this).pingIntervalMillis(pingIntervalMillis).build();
        this.http2Connection = http2ConnectionBuild;
        this.allocationLimit = Http2Connection.INSTANCE.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        Http2Connection.start$default(http2ConnectionBuild, false, null, 3, null);
    }

    private final boolean supportsUrl(vm4 url) {
        d dVar;
        if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
            o52.i("Thread ", Thread.currentThread().getName(), " MUST hold lock on ", this);
            return false;
        }
        vm4 vm4Var = this.route.a.f2863i;
        if (url.e != vm4Var.e) {
            return false;
        }
        if (Intrinsics.b(url.d, vm4Var.d)) {
            return true;
        }
        if (!this.noCoalescedConnections && (dVar = this.handshake) != null) {
            dVar.getClass();
            if (certificateSupportHost(url, dVar)) {
                return true;
            }
        }
        return false;
    }

    public final void cancel() {
        Socket socket = this.rawSocket;
        if (socket != null) {
            Util.closeQuietly(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x012e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[LOOP:0: B:18:0x0066->B:99:?, LOOP_END, SYNTHETIC] */
    public final void connect(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled, @NotNull fy0 call, @NotNull nc3 eventListener) throws Throwable {
        fy0 fy0Var;
        nc3 nc3Var;
        IOException iOException;
        Socket socket;
        Socket socket2;
        call.getClass();
        eventListener.getClass();
        if (this.protocol != null) {
            j2b.h("already connected");
            return;
        }
        List list = this.route.a.k;
        ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(list);
        gg ggVar = this.route.a;
        if (ggVar.c == null) {
            if (!list.contains(jn1.f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.route.a.f2863i.d;
            if (!Platform.INSTANCE.get().isCleartextTrafficPermitted(str)) {
                throw new RouteException(new UnknownServiceException(yz0.h("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (ggVar.j.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                h19 h19Var = this.route;
                try {
                    if (h19Var.a.c != null && h19Var.b.type() == Proxy.Type.HTTP) {
                        try {
                            connectTunnel(connectTimeout, readTimeout, writeTimeout, call, eventListener);
                            fy0Var = call;
                            nc3Var = eventListener;
                            try {
                                if (this.rawSocket == null) {
                                    break;
                                }
                                try {
                                    establishProtocol(connectionSpecSelector, pingIntervalMillis, fy0Var, nc3Var);
                                    h19 h19Var2 = this.route;
                                    nc3Var.connectEnd(fy0Var, h19Var2.c, h19Var2.b, this.protocol);
                                    break;
                                } catch (IOException e) {
                                    e = e;
                                    iOException = e;
                                    socket = this.socket;
                                    if (socket != null) {
                                        Util.closeQuietly(socket);
                                    }
                                    socket2 = this.rawSocket;
                                    if (socket2 != null) {
                                        Util.closeQuietly(socket2);
                                    }
                                    this.socket = null;
                                    this.rawSocket = null;
                                    this.source = null;
                                    this.sink = null;
                                    this.handshake = null;
                                    this.protocol = null;
                                    this.http2Connection = null;
                                    this.allocationLimit = 1;
                                    h19 h19Var3 = this.route;
                                    nc3Var.connectFailed(fy0Var, h19Var3.c, h19Var3.b, null, iOException);
                                    if (routeException == null) {
                                        routeException = new RouteException(iOException);
                                    } else {
                                        routeException.addConnectException(iOException);
                                    }
                                    if (connectionRetryEnabled) {
                                        throw routeException;
                                    }
                                    if (connectionSpecSelector.connectionFailed(iOException)) {
                                        throw routeException;
                                    }
                                }
                            } catch (IOException e2) {
                                e = e2;
                                iOException = e;
                                socket = this.socket;
                                if (socket != null) {
                                    Util.closeQuietly(socket);
                                }
                                socket2 = this.rawSocket;
                                if (socket2 != null) {
                                    Util.closeQuietly(socket2);
                                }
                                this.socket = null;
                                this.rawSocket = null;
                                this.source = null;
                                this.sink = null;
                                this.handshake = null;
                                this.protocol = null;
                                this.http2Connection = null;
                                this.allocationLimit = 1;
                                h19 h19Var4 = this.route;
                                nc3Var.connectFailed(fy0Var, h19Var4.c, h19Var4.b, null, iOException);
                                if (routeException == null) {
                                    routeException = new RouteException(iOException);
                                } else {
                                    routeException.addConnectException(iOException);
                                }
                                if (connectionRetryEnabled) {
                                    throw routeException;
                                }
                                if (connectionSpecSelector.connectionFailed(iOException)) {
                                    throw routeException;
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                            fy0Var = call;
                            nc3Var = eventListener;
                        }
                    } else {
                        fy0Var = call;
                        nc3Var = eventListener;
                        try {
                            connectSocket(connectTimeout, readTimeout, fy0Var, nc3Var);
                            establishProtocol(connectionSpecSelector, pingIntervalMillis, fy0Var, nc3Var);
                            h19 h19Var5 = this.route;
                            nc3Var.connectEnd(fy0Var, h19Var5.c, h19Var5.b, this.protocol);
                            break;
                            break;
                        } catch (IOException e4) {
                            e = e4;
                            iOException = e;
                            socket = this.socket;
                            if (socket != null) {
                                Util.closeQuietly(socket);
                            }
                            socket2 = this.rawSocket;
                            if (socket2 != null) {
                                Util.closeQuietly(socket2);
                            }
                            this.socket = null;
                            this.rawSocket = null;
                            this.source = null;
                            this.sink = null;
                            this.handshake = null;
                            this.protocol = null;
                            this.http2Connection = null;
                            this.allocationLimit = 1;
                            h19 h19Var6 = this.route;
                            nc3Var.connectFailed(fy0Var, h19Var6.c, h19Var6.b, null, iOException);
                            if (routeException == null) {
                                routeException = new RouteException(iOException);
                            } else {
                                routeException.addConnectException(iOException);
                            }
                            if (connectionRetryEnabled) {
                                throw routeException;
                            }
                            if (connectionSpecSelector.connectionFailed(iOException)) {
                                throw routeException;
                            }
                        }
                    }
                } catch (IOException e5) {
                    e = e5;
                    fy0Var = call;
                    nc3Var = eventListener;
                    iOException = e;
                    socket = this.socket;
                    if (socket != null) {
                        Util.closeQuietly(socket);
                    }
                    socket2 = this.rawSocket;
                    if (socket2 != null) {
                        Util.closeQuietly(socket2);
                    }
                    this.socket = null;
                    this.rawSocket = null;
                    this.source = null;
                    this.sink = null;
                    this.handshake = null;
                    this.protocol = null;
                    this.http2Connection = null;
                    this.allocationLimit = 1;
                    h19 h19Var7 = this.route;
                    nc3Var.connectFailed(fy0Var, h19Var7.c, h19Var7.b, null, iOException);
                    if (routeException == null) {
                        routeException = new RouteException(iOException);
                    } else {
                        routeException.addConnectException(iOException);
                    }
                    if (connectionRetryEnabled) {
                        throw routeException;
                    }
                    if (connectionSpecSelector.connectionFailed(iOException)) {
                        throw routeException;
                    }
                }
            } catch (IOException e6) {
                e = e6;
            }
        }
        h19 h19Var8 = this.route;
        if (h19Var8.a.c != null && h19Var8.b.type() == Proxy.Type.HTTP && this.rawSocket == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.idleAtNs = System.nanoTime();
    }

    public final void connectFailed$okhttp(@NotNull jd7 client, @NotNull h19 failedRoute, @NotNull IOException failure) {
        client.getClass();
        failedRoute.getClass();
        failure.getClass();
        Proxy proxy = failedRoute.b;
        if (proxy.type() != Proxy.Type.DIRECT) {
            gg ggVar = failedRoute.a;
            ggVar.f2862h.connectFailed(ggVar.f2863i.l(), proxy.address(), failure);
        }
        client.C.failed(failedRoute);
    }

    @NotNull
    public final List<Reference<RealCall>> getCalls() {
        return this.calls;
    }

    @NotNull
    public final RealConnectionPool getConnectionPool() {
        return this.connectionPool;
    }

    /* JADX INFO: renamed from: getIdleAtNs$okhttp, reason: from getter */
    public final long getIdleAtNs() {
        return this.idleAtNs;
    }

    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    /* JADX INFO: renamed from: getRouteFailureCount$okhttp, reason: from getter */
    public final int getRouteFailureCount() {
        return this.routeFailureCount;
    }

    @Nullable
    /* JADX INFO: renamed from: handshake, reason: from getter */
    public d getHandshake() {
        return this.handshake;
    }

    public final synchronized void incrementSuccessCount$okhttp() {
        this.successCount++;
    }

    public final boolean isEligible$okhttp(@NotNull gg address, @Nullable List<h19> routes) {
        address.getClass();
        if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
            o52.i("Thread ", Thread.currentThread().getName(), " MUST hold lock on ", this);
            return false;
        }
        if (this.calls.size() < this.allocationLimit && !this.noNewExchanges) {
            boolean zA = this.route.a.a(address);
            vm4 vm4Var = address.f2863i;
            if (zA) {
                if (Intrinsics.b(vm4Var.d, getRoute().a.f2863i.d)) {
                    return true;
                }
                if (this.http2Connection != null && routes != null && routeMatchesAny(routes) && address.d == OkHostnameVerifier.INSTANCE && supportsUrl(vm4Var)) {
                    try {
                        b bVar = address.e;
                        bVar.getClass();
                        String str = vm4Var.d;
                        d handshake = getHandshake();
                        handshake.getClass();
                        bVar.a(str, handshake.c());
                        return true;
                    } catch (SSLPeerUnverifiedException unused) {
                    }
                }
            }
        }
        return false;
    }

    public final boolean isHealthy(boolean doExtensiveChecks) {
        long j;
        if (Util.assertionsEnabled && Thread.holdsLock(this)) {
            o52.i("Thread ", Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return false;
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.rawSocket;
        socket.getClass();
        Socket socket2 = this.socket;
        socket2.getClass();
        lt0 lt0Var = this.source;
        lt0Var.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return http2Connection.isHealthy(jNanoTime);
        }
        synchronized (this) {
            j = jNanoTime - this.idleAtNs;
        }
        if (j < 10000000000L || !doExtensiveChecks) {
            return true;
        }
        return Util.isHealthy(socket2, lt0Var);
    }

    public final boolean isMultiplexed$okhttp() {
        return this.http2Connection != null;
    }

    @NotNull
    public final ExchangeCodec newCodec$okhttp(@NotNull jd7 client, @NotNull RealInterceptorChain chain) throws SocketException {
        client.getClass();
        chain.getClass();
        Socket socket = this.socket;
        socket.getClass();
        lt0 lt0Var = this.source;
        lt0Var.getClass();
        kt0 kt0Var = this.sink;
        kt0Var.getClass();
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(client, this, chain, http2Connection);
        }
        socket.setSoTimeout(chain.readTimeoutMillis());
        pda pdaVarTimeout = lt0Var.timeout();
        long readTimeoutMillis$okhttp = chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        pdaVarTimeout.timeout(readTimeoutMillis$okhttp, timeUnit);
        kt0Var.timeout().timeout(chain.getWriteTimeoutMillis(), timeUnit);
        return new Http1ExchangeCodec(client, this, lt0Var, kt0Var);
    }

    @NotNull
    public final RealWebSocket.Streams newWebSocketStreams$okhttp(@NotNull final Exchange exchange) throws SocketException {
        exchange.getClass();
        Socket socket = this.socket;
        socket.getClass();
        final lt0 lt0Var = this.source;
        lt0Var.getClass();
        final kt0 kt0Var = this.sink;
        kt0Var.getClass();
        socket.setSoTimeout(0);
        noNewExchanges$okhttp();
        return new RealWebSocket.Streams(lt0Var, kt0Var) { // from class: okhttp3.internal.connection.RealConnection$newWebSocketStreams$1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                exchange.bodyComplete(-1L, true, true, null);
            }
        };
    }

    public final synchronized void noCoalescedConnections$okhttp() {
        this.noCoalescedConnections = true;
    }

    public final synchronized void noNewExchanges$okhttp() {
        this.noNewExchanges = true;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public synchronized void onSettings(@NotNull Http2Connection connection, @NotNull Settings settings) {
        connection.getClass();
        settings.getClass();
        this.allocationLimit = settings.getMaxConcurrentStreams();
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onStream(@NotNull Http2Stream stream) throws IOException {
        stream.getClass();
        stream.close(ErrorCode.REFUSED_STREAM, null);
    }

    @NotNull
    public Protocol protocol() {
        Protocol protocol = this.protocol;
        protocol.getClass();
        return protocol;
    }

    @NotNull
    /* JADX INFO: renamed from: route, reason: from getter */
    public h19 getRoute() {
        return this.route;
    }

    public final void setIdleAtNs$okhttp(long j) {
        this.idleAtNs = j;
    }

    public final void setNoNewExchanges(boolean z) {
        this.noNewExchanges = z;
    }

    public final void setRouteFailureCount$okhttp(int i2) {
        this.routeFailureCount = i2;
    }

    @NotNull
    public Socket socket() {
        Socket socket = this.socket;
        socket.getClass();
        return socket;
    }

    @NotNull
    public String toString() {
        Object objA;
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.route.a.f2863i.d);
        sb.append(':');
        sb.append(this.route.a.f2863i.e);
        sb.append(", proxy=");
        sb.append(this.route.b);
        sb.append(" hostAddress=");
        sb.append(this.route.c);
        sb.append(" cipherSuite=");
        d dVar = this.handshake;
        if (dVar == null || (objA = dVar.a()) == null) {
            objA = "none";
        }
        sb.append(objA);
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }

    public final synchronized void trackFailure$okhttp(@NotNull RealCall call, @Nullable IOException e) {
        try {
            call.getClass();
            if (e instanceof StreamResetException) {
                if (((StreamResetException) e).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i2 = this.refusedStreamCount + 1;
                    this.refusedStreamCount = i2;
                    if (i2 > 1) {
                        this.noNewExchanges = true;
                        this.routeFailureCount++;
                    }
                } else if (((StreamResetException) e).errorCode != ErrorCode.CANCEL || !call.getCanceled()) {
                    this.noNewExchanges = true;
                    this.routeFailureCount++;
                }
            } else if (!isMultiplexed$okhttp() || (e instanceof ConnectionShutdownException)) {
                this.noNewExchanges = true;
                if (this.successCount == 0) {
                    if (e != null) {
                        connectFailed$okhttp(call.getClient(), this.route, e);
                    }
                    this.routeFailureCount++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/connection/RealConnection$Companion;", "", "<init>", "()V", "Lokhttp3/internal/connection/RealConnectionPool;", "connectionPool", "Lh19;", "route", "Ljava/net/Socket;", "socket", "", "idleAtNs", "Lokhttp3/internal/connection/RealConnection;", "newTestConnection", "(Lokhttp3/internal/connection/RealConnectionPool;Lh19;Ljava/net/Socket;J)Lokhttp3/internal/connection/RealConnection;", "IDLE_CONNECTION_HEALTHY_NS", "J", "", "MAX_TUNNEL_ATTEMPTS", "I", "", "NPE_THROW_WITH_NULL", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RealConnection newTestConnection(@NotNull RealConnectionPool connectionPool, @NotNull h19 route, @NotNull Socket socket, long idleAtNs) {
            connectionPool.getClass();
            route.getClass();
            socket.getClass();
            RealConnection realConnection = new RealConnection(connectionPool, route);
            realConnection.socket = socket;
            realConnection.setIdleAtNs$okhttp(idleAtNs);
            return realConnection;
        }

        private Companion() {
        }
    }
}

package com.facebook.react.modules.network;

import android.content.Context;
import android.net.Uri;
import android.webkit.CookieManager;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ao0;
import defpackage.aw0;
import defpackage.c17;
import defpackage.cg6;
import defpackage.d12;
import defpackage.d17;
import defpackage.dd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.e17;
import defpackage.ee6;
import defpackage.f17;
import defpackage.ff2;
import defpackage.fy0;
import defpackage.g17;
import defpackage.h17;
import defpackage.h9c;
import defpackage.id7;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.jr0;
import defpackage.kx8;
import defpackage.l57;
import defpackage.lh8;
import defpackage.mu8;
import defpackage.mw2;
import defpackage.n21;
import defpackage.n98;
import defpackage.o98;
import defpackage.ou8;
import defpackage.pj8;
import defpackage.qu8;
import defpackage.qub;
import defpackage.sq6;
import defpackage.su8;
import defpackage.tu8;
import defpackage.wr1;
import defpackage.xi3;
import defpackage.xr1;
import defpackage.xx3;
import defpackage.xz8;
import defpackage.yh4;
import defpackage.yk7;
import defpackage.yn0;
import defpackage.yx1;
import defpackage.yx3;
import defpackage.zh4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okio.ByteString;
import org.apache.http.HttpHost;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u0000 v2\u00020\u0001:\u0004\u0016\u001b\u001fwB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b'\u0010!J[\u00106\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J]\u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u000202H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020+H\u0016¢\u0006\u0004\bG\u0010>J\u0019\u0010H\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bH\u0010IJe\u0010K\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u0002022\u0006\u0010J\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010LJ#\u0010O\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bO\u0010PJ'\u0010S\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u0010J\u001a\u00020\u00042\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020\u0012H\u0002¢\u0006\u0004\bX\u0010\u0014J\u0017\u0010Y\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bY\u0010VJ1\u0010]\u001a\u0004\u0018\u00010\\2\u0006\u0010Z\u001a\u00020-2\u0006\u0010[\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010J\u001a\u00020\u0004H\u0002¢\u0006\u0004\b]\u0010^J%\u0010b\u001a\u0004\u0018\u00010a2\b\u0010_\u001a\u0004\u0018\u00010-2\b\u0010`\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bb\u0010cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u0002080l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001b0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00160o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010qR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001f0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010t\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "Ljd7;", "client", "", "", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Ljd7;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Ljd7;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "", "initialize", "()V", "invalidate", "Lf17;", "handler", "addUriHandler$ReactAndroid_release", "(Lf17;)V", "addUriHandler", "Ld17;", "addRequestBodyHandler$ReactAndroid_release", "(Ld17;)V", "addRequestBodyHandler", "Le17;", "addResponseHandler$ReactAndroid_release", "(Le17;)V", "addResponseHandler", "removeUriHandler$ReactAndroid_release", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid_release", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid_release", "removeResponseHandler", TJAdUnitConstants.String.METHOD, "url", "", "requestIdAsDouble", "Lcom/facebook/react/bridge/ReadableArray;", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "data", "responseType", "", "useIncrementalUpdates", "timeoutAsDouble", "withCredentials", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "", "requestId", "timeout", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", "eventName", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "extractOrGenerateDevToolsRequestId", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;", NetworkingModule.REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID, "sendRequestInternalReal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZLjava/lang/String;)V", "Ltu8;", "requestBody", "wrapRequestBodyWithProgressEmitter", "(Ltu8;I)Ltu8;", "Lkx8;", "responseBody", "readWithProgress", "(ILjava/lang/String;Lkx8;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "cancelRequest", TtmlNode.TAG_BODY, "contentType", "Lsq6;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;ILjava/lang/String;)Lsq6;", "headersArray", "requestData", "Lzh4;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)Lzh4;", "Ljd7;", "Lyx3;", "cookieHandler", "Lyx3;", "Ljava/lang/String;", "Lxr1;", "cookieJarContainer", "Lxr1;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "c17", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "Networking")
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;

    @NotNull
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";

    @NotNull
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";

    @NotNull
    public static final c17 Companion = new c17();
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;

    @NotNull
    public static final String NAME = "Networking";

    @NotNull
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";

    @NotNull
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";

    @NotNull
    private static final String REQUEST_BODY_KEY_STRING = "string";

    @NotNull
    private static final String REQUEST_BODY_KEY_URI = "uri";

    @NotNull
    private static final String REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID = "devToolsRequestId";

    @NotNull
    private static final String TAG = "Networking";

    @NotNull
    private static final String USER_AGENT_HEADER_NAME = "user-agent";

    @Nullable
    private static yx1 customClientBuilder;

    @NotNull
    private final jd7 client;

    @NotNull
    private final yx3 cookieHandler;

    @Nullable
    private xr1 cookieJarContainer;

    @Nullable
    private final String defaultUserAgent;

    @NotNull
    private final List<d17> requestBodyHandlers;

    @NotNull
    private final Set<Integer> requestIds;

    @NotNull
    private final List<e17> responseHandlers;
    private boolean shuttingDown;

    @NotNull
    private final List<f17> uriHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(@NotNull ReactApplicationContext reactApplicationContext, @Nullable String str, @NotNull jd7 jd7Var, @Nullable List<Object> list) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        jd7Var.getClass();
        this.cookieHandler = new yx3();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            id7 id7VarB = jd7Var.b();
            Iterator<Object> it = list.iterator();
            if (it.hasNext()) {
                throw dv9.e(it);
            }
            jd7Var = new jd7(id7VarB);
        }
        this.client = jd7Var;
        wr1 wr1Var = jd7Var.j;
        this.cookieJarContainer = wr1Var instanceof xr1 ? (xr1) wr1Var : null;
        this.defaultUserAgent = str;
    }

    public static final /* synthetic */ yx1 access$getCustomClientBuilder$cp() {
        return null;
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        List<fy0> listUnmodifiableList;
        List<fy0> listUnmodifiableList2;
        jd7 jd7Var = this.client;
        Integer numValueOf = Integer.valueOf(requestId);
        jd7Var.getClass();
        mw2 mw2Var = jd7Var.a;
        synchronized (mw2Var) {
            try {
                ArrayDeque arrayDeque = mw2Var.d;
                ArrayList arrayList = new ArrayList(dd1.o(arrayDeque, 10));
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RealCall.AsyncCall) it.next()).getThis$0());
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
                listUnmodifiableList.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        for (fy0 fy0Var : listUnmodifiableList) {
            if (numValueOf.equals(Object.class.cast(fy0Var.request().e.get(Object.class)))) {
                fy0Var.cancel();
                return;
            }
        }
        synchronized (mw2Var) {
            try {
                ArrayDeque arrayDeque2 = mw2Var.f;
                ArrayDeque arrayDeque3 = mw2Var.e;
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayDeque3, 10));
                Iterator it2 = arrayDeque3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((RealCall.AsyncCall) it2.next()).getThis$0());
                }
                listUnmodifiableList2 = Collections.unmodifiableList(CollectionsKt.b0(arrayList2, arrayDeque2));
                listUnmodifiableList2.getClass();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (fy0 fy0Var2 : listUnmodifiableList2) {
            if (numValueOf.equals(Object.class.cast(fy0Var2.request().e.get(Object.class)))) {
                fy0Var2.cancel();
                return;
            }
        }
    }

    private final sq6 constructMultipartBody(ReadableArray body, String contentType, int requestId, String devToolsRequestId) {
        cg6 cg6VarE;
        cg6 cg6VarE2;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        sq6 sq6Var = new sq6(0);
        Pattern pattern = cg6.e;
        contentType.getClass();
        try {
            cg6VarE = xz8.E(contentType);
        } catch (IllegalArgumentException unused) {
            cg6VarE = null;
        }
        if (cg6VarE == null) {
            yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Invalid media type.", null);
            return null;
        }
        sq6Var.d(cg6VarE);
        int size = body.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap map = body.getMap(i2);
            if (map == null) {
                yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                return null;
            }
            zh4 zh4VarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (zh4VarExtractHeaders == null) {
                yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strC = zh4VarExtractHeaders.c(CONTENT_TYPE_HEADER_NAME);
            if (strC != null) {
                Pattern pattern2 = cg6.e;
                try {
                    cg6VarE2 = xz8.E(strC);
                } catch (IllegalArgumentException unused2) {
                    cg6VarE2 = null;
                }
                yh4 yh4VarI = zh4VarExtractHeaders.i();
                yh4VarI.g(CONTENT_TYPE_HEADER_NAME);
                zh4VarExtractHeaders = yh4VarI.e();
            } else {
                cg6VarE2 = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = "";
                }
                tu8.Companion.getClass();
                sq6Var.a(zh4VarExtractHeaders, su8.b(string, cg6VarE2));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                Unit unit = Unit.a;
            } else {
                if (cg6VarE2 == null) {
                    yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                reactApplicationContext.getClass();
                InputStream inputStreamT = jr0.t(reactApplicationContext, string2);
                if (inputStreamT == null) {
                    yk7.M(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Could not retrieve file for uri ".concat(string2), null);
                    return null;
                }
                sq6Var.a(zh4VarExtractHeaders, new qu8(cg6VarE2, inputStreamT, 2));
            }
        }
        return sq6Var;
    }

    private final zh4 extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        String str;
        if (headersArray == null) {
            return null;
        }
        yh4 yh4Var = new yh4();
        int size = headersArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableArray array = headersArray.getArray(i2);
            if (array == null || array.size() != 2) {
                return null;
            }
            String string = array.getString(0);
            if (string != null) {
                StringBuilder sb = new StringBuilder(string.length());
                int length = string.length();
                boolean z = false;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = string.charAt(i3);
                    if (Intrinsics.c(cCharAt, 32) <= 0 || Intrinsics.c(cCharAt, 127) >= 0) {
                        z = true;
                    } else {
                        sb.append(cCharAt);
                    }
                }
                if (z) {
                    string = sb.toString();
                }
            }
            String string2 = array.getString(1);
            if (string == null || string2 == null) {
                return null;
            }
            yh4Var.d(string, string2);
        }
        if (yh4Var.f(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            yh4Var.a(USER_AGENT_HEADER_NAME, str);
        }
        if (requestData == null || !requestData.hasKey(REQUEST_BODY_KEY_STRING)) {
            yh4Var.g(CONTENT_ENCODING_HEADER_NAME);
        }
        return yh4Var.e();
    }

    private final String extractOrGenerateDevToolsRequestId(ReadableMap data) {
        String string = (data != null && data.hasKey(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) && data.getType(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) == ReadableType.String) ? data.getString(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) : null;
        return string == null ? do3.d() : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, String devToolsRequestId, kx8 responseBody) throws IOException {
        long j;
        long j2;
        long j3;
        Charset charsetA;
        ee6 ee6Var;
        InputStream inputStreamByteStream;
        byte[] bArr;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        long jContentLength = -1;
        try {
            responseBody.getClass();
            o98 o98Var = (o98) responseBody;
            j = o98Var.g;
            try {
                try {
                    jContentLength = o98Var.d.getContentLength();
                    while (true) {
                        int i2 = inputStreamByteStream.read(bArr);
                        if (i2 == -1) {
                            inputStreamByteStream.close();
                            return;
                        }
                        yk7.L(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, ee6Var.q(i2, bArr), j3, j2);
                    }
                } catch (ClassCastException unused) {
                }
                bArr = new byte[8192];
                reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            } catch (Throwable th) {
                inputStreamByteStream.close();
                throw th;
            }
        } catch (ClassCastException unused2) {
            j = -1;
        }
        j2 = jContentLength;
        j3 = j;
        if (responseBody.contentType() == null) {
            charsetA = StandardCharsets.UTF_8;
        } else {
            cg6 cg6VarContentType = responseBody.contentType();
            charsetA = cg6VarContentType != null ? cg6VarContentType.a(StandardCharsets.UTF_8) : null;
            if (charsetA == null) {
                l57.q(responseBody.contentType(), "Null character set for Content-Type: ");
                return;
            }
        }
        charsetA.getClass();
        ee6Var = new ee6(charsetA);
        inputStreamByteStream = responseBody.byteStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0316  */
    private final void sendRequestInternalReal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials, String devToolsRequestId) {
        int i2;
        String str;
        ReactApplicationContext reactApplicationContext;
        d17 next;
        tu8 tu8VarR;
        String str2;
        cg6 cg6VarE;
        cg6 cg6VarE2;
        cg6 cg6VarE3;
        Charset charset;
        cg6 cg6VarE4;
        String string;
        String str3;
        int i3;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(url);
            for (f17 f17Var : this.uriHandlers) {
                try {
                    uri.getClass();
                    try {
                        ((ao0) f17Var).getClass();
                        responseType.getClass();
                        String scheme = uri.getScheme();
                        if ((Intrinsics.b(scheme, HttpHost.DEFAULT_SCHEME_NAME) || Intrinsics.b(scheme, "https") || !responseType.equals("blob")) ? false : true) {
                            Pair pairA = ((ao0) f17Var).a(uri);
                            WritableMap writableMap = (WritableMap) pairA.component1();
                            byte[] bArr = (byte[]) pairA.component2();
                            byte[] bytes = writableMap.toString().getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            long length = bytes.length;
                            i2 = requestId;
                            ReactApplicationContext reactApplicationContext2 = reactApplicationContextIfActiveOrWarn;
                            try {
                                yk7.O(reactApplicationContext2, i2, devToolsRequestId, url, 200, b.d(), length);
                                reactApplicationContext = reactApplicationContext2;
                                i3 = i2;
                                str3 = devToolsRequestId;
                                try {
                                    yk7.H(reactApplicationContext, i3, str3, writableMap, bArr);
                                    yk7.N(reactApplicationContext, i3, str3, length);
                                    return;
                                } catch (IOException e) {
                                    e = e;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                reactApplicationContext = reactApplicationContext2;
                                str3 = devToolsRequestId;
                            }
                        } else {
                            reactApplicationContextIfActiveOrWarn = reactApplicationContextIfActiveOrWarn;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        str3 = devToolsRequestId;
                        reactApplicationContext = reactApplicationContextIfActiveOrWarn;
                        i3 = requestId;
                    }
                } catch (IOException e4) {
                    e = e4;
                }
                str3 = devToolsRequestId;
                reactApplicationContext = reactApplicationContextIfActiveOrWarn;
                i3 = requestId;
                i2 = i3;
                str = str3;
                yk7.M(reactApplicationContext, i2, str, e.getMessage(), e);
                return;
            }
            ReactApplicationContext reactApplicationContext3 = reactApplicationContextIfActiveOrWarn;
            try {
                mu8 mu8Var = new mu8();
                mu8Var.h(url == null ? "" : url);
                if (requestId != 0) {
                    mu8Var.g(Object.class, Integer.valueOf(requestId));
                }
                id7 id7VarB = this.client.b();
                Companion.getClass();
                access$getCustomClientBuilder$cp();
                if (!withCredentials) {
                    id7VarB.j = wr1.Z8;
                }
                if (useIncrementalUpdates) {
                    id7VarB.d.add(new g17(responseType, reactApplicationContext3, requestId));
                }
                if (timeout != this.client.x) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    timeUnit.getClass();
                    id7VarB.x = Util.checkDuration("timeout", timeout, timeUnit);
                }
                jd7 jd7Var = new jd7(id7VarB);
                zh4 zh4VarExtractHeaders = extractHeaders(headers, data);
                if (zh4VarExtractHeaders == null) {
                    yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Unrecognized headers format", null);
                    return;
                }
                String strC = zh4VarExtractHeaders.c(CONTENT_TYPE_HEADER_NAME);
                String strC2 = zh4VarExtractHeaders.c(CONTENT_ENCODING_HEADER_NAME);
                mu8Var.c = zh4VarExtractHeaders.i();
                if (data == null) {
                    next = null;
                    break;
                }
                Iterator<d17> it = this.requestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        ((yn0) next).getClass();
                    }
                } while (!data.hasKey("blob"));
                if (data != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = method.toLowerCase(locale);
                    lowerCase.getClass();
                    if (lowerCase.equals("get")) {
                        tu8VarR = jr0.r(method);
                    } else {
                        String lowerCase2 = method.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (lowerCase2.equals(TtmlNode.TAG_HEAD)) {
                            tu8VarR = jr0.r(method);
                        } else if (next != null) {
                            yn0 yn0Var = (yn0) next;
                            if (data.hasKey("type") && (string = data.getString("type")) != null && string.length() != 0) {
                                strC = data.getString("type");
                            }
                            if (strC == null) {
                                strC = OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE;
                            }
                            ReadableMap map = data.getMap("blob");
                            if (map == null) {
                                j2b.h("Required value was null.");
                                return;
                            }
                            byte[] bArrResolve = yn0Var.a.resolve(map.getString("blobId"), map.getInt("offset"), map.getInt(TJAdUnitConstants.String.SIZE));
                            if (bArrResolve == null) {
                                j2b.h("Required value was null.");
                                return;
                            }
                            su8 su8Var = tu8.Companion;
                            Pattern pattern = cg6.e;
                            try {
                                cg6VarE4 = xz8.E(strC);
                            } catch (IllegalArgumentException unused) {
                                cg6VarE4 = null;
                            }
                            tu8VarR = su8.c(su8Var, cg6VarE4, bArrResolve, 0, 12);
                        } else if (data.hasKey(REQUEST_BODY_KEY_STRING)) {
                            if (strC == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string2 = data.getString(REQUEST_BODY_KEY_STRING);
                            Pattern pattern2 = cg6.e;
                            try {
                                cg6VarE3 = xz8.E(strC);
                            } catch (IllegalArgumentException unused2) {
                                cg6VarE3 = null;
                            }
                            if ("gzip".equalsIgnoreCase(strC2)) {
                                if (cg6VarE3 == null || string2 == null) {
                                    tu8VarR = null;
                                } else {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                        byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
                                        bytes2.getClass();
                                        gZIPOutputStream.write(bytes2);
                                        gZIPOutputStream.close();
                                        su8 su8Var2 = tu8.Companion;
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArray.getClass();
                                        tu8VarR = su8.c(su8Var2, cg6VarE3, byteArray, 0, 12);
                                    } catch (IOException unused3) {
                                        tu8VarR = null;
                                    }
                                }
                                if (tu8VarR == null) {
                                    yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Failed to gzip request body", null);
                                    return;
                                }
                            } else {
                                if (cg6VarE3 == null) {
                                    charset = StandardCharsets.UTF_8;
                                } else {
                                    Charset charsetA = cg6VarE3.a(StandardCharsets.UTF_8);
                                    if (charsetA == null) {
                                        j2b.h("Required value was null.");
                                        return;
                                    }
                                    charset = charsetA;
                                }
                                if (string2 == null) {
                                    yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Received request but body was empty", null);
                                    return;
                                }
                                su8 su8Var3 = tu8.Companion;
                                charset.getClass();
                                byte[] bytes3 = string2.getBytes(charset);
                                bytes3.getClass();
                                tu8VarR = su8.c(su8Var3, cg6VarE3, bytes3, 0, 12);
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_BASE64)) {
                            if (strC == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string3 = data.getString(REQUEST_BODY_KEY_BASE64);
                            if (string3 == null) {
                                j2b.h("Required value was null.");
                                return;
                            }
                            Pattern pattern3 = cg6.e;
                            try {
                                cg6VarE2 = xz8.E(strC);
                            } catch (IllegalArgumentException unused4) {
                                cg6VarE2 = null;
                            }
                            if (cg6VarE2 == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Invalid content type specified: ".concat(strC), null);
                                return;
                            }
                            ByteString.Companion.getClass();
                            ByteString byteStringA = aw0.a(string3);
                            if (byteStringA == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Request body base64 string was invalid", null);
                                return;
                            } else {
                                tu8.Companion.getClass();
                                tu8VarR = new qu8(cg6VarE2, byteStringA, 1);
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_URI)) {
                            if (strC == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string4 = data.getString(REQUEST_BODY_KEY_URI);
                            if (string4 == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Request body URI field was set but null", null);
                                return;
                            }
                            ReactApplicationContext reactApplicationContext4 = getReactApplicationContext();
                            reactApplicationContext4.getClass();
                            InputStream inputStreamT = jr0.t(reactApplicationContext4, string4);
                            if (inputStreamT == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Could not retrieve file for uri ".concat(string4), null);
                                return;
                            }
                            Pattern pattern4 = cg6.e;
                            try {
                                cg6VarE = xz8.E(strC);
                            } catch (IllegalArgumentException unused5) {
                                cg6VarE = null;
                            }
                            tu8VarR = new qu8(cg6VarE, inputStreamT, 2);
                        } else if (data.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                            if (strC == null) {
                                strC = "multipart/form-data";
                            }
                            ReadableArray array = data.getArray(REQUEST_BODY_KEY_FORMDATA);
                            if (array == null) {
                                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, "Received request but form data was empty", null);
                                return;
                            }
                            sq6 sq6VarConstructMultipartBody = constructMultipartBody(array, strC, requestId, devToolsRequestId);
                            if (sq6VarConstructMultipartBody == null) {
                                return;
                            } else {
                                tu8VarR = sq6VarConstructMultipartBody.c();
                            }
                        } else {
                            tu8VarR = jr0.r(method);
                        }
                    }
                } else {
                    tu8VarR = jr0.r(method);
                }
                mu8Var.f(wrapRequestBodyWithProgressEmitter(tu8VarR, requestId), method);
                addRequest(requestId);
                ou8 ou8VarB = mu8Var.b();
                devToolsRequestId.getClass();
                if (d12.c.enableNetworkEventReporting()) {
                    zh4 zh4Var = ou8VarB.c;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int size = zh4Var.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        String strE = zh4Var.e(i4);
                        if (linkedHashMap.containsKey(strE)) {
                            linkedHashMap.put(strE, linkedHashMap.get(strE) + ", " + zh4Var.l(i4));
                        } else {
                            linkedHashMap.put(strE, zh4Var.l(i4));
                        }
                    }
                    String str4 = ou8VarB.a.f4393i;
                    String str5 = ou8VarB.b;
                    tu8 tu8Var = ou8VarB.d;
                    str2 = devToolsRequestId;
                    InspectorNetworkReporter.reportRequestStart(str2, str4, str5, linkedHashMap, "", tu8Var != null ? tu8Var.contentLength() : 0L);
                    InspectorNetworkReporter.reportConnectionTiming(str2, linkedHashMap);
                } else {
                    str2 = devToolsRequestId;
                }
                new RealCall(jd7Var, ou8VarB, false).enqueue(new h17(this, requestId, reactApplicationContext3, str2, url, responseType, useIncrementalUpdates));
            } catch (Exception e5) {
                yk7.M(reactApplicationContext3, requestId, devToolsRequestId, e5.getMessage(), e5);
            }
        } catch (IOException e6) {
            e = e6;
            i2 = requestId;
            str = devToolsRequestId;
            reactApplicationContext = reactApplicationContextIfActiveOrWarn;
        }
    }

    public static final void setCustomClientBuilder(@Nullable yx1 yx1Var) {
        Companion.getClass();
        access$setCustomClientBuilder$cp(yx1Var);
    }

    private final tu8 wrapRequestBodyWithProgressEmitter(tu8 requestBody, int requestId) {
        if (requestBody == null) {
            return null;
        }
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        n21 n21Var = new n21();
        n21Var.c = reactApplicationContextIfActiveOrWarn;
        n21Var.a = requestId;
        n21Var.b = System.nanoTime();
        return new n98(requestBody, n21Var);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int i2 = (int) requestIdAsDouble;
        cancelRequest(i2);
        removeRequest(i2);
    }

    public final void addRequestBodyHandler$ReactAndroid_release(@NotNull d17 handler) {
        handler.getClass();
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid_release(@NotNull e17 handler) {
        handler.getClass();
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid_release(@NotNull f17 handler) {
        handler.getClass();
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(@NotNull Callback callback) {
        callback.getClass();
        yx3 yx3Var = this.cookieHandler;
        yx3Var.getClass();
        CookieManager cookieManagerA = yx3Var.a();
        if (cookieManagerA != null) {
            cookieManagerA.removeAllCookies(new xx3(callback, 0));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        xr1 xr1Var = this.cookieJarContainer;
        if (xr1Var != null) {
            ((lh8) xr1Var).a = new h9c(this.cookieHandler);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.getClass();
        xr1 xr1Var = this.cookieJarContainer;
        if (xr1Var != null) {
            ((lh8) xr1Var).a = null;
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    public final void removeRequestBodyHandler$ReactAndroid_release(@NotNull d17 handler) {
        handler.getClass();
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid_release(@NotNull e17 handler) {
        handler.getClass();
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid_release(@NotNull f17 handler) {
        handler.getClass();
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(@NotNull String method, @NotNull String url, double requestIdAsDouble, @Nullable ReadableArray headers, @Nullable ReadableMap data, @NotNull String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        qub.D(method, url, responseType);
        int i2 = (int) requestIdAsDouble;
        int i3 = (int) timeoutAsDouble;
        String strExtractOrGenerateDevToolsRequestId = extractOrGenerateDevToolsRequestId(data);
        try {
            sendRequestInternalReal(method, url, i2, headers, data, responseType, useIncrementalUpdates, i3, withCredentials, strExtractOrGenerateDevToolsRequestId);
        } catch (Throwable th) {
            xi3.g("Networking", "Failed to send url request: ".concat(url), th);
            yk7.M(getReactApplicationContextIfActiveOrWarn(), i2, strExtractOrGenerateDevToolsRequestId, th.getMessage(), th);
        }
    }

    @ff2
    public final void sendRequestInternal(@NotNull String method, @Nullable String url, int requestId, @Nullable ReadableArray headers, @Nullable ReadableMap data, @NotNull String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials) {
        method.getClass();
        responseType.getClass();
        sendRequestInternalReal(method, url, requestId, headers, data, responseType, useIncrementalUpdates, timeout, withCredentials, extractOrGenerateDevToolsRequestId(data));
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(yx1 yx1Var) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(@Nullable String eventName) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(@NotNull ReactApplicationContext reactApplicationContext, @Nullable String str, @NotNull jd7 jd7Var) {
        this(reactApplicationContext, str, jd7Var, null);
        reactApplicationContext.getClass();
        jd7Var.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(@NotNull ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        applicationContext.getClass();
        this(reactApplicationContext, null, d12.n(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(@NotNull ReactApplicationContext reactApplicationContext, @Nullable List<Object> list) {
        reactApplicationContext.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        applicationContext.getClass();
        this(reactApplicationContext, null, d12.n(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(@NotNull ReactApplicationContext reactApplicationContext, @Nullable String str) {
        reactApplicationContext.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        applicationContext.getClass();
        this(reactApplicationContext, str, d12.n(applicationContext), null);
    }
}

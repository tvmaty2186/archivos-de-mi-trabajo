package defpackage;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import com.crazymaple.apm.transport.internal.ApmRequestDeadlineException;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rr {
    public static final Lazy f = a.b(new qr(0));
    public final uq a;
    public final cr b;
    public final URL c;
    public final Regex d;
    public volatile long e;

    public rr(uq uqVar, boolean z) {
        uqVar.getClass();
        String str = uqVar.a;
        this.a = uqVar;
        this.b = new cr(z);
        URL url = new URL(StringsKt.A0(uqVar.b, '/'));
        this.c = url;
        this.d = new Regex("[A-Za-z0-9._-]{1,64}");
        if (!Intrinsics.b(url.getProtocol(), "https") && (!z || !Intrinsics.b(url.getProtocol(), HttpHost.DEFAULT_SCHEME_NAME))) {
            zg0.p("Failed requirement.");
            throw null;
        }
        if (url.getUserInfo() != null || url.getQuery() != null || url.getRef() != null) {
            zg0.p("Failed requirement.");
            throw null;
        }
        String path = url.getPath();
        path.getClass();
        if (path.length() != 0 && !Intrinsics.b(url.getPath(), "/")) {
            zg0.p("Failed requirement.");
            throw null;
        }
        if (uqVar.f && !z) {
            zg0.p("JSON is available only in a debuggable host");
            throw null;
        }
        if (!StringsKt.V(str)) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length <= 64) {
                return;
            }
        }
        zg0.p("Failed requirement.");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b4 A[Catch: all -> 0x023e, EDGE_INSN: B:102:0x02b4->B:103:0x02b6 BREAK  A[LOOP:3: B:85:0x0286->B:89:0x0295], TryCatch #7 {all -> 0x023e, blocks: (B:65:0x0207, B:66:0x0222, B:68:0x0228, B:71:0x0241, B:75:0x0253, B:77:0x0263, B:81:0x0272, B:95:0x02a8, B:103:0x02b6, B:105:0x02bc, B:108:0x02d0, B:111:0x02dc, B:112:0x02e3, B:102:0x02b4, B:100:0x02b0, B:101:0x02b3, B:82:0x0277, B:117:0x02e8, B:118:0x02eb, B:76:0x025e, B:115:0x02e6, B:84:0x027d, B:85:0x0286, B:87:0x028c, B:89:0x0295, B:92:0x029c, B:93:0x02a3, B:94:0x02a4, B:98:0x02ae), top: B:170:0x0207, inners: #1, #3, #4, #9 }] */
    public final sr a(String str, String str2, Map map, byte[] bArr) throws IOException {
        byte[] byteArray;
        if (!oz.Q(new String[]{"/v1/config/fetch", "/v1/files/upload"}).contains(str)) {
            zg0.p("Failed requirement.");
            return null;
        }
        if (bArr.length > (str.equals("/v1/config/fetch") ? 16384 : str.equals("/v1/files/upload") ? 4194304 : ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)) {
            zg0.p("APM request exceeds endpoint limit");
            return null;
        }
        hq hqVar = (hq) this.a.d.invoke();
        if (!this.d.matches(hqVar.a)) {
            zg0.p("Failed requirement.");
            return null;
        }
        if (!StringsKt.V(hqVar.b)) {
            String str3 = hqVar.b;
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str3.getBytes(charset);
            bytes.getClass();
            if (bytes.length <= 64) {
                if (!StringsKt.V("0.2.3")) {
                    byte[] bytes2 = "0.2.3".getBytes(charset);
                    bytes2.getClass();
                    if (bytes2.length <= 64) {
                        byte[] bytes3 = Build.VERSION.RELEASE.getBytes(charset);
                        bytes3.getClass();
                        if (bytes3.length > 64) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        byte[] bytes4 = hqVar.c.getBytes(charset);
                        bytes4.getClass();
                        if (bytes4.length > 128) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        byte[] bytes5 = hqVar.d.getBytes(charset);
                        bytes5.getClass();
                        if (bytes5.length > 16) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        String string = UUID.randomUUID().toString();
                        string.getClass();
                        SystemClock.elapsedRealtime();
                        if (this.b.a) {
                            try {
                                xz8.G("http.begin");
                                Process.myPid();
                                SystemClock.elapsedRealtime();
                            } catch (Throwable unused) {
                            }
                        }
                        Pair pair = new Pair("content-type", str2);
                        Pair pair2 = new Pair("x-apm-app-id", this.a.a);
                        Pair pair3 = new Pair("x-apm-timestamp", String.valueOf((System.currentTimeMillis() / 1000) + this.e));
                        byte[] bArr2 = new byte[16];
                        ((SecureRandom) rs.a.getValue()).nextBytes(bArr2);
                        LinkedHashMap linkedHashMapG = b.g(pair, pair2, pair3, new Pair("x-apm-nonce", rs.b(bArr2)), new Pair("channelid", hqVar.a), new Pair("clientver", hqVar.b), new Pair("sdkversion", "0.2.3"), new Pair("ostype", "Android"), new Pair("clienttraceid", string));
                        String str4 = Build.VERSION.RELEASE;
                        if (str4.length() > 0) {
                            linkedHashMapG.put("deviceversion", str4);
                        }
                        if (hqVar.c.length() > 0) {
                            linkedHashMapG.put("devid", hqVar.c);
                        }
                        if (hqVar.d.length() > 0) {
                            linkedHashMapG.put(Keys.WebAuth.QUERY_LANGUAGE, hqVar.d);
                        }
                        linkedHashMapG.putAll(map);
                        Collection collectionValues = linkedHashMapG.values();
                        collectionValues.getClass();
                        Collection<String> collection = collectionValues;
                        if (!collection.isEmpty()) {
                            for (String str5 : collection) {
                                str5.getClass();
                                for (int i2 = 0; i2 < str5.length(); i2++) {
                                    char cCharAt = str5.charAt(i2);
                                    if (Character.isISOControl(cCharAt) && cCharAt != '\t') {
                                        zg0.p("Failed requirement.");
                                        return null;
                                    }
                                }
                            }
                        }
                        br brVar = (br) this.a.c.invoke();
                        byte[] bArrDecode = Base64.decode(brVar.b, 11);
                        try {
                            if (bArrDecode.length != 32 || !Intrinsics.b(Base64.encodeToString(bArrDecode, 11), brVar.b)) {
                                throw new IllegalArgumentException("APM Secret must encode exactly 32 bytes as canonical Base64URL");
                            }
                            Lazy lazy = rs.a;
                            String strA = rs.a(str, linkedHashMapG, brVar.a, bArrDecode);
                            Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                            URLConnection uRLConnectionOpenConnection = new URL(this.c, str).openConnection();
                            uRLConnectionOpenConnection.getClass();
                            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                            AtomicInteger atomicInteger = new AtomicInteger(0);
                            ScheduledFuture<?> scheduledFutureSchedule = ((ScheduledThreadPoolExecutor) f.getValue()).schedule(new ae(10, atomicInteger, httpURLConnection), ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, TimeUnit.MILLISECONDS);
                            try {
                                httpURLConnection.setRequestMethod("POST");
                                httpURLConnection.setInstanceFollowRedirects(false);
                                httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                                httpURLConnection.setReadTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                                httpURLConnection.setDoOutput(true);
                                for (Map.Entry entry : linkedHashMapG.entrySet()) {
                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                }
                                httpURLConnection.setRequestProperty("Authorization", strA);
                                httpURLConnection.setRequestProperty(ApmOkHttpEventUploader.HEADER_ACCEPT, this.a.f ? ApmOkHttpEventUploader.CONTENT_TYPE_JSON : CommonGatewayClient.HEADER_PROTOBUF);
                                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                try {
                                    outputStream.write(bArr);
                                    Unit unit = Unit.a;
                                    outputStream.close();
                                    int responseCode = httpURLConnection.getResponseCode();
                                    InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                                    if (errorStream == null) {
                                        byteArray = new byte[0];
                                        break;
                                    }
                                    try {
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        byte[] bArr3 = new byte[8192];
                                        while (true) {
                                            int i3 = errorStream.read(bArr3);
                                            if (i3 < 0) {
                                                byteArray = byteArrayOutputStream.toByteArray();
                                                errorStream.close();
                                                if (byteArray != null) {
                                                    break;
                                                }
                                                byteArray = new byte[0];
                                                break;
                                            }
                                            if (byteArrayOutputStream.size() + i3 > 1048576) {
                                                throw new IllegalArgumentException("APM response exceeds limit");
                                            }
                                            byteArrayOutputStream.write(bArr3, 0, i3);
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            l8c.b(errorStream, th);
                                            throw th2;
                                        }
                                    }
                                    if (!atomicInteger.compareAndSet(0, 2)) {
                                        throw new ApmRequestDeadlineException(null, 1, null);
                                    }
                                    if (this.b.a) {
                                        try {
                                            xz8.G("http.response");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                            SystemClock.elapsedRealtime();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    sr srVar = new sr(responseCode, string, byteArray);
                                    scheduledFutureSchedule.cancel(false);
                                    httpURLConnection.disconnect();
                                    return srVar;
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        l8c.b(outputStream, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                try {
                                    if (this.b.a) {
                                        try {
                                            xz8.G("http.failed");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (atomicInteger.compareAndSet(0, 2) || atomicInteger.get() != 1) {
                                        throw th5;
                                    }
                                    throw new ApmRequestDeadlineException(th5);
                                } catch (Throwable th6) {
                                    scheduledFutureSchedule.cancel(false);
                                    httpURLConnection.disconnect();
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            bArrDecode.getClass();
                            Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                            throw th7;
                        }
                    }
                }
                zg0.p("Failed requirement.");
                return null;
            }
        }
        zg0.p("Failed requirement.");
        return null;
    }

    public final void c(long j) {
        this.e = j;
    }
}

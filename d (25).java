package io.adjoe.protection.core;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ht0;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements f<r> {
        final /* synthetic */ g a;

        public a(g gVar) {
            this.a = gVar;
        }

        @Override // io.adjoe.protection.core.f
        public final void a(r rVar) {
            r rVar2 = rVar;
            g gVar = this.a;
            if (gVar != null) {
                gVar.a(rVar2);
            }
        }

        @Override // io.adjoe.protection.core.f
        public final void onFailure(Exception exc) {
            g gVar = this.a;
            if (gVar != null) {
                gVar.onError(exc);
            }
        }
    }

    private static URLConnection a(k kVar) throws l, IOException {
        if (!kVar.b.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            throw new l("There is no HOST for the provided url: " + kVar.b, Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(kVar.b);
        Map<String, String> map = kVar.e;
        if (map != null && !map.isEmpty()) {
            int i2 = 0;
            for (Map.Entry<String, String> entry : kVar.e.entrySet()) {
                if (i2 == 0) {
                    try {
                        sb.append("?");
                    } catch (UnsupportedEncodingException unused) {
                    }
                } else {
                    sb.append("&");
                }
                sb.append(String.format("%s=%s", entry.getKey(), URLEncoder.encode(entry.getValue(), C.UTF8_NAME)));
                i2++;
            }
        }
        URLConnection uRLConnectionOpenConnection = new URL(sb.toString()).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(kVar.g);
        uRLConnectionOpenConnection.setReadTimeout(kVar.f);
        uRLConnectionOpenConnection.setDoInput(true);
        uRLConnectionOpenConnection.setUseCaches(true);
        return uRLConnectionOpenConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    public static r b(k kVar) throws Exception {
        HttpsURLConnection httpsURLConnection;
        r rVar;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            URLConnection uRLConnectionA = a(kVar);
            if (!(uRLConnectionA instanceof HttpsURLConnection)) {
                throw new IllegalStateException("Only Https connection allowed or set allowHttp in the HttpRequest");
            }
            httpsURLConnection = (HttpsURLConnection) uRLConnectionA;
            try {
                try {
                    httpsURLConnection.setRequestMethod(kVar.a);
                    o.b(kVar, httpsURLConnection);
                    o.a(kVar, httpsURLConnection);
                    httpsURLConnection.connect();
                    int responseCode = httpsURLConnection.getResponseCode();
                    rVar = (responseCode < 200 || responseCode >= 300) ? new r(responseCode, null, new l("Http Error", o.a(httpsURLConnection.getErrorStream()), responseCode)) : new r(responseCode, a(httpsURLConnection), null);
                } catch (Exception e) {
                    e = e;
                    rVar = new r(702, null, new l(e));
                    if (httpsURLConnection != null) {
                    }
                    return rVar;
                }
                httpsURLConnection.disconnect();
                return rVar;
            } catch (Throwable th) {
                th = th;
                httpsURLConnection2 = httpsURLConnection;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            throw th;
        }
    }

    private static String a(HttpURLConnection httpURLConnection) throws IOException {
        if ("gzip".equals(httpURLConnection.getContentEncoding())) {
            return o.a((InputStream) new GZIPInputStream(httpURLConnection.getInputStream()));
        }
        return o.a(httpURLConnection.getInputStream());
    }

    public static void a(k kVar, g gVar) {
        try {
            b.a().a(new ht0(kVar, 6), new a(gVar));
        } catch (Exception e) {
            gVar.onError(e);
        }
    }
}

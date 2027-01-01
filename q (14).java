package io.adjoe.core.net;

import android.content.Intent;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ht0;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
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
public abstract class q {
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    public static fd a(w5 w5Var, String str, String str2, q0 q0Var) {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = null;
        InputStream inputStream2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) a(w5Var);
            try {
                for (Map.Entry entry : w5Var.d.entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.setConnectTimeout(1000);
                x6.a(w5Var, httpsURLConnection);
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode != 200) {
                    fd fdVar = new fd(responseCode, null, new x5(x6.a(httpsURLConnection.getErrorStream()), responseCode, 0));
                    httpsURLConnection.disconnect();
                    return fdVar;
                }
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                fileOutputStream = new FileOutputStream(new File(file, str2));
                try {
                    inputStream = httpsURLConnection.getInputStream();
                    try {
                        try {
                            byte[] bArr = new byte[32768];
                            int contentLength = httpsURLConnection.getContentLength();
                            int i2 = 0;
                            while (true) {
                                int i3 = inputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i3);
                                i2 += i3;
                                if (q0Var != null) {
                                    try {
                                        Intent intent = new Intent();
                                        intent.setAction("io.adjoe.sdk.DOWNLOAD_PROGRESS");
                                        intent.putExtra("total", contentLength);
                                        intent.putExtra("progress", i2);
                                        if (contentLength == i2) {
                                            q0Var.b.g.a("ba", Boolean.FALSE);
                                        }
                                        q0Var.a.sendBroadcast(intent);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                }
                                th = th;
                                x6.a((Closeable) inputStream);
                                x6.a(fileOutputStream);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                throw th;
                            }
                            if (q0Var != null && i2 > 0) {
                                Intent intent2 = new Intent();
                                intent2.setAction("io.adjoe.sdk.DOWNLOAD_PROGRESS");
                                intent2.putExtra("total", contentLength);
                                intent2.putExtra("progress", contentLength);
                                q0Var.b.g.a("ba", Boolean.FALSE);
                                q0Var.a.sendBroadcast(intent2);
                            }
                            fileOutputStream.flush();
                            fd fdVar2 = new fd(responseCode, null, null);
                            x6.a((Closeable) inputStream);
                            x6.a(fileOutputStream);
                            httpsURLConnection.disconnect();
                            return fdVar2;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream2 = inputStream;
                            inputStream = inputStream2;
                        }
                    } catch (Exception e) {
                        e = e;
                        try {
                            fd fdVar3 = new fd(701, null, new x5("Unable To Download a request", e, 701));
                            x6.a((Closeable) inputStream);
                            x6.a(fileOutputStream);
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            return fdVar3;
                        } catch (Throwable th3) {
                            th = th3;
                            httpsURLConnection2 = httpsURLConnection;
                            httpsURLConnection = httpsURLConnection2;
                            x6.a((Closeable) inputStream);
                            x6.a(fileOutputStream);
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    inputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = null;
                fileOutputStream = null;
                fd fdVar4 = new fd(701, null, new x5("Unable To Download a request", e, 701));
                x6.a((Closeable) inputStream);
                x6.a(fileOutputStream);
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                return fdVar4;
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                fileOutputStream = null;
                httpsURLConnection2 = httpsURLConnection;
                httpsURLConnection = httpsURLConnection2;
            }
        } catch (Exception e4) {
            e = e4;
            httpsURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            fileOutputStream = null;
            httpsURLConnection = httpsURLConnection2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0037: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:56), block:B:11:0x0037 */
    public static fd c(w5 w5Var) {
        HttpsURLConnection httpsURLConnection;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                URLConnection uRLConnectionA = a(w5Var);
                if (!(uRLConnectionA instanceof HttpsURLConnection)) {
                    throw new IllegalStateException("Only Https connection allowed or set allowHttp in the HttpRequest");
                }
                httpsURLConnection = (HttpsURLConnection) uRLConnectionA;
                try {
                    httpsURLConnection.setRequestMethod(w5Var.a);
                    for (Map.Entry entry : w5Var.d.entrySet()) {
                        httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    x6.a(w5Var, httpsURLConnection);
                    httpsURLConnection.connect();
                    int responseCode = httpsURLConnection.getResponseCode();
                    fd fdVar = (responseCode < 200 || responseCode >= 300) ? new fd(responseCode, null, new x5(x6.a(httpsURLConnection.getErrorStream()), responseCode, 0)) : new fd(responseCode, a(httpsURLConnection), null);
                    httpsURLConnection.disconnect();
                    return fdVar;
                } catch (Exception e) {
                    e = e;
                    fd fdVar2 = new fd(702, null, new x5("HTTP request failed", e, 702));
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    return fdVar2;
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public static void a(w5 w5Var, r rVar) {
        try {
            if (h.b == null) {
                h.b = new h();
            }
            h.b.a(new ht0(w5Var, 7), new p(rVar));
        } catch (Exception e) {
            r.a(e);
        }
    }

    public static String a(HttpsURLConnection httpsURLConnection) {
        if ("gzip".equals(httpsURLConnection.getContentEncoding())) {
            return x6.a((InputStream) new GZIPInputStream(httpsURLConnection.getInputStream()));
        }
        return x6.a(httpsURLConnection.getInputStream());
    }

    public static URLConnection a(w5 w5Var) throws x5, IOException {
        if (w5Var.b.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            StringBuilder sb = new StringBuilder();
            sb.append(w5Var.b);
            Map map = w5Var.e;
            if (map != null && !map.isEmpty()) {
                int i2 = 0;
                for (Map.Entry entry : w5Var.e.entrySet()) {
                    if (i2 == 0) {
                        try {
                            sb.append("?");
                        } catch (UnsupportedEncodingException unused) {
                            Log.e("AdjoeNetwork", "Unable to encode params");
                        }
                    } else {
                        sb.append("&");
                    }
                    sb.append(String.format("%s=%s", entry.getKey(), URLEncoder.encode((String) entry.getValue(), C.UTF8_NAME)));
                    i2++;
                }
            }
            URLConnection uRLConnectionOpenConnection = new URL(sb.toString()).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(w5Var.g);
            uRLConnectionOpenConnection.setReadTimeout(w5Var.f);
            uRLConnectionOpenConnection.setDoInput(true);
            uRLConnectionOpenConnection.setUseCaches(w5Var.f3066h);
            return uRLConnectionOpenConnection;
        }
        throw new x5("There is no HOST for the provided url: " + w5Var.b, Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE);
    }
}

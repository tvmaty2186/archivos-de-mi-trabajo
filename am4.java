package defpackage;

import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.Protocol;
import okhttp3.d;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class am4 extends nc3 {
    public static final AtomicLong g = new AtomicLong(1);
    public final JSONObject a;
    public final long b;
    public long c;
    public final JSONObject d;
    public final String e;
    public final String f;

    public am4(ul4 ul4Var) {
        g.getAndIncrement();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b = jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        this.a = jSONObject;
        this.d = new JSONObject();
        try {
            jSONObject.put(TJAdUnitConstants.String.METHOD, HttpHost.DEFAULT_SCHEME_NAME);
            jSONObject.put("url", ul4Var.m);
            jSONObject.put("startDate", jCurrentTimeMillis);
            this.e = ul4Var.a;
            this.f = ul4Var.o;
            String str = MBridgeConstans.DYNAMIC_VIEW_WX_APP;
            String str2 = ul4Var.c;
            if (str2 != null && !str2.equalsIgnoreCase("")) {
                str = ul4Var.c;
            }
            jSONObject.put("src", str);
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
    }

    public static String a(long j) {
        return new SimpleDateFormat("yyy-MM-dd HH:mm:ss.SSS").format(new Date(j));
    }

    @Override // defpackage.nc3
    public final void callEnd(fy0 fy0Var) {
        JSONObject jSONObject = this.d;
        JSONObject jSONObject2 = this.a;
        super.callEnd(fy0Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("callEnd: allTime ");
        long j = jCurrentTimeMillis - this.b;
        sb.append(j);
        Log.a("am4", sb.toString());
        try {
            jSONObject2.put("requestTime", j);
            jSONObject.put("callEnd", a(jCurrentTimeMillis));
            jSONObject2.put(CampaignEx.JSON_KEY_DESC, jSONObject);
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        Diagnosis.notify(this.e, this.f, jSONObject2.toString());
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void callFailed(fy0 fy0Var, IOException iOException) {
        JSONObject jSONObject = this.d;
        JSONObject jSONObject2 = this.a;
        super.callFailed(fy0Var, iOException);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2.put(Keys.WebAuth.REDIRECT_QUERY_ERROR_CODE, ModuleConfig.THIRD_PAY_DO_NOTHING_BACK);
            jSONObject2.put("errMessage", iOException.getMessage());
            jSONObject.put("callFailed", a(jCurrentTimeMillis));
            jSONObject2.put(CampaignEx.JSON_KEY_DESC, jSONObject);
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        Diagnosis.notify(this.e, this.f, jSONObject2.toString());
        Log.a("am4", "callFailed: " + iOException.getMessage());
    }

    @Override // defpackage.nc3
    public final void callStart(fy0 fy0Var) {
        super.callStart(fy0Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.d.put("callStart", a(jCurrentTimeMillis));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Log.a("am4", "callStart: waitStart " + (jCurrentTimeMillis - this.b));
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void connectEnd(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        JSONObject jSONObject = this.a;
        super.connectEnd(fy0Var, inetSocketAddress, proxy, protocol);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.d.put("connectEnd", a(jCurrentTimeMillis));
            if (!jSONObject.has("sslTime") || jSONObject.getLong("sslTime") <= 0) {
                jSONObject.put("tcpTime", jCurrentTimeMillis - this.c);
                Log.a("am4", "connectEnd: tcpTime " + (jCurrentTimeMillis - this.c));
            }
        } catch (Throwable th) {
            y02.s(new StringBuilder("connectEnd exception: "), th, "am4");
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void connectFailed(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        JSONObject jSONObject = this.d;
        JSONObject jSONObject2 = this.a;
        super.connectFailed(fy0Var, inetSocketAddress, proxy, null, iOException);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.a("am4", "connectFailed: " + jCurrentTimeMillis);
        try {
            jSONObject2.put(Keys.WebAuth.REDIRECT_QUERY_ERROR_CODE, -10002);
            jSONObject2.put("errMessage", iOException.getMessage());
            jSONObject.put("connectFailed", a(jCurrentTimeMillis));
            jSONObject2.put(CampaignEx.JSON_KEY_DESC, jSONObject);
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        Diagnosis.notify(this.e, this.f, jSONObject2.toString());
    }

    @Override // defpackage.nc3
    public final void connectStart(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        JSONObject jSONObject = this.a;
        super.connectStart(fy0Var, inetSocketAddress, proxy);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String hostName = inetSocketAddress.getHostName();
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        try {
            jSONObject.put("domain", hostName);
            jSONObject.put("remoteAddr", hostAddress);
            this.d.put("connectStart", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        StringBuilder sbO = js1.o("connectStart: address ", hostAddress, ", waitConnect ");
        sbO.append(jCurrentTimeMillis - this.c);
        Log.a("am4", sbO.toString());
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void connectionAcquired(fy0 fy0Var, bn1 bn1Var) {
        super.connectionAcquired(fy0Var, bn1Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.d.put("connectionAcquired", a(jCurrentTimeMillis));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void connectionReleased(fy0 fy0Var, bn1 bn1Var) {
        super.connectionReleased(fy0Var, bn1Var);
        try {
            this.d.put("connectionReleased", a(System.currentTimeMillis()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.nc3
    public final void dnsEnd(fy0 fy0Var, String str, List list) {
        super.dnsEnd(fy0Var, str, list);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.a("am4", "dnsEnd: dns " + (jCurrentTimeMillis - this.c));
        try {
            this.a.put("dnsTime", jCurrentTimeMillis - this.c);
            this.d.put("dnsEnd", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void dnsStart(fy0 fy0Var, String str) {
        JSONObject jSONObject = this.a;
        super.dnsStart(fy0Var, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Log.a("am4", "dnsStart: waitDns " + (jCurrentTimeMillis - this.c) + " for: " + jSONObject.getString("url"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        try {
            jSONObject.put("waitDnsTime", jCurrentTimeMillis - this.c);
            this.d.put("dnsStart", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void requestBodyEnd(fy0 fy0Var, long j) {
        JSONObject jSONObject = this.a;
        fy0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject.put("sendBytes", j + ((long) jSONObject.getInt("sendBytes")));
            this.d.put("requestBodyEnd", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
    }

    @Override // defpackage.nc3
    public final void requestBodyStart(fy0 fy0Var) {
        super.requestBodyStart(fy0Var);
        try {
            this.d.put("requestBodyStart", a(System.currentTimeMillis()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.nc3
    public final void requestHeadersEnd(fy0 fy0Var, ou8 ou8Var) {
        super.requestHeadersEnd(fy0Var, ou8Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = jCurrentTimeMillis;
        try {
            this.a.put("sendBytes", ou8Var.c.b());
            this.d.put("requestHeaderEnd", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
    }

    @Override // defpackage.nc3
    public final void requestHeadersStart(fy0 fy0Var) {
        fy0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = jCurrentTimeMillis;
        try {
            this.d.put("requestHeaderStart", a(jCurrentTimeMillis));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.nc3
    public final void responseBodyEnd(fy0 fy0Var, long j) {
        JSONObject jSONObject = this.a;
        super.responseBodyEnd(fy0Var, j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbR = ij6.r(j, "responseBodyEnd: byteCount ", ", allDownloadTime ");
        sbR.append(jCurrentTimeMillis - this.c);
        Log.a("am4", sbR.toString());
        try {
            jSONObject.put("allByteTime", jCurrentTimeMillis - this.c);
            jSONObject.put("receiveBytes", j);
            jSONObject.put("bandwidth", (j * 1000.0f) / (jCurrentTimeMillis - this.c));
            this.d.put("responseBodyEnd", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void responseBodyStart(fy0 fy0Var) {
        super.responseBodyStart(fy0Var);
        try {
            this.d.put("responseBodyStart", a(System.currentTimeMillis()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.nc3
    public final void responseHeadersEnd(fy0 fy0Var, fx8 fx8Var) {
        JSONObject jSONObject = this.d;
        JSONObject jSONObject2 = this.a;
        super.responseHeadersEnd(fy0Var, fx8Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2.put("httpCode", fx8Var.d);
            jSONObject2.put("httpProtocol", fx8Var.b);
            jSONObject.put("responseHeaderEnd", a(jCurrentTimeMillis));
            jSONObject2.put("receiveBytes", 0);
            try {
                JSONObject jSONObject3 = new JSONObject();
                zh4 zh4Var = fx8Var.f;
                for (String str : zh4Var.f()) {
                    jSONObject3.put(str, zh4Var.c(str));
                }
                jSONObject2.put("headers", jSONObject3);
            } catch (Throwable th) {
                Log.b("am4", "" + th.getMessage());
            }
            int i2 = fx8Var.d;
            if (i2 != 307 && i2 != 308) {
                switch (i2) {
                    case 300:
                    case MRAID_ERROR_VALUE:
                    case INVALID_IFA_STATUS_VALUE:
                    case 303:
                        break;
                    default:
                        return;
                }
                y02.s(new StringBuilder(""), th, "am4");
            }
            Log.a("am4", "responseHeadersEnd: redirect: " + fx8Var.f.toString());
            String strC = fx8Var.f.c(RequestParameters.SUBRESOURCE_LOCATION);
            if (strC == null) {
                strC = null;
            }
            jSONObject2.put("rdr-location", strC);
            jSONObject2.put(CampaignEx.JSON_KEY_DESC, jSONObject);
            Diagnosis.notify(this.e, this.f, jSONObject2.toString());
        } catch (Throwable th2) {
            y02.s(new StringBuilder(""), th2, "am4");
        }
    }

    @Override // defpackage.nc3
    public final void responseHeadersStart(fy0 fy0Var) {
        fy0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.a("am4", "responseHeadersStart: firstByteTime " + (jCurrentTimeMillis - this.c));
        try {
            this.d.put("responseHeadersStart", a(jCurrentTimeMillis));
            this.a.put("firstByteTime", jCurrentTimeMillis - this.c);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.nc3
    public final void secureConnectEnd(fy0 fy0Var, d dVar) {
        fy0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.a("am4", "secureConnectEnd: sslTime " + (jCurrentTimeMillis - this.c));
        try {
            this.a.put("sslTime", jCurrentTimeMillis - this.c);
            this.d.put("secureConnectEnd", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // defpackage.nc3
    public final void secureConnectStart(fy0 fy0Var) {
        fy0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.a("am4", "secureConnectStart: tcpTime " + (jCurrentTimeMillis - this.c));
        try {
            this.a.put("tcpTime", jCurrentTimeMillis - this.c);
            this.d.put("secureConnectStart", a(jCurrentTimeMillis));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, "am4");
        }
        this.c = jCurrentTimeMillis;
    }
}

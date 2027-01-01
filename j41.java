package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.util.Log;
import com.alibaba.netspeed.network.Channel$ConnectionType;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Policy;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.util.UrlConst;
import com.unity3d.ads.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j41 {
    public static ConnectivityManager b;
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public ConnectivityManager.NetworkCallback a;

    public j41(Context context) {
        b = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static JSONObject a(Network network, String str, String str2, Channel$ConnectionType channel$ConnectionType) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (Diagnosis.isPrivacyAuthorized()) {
                jSONObject.put("dns", c(network));
            }
            jSONObject.put("defaultNet", str);
            jSONObject.put("usedNet", str2);
            if (Diagnosis.isPrivacyAuthorized()) {
                JSONObject jSONObject2 = null;
                JSONObject jSONObjectD = yk7.g ? d(network, channel$ConnectionType) : null;
                if (jSONObjectD == null) {
                    synchronized (j41.class) {
                        try {
                            HashMap map = c;
                            if (map.containsKey(BuildConfig.FLAVOR)) {
                                jSONObject2 = (JSONObject) map.get(BuildConfig.FLAVOR);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    jSONObject.put("get_ip_by_default", true);
                    jSONObjectD = jSONObject2;
                }
                if (jSONObjectD != null) {
                    jSONObject.put("client_ip", jSONObjectD.getString("remote_addr"));
                    jSONObject.put("country_id", jSONObjectD.getString("ip_country_id"));
                    jSONObject.put("isp_en", jSONObjectD.getString("ip_isp_en"));
                    jSONObject.put("city_en", jSONObjectD.getString("ip_city_en"));
                    jSONObject.put("province_en", jSONObjectD.getString("ip_region_en"));
                    jSONObject.put("country_en", jSONObjectD.getString("ip_country_en"));
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            Log.e("DiagChannel", "composeInfo exception: " + th2.getMessage() + "\n" + th2.toString());
            return jSONObject;
        }
    }

    public static JSONObject b(Network network, Channel$ConnectionType channel$ConnectionType) {
        HashMap map;
        String string = network.toString();
        HashMap map2 = d;
        if (map2.containsKey(string) && ((Integer) map2.get(string)).intValue() > 5) {
            return null;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(UrlConst.HTTPS + Policy.g() + "/geo?deviceId=" + yk7.u() + "&ipaAppId=" + yk7.k));
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                byte[] bArr = new byte[4096];
                httpURLConnection.getInputStream().read(bArr);
                JSONObject jSONObject = new JSONObject(new String(bArr, StandardCharsets.UTF_8)).getJSONObject("geo");
                jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
                synchronized (j41.class) {
                    String string2 = network.toString();
                    map = c;
                    map.put(string2, jSONObject);
                }
                if (Diagnosis.isCellularNetwork(channel$ConnectionType)) {
                    map.put("cellular", jSONObject);
                }
                yk7.b0(jSONObject.optString("ip_country_id", "CN"));
                map2.remove(string);
                return jSONObject;
            }
        } catch (Throwable th) {
            th.getMessage();
            th.toString();
        }
        if (map2.containsKey(string)) {
            map2.put(string, Integer.valueOf(((Integer) map2.get(string)).intValue() + 1));
            return null;
        }
        map2.put(string, new Integer(1));
        return null;
    }

    public static String c(Network network) {
        LinkProperties linkProperties;
        ConnectivityManager connectivityManager = b;
        if (connectivityManager == null || network == null || (linkProperties = connectivityManager.getLinkProperties(network)) == null) {
            return null;
        }
        String string = "";
        for (InetAddress inetAddress : linkProperties.getDnsServers()) {
            if (string.equalsIgnoreCase("")) {
                StringBuilder sbN = js1.n(string);
                sbN.append(inetAddress.getHostAddress());
                string = sbN.toString();
            } else {
                StringBuilder sbS = ij6.s(string, ",");
                sbS.append(inetAddress.getHostAddress());
                string = sbS.toString();
            }
        }
        return string;
    }

    public static synchronized JSONObject d(Network network, Channel$ConnectionType channel$ConnectionType) {
        if (network == null) {
            return null;
        }
        String string = network.toString();
        HashMap map = c;
        if (map.containsKey(string)) {
            return (JSONObject) map.get(string);
        }
        try {
            JSONObject jSONObject = e(network).getJSONObject("geo");
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
            synchronized (j41.class) {
                map.put(network.toString(), jSONObject);
                l55.X(channel$ConnectionType);
                if (Diagnosis.isCellularNetwork(channel$ConnectionType)) {
                    map.put("cellular", jSONObject);
                }
                yk7.b0(jSONObject.optString("ip_country_id", "CN"));
            }
            return jSONObject;
        } catch (JSONException unused) {
            if (Diagnosis.isCellularNetwork(channel$ConnectionType)) {
                HashMap map2 = c;
                if (map2.containsKey("cellular")) {
                    JSONObject jSONObject2 = (JSONObject) map2.get("cellular");
                    if (jSONObject2.has(CampaignEx.JSON_KEY_ST_TS)) {
                        try {
                            jSONObject2.getLong(CampaignEx.JSON_KEY_ST_TS);
                            if (System.currentTimeMillis() < 600000) {
                                return jSONObject2;
                            }
                        } catch (JSONException unused2) {
                        }
                    }
                }
            }
            return b(network, channel$ConnectionType);
        }
    }

    public static JSONObject e(Network network) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(UrlConst.HTTPS + Policy.g() + ("/geo?deviceId=" + yk7.u() + "&ipaAppId=" + yk7.k)));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            com.alibaba.netspeed.network.Log.c("DiagChannel", "getIpInfoNetwork code " + responseCode);
            if (responseCode != 200) {
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[10240];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    return new JSONObject(new String(byteArrayOutputStream.toByteArray(), "utf-8"));
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Exception e) {
            Log.e("DiagChannel", "getIpInfoNetwork MalformedURLException: " + e.getMessage());
            return null;
        }
    }

    public static JSONObject f(Network network) {
        JSONObject jSONObject = new JSONObject();
        try {
            l41 l41VarH = h(network);
            int i2 = l41VarH.c;
            int i3 = l41VarH.a;
            boolean z = l41VarH.b;
            String strX = l55.X(l55.A(i3, i2, z));
            Channel$ConnectionType channel$ConnectionTypeA = l55.A(i3, i2, z);
            return a(network, l55.X(channel$ConnectionTypeA), strX, channel$ConnectionTypeA);
        } catch (Throwable th) {
            Log.e("DiagChannel", "getNetInfo exception: " + th.getMessage() + "\n" + th.toString());
            return jSONObject;
        }
    }

    public static l41 g() {
        ConnectivityManager connectivityManager = b;
        if (connectivityManager == null) {
            return new l41(false, -1, -1);
        }
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return activeNetwork == null ? new l41(false, -1, -1) : i(b.getNetworkInfo(activeNetwork));
        } catch (Throwable th) {
            Log.e("DiagChannel", "getNetworkState exception: " + th.getMessage() + "\n" + th.toString());
            return new l41(false, -1, -1);
        }
    }

    public static l41 h(Network network) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (network == null || (connectivityManager = b) == null) {
            return new l41(false, -1, -1);
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
        if (networkInfo == null) {
            network.toString();
            return new l41(false, -1, -1);
        }
        if (networkInfo.getType() != 17) {
            NetworkCapabilities networkCapabilities = b.getNetworkCapabilities(network);
            if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
                return i(networkInfo);
            }
            boolean zIsConnected = networkInfo.isConnected();
            networkInfo.getType();
            networkInfo.getSubtype();
            return new l41(zIsConnected, 17, -1);
        }
        if (networkInfo.getType() != 17) {
            return i(networkInfo);
        }
        if (!network.equals(b.getActiveNetwork()) || (activeNetworkInfo = b.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 17) {
            return new l41(networkInfo.isConnected(), 17, -1);
        }
        boolean zIsConnected2 = networkInfo.isConnected();
        activeNetworkInfo.getType();
        activeNetworkInfo.getSubtype();
        return new l41(zIsConnected2, 17, -1);
    }

    public static l41 i(NetworkInfo networkInfo) {
        return (networkInfo == null || !networkInfo.isConnected()) ? new l41(false, -1, -1) : new l41(true, networkInfo.getType(), networkInfo.getSubtype());
    }

    public static boolean j(Network network) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = b;
        return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || !networkCapabilities.hasCapability(12)) ? false : true;
    }

    public final void k() {
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            if (!(b != null) || (networkCallback = this.a) == null) {
                return;
            }
            Objects.toString(networkCallback);
            b.unregisterNetworkCallback(this.a);
        } catch (Throwable th) {
            Log.e("DiagChannel", "releaseCallback exception: " + th.getMessage());
        }
    }
}

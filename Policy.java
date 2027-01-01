package com.alibaba.netspeed.network;

import android.net.ConnectivityManager;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.tiktok.util.UrlConst;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.aqa;
import defpackage.bh2;
import defpackage.dq7;
import defpackage.fe8;
import defpackage.gi5;
import defpackage.iy5;
import defpackage.j41;
import defpackage.k8a;
import defpackage.l28;
import defpackage.nx2;
import defpackage.qp6;
import defpackage.rl7;
import defpackage.ul4;
import defpackage.xy5;
import defpackage.y02;
import defpackage.yk7;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Policy {
    public static String[] a = null;
    public static boolean b = false;
    public static String c = "";
    public static int d = 10443;
    public static int e = 15000;
    public static int f = 5000;
    public static boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f489h = 600;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f490i = 0;
    public static JSONObject j = null;
    public static a k = null;
    public static String l = "";

    public static void a() {
        File file = new File(yk7.w() + "/.business_policy_" + Crypto.getPolicyKey());
        if (file.exists()) {
            file.delete();
        }
        k = null;
    }

    public static native int appValid();

    public static void b(a aVar) {
        if (aVar.a && aVar.e.size() > 0) {
            Iterator it = aVar.f.keySet().iterator();
            while (it.hasNext()) {
                l28 l28Var = (l28) aVar.f.get((String) it.next());
                synchronized (l28Var) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis < l28Var.c) {
                            l28Var.c = jCurrentTimeMillis;
                        }
                        if (jCurrentTimeMillis >= l28Var.c + ((long) (l28Var.a * 1000))) {
                            if (!l28Var.d) {
                                l28Var.d = true;
                                l28Var.c = jCurrentTimeMillis;
                                if (l28Var.b) {
                                    n(l28Var.c, yk7.k + "_" + l28Var.a);
                                }
                                String str = l28Var.e;
                                if (str == null || str.equalsIgnoreCase("")) {
                                    StringBuilder sb = new StringBuilder("run policy execute unit: ");
                                    sb.append(l28Var.a);
                                    sb.append(" with ");
                                    sb.append(l28Var.b ? "persistent" : "");
                                    Log.c("ns-policy", sb.toString());
                                } else {
                                    Log.c("ns-policy", "run once policy execute unit: " + l28Var.a + ", traceId: " + l28Var.e);
                                }
                                new Thread(new gi5(l28Var, 14)).start();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x016c  */
    /* JADX WARN: Code duplicated, block: B:83:0x017e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0184  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bb  */
    public static void c(String str, String str2, String str3, int i2, boolean z, int i3, int i4, int i5, int i6, boolean z2, String str4, JSONObject jSONObject, rl7 rl7Var) {
        int i7;
        String str5;
        int i8;
        String str6;
        k8a k8aVar;
        int i9;
        String str7;
        int i10;
        String str8;
        bh2 fe8Var;
        bh2 bh2Var;
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "tcpping":
            case "tcp":
                if (!str2.startsWith("[")) {
                    String[] strArrSplit = str2.split(":");
                    String str9 = strArrSplit[0];
                    String[] strArrSplit2 = strArrSplit[1].split("\\|");
                    i7 = Integer.parseInt(strArrSplit2[0]);
                    if (strArrSplit2.length > 1) {
                        str6 = strArrSplit2[1];
                        str5 = str9;
                    } else {
                        str5 = str9;
                        i8 = i7;
                        str6 = "";
                    }
                    k8aVar = new k8a(null, str5, i8, i3, i6, rl7Var, jSONObject);
                    k8aVar.g = i2;
                    k8aVar.c = "policy";
                    k8aVar.f = i4;
                    k8aVar.n = str6;
                    if (str3 != null && !str3.equalsIgnoreCase("")) {
                        k8aVar.a = str3;
                        k8aVar.c = "oncePolicy";
                    }
                    k8aVar.j = z;
                    Diagnosis.startTcpPing(k8aVar);
                    break;
                } else {
                    String[] strArrSplit3 = str2.split("\\[|\\]\\:");
                    if (strArrSplit3.length >= 3) {
                        String str10 = strArrSplit3[1];
                        String[] strArrSplit4 = str10.split("\\|");
                        i7 = Integer.parseInt(strArrSplit4[0]);
                        str5 = str10;
                        str6 = strArrSplit4.length > 1 ? strArrSplit4[1] : "";
                    }
                }
                i8 = i7;
                k8aVar = new k8a(null, str5, i8, i3, i6, rl7Var, jSONObject);
                k8aVar.g = i2;
                k8aVar.c = "policy";
                k8aVar.f = i4;
                k8aVar.n = str6;
                if (str3 != null) {
                    k8aVar.a = str3;
                    k8aVar.c = "oncePolicy";
                }
                k8aVar.j = z;
                Diagnosis.startTcpPing(k8aVar);
                break;
            case "httpping":
            case "http":
                ul4 ul4Var = new ul4(null, str2, null, rl7Var, jSONObject);
                ul4Var.g = i2;
                ul4Var.c = "policy";
                if (str3 != null && !str3.equalsIgnoreCase("")) {
                    ul4Var.a = str3;
                    ul4Var.c = "oncePolicy";
                }
                ul4Var.j = z;
                Diagnosis.startHttpPing(ul4Var);
                break;
            case "dns":
            case "dnsa":
            case "dnsaaaa":
                nx2 nx2Var = new nx2(null, null, str2, str.equalsIgnoreCase("dnsaaaa") ? INetworkDiagnosis.DNS_TYPE_IPv6 : INetworkDiagnosis.DNS_TYPE_IPv4, i6, rl7Var, jSONObject);
                nx2Var.g = i2;
                nx2Var.c = "policy";
                if (str3 != null && !str3.equalsIgnoreCase("")) {
                    nx2Var.a = str3;
                    nx2Var.c = "oncePolicy";
                }
                nx2Var.j = z;
                Diagnosis.startDns(nx2Var);
                break;
            case "mtr":
                qp6 qp6Var = new qp6(null, str2, 30, 1, i3, i6, rl7Var, jSONObject);
                qp6Var.g = i2;
                qp6Var.c = "policy";
                qp6Var.f = i4;
                if (str3 != null && !str3.equalsIgnoreCase("")) {
                    qp6Var.a = str3;
                    qp6Var.c = "oncePolicy";
                }
                qp6Var.j = z;
                Diagnosis.startMtr(qp6Var);
                break;
            case "udp":
            case "quic":
                if (!str2.startsWith("[")) {
                    String[] strArrSplit5 = str2.split(":");
                    String str11 = strArrSplit5[0];
                    String[] strArrSplit6 = strArrSplit5[1].split("\\|");
                    i9 = Integer.parseInt(strArrSplit6[0]);
                    if (!str.toLowerCase().equalsIgnoreCase("udp") || strArrSplit6.length <= 1) {
                        str7 = str11;
                        i10 = i9;
                        str8 = "";
                    } else {
                        str8 = strArrSplit6[1];
                        str7 = str11;
                    }
                    if (str.equalsIgnoreCase("udp")) {
                        fe8Var = new aqa(null, str7, i10, str8, i3, i6, rl7Var, jSONObject);
                    } else if (str.equalsIgnoreCase("quic")) {
                        fe8Var = new fe8(null, str7, i10, i3, i6, rl7Var, jSONObject);
                    } else {
                        fe8Var = null;
                    }
                    bh2Var = fe8Var;
                    bh2Var.g = i2;
                    bh2Var.c = "policy";
                    bh2Var.f = i4;
                    if (str3 != null && !str3.equalsIgnoreCase("")) {
                        bh2Var.a = str3;
                        bh2Var.c = "oncePolicy";
                    }
                    bh2Var.j = z;
                    if (str.equalsIgnoreCase("udp")) {
                        if (str.equalsIgnoreCase("quic")) {
                            Diagnosis.startQuicDetect((fe8) bh2Var);
                            break;
                        }
                    } else {
                        Diagnosis.startUdpDetect(bh2Var);
                        break;
                    }
                } else {
                    String[] strArrSplit7 = str2.split("\\[|\\]\\:");
                    if (strArrSplit7.length >= 3) {
                        String str12 = strArrSplit7[1];
                        String[] strArrSplit8 = str12.split("\\|");
                        i9 = Integer.parseInt(strArrSplit8[0]);
                        str7 = str12;
                        str8 = (!str.toLowerCase().equalsIgnoreCase("udp") || strArrSplit8.length <= 1) ? "" : strArrSplit8[1];
                    }
                }
                i10 = i9;
                if (str.equalsIgnoreCase("udp")) {
                    fe8Var = new aqa(null, str7, i10, str8, i3, i6, rl7Var, jSONObject);
                } else if (str.equalsIgnoreCase("quic")) {
                    fe8Var = new fe8(null, str7, i10, i3, i6, rl7Var, jSONObject);
                } else {
                    fe8Var = null;
                }
                bh2Var = fe8Var;
                bh2Var.g = i2;
                bh2Var.c = "policy";
                bh2Var.f = i4;
                if (str3 != null) {
                    bh2Var.a = str3;
                    bh2Var.c = "oncePolicy";
                }
                bh2Var.j = z;
                if (str.equalsIgnoreCase("udp")) {
                    if (str.equalsIgnoreCase("quic")) {
                        Diagnosis.startQuicDetect((fe8) bh2Var);
                        break;
                    }
                } else {
                    Diagnosis.startUdpDetect(bh2Var);
                    break;
                }
                break;
            case "ping":
                dq7 dq7Var = new dq7(null, str2, i5, i3, i6, rl7Var, jSONObject);
                dq7Var.g = i2;
                dq7Var.c = "policy";
                dq7Var.f = i4;
                if (str3 != null && !str3.equalsIgnoreCase("")) {
                    dq7Var.a = str3;
                    dq7Var.c = "oncePolicy";
                }
                dq7Var.j = z;
                Diagnosis.startPing(dq7Var);
                break;
            default:
                Log.b("ns-policy", "executeOneTask protocol: " + str + " no recognize");
                break;
        }
    }

    public static synchronized a d() {
        if (k == null) {
            String policyKey = Crypto.getPolicyKey();
            if (policyKey != null && !policyKey.equalsIgnoreCase("")) {
                JSONObject jSONObjectR = yk7.R(yk7.w() + "/.business_policy_" + policyKey);
                if (jSONObjectR != null) {
                    h(jSONObjectR);
                }
            }
            return null;
        }
        return k;
    }

    public static JSONObject e() {
        String policyKey = Crypto.getPolicyKey();
        if (policyKey == null || policyKey.equalsIgnoreCase("")) {
            return null;
        }
        return yk7.R(yk7.w() + "/.business_policy_" + policyKey);
    }

    public static long f(String str) {
        JSONObject jSONObjectR = yk7.R(yk7.w().concat("/.persistent_config"));
        if (jSONObjectR != null) {
            try {
                Log.a("ns-policy", "getLastPolicyExecuteTime: \n" + jSONObjectR.toString());
                if (str != null && !str.equalsIgnoreCase("")) {
                    return jSONObjectR.optLong(str, 0L);
                }
                return jSONObjectR.optLong("lastPolicyExecuteTime", 0L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return 0L;
    }

    public static String g() {
        String str = l;
        return (str == null || str.equalsIgnoreCase("")) ? "er.ns.aliyuncs.com" : l;
    }

    public static boolean h(JSONObject jSONObject) {
        try {
            k(jSONObject);
            j(jSONObject);
            if (jSONObject.has("circle")) {
                f489h = jSONObject.optInt("circle", f489h);
            }
            m(jSONObject);
            String strOptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_ACTION, null);
            if (strOptString != null && !strOptString.equalsIgnoreCase("none")) {
                if (strOptString.equalsIgnoreCase("once")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("policy");
                    if (jSONObjectOptJSONObject != null) {
                        b(new a(jSONObjectOptJSONObject));
                        return false;
                    }
                } else if (strOptString.equalsIgnoreCase(RequestParameters.SUBRESOURCE_DELETE) || strOptString.equalsIgnoreCase("stop") || strOptString.equalsIgnoreCase("frozen")) {
                    a();
                    if (strOptString.equalsIgnoreCase("frozen")) {
                        setAppFrozen();
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("policy");
                    if (jSONObjectOptJSONObject2 != null) {
                        i(jSONObjectOptJSONObject2);
                        l(jSONObjectOptJSONObject2);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("policy");
                        if (jSONObjectOptJSONObject3 != null) {
                            if (jSONObjectOptJSONObject3.has("periodicity") && !jSONObjectOptJSONObject3.optBoolean("periodicity")) {
                                Log.b("ns-policy", "the policy not once and not periodicity, check policy config");
                                return false;
                            }
                            String strOptString2 = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, null);
                            if (strOptString2 == null) {
                                g = false;
                            } else if (strOptString2.equalsIgnoreCase("business")) {
                                g = true;
                            }
                            k = new a(jSONObjectOptJSONObject3);
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static void i(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("slsEndpoint");
        String strOptString2 = jSONObject.optString("slsProject");
        String strOptString3 = jSONObject.optString("slsLogstore");
        if (!yk7.z(strOptString) && !yk7.z(strOptString2) && !yk7.z(strOptString3) && (!Log.b.equals(strOptString) || !Log.c.equals(strOptString2) || !Log.d.equals(strOptString3))) {
            Log.b = strOptString;
            Log.c = strOptString2;
            Log.d = strOptString3;
            if (!yk7.A()) {
                Log.e();
            }
        }
        String strOptString4 = jSONObject.optString("slsOverseaEndpoint");
        String strOptString5 = jSONObject.optString("slsOverseaProject");
        String strOptString6 = jSONObject.optString("slsOverseaLogstore");
        if (yk7.z(strOptString4) || yk7.z(strOptString5) || yk7.z(strOptString6)) {
            return;
        }
        if (Log.e.equals(strOptString4) && Log.f.equals(strOptString5) && Log.g.equals(strOptString6)) {
            return;
        }
        Log.e = strOptString4;
        Log.f = strOptString5;
        Log.g = strOptString6;
        if (yk7.A()) {
            Log.e();
        }
    }

    public static void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("slsCred");
        if (jSONObjectOptJSONObject != null) {
            xy5 xy5Var = Log.a;
            String strOptString = jSONObjectOptJSONObject.optString("AccessKeyId");
            String strOptString2 = jSONObjectOptJSONObject.optString("AccessKeySecret");
            String strOptString3 = jSONObjectOptJSONObject.optString("SecurityToken");
            if (strOptString != null && strOptString2 != null && strOptString3 != null) {
                Log.a("logger-debug", "setSlsCred");
                Log.f487h = strOptString;
                Log.f488i = strOptString2;
                Log.j = strOptString3;
                if (!yk7.A()) {
                    Log.e();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("sls");
                if (Log.a == null && !yk7.A() && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    new Thread(new iy5(jSONArrayOptJSONArray, false)).start();
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("slsCredSg");
        if (jSONObjectOptJSONObject2 != null) {
            xy5 xy5Var2 = Log.a;
            String strOptString4 = jSONObjectOptJSONObject2.optString("AccessKeyId");
            String strOptString5 = jSONObjectOptJSONObject2.optString("AccessKeySecret");
            String strOptString6 = jSONObjectOptJSONObject2.optString("SecurityToken");
            if (strOptString4 == null || strOptString5 == null || strOptString6 == null) {
                return;
            }
            Log.a("logger-debug", "setOverseaCred");
            Log.k = strOptString4;
            Log.l = strOptString5;
            Log.m = strOptString6;
            if (yk7.A()) {
                Log.e();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("sls");
            if (Log.a != null || !yk7.A() || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                return;
            }
            new Thread(new iy5(jSONArrayOptJSONArray2, true)).start();
        }
    }

    public static void k(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("geo");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        ConnectivityManager connectivityManager = j41.b;
        synchronized (j41.class) {
            j41.c.put(BuildConfig.FLAVOR, jSONObjectOptJSONObject);
        }
        yk7.n = jSONObjectOptJSONObject;
        String strOptString = jSONObjectOptJSONObject.optString("ip_country_id");
        if (strOptString == null) {
            return;
        }
        yk7.b0(strOptString);
    }

    public static void l(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("longConnection");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable", false);
            int iOptInt = jSONObjectOptJSONObject.optInt("port", d);
            int iOptInt2 = jSONObjectOptJSONObject.optInt("kaInterval", e);
            int iOptInt3 = jSONObjectOptJSONObject.optInt("timeout", f);
            String string = c;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("hosts");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("hostsOversea");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0 && yk7.A()) {
                Log.c("ns-policy", "switch lc config to oversea");
                jSONArrayOptJSONArray = jSONArrayOptJSONArray2;
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    sb.append(jSONArrayOptJSONArray.getString(i2));
                    if (i2 != jSONArrayOptJSONArray.length() - 1) {
                        sb.append(",");
                    }
                }
                string = sb.toString();
            }
            setLongConnectionConfig(zOptBoolean ? 1 : 0, string, iOptInt, iOptInt2, iOptInt3, -1L);
        } catch (Throwable unused) {
        }
    }

    public static void m(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("longConnection");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("hosts");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("hostsOversea");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0 && yk7.A()) {
                Log.c("ns-policy", "switch lc config to oversea");
                jSONArrayOptJSONArray = jSONArrayOptJSONArray2;
            }
            if (jSONArrayOptJSONArray != null) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    sb.append(jSONArrayOptJSONArray.getString(i2));
                    if (i2 != jSONArrayOptJSONArray.length() - 1) {
                        sb.append(",");
                    }
                }
                c = sb.toString();
            } else {
                c = "";
            }
            d = jSONObjectOptJSONObject.optInt("port", 10443);
            e = jSONObjectOptJSONObject.optInt("kaInterval", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
            f = jSONObjectOptJSONObject.optInt("timeout", 5000);
        } catch (Throwable unused) {
        }
    }

    public static void n(long j2, String str) {
        JSONObject jSONObjectR = yk7.R(yk7.w().concat("/.persistent_config"));
        if (jSONObjectR == null) {
            jSONObjectR = new JSONObject();
        }
        if (str != null) {
            try {
                if (str.equalsIgnoreCase("")) {
                    jSONObjectR.put("lastPolicyExecuteTime", j2);
                } else {
                    jSONObjectR.put(str, j2);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
                return;
            }
        } else {
            jSONObjectR.put("lastPolicyExecuteTime", j2);
        }
        yk7.h0(yk7.w().concat("/.persistent_config"), jSONObjectR);
    }

    public static void o(JSONObject jSONObject) {
        yk7.h0(yk7.w() + "/.business_policy_" + Crypto.getPolicyKey(), jSONObject);
    }

    public static void p(String str, String str2) {
        JSONObject jSONObjectE;
        StringBuilder sb = new StringBuilder(UrlConst.HTTPS);
        sb.append(g());
        sb.append("/policy?policyKey=");
        sb.append(str);
        sb.append("&policyVersion=");
        a aVarD = d();
        sb.append(aVarD != null ? aVarD.b : 0);
        sb.append("&aliyunId=");
        sb.append(yk7.j);
        sb.append("&ipaAppId=");
        sb.append(yk7.k);
        sb.append("&deviceId=");
        sb.append(yk7.u());
        sb.append("&sdkVer=");
        sb.append(Version.getVersion());
        String str3 = sb.toString() + "&biz=" + str2;
        Log.c("ns-policy", "syncPolicy now");
        try {
            f490i = System.currentTimeMillis();
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            Log.c("ns-policy", "syncPolicy code " + responseCode);
            if (responseCode == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                byte[] bArr = new byte[10240];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                }
                JSONObject jSONObject = new JSONObject(new String(byteArrayOutputStream.toByteArray(), "utf-8"));
                if (h(jSONObject)) {
                    jSONObject.remove("slsCred");
                    jSONObject.remove("slsCredSg");
                    o(jSONObject);
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("geo");
                if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("ip_country_en") || !jSONObjectOptJSONObject.has("ip_isp_en") || (jSONObjectE = e()) == null) {
                    return;
                }
                try {
                    jSONObjectE.put("geo", jSONObjectOptJSONObject);
                    o(jSONObjectE);
                } catch (JSONException e2) {
                    throw new RuntimeException(e2);
                }
            }
        } catch (Throwable th) {
            y02.s(new StringBuilder("syncPolicy exception: "), th, "ns-policy");
        }
    }

    private static native void setAppFrozen();

    private static native void setLongConnectionConfig(int i2, String str, int i3, int i4, int i5, long j2);

    private static native void updateSlsAkSk(String str, String str2);
}

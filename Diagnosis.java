package com.alibaba.netspeed.network;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.provider.Settings;
import android.util.Base64;
import com.aliyun.sls.android.exporter.otlp.OtlpSLSSpanExporter;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.aliyun.sls.android.network_diagnosis.NetworkDiagnosisFeature;
import com.applovin.sdk.AppLovinMediationProvider;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.cms.ad.sdk.strategy.metas2s.MetaS2sNoticeTracker;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.abc;
import defpackage.ah2;
import defpackage.am4;
import defpackage.aqa;
import defpackage.at3;
import defpackage.bh2;
import defpackage.c7a;
import defpackage.cf;
import defpackage.dh4;
import defpackage.do3;
import defpackage.dq7;
import defpackage.dv9;
import defpackage.en1;
import defpackage.fe8;
import defpackage.gi2;
import defpackage.hi2;
import defpackage.i55;
import defpackage.id7;
import defpackage.ii2;
import defpackage.j41;
import defpackage.jd7;
import defpackage.ji2;
import defpackage.js1;
import defpackage.k8a;
import defpackage.ki2;
import defpackage.kw3;
import defpackage.ky0;
import defpackage.l41;
import defpackage.l55;
import defpackage.li2;
import defpackage.ll4;
import defpackage.mi2;
import defpackage.mu8;
import defpackage.mw2;
import defpackage.n28;
import defpackage.ni2;
import defpackage.nl4;
import defpackage.nx2;
import defpackage.ol4;
import defpackage.p57;
import defpackage.q57;
import defpackage.ql4;
import defpackage.qm1;
import defpackage.qp6;
import defpackage.ul4;
import defpackage.v10;
import defpackage.wl4;
import defpackage.xl4;
import defpackage.xy5;
import defpackage.y02;
import defpackage.yk7;
import defpackage.zh4;
import defpackage.zo7;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import org.apache.http.HttpHost;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Diagnosis {
    private static final int IPPROTO_ICMP = 1;
    private static final int IPPROTO_IP = 0;
    private static final int IPPROTO_UDP = 17;
    private static final long MIN_REQ_NETWORK_INTERVAL = 15000;
    private static qm1 gConfigCallback;
    private static xl4 gHttpCredentialCallback;
    private static n28 gPolicyDetectCallback;
    private static long lastReqCellularTime;
    private static long mCellularNetId;
    private static Object mContext;
    private static boolean mInited;
    private static jd7 mOkhttpClient;
    private static JSONObject mPolicy;
    private static JSONObject mSwitchPolicy;
    private static Map<String, ni2> taskMap;
    private static ConcurrentLinkedQueue<bh2> configQueue = new ConcurrentLinkedQueue<>();
    private static final String TAG = Diagnosis.class.getCanonicalName();
    private static boolean appBackgroundDetectionDisabled = false;
    static boolean policyBackgroundDetectionDisabled = false;
    private static long mLastExecutePolicy = Policy.f(null);
    private static List<ki2> mCmdList = new ArrayList();
    private static int mCurrNetworkRequestNum = 0;
    private static boolean gPrivacyAuthorized = false;
    private static boolean intervalDetectionFinished = true;
    private static JSONObject intervalPing = null;
    private static JSONObject intervalTcpPing = null;
    private static Map<String, JSONObject> intervalDetectionMap = null;
    private static i55 intervalDetectionConfig = null;
    private static Object intervalDetectionLock = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    public static void OverLayDetect(mi2 mi2Var, String str, String str2, SocketFactory socketFactory, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
        if (obj instanceof ul4) {
            mi2Var.w(str, str2, socketFactory, jSONObject, (ul4) obj, li2Var);
        } else {
            mi2Var.o(str, str2, j, jSONObject, obj, li2Var);
        }
    }

    private static synchronized void addCurrNetReqNum() {
        mCurrNetworkRequestNum++;
        lastReqCellularTime = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized String addToTaskMap(ni2 ni2Var) {
        String string;
        try {
            string = UUID.randomUUID().toString();
            if (taskMap == null) {
                taskMap = new HashMap();
            }
            ni2Var.b = System.currentTimeMillis();
            taskMap.put(string, ni2Var);
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    public static boolean auxiliaryPolicy() {
        JSONObject policy = getPolicy();
        if (policy == null) {
            return true;
        }
        try {
            return policy.optBoolean("auxiliary", true);
        } catch (Throwable th) {
            Log.b(TAG, "policyExPolicy: " + th.toString());
            return true;
        }
    }

    private static void callHttpPing(Object obj, String str, JSONObject jSONObject) {
        try {
            startHttpPing(new ul4(jSONObject.getString("taskId"), jSONObject.getString("url"), null, null));
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, TAG);
        }
    }

    private static void callMtr(Object obj, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("target");
        String strOptString2 = jSONObject.optString("trace_id");
        int iOptInt = jSONObject.optInt("maxPaths", 1);
        int iOptInt2 = jSONObject.optInt("maxTimesEachIP", 10);
        int iOptInt3 = jSONObject.optInt("maxTtl", 30);
        int iOptInt4 = jSONObject.optInt("timeout", 1000);
        if (strOptString == null) {
            Log.b(TAG, "callMtr host null");
            return;
        }
        qp6 qp6Var = new qp6(strOptString2, strOptString, iOptInt3, iOptInt, iOptInt2, iOptInt4, null, obj);
        Log.c(TAG, "handleMessage: mtr " + strOptString + " with traceId: " + strOptString2);
        startMtr(qp6Var);
    }

    private static void callPing(Object obj, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("target");
        String strOptString2 = jSONObject.optString("trace_id");
        int iOptInt = jSONObject.optInt("maxTimes", 10);
        int iOptInt2 = jSONObject.optInt("timeout", 1000);
        if (strOptString == null) {
            Log.b(TAG, "call Ping host null");
            return;
        }
        dq7 dq7Var = new dq7(strOptString2, strOptString, iOptInt, iOptInt2, obj);
        Log.c(TAG, "handleMessage: ping " + strOptString + " with traceId: " + strOptString2);
        startPing(dq7Var);
    }

    private static void callTcpPing(Object obj, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("target");
        String strOptString2 = jSONObject.optString("trace_id");
        int iOptInt = jSONObject.optInt("maxTimes", 10);
        int iOptInt2 = jSONObject.optInt("port", 80);
        int iOptInt3 = jSONObject.optInt("timeout", 1000);
        if (strOptString == null) {
            Log.b(TAG, "call Tcpping host null");
            return;
        }
        k8a k8aVar = new k8a(strOptString2, strOptString, iOptInt2, iOptInt, iOptInt3, null, obj);
        String str2 = TAG;
        StringBuilder sbL = v10.l(iOptInt2, "handleMessage: tcpping ", strOptString, ":", " with traceId: ");
        sbL.append(strOptString2);
        Log.c(str2, sbL.toString());
        startTcpPing(k8aVar);
    }

    public static void callUdpDetect(Object obj, String str, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("target");
            String strOptString2 = jSONObject.optString("trace_id");
            int iOptInt = jSONObject.optInt("maxTimes", 10);
            int iOptInt2 = jSONObject.optInt("timeout", 1000);
            String strOptString3 = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
            int iOptInt3 = jSONObject.optInt("port", 443);
            if (strOptString == null) {
                Log.b(TAG, "call udp host null");
                return;
            }
            aqa aqaVar = new aqa(strOptString2, strOptString, iOptInt3, strOptString3, iOptInt, iOptInt2, null, obj);
            Log.c(TAG, "handleMessage: udp detect " + strOptString + " with traceId: " + strOptString2);
            startUdpDetect(aqaVar);
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, TAG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void cleanNetReqNum() {
        mCurrNetworkRequestNum = 0;
    }

    private static String decrypt(String str, String str2, String str3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(C.UTF8_NAME), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str3.getBytes(C.UTF8_NAME));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), C.UTF8_NAME);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void destroyCmdList() {
        try {
            mCellularNetId = 0L;
            synchronized (mCmdList) {
                try {
                    Iterator<ki2> it = mCmdList.iterator();
                    while (it.hasNext()) {
                        it.next().a.k();
                    }
                    mCmdList.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            Log.b(TAG, "destroyCmdList: " + th2.toString());
        }
    }

    public static void detectWithTag(String str, Object obj, c7a c7aVar) {
        if (str == null || str.equalsIgnoreCase("")) {
            Log.g("ns-policy", "detectWithTag tag is empty, stop");
        } else {
            new Thread(new ky0(str, 8, obj, c7aVar)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void directCallback(bh2 bh2Var, int i2, String str) {
        if (bh2Var.f350i != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (bh2Var instanceof nx2) {
                    jSONObject.put(TJAdUnitConstants.String.METHOD, "dns");
                } else if (bh2Var instanceof qp6) {
                    jSONObject.put(TJAdUnitConstants.String.METHOD, "mtr");
                } else if (bh2Var instanceof dq7) {
                    jSONObject.put(TJAdUnitConstants.String.METHOD, "ping");
                } else if (bh2Var instanceof k8a) {
                    jSONObject.put(TJAdUnitConstants.String.METHOD, "tcpping");
                } else if (!(bh2Var instanceof ul4)) {
                    return;
                } else {
                    jSONObject.put(TJAdUnitConstants.String.METHOD, HttpHost.DEFAULT_SCHEME_NAME);
                }
                jSONObject.put("domain", bh2Var.b);
                jSONObject.put(Keys.WebAuth.REDIRECT_QUERY_ERROR_CODE, i2);
                jSONObject.put("errMsg", str);
                bh2Var.f350i.w(bh2Var.f349h, jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static void disableExNetworkInfo() {
        yk7.g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doTask() {
        if (Policy.d() != null && auxiliaryPolicy()) {
            if (!yk7.p) {
                return;
            }
            if (!AppLifecycleObserver.isAppForeground() && (appBackgroundDetectionDisabled || policyBackgroundDetectionDisabled)) {
                return;
            } else {
                Policy.b(Policy.d());
            }
        }
        executePolicy(getPolicy());
    }

    public static void enableDebug(boolean z) {
        xy5 xy5Var = Log.a;
        if (loadLib()) {
            enableLogDebug(z ? 1 : 0);
        }
    }

    private static native void enableLogDebug(int i2);

    private static String encrypt(String str, String str2, String str3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(C.UTF8_NAME), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str3.getBytes(C.UTF8_NAME));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(C.UTF8_NAME)), 0);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void executeDetect(JSONObject jSONObject, String str, boolean z) {
        int i2;
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        JSONArray jSONArray2;
        String str5 = "ips";
        try {
            String str6 = "quics";
            Log.a(TAG, "executeDetect: method=" + str + ", detectAll=" + z);
            int iOptInt = jSONObject.optInt("detectionInterval", 1000);
            if (str.equalsIgnoreCase("mtr")) {
                iOptInt *= 5;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("destination");
            if (str.equalsIgnoreCase("tcpping")) {
                jSONArray3 = jSONObject.getJSONArray("tcpdest");
            }
            if (jSONArray3 == null) {
                return;
            }
            String string = jSONObject.has("taskId") ? jSONObject.getString("taskId") : null;
            String string2 = jSONObject.has("src") ? jSONObject.getString("src") : "policy";
            boolean z2 = jSONObject.has("multiPort") ? jSONObject.getBoolean("multiPort") : false;
            int i3 = 0;
            while (i3 < jSONArray3.length()) {
                JSONObject jSONObject2 = jSONArray3.getJSONObject(i3);
                if (yk7.o == null || !jSONObject2.has("siteId")) {
                    i2 = iOptInt;
                } else {
                    String string3 = jSONObject2.getString("siteId");
                    i2 = iOptInt;
                    if (!string3.equalsIgnoreCase("public") && !string3.equalsIgnoreCase(yk7.o)) {
                        String str7 = TAG;
                        StringBuilder sb = new StringBuilder();
                        jSONArray = jSONArray3;
                        sb.append("executeDetect: ignore policy siteId ");
                        sb.append(string3);
                        sb.append(", local is ");
                        sb.append(yk7.o);
                        Log.a(str7, sb.toString());
                        str2 = string;
                        str4 = str5;
                    }
                    i3++;
                    string = str2;
                    str5 = str4;
                    iOptInt = i2;
                    jSONArray3 = jSONArray;
                }
                jSONArray = jSONArray3;
                if (str.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME) && jSONObject2.has("urls")) {
                    JSONArray jSONArray4 = jSONObject2.getJSONArray("urls");
                    int i4 = 0;
                    while (i4 < jSONArray4.length()) {
                        JSONArray jSONArray5 = jSONArray4;
                        ul4 ul4Var = new ul4(string, jSONArray4.getString(i4), null, null);
                        ul4Var.c = string2;
                        ul4Var.j = z2;
                        startHttpPing(ul4Var);
                        sleep(i2);
                        i4++;
                        jSONArray4 = jSONArray5;
                    }
                }
                if (str.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME) && jSONObject2.has("urlips")) {
                    int i5 = 0;
                    for (JSONArray jSONArray6 = jSONObject2.getJSONArray("urlips"); i5 < jSONArray6.length(); jSONArray6 = jSONArray6) {
                        JSONObject jSONObject3 = jSONArray6.getJSONObject(i5);
                        String str8 = string;
                        ul4 ul4Var2 = new ul4(str8, jSONObject3.getString("url"), jSONObject3.getString("ip"), null, null);
                        ul4Var2.c = string2;
                        ul4Var2.j = z2;
                        startHttpPing(ul4Var2);
                        sleep(i2);
                        i5++;
                        string = str8;
                    }
                }
                str2 = string;
                if (str.equalsIgnoreCase("udp") && jSONObject2.has("udps")) {
                    jSONArray2 = jSONObject2.getJSONArray("udps");
                    str4 = str5;
                    str3 = str6;
                } else {
                    if (str.equalsIgnoreCase("quic")) {
                        str3 = str6;
                        if (jSONObject2.has(str3)) {
                            jSONArray2 = jSONObject2.getJSONArray(str3);
                            str4 = str5;
                        }
                    } else {
                        str3 = str6;
                    }
                    if (str.equalsIgnoreCase("mtr") || str.equalsIgnoreCase("ping") || str.equalsIgnoreCase("tcpping")) {
                        str4 = str5;
                        if (jSONObject2.has(str4)) {
                            jSONArray2 = jSONObject2.getJSONArray(str4);
                        }
                    } else {
                        str4 = str5;
                    }
                    jSONArray2 = null;
                }
                if (jSONArray2 == null) {
                    str6 = str3;
                } else if (z) {
                    str6 = str3;
                    for (int i6 = 0; i6 < jSONArray2.length(); i6++) {
                        executeDetectMethod(str, str2, jSONArray2.getString(i6), string2, z2);
                    }
                } else {
                    str6 = str3;
                    executeDetectMethod(str, str2, jSONArray2.getString(new Random().nextInt(jSONArray2.length())), string2, z2);
                    sleep(i2);
                }
                i3++;
                string = str2;
                str5 = str4;
                iOptInt = i2;
                jSONArray3 = jSONArray;
            }
        } catch (Throwable th) {
            y02.s(new StringBuilder("executeDetect"), th, TAG);
        }
    }

    private static void executeDetectMethod(String str, String str2, String str3, String str4, boolean z) {
        if (str.equalsIgnoreCase("mtr")) {
            qp6 qp6Var = new qp6(str2, str3, 30, 1, 10, 1000, null, null);
            qp6Var.c = str4;
            qp6Var.j = z;
            startMtr(qp6Var);
            return;
        }
        if (str.equalsIgnoreCase("ping")) {
            dq7 dq7Var = new dq7(str2, str3, 10, 2000, null);
            dq7Var.c = str4;
            dq7Var.j = z;
            startPing(dq7Var);
            return;
        }
        if (str.equalsIgnoreCase("tcpping")) {
            executeTcpPing(str2, str3, str4, z);
        } else if (str.equalsIgnoreCase("udp")) {
            executeUdpDetect(str2, str3, str4, z);
        } else if (str.equalsIgnoreCase("quic")) {
            executeQuicDetect(str2, str3, str4, z);
        }
    }

    public static void executeOncePolicy(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optString(HandleInvocationsFromAdViewer.KEY_ACTION, "").equalsIgnoreCase("once")) {
                Policy.h(jSONObject);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void executePolicy(JSONObject jSONObject) {
        if (jSONObject != null && policySwitch() && policyValid() && policyGray() && yk7.p && policyInterval()) {
            Log.a(TAG, "execute policy");
            try {
                if (!auxiliaryPolicy()) {
                    Log.g("ns-policy", "auxiliary turn off");
                } else if (!Policy.b) {
                    String policyKey = Crypto.getPolicyKey();
                    if (!yk7.z(policyKey)) {
                        Policy.p(policyKey, "inner");
                        Policy.b = true;
                    }
                }
                boolean z = jSONObject.has("periodicity") ? jSONObject.getBoolean("periodicity") : false;
                procPKDetection(jSONObject);
                JSONArray jSONArray = jSONObject.getJSONArray("methods");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    executeDetect(jSONObject, (String) jSONArray.get(i2), !z);
                }
            } catch (Throwable th) {
                y02.s(new StringBuilder("executePolicy: "), th, TAG);
            }
        }
    }

    private static void executeQuicDetect(String str, String str2, String str3, boolean z) {
        String[] strArrSplit = str2.split(":");
        String str4 = strArrSplit[0];
        for (String str5 : strArrSplit[1].split("/")) {
            fe8 fe8Var = new fe8(str, str4, Integer.parseInt(str5), 10, 2000, null, null);
            fe8Var.c = str3;
            fe8Var.j = z;
            startQuicDetect(fe8Var);
        }
    }

    private static void executeTcpPing(String str, String str2, String str3, boolean z) {
        String[] strArrSplit = str2.split(":");
        String str4 = strArrSplit[0];
        for (String str5 : strArrSplit[1].split("/")) {
            k8a k8aVar = new k8a(str, str4, Integer.parseInt(str5), 10, 1000, null, null);
            k8aVar.c = str3;
            k8aVar.j = z;
            startTcpPing(k8aVar);
        }
    }

    private static void executeUdpDetect(String str, String str2, String str3, boolean z) {
        int i2;
        String str4;
        String str5;
        if (str2.startsWith("[")) {
            String[] strArrSplit = str2.split("\\[|\\]\\:");
            if (strArrSplit.length < 3) {
                return;
            }
            String str6 = strArrSplit[1];
            String[] strArrSplit2 = str6.split("\\|");
            i2 = Integer.parseInt(strArrSplit2[0]);
            str5 = str6;
            str4 = strArrSplit2[1];
        } else {
            String[] strArrSplit3 = str2.split(":");
            String str7 = strArrSplit3[0];
            String[] strArrSplit4 = strArrSplit3[1].split("\\|");
            i2 = Integer.parseInt(strArrSplit4[0]);
            str4 = strArrSplit4[1];
            str5 = str7;
        }
        aqa aqaVar = new aqa(str, str5, i2, str4, 10, 2000, null, null);
        aqaVar.c = str3;
        aqaVar.j = z;
        startUdpDetect(aqaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int executingTasksNum();

    private static void fillExtensionInfo(JSONObject jSONObject, ni2 ni2Var) throws JSONException {
        String str;
        Object obj;
        Object obj2;
        String string = jSONObject.getString(TJAdUnitConstants.String.METHOD);
        bh2 bh2Var = ni2Var.d;
        if (bh2Var == null) {
            Log.b(TAG, "fillExtensionInfo exception, detectConfig is null");
            return;
        }
        if (string == null) {
            string.equalsIgnoreCase("dns");
        }
        String str2 = bh2Var.c;
        Object obj3 = (str2 == null || str2.equalsIgnoreCase("")) ? MBridgeConstans.DYNAMIC_VIEW_WX_APP : bh2Var.c;
        at3 at3Var = bh2Var.l;
        if (at3Var != null && (obj = at3Var.c) != null && (obj2 = at3Var.b) != null) {
            jSONObject.put("trace.traceId", obj2);
            jSONObject.put("trace.spanId", obj);
            jSONObject.put("trace.parentSpanId", at3Var.d);
            jSONObject.put("trace.nodeName", at3Var.a);
        }
        if (gPrivacyAuthorized) {
            Object obj4 = ni2Var.c;
            if (obj4 != null) {
                jSONObject.put("netInfo", obj4);
            } else {
                try {
                    new j41(yk7.s().getApplicationContext());
                    jSONObject.put("netInfo", j41.f(j41.b.getActiveNetwork()));
                } catch (Throwable th) {
                    y02.s(new StringBuilder("fillExtensionInfo: exception "), th, TAG);
                }
            }
        }
        String str3 = yk7.j;
        if (str3 != null && !str3.equalsIgnoreCase("")) {
            jSONObject.put("aliyunId", yk7.j);
            Object obj5 = bh2Var.f349h;
            if (obj5 != null && (obj5 instanceof JSONObject)) {
                JSONObject jSONObject2 = (JSONObject) obj5;
                Object objOptString = jSONObject2.optString("ipaAid");
                String strOptString = jSONObject2.optString("reportType");
                if (strOptString != null && strOptString.equalsIgnoreCase("system")) {
                    jSONObject.put("aliyunId", objOptString);
                    jSONObject.put("srcAliyunId", yk7.j);
                }
                String strOptString2 = jSONObject2.optString("ipaTag");
                if (strOptString2 != null && !strOptString2.equalsIgnoreCase("")) {
                    obj3 = "tag";
                    jSONObject.put("tag", strOptString2);
                }
            }
        }
        String str4 = yk7.k;
        if (str4 != null && !str4.equalsIgnoreCase("")) {
            jSONObject.put("ipaAppId", yk7.k);
        }
        if (gPrivacyAuthorized) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("brand", Build.BRAND);
            jSONObject3.put("model", Build.MODEL);
            jSONObject3.put("os_type", "Android");
            jSONObject3.put("osv", Build.VERSION.RELEASE);
            jSONObject3.put("api", Build.VERSION.SDK_INT);
            jSONObject.put("deviceInfo", jSONObject3);
        }
        try {
            if (gPrivacyAuthorized) {
                PackageInfo packageInfo = yk7.s().getPackageManager().getPackageInfo(yk7.s().getPackageName(), 0);
                String string2 = yk7.s().getResources().getString(packageInfo.applicationInfo.labelRes);
                String str5 = packageInfo.versionName;
                int i2 = packageInfo.versionCode;
                String str6 = packageInfo.packageName;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("appName", string2);
                jSONObject4.put("appId", str6);
                jSONObject4.put("appVersion", str5);
                jSONObject4.put("appVersionCode", i2);
                jSONObject.put("appInfo", jSONObject4);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Object obj6 = bh2Var.k;
        if (obj6 != null) {
            jSONObject.put("detectEx", obj6);
        }
        Object obj7 = yk7.l;
        if (obj7 != null) {
            jSONObject.put("userEx", obj7);
        }
        if ((bh2Var instanceof aqa) && (str = ((aqa) bh2Var).o) != null && str.equalsIgnoreCase("quic")) {
            jSONObject.put(TJAdUnitConstants.String.METHOD, "quic");
        }
        jSONObject.put("trace_id", ni2Var.a);
        at3 at3Var2 = bh2Var.l;
        if (at3Var2 != null && !yk7.z(at3Var2.b) && !yk7.z(bh2Var.l.c)) {
            Object obj8 = bh2Var.l.b + SubSlotAdStatusManager.SPLIT_S + bh2Var.l.c;
            jSONObject.put("trace_id", obj8);
            if (bh2Var instanceof qp6) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("paths");
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        jSONArray.getJSONObject(i3).put("trace_id", obj8);
                    }
                } catch (Throwable th3) {
                    y02.s(new StringBuilder("fillExtensionInfo mtr parse error: "), th3, TAG);
                }
            }
        }
        jSONObject.put("deviceId", yk7.u());
        jSONObject.put("src", obj3);
        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, ni2Var.b);
        jSONObject.put("sdkVer", Version.getVersion());
        jSONObject.put("sdkBuild", Version.getBuildTime());
    }

    private static String fixDomain(String str) {
        if (str == null || !str.contains(":")) {
            return str;
        }
        String[] strArrSplit = str.split(":");
        return strArrSplit.length == 2 ? strArrSplit[0] : str;
    }

    public static OtlpSLSSpanExporter genExporter(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            return OtlpSLSSpanExporter.builder().setScope("ipa").setEndpoint(str).setProject(str2).setLogstore(str3).setAccessKey(str4, str5, str6).build();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static JSONObject genIntervalPing(i55 i55Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TJAdUnitConstants.String.METHOD, "intervalPing");
            jSONObject.put("host", i55Var.a);
            jSONObject.put("roomId", i55Var.f2992i);
            jSONObject.put("trace_id", i55Var.g);
            jSONObject.put("result", new JSONObject());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static JSONObject genIntervalTcpPing(i55 i55Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TJAdUnitConstants.String.METHOD, "intervalTcpPing");
            jSONObject.put("host", i55Var.c);
            jSONObject.put("port", i55Var.d);
            jSONObject.put("roomId", i55Var.f2992i);
            jSONObject.put("trace_id", i55Var.g);
            jSONObject.put("result", new JSONObject());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static synchronized ni2 getAndDelTaskConfig(String str) {
        Map<String, ni2> map = taskMap;
        if (map == null) {
            return null;
        }
        if (!map.containsKey(str)) {
            return null;
        }
        ni2 ni2VarRemove = taskMap.remove(str);
        ni2VarRemove.getClass();
        return ni2VarRemove;
    }

    private static long getCellularNetId(long j) {
        if (j == mCellularNetId) {
            j41 j41Var = new j41(yk7.s().getApplicationContext());
            if (System.currentTimeMillis() > lastReqCellularTime + MIN_REQ_NETWORK_INTERVAL) {
                Log.c(TAG, "getCellularNetId request new network");
                requestCellular(j41Var, new hi2(j41Var, 0));
            }
        }
        Log.a(TAG, "######getCellularNetId: " + mCellularNetId);
        return mCellularNetId;
    }

    private static JSONObject getPolicy() {
        JSONObject jSONObjectR;
        if (mPolicy == null) {
            if (Policy.j == null && (jSONObjectR = yk7.R(yk7.w().concat("/.policy"))) != null) {
                Policy.j = jSONObjectR;
            }
            mPolicy = Policy.j;
        }
        return mPolicy;
    }

    private static JSONObject getSwitchPolicy() {
        if (mSwitchPolicy == null) {
            mSwitchPolicy = yk7.R(yk7.w().concat("/.switch"));
        }
        return mSwitchPolicy;
    }

    private static void handleLongConnectionPolicy(String str) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String strOptString = jSONObject2.optString(TJAdUnitConstants.String.METHOD, "");
            String strOptString2 = jSONObject2.optString("host", "");
            if (!strOptString.equalsIgnoreCase("") && !strOptString2.equalsIgnoreCase("")) {
                String strOptString3 = jSONObject2.optString("traceId", UUID.randomUUID().toString().replace("-", ""));
                int iOptInt = jSONObject2.optInt("prefer", DetectConfig$PROTOCOL_PREFER.PREFER_IPV4.ordinal());
                boolean zOptBoolean = jSONObject2.optBoolean("multiport", false);
                int iOptInt2 = jSONObject2.optInt("maxTimes", 10);
                int iOptInt3 = jSONObject2.optInt("interval", 500);
                int iOptInt4 = jSONObject2.optInt(TJAdUnitConstants.String.SIZE, 32);
                int iOptInt5 = jSONObject2.optInt("timeout", 2000);
                String strOptString4 = jSONObject2.optString("ipaAid", "");
                String strOptString5 = jSONObject2.optString("reportType", "");
                if (strOptString4.equalsIgnoreCase("") || strOptString5.equalsIgnoreCase("")) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject();
                    jSONObject.put("ipaAid", strOptString4);
                    jSONObject.put("reportType", strOptString5);
                }
                Policy.c(strOptString, strOptString2, strOptString3, iOptInt, zOptBoolean, iOptInt2, iOptInt3, iOptInt4, iOptInt5, false, null, jSONObject, null);
            }
        } catch (Throwable th) {
            Log.b("ns-policy", "handleLongConnectionPolicy exception: " + th.getMessage());
            th.printStackTrace();
        }
    }

    public static void handleMessage(Object obj, String str, String str2) {
        String string;
        try {
            String str3 = TAG;
            Log.c(str3, "handleMessage: " + str2);
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("type") && (string = jSONObject.getString("type")) != null && string.contains("policy")) {
                procPolicy(jSONObject);
                return;
            }
            if (jSONObject.has(TJAdUnitConstants.String.METHOD)) {
                String string2 = jSONObject.getString(TJAdUnitConstants.String.METHOD);
                if (string2 == null) {
                    Log.b(str3, "handleMessage method null");
                    return;
                }
                Log.c(str3, "handleMessage: call ".concat(string2));
                if (string2.equalsIgnoreCase("mtr")) {
                    callMtr(obj, str, jSONObject);
                    return;
                }
                if (string2.equalsIgnoreCase("ping")) {
                    callPing(obj, str, jSONObject);
                    return;
                }
                if (string2.equalsIgnoreCase("tcpping")) {
                    callTcpPing(obj, str, jSONObject);
                } else if (string2.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME)) {
                    callHttpPing(obj, str, jSONObject);
                } else if (string2.equalsIgnoreCase("udp")) {
                    callUdpDetect(obj, str, jSONObject);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private static void init(String str, String str2, String str3) {
        if (loadLib()) {
            if (str != null && !str.equalsIgnoreCase("")) {
                yk7.f = str;
            }
            if (str2 != null && !str2.equalsIgnoreCase("") && !str2.equalsIgnoreCase("")) {
                yk7.f4640h = str2;
            }
            if (str3 != null && !str3.equalsIgnoreCase("")) {
                yk7.o = str3;
            }
            netspeedInit(yk7.j, yk7.f, yk7.u());
            yk7.f = yk7.f;
            Log.a(TAG, "init set appKey:" + yk7.f + ", deviceId:" + yk7.u() + ", siteId:" + str3);
            Version.getVersion();
            yk7.u();
            LifecycleManager.init();
            startTask();
        }
    }

    public static boolean isCellularNetwork(Channel$ConnectionType channel$ConnectionType) {
        return channel$ConnectionType == Channel$ConnectionType.CONNECTION_2G || channel$ConnectionType == Channel$ConnectionType.CONNECTION_3G || channel$ConnectionType == Channel$ConnectionType.CONNECTION_4G || channel$ConnectionType == Channel$ConnectionType.CONNECTION_5G || channel$ConnectionType == Channel$ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
    }

    private static synchronized boolean isNetReqOverflow() {
        if (mCurrNetworkRequestNum > 0) {
            return true;
        }
        return System.currentTimeMillis() < lastReqCellularTime + MIN_REQ_NETWORK_INTERVAL;
    }

    public static boolean isPrivacyAuthorized() {
        return gPrivacyAuthorized;
    }

    private static boolean loadLib() {
        try {
            System.loadLibrary("alinetworkdiagnosis");
            return true;
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, TAG);
            return false;
        }
    }

    private static native int netspeedInit(String str, String str2, String str3);

    public static synchronized void notify(String str, String str2, String str3) {
        try {
            Log.a(TAG, "notify taskId " + str + ", key " + str2 + ", result: " + str3);
            ni2 andDelTaskConfig = getAndDelTaskConfig(str2);
            if (andDelTaskConfig == null) {
                return;
            }
            bh2 bh2Var = andDelTaskConfig.d;
            if (bh2Var == null) {
                return;
            }
            JSONObject jSONObject = null;
            if (str3 != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str3);
                    try {
                        fillExtensionInfo(jSONObject2, andDelTaskConfig);
                        str3 = jSONObject2.toString();
                        jSONObject = jSONObject2;
                    } catch (JSONException e) {
                        e = e;
                        jSONObject = jSONObject2;
                        e.printStackTrace();
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            }
            if (jSONObject != null) {
                if (procOncePingDetection(str, jSONObject)) {
                    return;
                }
                Object obj = bh2Var.f349h;
                if ((obj != null) & (obj instanceof i55)) {
                    str3 = procSynthesizeDetection((i55) obj, jSONObject);
                }
            }
            Log.d(bh2Var.f349h, str3);
            Log.a(TAG, "callback with context:" + bh2Var.f349h + ", and result:" + str3);
            ah2 ah2Var = bh2Var.f350i;
            if (ah2Var != null) {
                ah2Var.w(bh2Var.f349h, str3);
            }
        } catch (Throwable th) {
            Log.b(TAG, "notify exception: " + th.getMessage());
        }
    }

    private static boolean policyGray() {
        JSONObject policy = getPolicy();
        if (policy == null) {
            return false;
        }
        try {
            String strU = yk7.u();
            JSONArray jSONArray = policy.getJSONArray("whitelist");
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    if (jSONArray.getString(i2).equalsIgnoreCase(strU)) {
                        Log.a(TAG, "policyGray hit the whitelist");
                        return true;
                    }
                }
            }
            int i3 = policy.getInt("ratio");
            int iHashCode = strU.hashCode();
            if (iHashCode < 0) {
                iHashCode = -iHashCode;
            }
            return iHashCode % 1000 < i3;
        } catch (Throwable th) {
            y02.s(new StringBuilder("policyGray: "), th, TAG);
            return false;
        }
    }

    private static boolean policyInterval() {
        JSONObject policy = getPolicy();
        if (policy == null) {
            return false;
        }
        try {
            long j = policy.getLong("interval");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j2 = mLastExecutePolicy;
            if (j2 <= jCurrentTimeMillis && j2 + j > jCurrentTimeMillis) {
                return false;
            }
            mLastExecutePolicy = jCurrentTimeMillis;
            Policy.n(jCurrentTimeMillis, null);
            return true;
        } catch (Throwable th) {
            y02.s(new StringBuilder("policyInterval: "), th, TAG);
            return false;
        }
    }

    private static boolean policySwitch() {
        JSONObject switchPolicy = getSwitchPolicy();
        if (switchPolicy == null) {
            return true;
        }
        try {
            String string = switchPolicy.getString("switch");
            if (string != null) {
                return string.equalsIgnoreCase(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON);
            }
        } catch (Throwable th) {
            y02.s(new StringBuilder(""), th, TAG);
        }
        return true;
    }

    private static boolean policyValid() {
        JSONObject policy = getPolicy();
        if (policy == null) {
            return false;
        }
        try {
            return policy.getLong("expiration") - (System.currentTimeMillis() / 1000) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void preInit(String str, String str2, String str3, Map<String, String> map) {
        gPrivacyAuthorized = false;
        if (str2 != null && !str2.equalsIgnoreCase("")) {
            yk7.f4640h = str2;
        }
        init(str);
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                map.get(it.next());
            }
            yk7.f0(map);
        }
        init(yk7.k, str2, str3);
    }

    private static List<JSONObject> preReportProcIntervalDetection(JSONObject jSONObject) throws Throwable {
        ArrayList arrayList;
        double d;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject2 = jSONObject;
        ArrayList arrayList2 = new ArrayList();
        try {
            Object obj = intervalDetectionLock;
            try {
                synchronized (obj) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("result");
                        jSONObject2.remove("result");
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (next == null || next.equalsIgnoreCase("hostIp")) {
                                    jSONObject2 = jSONObject;
                                } else if (!next.equalsIgnoreCase("netInfo")) {
                                    JSONObject jSONObject3 = new JSONObject(jSONObject2.toString());
                                    arrayList2.add(jSONObject3);
                                    JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(next);
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("hostIp");
                                    if (jSONObjectOptJSONObject2 != null && (strOptString2 = jSONObjectOptJSONObject2.optString(next)) != null) {
                                        jSONObject3.put("host_ip", strOptString2);
                                    }
                                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("netInfo");
                                    if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString(next)) != null) {
                                        jSONObject3.put("netInfo", strOptString);
                                    }
                                    jSONObject3.put("interface", next);
                                    jSONObject3.put("result", jSONArray);
                                    double d2 = -1.0d;
                                    double d3 = -1.0d;
                                    double d4 = -1.0d;
                                    int i2 = 0;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (true) {
                                        d = 0.0d;
                                        if (i3 >= jSONArray.length()) {
                                            break;
                                        }
                                        JSONObject jSONObjectOptJSONObject4 = jSONArray.optJSONObject(i3);
                                        if (jSONObjectOptJSONObject4 == null) {
                                            arrayList = arrayList2;
                                        } else {
                                            arrayList = arrayList2;
                                            int i5 = jSONObjectOptJSONObject4.getInt("count");
                                            if (i5 > i4) {
                                                i4 = i5;
                                            }
                                            double d5 = jSONObjectOptJSONObject4.getDouble("rtt");
                                            if (d5 > 0.0d) {
                                                i2++;
                                                if (d3 < 0.0d || d5 < d3) {
                                                    d3 = d5;
                                                }
                                                if (d4 < 0.0d || d5 > d4) {
                                                    d4 = d5;
                                                }
                                                d2 = d2 < 0.0d ? d5 : d2 + d5;
                                            }
                                        }
                                        try {
                                            i3++;
                                            arrayList2 = arrayList;
                                        } catch (Throwable th) {
                                            th = th;
                                            Object obj2 = obj;
                                            try {
                                                throw th;
                                            } catch (JSONException e) {
                                                e = e;
                                                e.printStackTrace();
                                                return arrayList;
                                            }
                                        }
                                    }
                                    ArrayList arrayList3 = arrayList2;
                                    int i6 = i4 + 1;
                                    jSONObject3.put("total", i6);
                                    Object obj3 = obj;
                                    jSONObject3.put(MetaS2sNoticeTracker.RESULT_LOSS, 1.0d - (((double) i2) / ((double) i6)));
                                    double length = d2 / ((double) jSONArray.length());
                                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                        JSONObject jSONObjectOptJSONObject5 = jSONArray.optJSONObject(i7);
                                        if (jSONObjectOptJSONObject5 != null) {
                                            double d6 = length - jSONObjectOptJSONObject5.getDouble("rtt");
                                            d = (d6 * d6) + d;
                                        }
                                    }
                                    double dSqrt = Math.sqrt(d / ((double) jSONArray.length()));
                                    jSONObject3.put("avg", length);
                                    jSONObject3.put("min", d3);
                                    jSONObject3.put(AppLovinMediationProvider.MAX, d4);
                                    jSONObject3.put("stddev", dSqrt);
                                    jSONObject2 = jSONObject;
                                    obj = obj3;
                                    arrayList2 = arrayList3;
                                }
                            }
                        }
                        ArrayList arrayList4 = arrayList2;
                        return arrayList4;
                    } catch (Throwable th2) {
                        th = th2;
                        arrayList = arrayList2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (JSONException e2) {
            e = e2;
            arrayList = arrayList2;
        }
    }

    private static boolean procOncePingDetection(String str, JSONObject jSONObject) {
        Map<String, JSONObject> map;
        JSONObject jSONObject2;
        try {
            synchronized (intervalDetectionLock) {
                try {
                    if (!intervalDetectionFinished && (map = intervalDetectionMap) != null) {
                        JSONObject jSONObject3 = map.get(str);
                        if (jSONObject3 == null) {
                            return false;
                        }
                        JSONObject jSONObject4 = new JSONObject(jSONObject3.toString());
                        String strOptString = jSONObject.optString(TJAdUnitConstants.String.METHOD);
                        String strOptString2 = jSONObject.optString("interface");
                        String strOptString3 = jSONObject.optString("netInfo");
                        String strOptString4 = jSONObject.optString("host_ip");
                        int iOptInt = jSONObject.optInt(TJAdUnitConstants.String.SIZE);
                        jSONObject4.put("rtt", jSONObject.getDouble("avg"));
                        jSONObject4.put(TJAdUnitConstants.String.SIZE, iOptInt);
                        if (strOptString.equalsIgnoreCase("ping")) {
                            jSONObject2 = intervalPing;
                        } else {
                            if (!strOptString.equalsIgnoreCase("tcpping")) {
                                return true;
                            }
                            jSONObject2 = intervalTcpPing;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("result");
                        if (jSONObjectOptJSONObject == null) {
                            Log.b(TAG, "procOncePingDetection get detection result failed");
                            return true;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("hostIp");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                            jSONObjectOptJSONObject.put("hostIp", jSONObjectOptJSONObject2);
                        }
                        jSONObjectOptJSONObject2.put(strOptString2, strOptString4);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("netInfo");
                        if (jSONObjectOptJSONObject3 == null) {
                            jSONObjectOptJSONObject3 = new JSONObject();
                            jSONObjectOptJSONObject.put("netInfo", jSONObjectOptJSONObject3);
                        }
                        jSONObjectOptJSONObject3.put(strOptString2, strOptString3);
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(strOptString2);
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                            jSONObjectOptJSONObject.put(strOptString2, jSONArrayOptJSONArray);
                        }
                        jSONArrayOptJSONArray.put(jSONObject4);
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a3 A[Catch: all -> 0x002f, TryCatch #5 {all -> 0x002f, blocks: (B:3:0x0014, B:6:0x0023, B:8:0x0029, B:13:0x0034, B:15:0x003a, B:16:0x003d, B:18:0x0043, B:20:0x004a, B:21:0x0053, B:23:0x0059, B:25:0x0061, B:27:0x0067, B:29:0x0073, B:31:0x007b, B:33:0x00a3, B:35:0x00a9, B:37:0x00b5, B:38:0x00b9, B:40:0x00c4, B:42:0x00ca, B:43:0x00cf, B:72:0x0167), top: B:87:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: all -> 0x002f, TryCatch #5 {all -> 0x002f, blocks: (B:3:0x0014, B:6:0x0023, B:8:0x0029, B:13:0x0034, B:15:0x003a, B:16:0x003d, B:18:0x0043, B:20:0x004a, B:21:0x0053, B:23:0x0059, B:25:0x0061, B:27:0x0067, B:29:0x0073, B:31:0x007b, B:33:0x00a3, B:35:0x00a9, B:37:0x00b5, B:38:0x00b9, B:40:0x00c4, B:42:0x00ca, B:43:0x00cf, B:72:0x0167), top: B:87:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5 A[Catch: all -> 0x002f, TryCatch #5 {all -> 0x002f, blocks: (B:3:0x0014, B:6:0x0023, B:8:0x0029, B:13:0x0034, B:15:0x003a, B:16:0x003d, B:18:0x0043, B:20:0x004a, B:21:0x0053, B:23:0x0059, B:25:0x0061, B:27:0x0067, B:29:0x0073, B:31:0x007b, B:33:0x00a3, B:35:0x00a9, B:37:0x00b5, B:38:0x00b9, B:40:0x00c4, B:42:0x00ca, B:43:0x00cf, B:72:0x0167), top: B:87:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010a A[Catch: all -> 0x0103, TryCatch #0 {all -> 0x0103, blocks: (B:50:0x00e7, B:54:0x010a, B:58:0x0118), top: B:77:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00a9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v8, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v12 */
    private static void procPKDetection(JSONObject jSONObject) {
        JSONObject jSONObject2;
        int i2;
        ?? jSONArray;
        ?? r26;
        String str;
        int i3;
        String string;
        ?? Split;
        ?? r2;
        ?? r8;
        ?? r0;
        ?? r3;
        String str2 = HttpHost.DEFAULT_SCHEME_NAME;
        String str3 = "ips";
        try {
            Log.a(TAG, "procPKDetection: ");
            JSONArray jSONArray2 = jSONObject.getJSONArray("destination");
            if (jSONArray2 == null) {
                return;
            }
            String string2 = jSONObject.has("taskId") ? jSONObject.getString("taskId") : null;
            if (jSONObject.has("src")) {
                jSONObject.getString("src");
            }
            boolean z = jSONObject.has("multiPort") ? jSONObject.getBoolean("multiPort") : false;
            int iOptInt = jSONObject.optInt("detectionInterval", 1000);
            int i4 = 0;
            ?? r1 = str2;
            while (i4 < jSONArray2.length()) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i4);
                if (yk7.o != null && jSONObject3.has("siteId")) {
                    String string3 = jSONObject3.getString("siteId");
                    if (!string3.equalsIgnoreCase("public") && !string3.equalsIgnoreCase(yk7.o)) {
                        Log.a(TAG, "executeDetect: ignore policy siteId " + string3 + ", local is " + yk7.o);
                    } else if (jSONObject3.has("pk")) {
                        jSONObject2 = jSONObject3.getJSONObject("pk");
                        if (new Random().nextInt(jSONObject2.has("num") ? jSONObject2.optInt("num", 10) : 10) == 0) {
                            i2 = 0;
                            r1 = r1;
                            jSONArray = jSONObject2.getJSONArray(str3);
                            while (i2 < jSONArray.length()) {
                                string = jSONArray.getString(i2);
                                Split = string.split("://");
                                str = str3;
                                if (Split.length < 2) {
                                    Log.b(TAG, "procPKDetection parse destination failed, target: " + string);
                                    r26 = r1;
                                    r1 = jSONArray;
                                    i3 = i2;
                                } else {
                                    r2 = Split[0];
                                    r8 = Split[1];
                                    if (r2.startsWith(r1)) {
                                        r3 = r1;
                                        r0 = string;
                                    } else {
                                        r0 = r8;
                                        r3 = r2;
                                    }
                                    String str4 = TAG;
                                    ?? sb = new StringBuilder();
                                    r26 = r1;
                                    sb.append("pk detection proto: ");
                                    sb.append(r3);
                                    sb.append(", host: ");
                                    sb.append(r0);
                                    Log.c(str4, sb.toString());
                                    r1 = jSONArray;
                                    i3 = i2;
                                    Policy.c(r3, r0, string2, 0, z, 10, 1000, 16, 2000, false, null, null, null);
                                    sleep(iOptInt);
                                }
                                i2 = i3 + 1;
                                jSONArray = r1;
                                str3 = str;
                                r1 = r26;
                            }
                        }
                    }
                } else if (jSONObject3.has("pk")) {
                    jSONObject2 = jSONObject3.getJSONObject("pk");
                    if (new Random().nextInt(jSONObject2.has("num") ? jSONObject2.optInt("num", 10) : 10) == 0 && jSONObject2.has(str3)) {
                        i2 = 0;
                        r1 = r1;
                        jSONArray = jSONObject2.getJSONArray(str3);
                        while (i2 < jSONArray.length()) {
                            try {
                                string = jSONArray.getString(i2);
                                Split = string.split("://");
                                try {
                                    str = str3;
                                    if (Split.length < 2) {
                                        try {
                                            Log.b(TAG, "procPKDetection parse destination failed, target: " + string);
                                            r26 = r1;
                                            r1 = jSONArray;
                                            i3 = i2;
                                        } catch (Throwable th) {
                                            th = th;
                                            r26 = r1;
                                            r1 = jSONArray;
                                            i3 = i2;
                                            Log.b(TAG, "procPKDetection 1: " + th.toString());
                                        }
                                    } else {
                                        r2 = Split[0];
                                        r8 = Split[1];
                                        if (r2.startsWith(r1)) {
                                            r3 = r1;
                                            r0 = string;
                                        } else {
                                            r0 = r8;
                                            r3 = r2;
                                        }
                                        String str5 = TAG;
                                        ?? sb2 = new StringBuilder();
                                        r26 = r1;
                                        try {
                                            sb2.append("pk detection proto: ");
                                            sb2.append(r3);
                                            sb2.append(", host: ");
                                            sb2.append(r0);
                                            Log.c(str5, sb2.toString());
                                            r1 = jSONArray;
                                            i3 = i2;
                                            try {
                                                Policy.c(r3, r0, string2, 0, z, 10, 1000, 16, 2000, false, null, null, null);
                                                sleep(iOptInt);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                Log.b(TAG, "procPKDetection 1: " + th.toString());
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r1 = jSONArray;
                                            i3 = i2;
                                            Log.b(TAG, "procPKDetection 1: " + th.toString());
                                            i2 = i3 + 1;
                                            jSONArray = r1;
                                            str3 = str;
                                            r1 = r26;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r26 = r1;
                                    str = str3;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r26 = r1;
                                str = str3;
                                r1 = jSONArray;
                                i3 = i2;
                            }
                            i2 = i3 + 1;
                            jSONArray = r1;
                            str3 = str;
                            r1 = r26;
                        }
                    }
                }
                i4++;
                str3 = str3;
                r1 = r1;
            }
        } catch (Throwable th6) {
            Log.b(TAG, "procPKDetection: " + th6.toString());
        }
    }

    private static void procPolicy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Log.a(TAG, "########### start proc policy");
        try {
            if (jSONObject.has("switch")) {
                String string = jSONObject.getString("switch");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("switch", string);
                procSwitchPolicy(jSONObject2);
            }
            JSONObject jSONObjectProcTcpDetectPolicy = procTcpDetectPolicy(jSONObject);
            if (!(jSONObjectProcTcpDetectPolicy.has("periodicity") ? jSONObjectProcTcpDetectPolicy.getBoolean("periodicity") : false)) {
                executePolicy(jSONObjectProcTcpDetectPolicy);
                return;
            }
            if (Policy.d() == null || !Policy.g) {
                if (mPolicy == null) {
                    storePolicy(jSONObjectProcTcpDetectPolicy);
                } else {
                    if (!jSONObjectProcTcpDetectPolicy.has("version") || jSONObjectProcTcpDetectPolicy.getInt("version") <= mPolicy.getInt("version")) {
                        return;
                    }
                    storePolicy(jSONObjectProcTcpDetectPolicy);
                }
            }
        } catch (Throwable th) {
            y02.s(new StringBuilder("procPolicy: "), th, TAG);
        }
    }

    private static void procSwitchPolicy(JSONObject jSONObject) {
        storeSwitchPolicy(jSONObject);
    }

    private static String procSynthesizeDetection(i55 i55Var, JSONObject jSONObject) {
        try {
            jSONObject.put("roomId", i55Var.f2992i);
            String str = i55Var.f2991h;
            if (str != null) {
                jSONObject.put("type", str);
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject.toString();
        }
    }

    private static JSONObject procTcpDetectPolicy(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("destination")) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("destination");
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    if (jSONObject2.has("ips")) {
                        JSONObject jSONObject3 = new JSONObject(jSONObject2.toString());
                        jSONObject3.remove("ips");
                        JSONArray jSONArray3 = jSONObject2.getJSONArray("ips");
                        JSONArray jSONArray4 = new JSONArray();
                        for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                            String string = jSONArray3.getString(i3);
                            if (string != null && string.contains(":")) {
                                jSONArray4.put(string);
                            }
                        }
                        if (jSONArray4.length() > 0) {
                            jSONObject3.put("ips", jSONArray4);
                            jSONArray2.put(jSONObject3);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    jSONObject.put("tcpdest", jSONArray2);
                    return jSONObject;
                }
            } catch (JSONException e) {
                Log.b(TAG, "procTcpDetectPolicy: " + e.getMessage());
            }
        }
        return jSONObject;
    }

    public static void refreshSecretKey(String str) {
        Policy.a();
        if (Crypto.a(str)) {
            Policy.f490i = 0L;
        }
    }

    public static void registerHttpCredentialCallback(xl4 xl4Var) {
        gHttpCredentialCallback = xl4Var;
    }

    public static void registerLogger(Object obj, xy5 xy5Var) {
        if (loadLib()) {
            mContext = obj;
            Log.a = xy5Var;
            startTask();
        }
    }

    private static void reportIntervalDetection() {
        for (JSONObject jSONObject : preReportProcIntervalDetection(intervalPing)) {
            try {
                jSONObject.put("roomId", intervalDetectionConfig.f2992i);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Log.d(intervalDetectionConfig.j, jSONObject.toString());
        }
        for (JSONObject jSONObject2 : preReportProcIntervalDetection(intervalTcpPing)) {
            try {
                jSONObject2.put("roomId", intervalDetectionConfig.f2992i);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            Log.d(intervalDetectionConfig.j, jSONObject2.toString());
        }
    }

    private static void requestCellular(j41 j41Var, ConnectivityManager.NetworkCallback networkCallback) {
        if (j41Var == null || networkCallback == null) {
            Log.b(TAG, "requestCellular: param null");
            return;
        }
        if (isNetReqOverflow()) {
            Log.g(TAG, "requestCellular: req overflow");
            return;
        }
        destroyCmdList();
        synchronized (mCmdList) {
            ki2 ki2Var = new ki2();
            ki2Var.a = j41Var;
            ki2Var.b = System.currentTimeMillis();
            mCmdList.add(ki2Var);
        }
        addCurrNetReqNum();
        Log.g(TAG, "requestCellular: start request");
        try {
            if (j41.b != null) {
                Settings.System.canWrite(yk7.s().getApplicationContext());
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12).addTransportType(0);
                j41Var.a = networkCallback;
                Objects.toString(networkCallback);
                j41.b.requestNetwork(builder.build(), networkCallback);
            }
        } catch (Throwable th) {
            android.util.Log.e("alinetworkdiagnosis", "requestMobileNetwork: " + th.toString());
        }
    }

    public static void resumedPersistentDetection() {
        Log.c(TAG, "resumedPersistentDetection");
        yk7.p = true;
    }

    public static void setBackgroundDetectionDisabled(boolean z) {
        appBackgroundDetectionDisabled = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setCellularNetId(long j) {
        Log.a(TAG, "######setCellularNetId: " + j);
        mCellularNetId = j;
    }

    public static void setPolicyDomain(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            return;
        }
        Policy.l = str;
    }

    public static void setUserTags(String[] strArr) {
        if (strArr == null) {
            return;
        }
        Policy.a = strArr;
        Policy.k = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sleep(int i2) {
        try {
            Thread.sleep(i2);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    private static void startDetect(mi2 mi2Var, Object obj, String str) {
        String string;
        long networkHandle;
        long networkHandle2;
        boolean z;
        if (Policy.appValid() == 0) {
            Log.a(TAG, "startDetect app not valid");
            directCallback((bh2) obj, -90002, "not authorization");
            return;
        }
        if (str != null) {
            try {
                string = str.isEmpty() ? UUID.randomUUID().toString() : str;
            } catch (Throwable th) {
                y02.s(new StringBuilder("startDetect exception: "), th, TAG);
                return;
            }
        }
        li2 li2Var = new li2();
        j41 j41Var = new j41(yk7.s().getApplicationContext());
        l41 l41VarG = j41.g();
        Channel$ConnectionType channel$ConnectionTypeA = l55.A(l41VarG.a, l41VarG.c, l41VarG.b);
        String strX = l55.X(channel$ConnectionTypeA);
        String str2 = TAG;
        StringBuilder sb = new StringBuilder("current network ");
        sb.append(strX);
        sb.append(", netId: ");
        ConnectivityManager connectivityManager = j41.b;
        if (connectivityManager != null) {
            try {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                networkHandle = !j41.j(activeNetwork) ? -1L : activeNetwork.getNetworkHandle();
            } catch (Throwable unused) {
            }
        }
        sb.append(networkHandle);
        Log.a(str2, sb.toString());
        bh2 bh2Var = (bh2) obj;
        if (!bh2Var.j || isCellularNetwork(channel$ConnectionTypeA)) {
            String str3 = string;
            Log.c(str2, "multiplePortsDetect not on");
            ConnectivityManager connectivityManager2 = j41.b;
            if (connectivityManager2 != null) {
                try {
                    Network activeNetwork2 = connectivityManager2.getActiveNetwork();
                    networkHandle2 = !j41.j(activeNetwork2) ? -1L : activeNetwork2.getNetworkHandle();
                } catch (Throwable unused2) {
                }
            }
            if (networkHandle2 == -1) {
                directCallback((bh2) obj, -9004, "current network NONE");
                return;
            }
            Network activeNetwork3 = j41.b.getActiveNetwork();
            JSONObject jSONObjectF = j41.f(activeNetwork3);
            fixPrefer(bh2Var, j41Var, activeNetwork3);
            OverLayDetect(mi2Var, str3, l55.X(channel$ConnectionTypeA), null, -1L, jSONObjectF, obj, li2Var);
            return;
        }
        new j41(yk7.s().getApplicationContext());
        ConnectivityManager connectivityManager3 = j41.b;
        int i2 = 0;
        Network[] allNetworks = connectivityManager3 == null ? new Network[0] : connectivityManager3.getAllNetworks();
        if (allNetworks.length == 0) {
            directCallback((bh2) obj, -9004, "NONE valid Network");
            return;
        }
        int length = allNetworks.length;
        boolean z2 = false;
        int i3 = 0;
        while (i2 < length) {
            Network network = allNetworks[i2];
            l41 l41VarH = j41.h(network);
            int i4 = l41VarH.c;
            int i5 = l41VarH.a;
            boolean z3 = l41VarH.b;
            Channel$ConnectionType channel$ConnectionTypeA2 = l55.A(i5, i4, z3);
            int i6 = i2;
            String str4 = string;
            long networkHandle3 = network.getNetworkHandle();
            String str5 = TAG;
            Network[] networkArr = allNetworks;
            StringBuilder sb2 = new StringBuilder();
            int i7 = length;
            sb2.append("detect ");
            sb2.append(l55.X(channel$ConnectionTypeA2));
            sb2.append(" isConnected: ");
            sb2.append(z3);
            sb2.append(" type: ");
            sb2.append(i5);
            sb2.append(", subType: ");
            sb2.append(i4);
            sb2.append(", netId: ");
            sb2.append(networkHandle3);
            Log.a(str5, sb2.toString());
            if (j41.j(network)) {
                if (channel$ConnectionTypeA2 == Channel$ConnectionType.CONNECTION_WIFI) {
                    z = z2;
                    networkHandle3 = -1;
                } else {
                    if (channel$ConnectionTypeA2 != Channel$ConnectionType.CONNECTION_VPN && channel$ConnectionTypeA2 != Channel$ConnectionType.CONNECTION_ETHERNET) {
                        if (channel$ConnectionTypeA2 == Channel$ConnectionType.CONNECTION_2G || channel$ConnectionTypeA2 == Channel$ConnectionType.CONNECTION_3G || channel$ConnectionTypeA2 == Channel$ConnectionType.CONNECTION_4G || channel$ConnectionTypeA2 == Channel$ConnectionType.CONNECTION_5G || channel$ConnectionTypeA2 == Channel$ConnectionType.CONNECTION_UNKNOWN_CELLULAR) {
                            z2 = true;
                        }
                        i2 = i6 + 1;
                        allNetworks = networkArr;
                        length = i7;
                    }
                    z = z2;
                }
                if (z3) {
                    String strX2 = l55.X(channel$ConnectionTypeA2);
                    JSONObject jSONObjectF2 = j41.f(network);
                    fixPrefer((bh2) obj, j41Var, network);
                    string = str4;
                    OverLayDetect(mi2Var, string, strX2, networkHandle3 == -1 ? null : network.getSocketFactory(), networkHandle3, jSONObjectF2, obj, li2Var);
                    i3++;
                } else {
                    Log.g(str5, "startDetect connection type " + channel$ConnectionTypeA2 + " is not active");
                    string = str4;
                }
                z2 = z;
                i2 = i6 + 1;
                allNetworks = networkArr;
                length = i7;
            } else {
                Log.a(str5, "not has internet capability");
            }
            string = str4;
            i2 = i6 + 1;
            allNetworks = networkArr;
            length = i7;
        }
        if (i3 == 0) {
            Log.g(TAG, "all network are invalid");
            directCallback((bh2) obj, -9004, "all network are invalid");
        }
        if (z2) {
            return;
        }
        Network networkWaitCellularActive = waitCellularActive();
        if (networkWaitCellularActive == null) {
            Log.c(TAG, "startDetect requestCellular");
            requestCellular(j41Var, new ji2(j41Var, obj, mi2Var, string, li2Var));
            return;
        }
        long networkHandle4 = networkWaitCellularActive.getNetworkHandle();
        l41 l41VarH2 = j41.h(networkWaitCellularActive);
        String strX3 = l55.X(l55.A(l41VarH2.a, l41VarH2.c, l41VarH2.b));
        JSONObject jSONObjectF3 = j41.f(networkWaitCellularActive);
        fixPrefer((bh2) obj, j41Var, networkWaitCellularActive);
        OverLayDetect(mi2Var, string, strX3, networkWaitCellularActive.getSocketFactory(), networkHandle4, jSONObjectF3, obj, li2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startDns(String str, String str2, long j, String str3, String str4, String str5, String str6, int i2);

    @SuppressLint({"NewApi"})
    public static void startDns(bh2 bh2Var) {
        configQueue.add(bh2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void startDnsInner(nx2 nx2Var) {
        String str;
        if (loadLib()) {
            if (!isPrivacyAuthorized() && ((str = nx2Var.m) == null || str.equalsIgnoreCase(""))) {
                directCallback(nx2Var, -90005, "must offer nameServer when privacy was not authorized");
            } else {
                nx2Var.b = fixDomain(nx2Var.b);
                startDetect(new q57(8), nx2Var, nx2Var.a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startHttp(SocketFactory socketFactory, ul4 ul4Var) {
        SSLContext sSLContext;
        X509TrustManager x509TrustManager;
        SSLSocketFactory socketFactory2;
        xl4 xl4Var;
        wl4 wl4VarLambda$registerHttpCredentialCallback$1;
        try {
            String str = ul4Var.m;
            String str2 = ul4Var.n;
            int i2 = ul4Var.q;
            String str3 = ul4Var.a;
            if (str3 == null || str3.isEmpty()) {
                ul4Var.a = UUID.randomUUID().toString();
            }
            am4 am4Var = new am4(ul4Var);
            wl4 wl4Var = ul4Var.p;
            if (wl4Var != null) {
                x509TrustManager = wl4Var.b;
                sSLContext = wl4Var.a;
            } else {
                sSLContext = null;
                x509TrustManager = null;
            }
            if (sSLContext == null && (xl4Var = gHttpCredentialCallback) != null && (wl4VarLambda$registerHttpCredentialCallback$1 = NetworkDiagnosisFeature.lambda$registerHttpCredentialCallback$1((INetworkDiagnosis.HttpCredentialCallback) ((kw3) xl4Var).b, ul4Var.m, ul4Var.f349h)) != null) {
                sSLContext = wl4VarLambda$registerHttpCredentialCallback$1.a;
                x509TrustManager = wl4VarLambda$registerHttpCredentialCallback$1.b;
            }
            if (x509TrustManager == null && sSLContext == null) {
                socketFactory2 = null;
            } else {
                if (x509TrustManager == null) {
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory.init((KeyStore) null);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    if (trustManagers.length == 1) {
                        TrustManager trustManager = trustManagers[0];
                        if (trustManager instanceof X509TrustManager) {
                            x509TrustManager = (X509TrustManager) trustManager;
                        } else {
                            Log.b(TAG, "Unexpected default trust managers:" + Arrays.toString(trustManagers));
                        }
                    } else {
                        Log.b(TAG, "Unexpected default trust managers:" + Arrays.toString(trustManagers));
                    }
                }
                if (sSLContext == null) {
                    sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                }
                socketFactory2 = sSLContext.getSocketFactory();
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 5, 60L, timeUnit, new SynchronousQueue());
            mw2 mw2Var = new mw2();
            mw2Var.c = threadPoolExecutor;
            mw2Var.e(1);
            id7 id7VarB = new jd7().b();
            id7VarB.a = mw2Var;
            jd7 jd7Var = new jd7(id7VarB);
            mOkhttpClient = jd7Var;
            id7 id7VarB2 = jd7Var.b();
            id7VarB2.e = Util.asFactory(am4Var);
            long j = i2;
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            id7VarB2.a(j, timeUnit2);
            id7VarB2.d(j, timeUnit2);
            id7VarB2.f(j, timeUnit2);
            id7VarB2.f = false;
            id7VarB2.b = new en1(0, timeUnit);
            if (socketFactory != null) {
                if (socketFactory instanceof SSLSocketFactory) {
                    throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
                }
                if (!socketFactory.equals(id7VarB2.p)) {
                    id7VarB2.C = null;
                }
                id7VarB2.p = socketFactory;
            }
            if (socketFactory2 != null && x509TrustManager != null) {
                id7VarB2.e(socketFactory2, x509TrustManager);
            }
            if (str2 != null && !str2.equalsIgnoreCase("")) {
                dh4 dh4Var = new dh4(1);
                dh4Var.b = str2;
                if (dh4Var != id7VarB2.l) {
                    id7VarB2.C = null;
                }
                id7VarB2.l = dh4Var;
            }
            jd7 jd7Var2 = new jd7(id7VarB2);
            mu8 mu8Var = new mu8();
            mu8Var.h(str);
            HashMap map = ul4Var.t;
            if (map != null && !map.isEmpty()) {
                ArrayList arrayList = new ArrayList(20);
                for (String str4 : ul4Var.t.keySet()) {
                    Object obj = ul4Var.t.get(str4);
                    Objects.requireNonNull(obj);
                    String str5 = (String) obj;
                    str4.getClass();
                    abc.p(str4);
                    abc.s(str5, str4);
                    arrayList.add(str4);
                    arrayList.add(StringsKt.x0(str5).toString());
                }
                mu8Var.c = new zh4((String[]) arrayList.toArray(new String[0])).i();
            }
            new RealCall(jd7Var2, mu8Var.b(), false).enqueue(new cf(ul4Var, 4));
        } catch (Throwable th) {
            Log.b(TAG, "startHttpPing: " + th.getMessage() + "\n" + th.toString());
        }
    }

    @SuppressLint({"NewApi"})
    public static void startHttpPing(bh2 bh2Var) {
        configQueue.add(bh2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startHttpPingInner(ul4 ul4Var) {
        if (loadLib()) {
            startDetect(new ol4(8), ul4Var, ul4Var.a);
        }
    }

    public static synchronized boolean startIntervalDetection(i55 i55Var) {
        int i2 = 0;
        if (i55Var == null) {
            Log.g(TAG, "startIntervalDetection config is null");
            return false;
        }
        if (!intervalDetectionFinished) {
            Log.g(TAG, "startIntervalDetection last detection not finished");
            return false;
        }
        intervalDetectionConfig = i55Var;
        i55Var.g = UUID.randomUUID().toString();
        String str = TAG;
        Log.c(str, "startIntervalDetection with taskId: " + intervalDetectionConfig.g + ", ping address:" + i55Var.a + ", and tcpping address:" + i55Var.c + ":" + i55Var.d + ", roomId: " + i55Var.f2992i);
        synchronized (intervalDetectionLock) {
            intervalDetectionFinished = false;
            intervalPing = genIntervalPing(i55Var);
            intervalTcpPing = genIntervalTcpPing(i55Var);
            intervalDetectionMap = new HashMap();
        }
        synthesizedDetection(intervalDetectionConfig);
        if (i55Var.f <= 0) {
            Log.c(str, "startIntervalDetection do not start interval detection");
            return true;
        }
        new Thread(new gi2(i55Var, i2)).start();
        return true;
    }

    private static native void startLongConnectionTask();

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startMtr(String str, String str2, int i2, long j, String str3, String str4, int i3, int i4, int i5, int i6, int i7);

    @SuppressLint({"NewApi"})
    public static void startMtr(bh2 bh2Var) {
        configQueue.add(bh2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void startMtrInner(qp6 qp6Var) {
        Log.a(TAG, "startMtr with context:" + qp6Var.f349h);
        if (loadLib()) {
            qp6Var.b = fixDomain(qp6Var.b);
            startDetect(new nl4(8), qp6Var, qp6Var.a);
        }
    }

    public static zo7 startPersistentDetection() {
        return new zo7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startPing(String str, String str2, long j, String str3, String str4, int i2, int i3, int i4, int i5, int i6);

    @SuppressLint({"NewApi"})
    public static void startPing(bh2 bh2Var) {
        configQueue.add(bh2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void startPingInner(dq7 dq7Var) {
        if (loadLib()) {
            dq7Var.b = fixDomain(dq7Var.b);
            startDetect(new ll4(8), dq7Var, dq7Var.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startPingOnce(int i2, String str, String str2, int i3, int i4) {
        if (str2 == null || str2.equalsIgnoreCase("")) {
            return;
        }
        String string = UUID.randomUUID().toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
            jSONObject.put("count", i2);
            jSONObject.put(TJAdUnitConstants.String.SIZE, i3);
            synchronized (intervalDetectionLock) {
                try {
                    intervalDetectionMap.put(string, jSONObject);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        startPing(new dq7(string, str2, i3, 1, i4, null, str));
    }

    @SuppressLint({"NewApi"})
    public static void startQuicDetect(bh2 bh2Var) {
        configQueue.add(bh2Var);
    }

    @SuppressLint({"NewApi"})
    public static void startQuicDetectInner(fe8 fe8Var) {
        String[] strArr = {MBridgeConstans.ENDCARD_URL_TYPE_PL, "1", "2", ExtrasKt.KISS_TYPE_COMIC_STR, "4", "5", "6", "7", "8", "9", "a", "b", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f"};
        String string = "08";
        String string2 = "08";
        for (int i2 = 0; i2 < 14; i2++) {
            int iNextInt = new Random().nextInt(16);
            StringBuilder sbN = js1.n(string2);
            sbN.append(strArr[iNextInt]);
            string2 = sbN.toString();
        }
        String strConcat = string2.concat("00");
        for (int i3 = 0; i3 < 14; i3++) {
            int iNextInt2 = new Random().nextInt(16);
            StringBuilder sbN2 = js1.n(string);
            sbN2.append(strArr[iNextInt2]);
            string = sbN2.toString();
        }
        String strJ = do3.j("cdfa0fa0fa", strConcat, string.concat("00"), "090079292ba16441fc04449dea258f047e9b62c40a13e4f3c107f92b205ad3ce5265e3d239b438cec63981bc7f6e684b18be9be9a2890682c81b769c6d6865d4ea8e174ac2394ac511a59f82a4cc6144a8dc67b833b416b05b110769e4777522eb26f9c38f34c564e2b319a547edf7a88f3073d89c61a7041b22cc6b55e66b8fc93d9d72e7bb1603b41ba93e840797751bd5898c14fb101cd65514a31d860504f90ddb983f995e33b80453637002e640ca1de59fdcf794764afbf21937ad355d5784559b9303e67ea0ae5d7f9569a17cfb068b80e58bcfdcfddd0ed569876165d1d83684b81475742802c36d608acc8d440588607027ecd81af71712d8b92a1e2129b6d979d1f5ec256fff475ae3e6ba2de1589e43e9e301652939ce58494e88b9f23dd2ae419a5d5d9a5ea96bc1c0d5f1240ec7275eeb11c04555436bb2dccedf729a849f0caea3e0092c52e9110bc18f4ec6ef7dce7c5eb60ec3801b181f36ed088dcf8392136e9fec551b53eec6c9a3890671333faffd643e419bb7cbec66cf75f1ffa7f6c924f8d055f714583df5613281606cd7ec964ea61c2dc4cddc10144b69138f282bed2aa2242f1a729d20581495d6c725570931a3fbf12bb1426a5f57486cb8f6b5803214032687715b970faf5e43ceff9ab9c33025f2cb31a8d5da288b88659edb8bf337c1b19b7a9014fea687d98c528b590399e7e65c47171d1eabc5815abf3de8d12fd53942c216c2f3d54f9a44b5bd14c927c4d2d99290f72eaf517697ccffb3e7248673a49eb7fa5e16a4c80cbf42503aa61c345b0b0ae0217b3d9a4f0adad8af0a3599c1f109b149d543225e1580d0d7ac1440f12ca1fbe569fac75a5a8546b5fd55f0af4ad6a15123665fa9923cfbd6d1aad5935950f26d6e2573c1ee01307d16e502573a0498c9c0b8ddc1543c4dd7ae387cc364ad8eed604979479a6a8e34492e3f34b496d26b98000456eea0438b012889e0673e5c30cd31ad3ebc6f307b9b79d0c7dc59846bff0baaa8f1aa2525cf80c42987163740b0207684c961e1b73a330c6ee6c529f9b36e81213e2e25dcfd29316dc5a2943a6dd7bd48a991070ce0c4d2c505bae6a480ccd7c9827228698f5c167875b935dfc65413797fbade34a296ea1633ab7121520eff3f47de34ec8bd0731567a467ad278b70aae835f230d252310dc9cec3adadf4abdda2515b0568f77174a31a07e71348a90ad0d3ac94ddbcbc54e073d710aa4e671fffece1ba126c686642060b759606683b49e464fa611e6ea6a4a167d8f6334aa2a27ad26632da9ffae891feb5c192953c693569efe09c780957502fffc000824659b393ccf717391f3b6adac2587c61ff0a89c4fa5318604b42620fb4f08c042158729917ad1f11966c4ec0f6f85e706cf40c67a0110e1a1fe4f5a58444b43131759b6887c5df0d088378bb1e0676f920a44a78382c7761f318cc69c47421c232db4877b759943a16ff06301258fed67ac4c9ac798d2e5067fed19812094dbdd3a74bdb3bcd97aee4c0598cb5d4fe1cf70c6be50554ac4cbe1ec2016eeaee8327888a66d71bbf2e289b03be02e70271f2d275c8062af4488a054dcaf1066b51d88d3790364046ee447680a2710807d2a7a8734bfba83b144db99d9364e62752532339fe3f6ed60c9ee7c3e4773e6d462edf0bae58");
        fe8Var.o = "quic";
        fe8Var.n = strJ;
        startUdpDetect(fe8Var);
    }

    private static synchronized void startTask() {
        if (mInited) {
            return;
        }
        startLongConnectionTask();
        new Thread(new ii2(0)).start();
        new Thread(new ii2(1)).start();
        String str = TAG;
        Log.a(str, "start netspeed task");
        new Thread(new ii2(2)).start();
        Log.a(str, "start netspeed release network task");
        new Thread(new ii2(3)).start();
        mInited = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startTcpPing(String str, String str2, long j, String str3, String str4, int i2, String str5, int i3, int i4, int i5, int i6);

    @SuppressLint({"NewApi"})
    public static void startTcpPing(bh2 bh2Var) {
        configQueue.offer(bh2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void startTcpPingInner(k8a k8aVar) {
        if (loadLib()) {
            k8aVar.b = fixDomain(k8aVar.b);
            startDetect(new ql4(8), k8aVar, k8aVar.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startTcpPingOnce(int i2, String str, String str2, int i3, String str3, int i4) {
        if (str2 == null || str2.equalsIgnoreCase("")) {
            return;
        }
        String string = UUID.randomUUID().toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
            jSONObject.put("count", i2);
            synchronized (intervalDetectionLock) {
                try {
                    Map<String, JSONObject> map = intervalDetectionMap;
                    if (map != null) {
                        map.put(string, jSONObject);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        k8a k8aVar = new k8a(string, str2, i3, 1, i4, null, str);
        k8aVar.n = str3;
        startTcpPing(k8aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startUdpDetect(String str, String str2, long j, String str3, String str4, int i2, String str5, int i3, int i4, int i5, int i6, int i7, int i8);

    @SuppressLint({"NewApi"})
    public static void startUdpDetect(bh2 bh2Var) {
        configQueue.add(bh2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void startUdpDetectInner(aqa aqaVar) {
        if (loadLib()) {
            aqaVar.b = fixDomain(aqaVar.b);
            startDetect(new p57(8), aqaVar, aqaVar.a);
        }
    }

    public static synchronized void stopIntervalDetection(String str, boolean z) {
        if (intervalDetectionFinished) {
            Log.g(TAG, "stopIntervalDetection already has finished");
            return;
        }
        Log.c(TAG, "stopIntervalDetection roomId " + str);
        intervalDetectionFinished = true;
        reportIntervalDetection();
        synchronized (intervalDetectionLock) {
            intervalDetectionMap = null;
            intervalPing = null;
            intervalTcpPing = null;
        }
        if (z) {
            synthesizedDetection(intervalDetectionConfig);
        }
    }

    private static void storePolicy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        yk7.h0(yk7.w().concat("/.policy"), jSONObject);
        mPolicy = jSONObject;
    }

    private static void storeSwitchPolicy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        yk7.h0(yk7.w().concat("/.switch"), jSONObject);
        mSwitchPolicy = jSONObject;
    }

    public static void suspendPersistentDetection() {
        Log.c(TAG, "suspendPersistentDetection");
        yk7.p = false;
    }

    private static void synthesizedDetection(i55 i55Var) {
        new Thread(new gi2(i55Var, 1)).start();
    }

    public static void triggerDetection(String str, String str2, String str3, int i2, Object obj) {
        String str4 = TAG;
        StringBuilder sbO = dv9.o("triggerDetection roomId: ", str, ", ping addr: ", str2, ", tcp addr: ");
        sbO.append(str3);
        sbO.append(":");
        sbO.append(i2);
        Log.c(str4, sbO.toString());
        i55 i55Var = new i55();
        if (str3 != null) {
            try {
                if (str3.contains("[")) {
                    String[] strArrSplit = str3.split("\\[|\\]");
                    str3 = strArrSplit[1];
                    if (strArrSplit.length == 3) {
                        String str5 = strArrSplit[2];
                        if (str5.startsWith(":")) {
                            i2 = Integer.parseInt(str5.substring(1));
                        }
                    }
                } else if (str3.contains(":")) {
                    String[] strArrSplit2 = str3.split(":");
                    if (strArrSplit2.length == 2) {
                        str3 = strArrSplit2[0];
                        i2 = Integer.parseInt(strArrSplit2[1]);
                    }
                }
            } catch (Throwable th) {
                y02.s(new StringBuilder(""), th, "IntervalDetectionConfig");
            }
        }
        i55Var.f = -1;
        i55Var.f2992i = str;
        i55Var.a = str2;
        i55Var.b = -1;
        i55Var.e = -5;
        i55Var.c = str3;
        i55Var.d = i2;
        i55Var.j = obj;
        i55Var.f2991h = "trigger";
        synthesizedDetection(i55Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateCmdList(j41 j41Var, long j) {
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (mCmdList) {
                try {
                    for (ki2 ki2Var : mCmdList) {
                        if (ki2Var.a != j41Var) {
                            arrayList.add(ki2Var);
                        }
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ki2 ki2Var2 = (ki2) obj;
                        ki2Var2.a.k();
                        mCmdList.remove(ki2Var2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            Log.b(TAG, "updateCmdList: " + th2.toString());
        }
    }

    public static void updateExtension(Map<String, String> map) {
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                map.get(it.next());
            }
            yk7.f0(map);
        }
    }

    public static void updateIntervalDetectionConfig(i55 i55Var) {
        if (i55Var != null) {
            String str = i55Var.f2992i;
            String str2 = i55Var.a;
            if (str2 != null) {
                Log.c(TAG, "updateIntervalDetectionConfig roomId: " + str + ", ping addr: " + str2 + ", tcp addr: " + i55Var.c + ":" + i55Var.d);
                i55 i55Var2 = intervalDetectionConfig;
                if (i55Var2 == null || !i55Var2.a.equalsIgnoreCase(str2)) {
                    stopIntervalDetection(str, false);
                    startIntervalDetection(i55Var);
                    return;
                }
                return;
            }
        }
        Log.g(TAG, "updateIntervalDetectionConfig config is null");
    }

    private static Network waitCellularActive() {
        int i2;
        j41 j41Var;
        synchronized (mCmdList) {
            try {
                j41Var = mCmdList.size() > 0 ? mCmdList.get(0).a : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (j41Var != null) {
            sleep(500);
            new j41(yk7.s().getApplicationContext());
            ConnectivityManager connectivityManager = j41.b;
            for (Network network : connectivityManager == null ? new Network[0] : connectivityManager.getAllNetworks()) {
                l41 l41VarH = j41.h(network);
                Channel$ConnectionType channel$ConnectionTypeA = l55.A(l41VarH.a, l41VarH.c, l41VarH.b);
                network.getNetworkHandle();
                if (!j41.j(network)) {
                    Log.a(TAG, "not has internet capability");
                } else if ((channel$ConnectionTypeA == Channel$ConnectionType.CONNECTION_2G || channel$ConnectionTypeA == Channel$ConnectionType.CONNECTION_3G || channel$ConnectionTypeA == Channel$ConnectionType.CONNECTION_4G || channel$ConnectionTypeA == Channel$ConnectionType.CONNECTION_5G) && l41VarH.b) {
                    return network;
                }
            }
        }
        return null;
    }

    public static void registerConfigCallback(qm1 qm1Var) {
    }

    public static void registerPolicyDetectCallback(n28 n28Var) {
    }

    public static synchronized void stopIntervalDetection(String str) {
        stopIntervalDetection(str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void fixPrefer(bh2 bh2Var, j41 j41Var, Network network) {
    }

    private static void init(String str) {
        if (loadLib()) {
            Crypto.a(str);
        }
    }

    public static void init(String str, String str2, String str3, Map<String, String> map) {
        gPrivacyAuthorized = true;
        if (str2 != null && !str2.equalsIgnoreCase("")) {
            yk7.f4640h = str2;
        }
        init(str);
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                map.get(it.next());
            }
            yk7.f0(map);
        }
        init(yk7.k, str2, str3);
    }

    private static void init(Application application, String str, String str2, String str3) {
        if (application != null) {
            yk7.f4641i = application;
        }
        init(str, str2, str3);
    }
}

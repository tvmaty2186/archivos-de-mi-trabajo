package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.g1;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.a2c;
import defpackage.fa0;
import defpackage.ge7;
import defpackage.gz6;
import defpackage.j2b;
import defpackage.kc1;
import defpackage.qi7;
import defpackage.st1;
import defpackage.zda;
import defpackage.zg0;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static void A(HashMap map, zda zdaVar) {
        for (Map.Entry entry : map.entrySet()) {
            String str = q0.j;
            if (m(((m0) entry.getValue()).b())) {
                zdaVar.h((String) entry.getKey(), ((m0) entry.getValue()).b(), ((m0) entry.getValue()).a());
            }
        }
    }

    public static void B(s0 s0Var, HttpURLConnection httpURLConnection) throws Throwable {
        boolean z;
        int i2;
        Throwable th;
        s0Var.getClass();
        com.facebook.internal.t0 t0Var = new com.facebook.internal.t0(LoggingBehavior.REQUESTS);
        ArrayList arrayList = s0Var.c;
        int size = arrayList.size();
        Iterator<E> it = s0Var.iterator();
        loop0: while (true) {
            z = true;
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            q0 q0Var = (q0) it.next();
            Iterator<String> it2 = q0Var.d.keySet().iterator();
            while (it2.hasNext()) {
                if (m(q0Var.d.get(it2.next()))) {
                    z = false;
                    break loop0;
                }
            }
        }
        FilterOutputStream gZIPOutputStream = null;
        HttpMethod httpMethod = size == 1 ? ((q0) arrayList.get(0)).f928h : null;
        if (httpMethod == null) {
            httpMethod = HttpMethod.POST;
        }
        httpURLConnection.setRequestMethod(httpMethod.name());
        if (z) {
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
        } else {
            httpURLConnection.setRequestProperty("Content-Type", String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{q0.j}, 1)));
        }
        URL url = httpURLConnection.getURL();
        t0Var.a();
        s0Var.b.getClass();
        t0Var.a();
        url.getClass();
        t0Var.a();
        httpURLConnection.getRequestMethod().getClass();
        t0Var.a();
        httpURLConnection.getRequestProperty("User-Agent").getClass();
        t0Var.a();
        httpURLConnection.getRequestProperty("Content-Type").getClass();
        t0Var.a();
        httpURLConnection.setConnectTimeout(0);
        httpURLConnection.setReadTimeout(0);
        HttpMethod httpMethod2 = HttpMethod.POST;
        String str = t0Var.b;
        LoggingBehavior loggingBehavior = t0Var.a;
        if (httpMethod != httpMethod2) {
            q(loggingBehavior, str, t0Var.c.toString());
            t0Var.c = new StringBuilder();
            return;
        }
        httpURLConnection.setDoOutput(true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            if (z) {
                try {
                    gZIPOutputStream = new GZIPOutputStream(bufferedOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = bufferedOutputStream;
                    if (gZIPOutputStream == null) {
                        throw th;
                    }
                    gZIPOutputStream.close();
                    throw th;
                }
            } else {
                gZIPOutputStream = bufferedOutputStream;
            }
            ArrayList arrayList2 = s0Var.d;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj = arrayList2.get(i2);
                i2++;
            }
            Iterator<E> it3 = s0Var.iterator();
            while (it3.hasNext()) {
                n0 n0Var = ((q0) it3.next()).g;
            }
            x(s0Var, t0Var, size, url, gZIPOutputStream, z);
            gZIPOutputStream.close();
            q(loggingBehavior, str, t0Var.c.toString());
            t0Var.c = new StringBuilder();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static HttpURLConnection C(s0 s0Var) throws Throwable {
        s0Var.getClass();
        ArrayList arrayList = s0Var.c;
        Iterator<E> it = s0Var.iterator();
        while (it.hasNext()) {
            q0 q0Var = (q0) it.next();
            if (HttpMethod.GET == q0Var.f928h && g1.y(q0Var.d.getString("fields"))) {
                g gVar = com.facebook.internal.t0.d;
                LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                StringBuilder sb = new StringBuilder("GET requests for /");
                String str = q0Var.b;
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                sb.append(" should contain an explicit \"fields\" parameter.");
                q(loggingBehavior, "Request", sb.toString());
            }
        }
        try {
            URL url = arrayList.size() == 1 ? new URL(((q0) arrayList.get(0)).g()) : new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{j0.f()}, 1)));
            HttpURLConnection httpURLConnectionD = null;
            try {
                httpURLConnectionD = d(url);
                B(s0Var, httpURLConnectionD);
                return httpURLConnectionD;
            } catch (IOException e) {
                g1.k(httpURLConnectionD);
                throw new FacebookException("could not construct request body", e);
            } catch (JSONException e2) {
                g1.k(httpURLConnectionD);
                throw new FacebookException("could not construct request body", e2);
            }
        } catch (MalformedURLException e3) {
            throw new FacebookException("could not construct URL for request", e3);
        }
    }

    public static final void a(AppEvent appEvent, AccessTokenAppIdPair accessTokenAppIdPair) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = com.facebook.appevents.k.c;
        h hVar = com.facebook.appevents.h.a;
        if (!st1.a.contains(com.facebook.appevents.h.class)) {
            try {
                accessTokenAppIdPair.getClass();
                com.facebook.appevents.h.b.execute(new a2c(4, accessTokenAppIdPair, appEvent));
            } catch (Throwable th) {
                st1.a(com.facebook.appevents.h.class, th);
            }
        }
        if (com.facebook.internal.w.b(FeatureManager$Feature.OnDevicePostInstallEventProcessing) && ge7.a()) {
            ge7.b(accessTokenAppIdPair.getApplicationId(), appEvent);
        }
        if (com.facebook.internal.w.b(FeatureManager$Feature.GPSARATriggers)) {
            com.facebook.appevents.gps.ara.a.a.d(accessTokenAppIdPair.getApplicationId(), appEvent);
        }
        if (com.facebook.internal.w.b(FeatureManager$Feature.GPSPACAProcessing)) {
            qi7.a.b(accessTokenAppIdPair.getApplicationId(), appEvent);
        }
        if (appEvent.getIsImplicit()) {
            return;
        }
        boolean z = false;
        if (!st1.a.contains(com.facebook.appevents.k.class)) {
            try {
                z = com.facebook.appevents.k.g;
            } catch (Throwable th2) {
                st1.a(com.facebook.appevents.k.class, th2);
            }
        }
        if (z) {
            return;
        }
        if (!Intrinsics.b(appEvent.getName(), "fb_mobile_activate_app")) {
            g gVar = com.facebook.internal.t0.d;
            o(LoggingBehavior.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
        } else {
            if (st1.a.contains(com.facebook.appevents.k.class)) {
                return;
            }
            try {
                com.facebook.appevents.k.g = true;
            } catch (Throwable th3) {
                st1.a(com.facebook.appevents.k.class, th3);
            }
        }
    }

    public static final String b(Object obj) {
        String str = q0.j;
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (!(obj instanceof Date)) {
            zg0.p("Unsupported parameter type.");
            return null;
        }
        String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
        str2.getClass();
        return str2;
    }

    public static Pair c(Bundle bundle, com.facebook.appevents.p pVar, boolean z) {
        boolean zG = fa0.g();
        String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        String str2 = zG ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
        Map map = com.facebook.appevents.p.b;
        OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
        Pair pairQ = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.q(operationalDataEnum, "is_implicit_purchase_logging_enabled", str2, bundle, pVar);
        Object objR = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.r(operationalDataEnum, "fb_iap_product_id", bundle, pVar);
        String str3 = objR instanceof String ? (String) objR : null;
        if (!z) {
            if ((bundle != null ? bundle.getString("fb_content_id") : null) == null && str3 != null) {
                Pair pairQ2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.q(operationalDataEnum, "fb_content_id", str3, bundle, pVar);
                pairQ = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.q(operationalDataEnum, "android_dynamic_ads_content_id", "client_manual", (Bundle) pairQ2.getFirst(), (com.facebook.appevents.p) pairQ2.getSecond());
            }
        }
        Bundle bundle2 = (Bundle) pairQ.getFirst();
        com.facebook.appevents.p pVar2 = (com.facebook.appevents.p) pairQ.getSecond();
        if (y0.c()) {
            str = "1";
        }
        Pair pairQ3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.q(operationalDataEnum, "is_autolog_app_events_enabled", str, bundle2, pVar2);
        return new Pair((Bundle) pairQ3.getFirst(), (com.facebook.appevents.p) pairQ3.getSecond());
    }

    public static HttpURLConnection d(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        uRLConnectionOpenConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        if (q0.l == null) {
            q0.l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.0.3"}, 2));
        }
        httpURLConnection.setRequestProperty("User-Agent", q0.l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static ArrayList e(s0 s0Var) throws Throwable {
        Exception exc;
        HttpURLConnection httpURLConnectionC;
        ArrayList arrayListF;
        s0Var.getClass();
        com.facebook.appevents.g.m(s0Var);
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionC = C(s0Var);
            exc = null;
        } catch (Exception e) {
            exc = e;
            httpURLConnectionC = null;
        } catch (Throwable th) {
            th = th;
            g1.k(httpURLConnection);
            throw th;
        }
        try {
            if (httpURLConnectionC != null) {
                arrayListF = f(s0Var, httpURLConnectionC);
            } else {
                ArrayList arrayListA = com.facebook.appevents.g.a(s0Var.c, null, new FacebookException(exc));
                z(s0Var, arrayListA);
                arrayListF = arrayListA;
            }
            g1.k(httpURLConnectionC);
            return arrayListF;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = httpURLConnectionC;
            g1.k(httpURLConnection);
            throw th;
        }
    }

    public static ArrayList f(s0 s0Var, HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStream;
        ArrayList arrayListA;
        s0Var.getClass();
        InputStream inputStream2 = null;
        try {
            try {
                if (!j0.h()) {
                    Log.e("com.facebook.t0", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                }
                InputStream errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                try {
                    arrayListA = com.facebook.appevents.g.c(errorStream, httpURLConnection, s0Var);
                    g1.d(errorStream);
                } catch (FacebookException e) {
                    inputStream = errorStream;
                    e = e;
                    g gVar = com.facebook.internal.t0.d;
                    p(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e);
                    arrayListA = com.facebook.appevents.g.a(s0Var, httpURLConnection, e);
                    g1.d(inputStream);
                } catch (Exception e2) {
                    inputStream = errorStream;
                    e = e2;
                    g gVar2 = com.facebook.internal.t0.d;
                    p(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e);
                    arrayListA = com.facebook.appevents.g.a(s0Var, httpURLConnection, new FacebookException(e));
                    g1.d(inputStream);
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = errorStream;
                    g1.d(inputStream2);
                    throw th;
                }
                g1.k(httpURLConnection);
                int size = s0Var.c.size();
                if (size != arrayListA.size()) {
                    g0.f(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(arrayListA.size()), Integer.valueOf(size)}, 2)));
                    return null;
                }
                z(s0Var, arrayListA);
                m mVarJ = m.f.j();
                AccessToken accessToken = mVarJ.c;
                if (accessToken != null) {
                    long time = new Date().getTime();
                    if (accessToken.getSource().getCanExtendToken() && time - mVarJ.e.getTime() > 3600000 && time - accessToken.getLastRefresh().getTime() > 86400000) {
                        mVarJ.a();
                    }
                }
                return arrayListA;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
            }
        } catch (FacebookException e3) {
            e = e3;
            inputStream = null;
        } catch (Exception e4) {
            e = e4;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static com.facebook.internal.o h() {
        return new com.facebook.internal.o(null, kotlin.collections.b.f(new Pair(2, null), new Pair(4, null), new Pair(9, null), new Pair(17, null), new Pair(341, null)), kotlin.collections.b.f(new Pair(102, null), new Pair(190, null), new Pair(Integer.valueOf(TTAdConstant.IMAGE_URL_CODE), null)), null, null, null);
    }

    public static AppEventsLogger$FlushBehavior i() {
        AppEventsLogger$FlushBehavior appEventsLogger$FlushBehavior;
        synchronized (com.facebook.appevents.k.c()) {
            appEventsLogger$FlushBehavior = null;
            if (!st1.a.contains(com.facebook.appevents.k.class)) {
                try {
                    appEventsLogger$FlushBehavior = com.facebook.appevents.k.d;
                } catch (Throwable th) {
                    st1.a(com.facebook.appevents.k.class, th);
                }
            }
        }
        return appEventsLogger$FlushBehavior;
    }

    public static void l() {
        synchronized (com.facebook.appevents.k.c()) {
            if (com.facebook.appevents.k.b() != null) {
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            if (!st1.a.contains(com.facebook.appevents.k.class)) {
                try {
                    com.facebook.appevents.k.c = scheduledThreadPoolExecutor;
                } catch (Throwable th) {
                    st1.a(com.facebook.appevents.k.class, th);
                }
            }
            Unit unit = Unit.a;
            com.appsflyer.internal.n nVar = new com.appsflyer.internal.n(4);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.k.b();
            if (scheduledThreadPoolExecutorB != null) {
                scheduledThreadPoolExecutorB.scheduleAtFixedRate(nVar, 0L, 86400L, TimeUnit.SECONDS);
            } else {
                j2b.h("Required value was null.");
            }
        }
    }

    public static boolean m(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof GraphRequest$ParcelableResourceWithMimeType);
    }

    public static boolean n(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static void o(LoggingBehavior loggingBehavior, String str, String str2) {
        loggingBehavior.getClass();
        str.getClass();
        q(loggingBehavior, str, str2);
    }

    public static void p(LoggingBehavior loggingBehavior, String str, String str2, Object... objArr) {
        loggingBehavior.getClass();
        str.getClass();
        synchronized (j0.b) {
        }
    }

    public static void q(LoggingBehavior loggingBehavior, String str, String str2) {
        loggingBehavior.getClass();
        str.getClass();
        str2.getClass();
        synchronized (j0.b) {
        }
    }

    public static q0 r(AccessToken accessToken, String str, n0 n0Var) {
        return new q0(accessToken, str, null, null, n0Var);
    }

    public static q0 s(AccessToken accessToken, gz6 gz6Var) {
        return new q0(accessToken, "me", null, null, new j(gz6Var, 1));
    }

    public static q0 t(AccessToken accessToken, String str, JSONObject jSONObject, n0 n0Var) {
        q0 q0Var = new q0(accessToken, str, null, HttpMethod.POST, n0Var);
        q0Var.c = jSONObject;
        return q0Var;
    }

    public static HashMap u(JSONObject jSONObject) {
        int iOptInt;
        HashSet hashSet;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet();
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        int iOptInt2 = jSONArrayOptJSONArray2.optInt(i3);
                        if (iOptInt2 != 0) {
                            hashSet.add(Integer.valueOf(iOptInt2));
                        }
                    }
                }
                map.put(Integer.valueOf(iOptInt), hashSet);
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public static void v(JSONObject jSONObject, String str, o0 o0Var) {
        String strGroup;
        boolean z;
        Matcher matcher = q0.k.matcher(str);
        if (matcher.matches()) {
            strGroup = matcher.group(1);
            strGroup.getClass();
        } else {
            strGroup = str;
        }
        if (kotlin.text.d.y(strGroup, "me/", false) || kotlin.text.d.y(strGroup, "/me/", false)) {
            int iT = StringsKt.T(str, ":", 0, false, 6);
            int iT2 = StringsKt.T(str, "?", 0, false, 6);
            if (iT <= 3 || (iT2 != -1 && iT >= iT2)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            boolean z2 = z && kotlin.text.d.q(next, "image", true);
            next.getClass();
            objOpt.getClass();
            w(next, objOpt, o0Var, z2);
        }
    }

    public static void w(String str, Object obj, o0 o0Var, boolean z) {
        Class<?> cls = obj.getClass();
        if (!JSONObject.class.isAssignableFrom(cls)) {
            if (JSONArray.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String str2 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2)}, 2));
                    Object objOpt = jSONArray.opt(i2);
                    objOpt.getClass();
                    w(str2, objOpt, o0Var, z);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                o0Var.a(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str3 = q0.j;
                j0 j0Var = j0.a;
                return;
            } else {
                String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                str4.getClass();
                o0Var.a(str, str4);
                return;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (z) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str5 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                Object objOpt2 = jSONObject.opt(next);
                objOpt2.getClass();
                w(str5, objOpt2, o0Var, z);
            }
            return;
        }
        if (jSONObject.has("id")) {
            String strOptString = jSONObject.optString("id");
            strOptString.getClass();
            w(str, strOptString, o0Var, z);
        } else if (jSONObject.has("url")) {
            String strOptString2 = jSONObject.optString("url");
            strOptString2.getClass();
            w(str, strOptString2, o0Var, z);
        } else if (jSONObject.has("fbsdk:create_object")) {
            String string = jSONObject.toString();
            string.getClass();
            w(str, string, o0Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static void x(s0 s0Var, com.facebook.internal.t0 t0Var, int i2, URL url, FilterOutputStream filterOutputStream, boolean z) throws JSONException {
        String strB;
        zda zdaVar = new zda(filterOutputStream, t0Var, z);
        ?? r3 = 1;
        if (i2 == 1) {
            q0 q0Var = (q0) s0Var.c.get(0);
            HashMap map = new HashMap();
            for (String str : q0Var.d.keySet()) {
                Object obj = q0Var.d.get(str);
                if (m(obj)) {
                    str.getClass();
                    map.put(str, new m0(q0Var, obj));
                }
            }
            t0Var.a();
            Bundle bundle = q0Var.d;
            for (String str2 : bundle.keySet()) {
                Object obj2 = bundle.get(str2);
                if (n(obj2)) {
                    str2.getClass();
                    zdaVar.h(str2, obj2, q0Var);
                }
            }
            t0Var.a();
            A(map, zdaVar);
            JSONObject jSONObject = q0Var.c;
            if (jSONObject != null) {
                String path = url.getPath();
                path.getClass();
                v(jSONObject, path, zdaVar);
                return;
            }
            return;
        }
        s0Var.getClass();
        Iterator<E> it = s0Var.iterator();
        while (true) {
            if (it.hasNext()) {
                AccessToken accessToken = ((q0) it.next()).a;
                if (accessToken != null) {
                    strB = accessToken.getApplicationId();
                    break;
                }
            } else {
                String str3 = q0.j;
                strB = j0.b();
                break;
            }
        }
        if (strB.length() == 0) {
            g0.f("App ID was not specified at the request or Settings.");
            return;
        }
        zdaVar.a("batch_app_id", strB);
        HashMap map2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = s0Var.iterator();
        while (it2.hasNext()) {
            q0 q0Var2 = (q0) it2.next();
            q0Var2.getClass();
            String str4 = q0.j;
            JSONObject jSONObject2 = new JSONObject();
            String strH = q0Var2.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{j0.f()}, (int) r3)));
            q0Var2.a();
            Uri uri = Uri.parse(q0Var2.b(strH, r3));
            String str5 = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
            jSONObject2.put("relative_url", str5);
            jSONObject2.put(TJAdUnitConstants.String.METHOD, q0Var2.f928h);
            AccessToken accessToken2 = q0Var2.a;
            if (accessToken2 != null) {
                com.facebook.internal.t0.d.y(accessToken2.getToken());
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = q0Var2.d.keySet().iterator();
            while (it3.hasNext()) {
                Object obj3 = q0Var2.d.get(it3.next());
                if (m(obj3)) {
                    String str6 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map2.size())}, 2));
                    arrayList.add(str6);
                    map2.put(str6, new m0(q0Var2, obj3));
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = q0Var2.c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                v(jSONObject3, str5, new q(arrayList2));
                jSONObject2.put(TtmlNode.TAG_BODY, TextUtils.join("&", arrayList2));
            }
            jSONArray.put(jSONObject2);
            r3 = 1;
        }
        zdaVar.j(jSONArray, s0Var);
        t0Var.a();
        A(map2, zdaVar);
    }

    public static void z(s0 s0Var, ArrayList arrayList) {
        s0Var.getClass();
        ArrayList arrayList2 = s0Var.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            q0 q0Var = (q0) arrayList2.get(i2);
            if (q0Var.g != null) {
                arrayList3.add(new android.util.Pair(q0Var.g, arrayList.get(i2)));
            }
        }
        if (arrayList3.size() > 0) {
            a2c a2cVar = new a2c(3, arrayList3, s0Var);
            Handler handler = s0Var.a;
            if (handler != null) {
                handler.post(a2cVar);
            } else {
                a2cVar.run();
            }
        }
    }

    public synchronized com.facebook.internal.o g() {
        com.facebook.internal.o oVar;
        try {
            if (com.facebook.internal.o.f919h == null) {
                com.facebook.internal.o.f919h = h();
            }
            oVar = com.facebook.internal.o.f919h;
            oVar.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return oVar;
    }

    public m j() {
        m mVar;
        m mVar2 = m.g;
        if (mVar2 != null) {
            return mVar2;
        }
        synchronized (this) {
            mVar = m.g;
            if (mVar == null) {
                kc1 kc1VarC = kc1.c(j0.a());
                kc1VarC.getClass();
                m mVar3 = new m(kc1VarC, new h(0));
                m.g = mVar3;
                mVar = mVar3;
            }
        }
        return mVar;
    }

    public synchronized v0 k() {
        v0 v0Var;
        try {
            if (v0.e == null) {
                kc1 kc1VarC = kc1.c(j0.a());
                kc1VarC.getClass();
                v0.e = new v0(kc1VarC, new h(1));
            }
            v0Var = v0.e;
            if (v0Var == null) {
                Intrinsics.h("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return v0Var;
    }

    public synchronized void y(String str) {
        str.getClass();
        j0.i(LoggingBehavior.INCLUDE_ACCESS_TOKENS);
        synchronized (this) {
            com.facebook.internal.t0.e.put(str, "ACCESS_TOKEN_REMOVED");
        }
    }
}

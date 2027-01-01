package io.adjoe.protection;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.telephony.emergency.EmergencyNumber;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TJDeviceNetworkKt;
import com.unity3d.ads.BuildConfig;
import defpackage.js1;
import defpackage.pq1;
import java.io.File;
import java.lang.reflect.Field;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
class DeviceUtils {
    private static Throwable a;
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ b b;

        public a(Context context, b bVar) {
            this.a = context;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a);
                String id = advertisingIdInfo.getId();
                b bVar = this.b;
                if (id != null) {
                    bVar.a(advertisingIdInfo.getId());
                } else {
                    bVar.a("errorReading");
                }
            } catch (Exception unused) {
                this.b.a("errorReading");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface b {
        void a(String str);
    }

    static {
        try {
            System.loadLibrary("protect");
        } catch (Throwable th) {
            a = th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    public static JSONObject a(@NonNull Context context, io.adjoe.protection.core.u uVar) throws JSONException {
        String[] strArr;
        int i2;
        boolean z;
        String strSocName;
        String defaultUserAgent;
        String ssid;
        String str;
        ?? arrayList;
        String strReplaceAll = "errorReading";
        JSONObject jSONObject = new JSONObject();
        Point point = new Point(0, 0);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealSize(point);
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        e eVar = new e();
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            String installerPackageName = packageManager.getInstallerPackageName(packageName);
            if (installerPackageName == null) {
                eVar.a("null");
            } else {
                eVar.a(installerPackageName);
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(packageName);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("initiatingPackageName", installSourceInfo.getInitiatingPackageName());
                jSONObject2.put("installingPackageName", installSourceInfo.getInstallingPackageName());
                jSONObject2.put("originatingPackageName", installSourceInfo.getOriginatingPackageName());
                if (i3 >= 33) {
                    jSONObject2.put("packageSource", installSourceInfo.getPackageSource());
                }
                eVar.a(jSONObject2);
            }
            while (true) {
                if (i2 >= 9) {
                    z = false;
                    break;
                }
                if (new File(strArr[i2]).exists()) {
                    z = true;
                    break;
                }
                i2++;
            }
        } catch (Throwable unused) {
        }
        int i4 = Build.VERSION.SDK_INT;
        jSONObject.put("abis", TextUtils.join(",", Build.SUPPORTED_ABIS));
        jSONObject.put("androidVersion", Build.VERSION.RELEASE);
        jSONObject.put("appVersion", 120);
        jSONObject.put("architecture", System.getProperty("os.arch"));
        jSONObject.put("buildNumber", Build.DISPLAY);
        jSONObject.put("dataDir", context.getApplicationInfo().dataDir);
        jSONObject.put("deviceName", Build.DEVICE);
        jSONObject.put("displayHeight", point.y);
        jSONObject.put("displayWidth", point.x);
        jSONObject.put("installerPackageName", eVar.b());
        jSONObject.put("installSourceInfo", eVar.a());
        jSONObject.put("locale", Locale.getDefault().toString());
        jSONObject.put("modelName", Build.MODEL);
        jSONObject.put("manufacturer", Build.MANUFACTURER);
        jSONObject.put("osApiLevel", i4);
        jSONObject.put("osVersion", System.getProperty("os.version"));
        jSONObject.put("productName", Build.PRODUCT);
        strArr = new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        i2 = 0;
        jSONObject.put("rooted", z);
        jSONObject.put("timeZone", new SimpleDateFormat("ZZZZZ", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
        jSONObject.put("deviceType", context.getResources().getBoolean(R.bool.isTablet) ? "tablet" : "phone");
        try {
            strSocName = socName();
        } catch (Throwable unused2) {
            strSocName = "errorReading";
        }
        if (TextUtils.isEmpty(strSocName) || "errorReading".equals(strSocName) || "Unknown".equalsIgnoreCase(strSocName)) {
            String strA = a();
            if (!TextUtils.isEmpty(strA)) {
                strSocName = strA;
            }
        }
        jSONObject.put("socName", strSocName);
        jSONObject.put("socNameFallback", a());
        jSONObject.put("userAgentSystem", System.getProperty("http.agent"));
        if (telephonyManager != null) {
            String str2 = "UNDEFINED";
            switch (telephonyManager.getSimState()) {
                case 0:
                    str = "UNKNOWN";
                    break;
                case 1:
                    str = "STATE_ABSENT";
                    break;
                case 2:
                    str = "PIN_REQUIRED";
                    break;
                case 3:
                    str = "PUK_REQUIRED";
                    break;
                case 4:
                    str = "NETWORK_LOCKED";
                    break;
                case 5:
                    str = "READY";
                    break;
                case 6:
                    str = "NOT_READY";
                    break;
                case 7:
                    str = "PERM_DISABLED";
                    break;
                case 8:
                    str = "CARD_IO_ERROR";
                    break;
                case 9:
                    str = "CARD_RESTRICTED";
                    break;
                default:
                    str = "UNDEFINED";
                    break;
            }
            jSONObject.put("simState", str);
            jSONObject.put("networkOperatorName", telephonyManager.getNetworkOperatorName());
            jSONObject.put("simOperatorName", telephonyManager.getSimOperatorName());
            jSONObject.put("networkCountryIso", telephonyManager.getNetworkCountryIso());
            jSONObject.put("simCountryIso", telephonyManager.getSimCountryIso());
            jSONObject.put("networkOperator", telephonyManager.getNetworkOperator());
            jSONObject.put("simOperator", telephonyManager.getSimOperator());
            int phoneType = telephonyManager.getPhoneType();
            if (phoneType == 0) {
                str2 = "NONE";
            } else if (phoneType == 1) {
                str2 = "GSM";
            } else if (phoneType == 2) {
                str2 = "CDMA";
            } else if (phoneType == 3) {
                str2 = "SIP";
            }
            jSONObject.put("phoneType", str2);
            jSONObject.put("emergencyNumbers", JSONObject.NULL);
            if (Build.VERSION.SDK_INT >= 29 && pq1.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                Map<Integer, List<EmergencyNumber>> emergencyNumberList = telephonyManager.getEmergencyNumberList();
                JSONArray jSONArray = new JSONArray();
                Iterator<Map.Entry<Integer, List<EmergencyNumber>>> it = emergencyNumberList.entrySet().iterator();
                while (it.hasNext()) {
                    List<EmergencyNumber> value = it.next().getValue();
                    if (value == null || value.isEmpty()) {
                        arrayList = Collections.EMPTY_LIST;
                    } else {
                        arrayList = new ArrayList(value.size());
                        Iterator<EmergencyNumber> it2 = value.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new d(it2.next()));
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        jSONArray.put(((d) it3.next()).a());
                    }
                }
                jSONObject.put("emergencyNumbers", jSONArray);
            }
        }
        try {
            defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        } catch (AndroidRuntimeException unused3) {
            defaultUserAgent = "errorReading";
        }
        jSONObject.put("userAgentWebView", defaultUserAgent);
        if (uVar != null) {
            jSONObject.put("libraryVersion", "0.1.20");
            jSONObject.put("externalVersion", uVar.b());
            jSONObject.put("clientAppVersion", uVar.a());
        }
        String[] strArrIsEmulator = new String[1];
        try {
            strArrIsEmulator = isEmulator(context);
        } catch (Throwable unused4) {
            strArrIsEmulator[0] = "EXCEPTION_JAVA";
        }
        StringBuilder sb = new StringBuilder();
        if (strArrIsEmulator.length > 0) {
            sb.append((CharSequence) strArrIsEmulator[0]);
            for (int i5 = 1; i5 < strArrIsEmulator.length; i5++) {
                sb.append((CharSequence) ", ");
                sb.append((CharSequence) strArrIsEmulator[i5]);
            }
        }
        jSONObject.put("emulatorFlags", sb.toString());
        jSONObject.put("buildNumber", Build.VERSION.INCREMENTAL);
        int i6 = Build.VERSION.SDK_INT;
        String str3 = "";
        if (i6 < 27) {
            strReplaceAll = "apiVersionTooLow";
        } else if ((i6 < 29 || pq1.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != -1) && pq1.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1) {
            WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo != null && (ssid = connectionInfo.getSSID()) != null && !ssid.isEmpty() && !"<unknown ssid>".equals(ssid)) {
                strReplaceAll = ssid.replaceAll("\"", "");
            }
        } else {
            strReplaceAll = "permissionDenied";
        }
        if (!strReplaceAll.isEmpty()) {
            jSONObject.put("wifiName", strReplaceAll);
        }
        List<Sensor> sensorList = ((SensorManager) context.getSystemService("sensor")).getSensorList(-1);
        ArrayList arrayList2 = new ArrayList(sensorList.size());
        Iterator<Sensor> it4 = sensorList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(it4.next().getName());
        }
        jSONObject.put("sensors", new JSONArray((Collection) arrayList2));
        jSONObject.put("isScreenActive", ((PowerManager) context.getSystemService("power")).isInteractive());
        int i7 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        if (i7 >= 0) {
            jSONObject.put("screenBrightness", i7);
        }
        int i8 = Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode", -1);
        if (i8 == 0) {
            str3 = "manual";
        } else if (i8 == 1) {
            str3 = "automatic";
        }
        if (!str3.isEmpty()) {
            jSONObject.put("screenBrightnessMode", str3);
        }
        jSONObject.put("isUSBDebuggingEnabled", Settings.System.getInt(context.getContentResolver(), "adb_enabled", -1) > 0);
        g.b bVar = new g.b((BatteryManager) context.getSystemService("batterymanager"), context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        g.b.a(bVar);
        g.b.b(bVar);
        g.b.c(bVar);
        g.b.d(bVar);
        g.b.e(bVar);
        g.b.f(bVar);
        g.b.g(bVar);
        jSONObject.put("batteryInfo", g.b.h(bVar).a());
        return jSONObject;
    }

    private static String b(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
        } catch (Throwable unused) {
            return "";
        }
    }

    private static native String drmInfo();

    public static native String[] isEmulator(Context context);

    private static native String registerToken(Context context, String str, RegisterTokenExtra registerTokenExtra, String str2, boolean z);

    private static native String socName();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class c {
        private String a = "errorReading";
        private String b = "errorReading";
        private String c = "errorReading";
        private String d = "errorReading";

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final void a(String str) {
            this.a = str;
        }

        public final void b(String str) {
            this.b = str;
        }

        public final void c(String str) {
            this.c = str;
        }

        public final void d(String str) {
            this.d = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class e {
        private String a = "errorReading";
        private JSONObject b;

        public final void a(String str) {
            this.a = str;
        }

        public final String b() {
            return this.a;
        }

        public final JSONObject a() {
            return this.b;
        }

        public final void a(JSONObject jSONObject) {
            this.b = jSONObject;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class f {
        private final String a;
        private final String b;

        public f() {
            this.a = "errorReading";
            this.b = "errorReading";
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public f(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public static Throwable b() {
        Throwable th = a;
        a = null;
        return th;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @SuppressLint({"NewApi"})
    public static class d {
        private final String a;
        private final String b;
        private final String c;
        private final String d;

        public d(EmergencyNumber emergencyNumber) {
            this.a = emergencyNumber.getNumber();
            this.b = emergencyNumber.getCountryIso();
            this.c = emergencyNumber.getMnc();
            this.d = a(emergencyNumber);
        }

        private String a(EmergencyNumber emergencyNumber) {
            if (emergencyNumber.isFromSources(1)) {
                return "network signaling";
            }
            if (emergencyNumber.isFromSources(2)) {
                return "sim";
            }
            if (emergencyNumber.isFromSources(16)) {
                return "platform-maintained database";
            }
            if (emergencyNumber.isFromSources(8)) {
                return BuildConfig.FLAVOR;
            }
            return emergencyNumber.isFromSources(4) ? "modem config" : "unknown";
        }

        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("number", this.a);
            jSONObject.put("source", this.d);
            String str = this.b;
            if (str != null && !str.isEmpty()) {
                jSONObject.put("countryIso", this.b);
            }
            String str2 = this.c;
            if (str2 != null && !str2.isEmpty()) {
                jSONObject.put("mnc", this.c);
            }
            return jSONObject;
        }
    }

    public static JSONObject a(@NonNull Context context, String str, String str2, String str3, boolean z) throws JSONException {
        boolean z2 = context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            jSONObject.put("advertisingId", str3);
            jSONObject.put("androidId", string);
        }
        jSONObject.put("advertisingIdHashed", a(str3));
        jSONObject.put("androidIdHashed", a(string));
        jSONObject.put("client", context.getPackageName());
        jSONObject.put("externalUserId", str);
        jSONObject.put("clientUserId", str2);
        c cVar = new c();
        if (!z) {
            try {
                String strDrmInfo = drmInfo();
                if (!strDrmInfo.equals("")) {
                    String[] strArrSplit = strDrmInfo.split(";", -1);
                    if (strArrSplit.length == 4) {
                        cVar.a(strArrSplit[0]);
                        cVar.b(strArrSplit[1]);
                        cVar.c(strArrSplit[2]);
                        cVar.d(strArrSplit[3]);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("securityLevel", cVar.c());
        if ("errorReading".equals(cVar.a())) {
            jSONObject2.put("deviceIdHashed", "errorReading");
        } else {
            jSONObject2.put("deviceIdHashed", a(cVar.a()));
        }
        if (z2) {
            jSONObject2.put("deviceId", cVar.a());
            jSONObject2.put("provisioningId", cVar.b());
            jSONObject2.put("systemId", cVar.d());
        }
        jSONObject.put("widevine", jSONObject2);
        return jSONObject;
    }

    public static void a(Context context, b bVar) {
        AsyncTask.execute(new a(context, bVar));
    }

    public static String a(String str) {
        try {
            byte[] bArrA = h.a(str);
            if (bArrA == null) {
                return "";
            }
            try {
                StringBuilder sb = new StringBuilder();
                for (byte b2 : bArrA) {
                    String hexString = Integer.toHexString(b2 & 255);
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (Exception unused) {
                return "error_hashing";
            }
        } catch (NoSuchAlgorithmException unused2) {
            return "";
        }
    }

    public static f a(Context context, String str, RegisterTokenExtra registerTokenExtra, boolean z) {
        Field field = RegisterTokenExtra.class.getDeclaredFields()[0];
        for (Field field2 : RegisterTokenExtra.class.getDeclaredFields()) {
            if (!field2.isSynthetic()) {
                field = field2;
                break;
            }
        }
        String[] strArrSplit = registerToken(context, str, registerTokenExtra, field.getName(), z).split(";", -1);
        if (strArrSplit.length != 2) {
            return new f();
        }
        return new f(strArrSplit[0], strArrSplit[1]);
    }

    private static String a() {
        String strB;
        String strB2;
        if (Build.VERSION.SDK_INT >= 31) {
            strB = Build.SOC_MODEL;
            strB2 = Build.SOC_MANUFACTURER;
        } else {
            strB = "";
            strB2 = "";
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.soc.model");
        }
        if (TextUtils.isEmpty(strB2)) {
            strB2 = b("ro.soc.manufacturer");
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.board.platform");
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.chipname");
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.hardware");
        }
        if (TextUtils.isEmpty(strB)) {
            return strB2;
        }
        if (TextUtils.isEmpty(strB2)) {
            return strB;
        }
        Locale locale = Locale.US;
        return !strB.toLowerCase(locale).contains(strB2.toLowerCase(locale)) ? js1.i(strB2, " ", strB) : strB;
    }

    public static JSONArray a(@NonNull Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Collection<? extends io.adjoe.protection.core.x> collectionA = io.adjoe.protection.core.i.a(io.adjoe.protection.core.s.a(context).iterator());
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends io.adjoe.protection.core.x> it = collectionA.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        return jSONArray;
    }
}

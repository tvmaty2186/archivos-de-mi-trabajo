package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.bluetooth.BluetoothAdapter;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Display;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.sdk.AppLovinEventTypes;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.common.HeadsetReceiver;
import com.tiktok.util.UrlConst;
import io.bidmachine.rendering.internal.x$a;
import io.bidmachine.util.e;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class x20 {
    public static AudioManager a;
    public static final iq0 b = new iq0(0);
    public static final iq0 c = new iq0(3);
    public static final iq0 d = new iq0(4);
    public static final iq0 e = new iq0(2);
    public static final iq0 f = new iq0(1);
    public static AudioFocusRequest g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static p20 f4536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static AudioManager f4537i;

    public static boolean A(NotificationManager notificationManager, String str) {
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
        return notificationChannel == null || notificationChannel.getImportance() != 0;
    }

    public static final boolean B(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    public static final boolean C(String str) {
        str.getClass();
        return d.y(str, "http://", false) || d.y(str, UrlConst.HTTPS, false);
    }

    public static int D(boolean z, int i2, float f2, int i3) {
        return N(r34.v(H(i2), H(i3), f2), r34.v(z(i2), z(i3), f2), r34.v(d(i2), d(i3), f2), z ? Float.valueOf(r34.v(ofa.a(i2), ofa.a(i3), f2)) : null);
    }

    public static final Integer E(String str) {
        if (str != null && str.length() != 0) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static final Integer F(String str) {
        if (str != null && str.length() != 0) {
            try {
                if (str.charAt(0) == '#' && str.length() == 9) {
                    str = SubSlotAdStatusManager.SPLIT_S + str.substring(7, 9) + str.substring(1, 7);
                }
                return Integer.valueOf(Color.parseColor(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static final void G(lk lkVar, SparseArray sparseArray) {
        lkVar.getClass();
        sparseArray.getClass();
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
            autofillValue.getClass();
            ba0 ba0Var = ba0.a;
            if (ba0Var.d(autofillValue)) {
                ea0 ea0Var = lkVar.b;
                String string = ba0Var.i(autofillValue).toString();
                ea0Var.getClass();
                string.getClass();
                if (ea0Var.a.get(Integer.valueOf(iKeyAt)) != null) {
                    j2b.c();
                    return;
                }
            } else {
                if (ba0Var.b(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (ba0Var.c(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (ba0Var.e(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final float H(int i2) {
        return X(Integer.valueOf(Color.red(i2)), 255.0f, 100.0f);
    }

    public static void I(Context context, qr5 qr5Var, Function0 function0) {
        context.getClass();
        qr5Var.getClass();
        HeadsetReceiver headsetReceiver = new HeadsetReceiver();
        headsetReceiver.b = function0;
        int i2 = Build.VERSION.SDK_INT;
        IntentFilter intentFilter = headsetReceiver.a;
        if (i2 >= 33) {
            context.registerReceiver(headsetReceiver, intentFilter, 2);
        } else {
            context.registerReceiver(headsetReceiver, intentFilter);
        }
        qr5Var.a(new qw3(5, context, headsetReceiver));
    }

    public static final Intent J(Context context, x$a x_a, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT >= 33 ? context.registerReceiver(x_a, intentFilter, 2) : context.registerReceiver(x_a, intentFilter);
    }

    public static Intent K(Context context, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT >= 34 ? context.registerReceiver(null, intentFilter, 4) : context.registerReceiver(null, intentFilter);
    }

    public static int L(AudioManager audioManager, w20 w20Var) {
        if (jya.a >= 26) {
            Object obj = w20Var.f;
            obj.getClass();
            return audioManager.requestAudioFocus(x7c.c(obj));
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = w20Var.b;
        w20Var.d.getClass();
        return audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, w20Var.a);
    }

    public static void M(Context context, qr5 qr5Var) {
        context.getClass();
        qr5Var.getClass();
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        f4537i = (AudioManager) systemService;
        if (Build.VERSION.SDK_INT < 26) {
            if (f4536h == null) {
                p20 p20Var = new p20(2);
                f4536h = p20Var;
                try {
                    AudioManager audioManager = f4537i;
                    if (audioManager != null) {
                        audioManager.requestAudioFocus(p20Var, 3, 1);
                    }
                } catch (SecurityException unused) {
                }
                qr5Var.a(new qw3(6, f4536h, qr5Var));
                return;
            }
            return;
        }
        if (g == null) {
            AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(1);
            AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
            builder2.setUsage(14);
            builder2.setContentType(2);
            builder.setAudioAttributes(builder2.build());
            builder.setAcceptsDelayedFocusGain(true);
            builder.setOnAudioFocusChangeListener(new p20(1));
            AudioFocusRequest audioFocusRequestBuild = builder.build();
            g = audioFocusRequestBuild;
            try {
                AudioManager audioManager2 = f4537i;
                if (audioManager2 != null) {
                    audioFocusRequestBuild.getClass();
                    audioManager2.requestAudioFocus(audioFocusRequestBuild);
                }
            } catch (SecurityException unused2) {
            }
            qr5Var.a(new aza(g, qr5Var));
        }
    }

    public static int N(float f2, float f3, float f4, Float f5) {
        int iC0;
        int iC1;
        if (f5 != null) {
            float fFloatValue = f5.floatValue();
            if (Build.VERSION.SDK_INT >= 26) {
                return Color.argb(fFloatValue, f2, f3, f4);
            }
            iC0 = (ofa.c0(f2) << 16) | (ofa.c0(fFloatValue) << 24);
            iC1 = (ofa.c0(f3) << 8) | ofa.c0(f4);
        } else {
            if (Build.VERSION.SDK_INT >= 26) {
                return Color.rgb(f2, f3, f4);
            }
            iC0 = (ofa.c0(f2) << 16) | (-16777216) | (ofa.c0(f3) << 8);
            iC1 = ofa.c0(f4);
        }
        return iC0 | iC1;
    }

    public static final void O(Rect rect, Rect rect2, float f2) {
        rect.getClass();
        rect2.getClass();
        rect.set((int) ((rect2.left / f2) + 0.5f), (int) ((rect2.top / f2) + 0.5f), (int) ((rect2.right / f2) + 0.5f), (int) ((rect2.bottom / f2) + 0.5f));
    }

    public static final Bitmap.Config P(int i2) {
        if (i2 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i2 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i2 == 2) {
            return Bitmap.Config.RGB_565;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26 || i2 != 3) {
            return (i3 < 26 || i2 != 4) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.RGBA_F16;
    }

    public static Boolean Q(Object obj) {
        return (Boolean) b.Y(obj, null);
    }

    public static Float R(Object obj) {
        return (Float) e.Y(obj, null);
    }

    public static final JSONArray S(List list) {
        list.getClass();
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object objN0 = in7.n0(it.next());
            if (objN0 != null) {
                jSONArray.put(objN0);
            }
        }
        return jSONArray;
    }

    public static final JSONObject T(Map map) throws JSONException {
        Object objN0;
        map.getClass();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String string = key != null ? key.toString() : null;
            Object value = entry.getValue();
            if (string != null && string.length() > 0 && value != null && (objN0 = in7.n0(value)) != null) {
                jSONObject.put(string, objN0);
            }
        }
        return jSONObject;
    }

    public static final ArrayList U(JSONArray jSONArray) {
        jSONArray.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object objL0 = in7.l0(jSONArray.opt(i2));
            if (objL0 != null) {
                arrayList.add(objL0);
            }
        }
        return arrayList;
    }

    public static Long V(Object obj) {
        return (Long) d.Y(obj, null);
    }

    public static final LinkedHashMap W(JSONObject jSONObject) {
        jSONObject.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        for (String str : tb9.c(itKeys)) {
            Object objL0 = in7.l0(jSONObject.opt(str));
            if (objL0 != null) {
                str.getClass();
                linkedHashMap.put(str, objL0);
            }
        }
        return linkedHashMap;
    }

    public static final float X(Integer num, float f2, float f3) {
        return jg8.c(f3 > 0.0f ? m96.c((num.floatValue() / f2) * f3) / f3 : num.floatValue() / f2, 0.0f, 1.0f);
    }

    public static void a(View view, Handler handler, Bitmap.Config config, z0c z0cVar) {
        Activity activityM;
        view.getClass();
        handler.getClass();
        config.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            z0cVar.a();
            return;
        }
        View viewE = e.e(view);
        Context context = viewE != null ? viewE.getContext() : null;
        if (context instanceof Activity) {
            activityM = (Activity) context;
        } else {
            activityM = context instanceof ContextWrapper ? m((ContextWrapper) context, 0) : null;
        }
        Window window = activityM != null ? activityM.getWindow() : null;
        if (window == null) {
            z0cVar.a();
            return;
        }
        Rect rectF = e.f(view);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rectF.width(), rectF.height(), config);
            bitmapCreateBitmap.getClass();
            try {
                PixelCopy.request(window, rectF, bitmapCreateBitmap, new gxb(z0cVar, bitmapCreateBitmap, 0), handler);
            } catch (Throwable unused) {
                z0cVar.a();
            }
        } catch (Throwable unused2) {
            z0cVar.a();
        }
    }

    public static void b(AudioManager audioManager, w20 w20Var) {
        if (jya.a < 26) {
            audioManager.abandonAudioFocus(w20Var.b);
            return;
        }
        Object obj = w20Var.f;
        obj.getClass();
        audioManager.abandonAudioFocusRequest((AudioFocusRequest) obj);
    }

    public static final Bitmap c(wl wlVar) {
        wlVar.getClass();
        if (wlVar instanceof wl) {
            return wlVar.a;
        }
        zg0.v("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final float d(int i2) {
        return X(Integer.valueOf(Color.blue(i2)), 255.0f, 100.0f);
    }

    public static final Object e(Class cls, Object obj) {
        cls.getClass();
        try {
            return cls.cast(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Notification f(Context context, NotificationManager notificationManager, Notification notification, String str, String str2) {
        notificationManager.createNotificationChannel(new NotificationChannel(str, str2, 3));
        if (notificationManager.getNotificationChannel(str).getImportance() == 0) {
            return null;
        }
        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, notification);
        builderRecoverBuilder.setChannelId(str);
        return builderRecoverBuilder.build();
    }

    public static final byte[] g(int i2, String str) {
        str.getClass();
        try {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            return Base64.decode(bytes, i2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Pair h(String str, char c2) {
        str.getClass();
        int iS = StringsKt.S(str, c2, 0, 6);
        if (iS < 0 || iS > str.length() - 1) {
            return null;
        }
        return new Pair(str.substring(0, iS), str.substring(iS + 1, str.length()));
    }

    public static boolean i(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null && display.isHdr()) {
            for (int i2 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int j(Context context, float f2) {
        context.getClass();
        context.getClass();
        if (f2 == 0.0f) {
            return 0;
        }
        DisplayMetrics displayMetricsE = ci2.e(context);
        displayMetricsE.getClass();
        return (int) TypedValue.applyDimension(1, f2, displayMetricsE);
    }

    public static void k(int i2) {
        AudioFocusRequest audioFocusRequest;
        AudioFocusRequest audioFocusRequest2;
        AudioFocusRequest audioFocusRequest3;
        if (i2 == -3) {
            if (Build.VERSION.SDK_INT < 26 || (audioFocusRequest = g) == null) {
                p20 p20Var = f4536h;
                if (p20Var != null) {
                    AudioManager audioManager = f4537i;
                    if (audioManager != null) {
                        audioManager.abandonAudioFocus(p20Var);
                    }
                    f4536h = null;
                }
            } else {
                AudioManager audioManager2 = f4537i;
                if (audioManager2 != null) {
                    audioManager2.abandonAudioFocusRequest(audioFocusRequest);
                }
                g = null;
            }
            LiveEventBus.get("lose_audio_focus").post("");
            return;
        }
        if (i2 == -2) {
            if (Build.VERSION.SDK_INT < 26 || (audioFocusRequest2 = g) == null) {
                p20 p20Var2 = f4536h;
                if (p20Var2 != null) {
                    AudioManager audioManager3 = f4537i;
                    if (audioManager3 != null) {
                        audioManager3.abandonAudioFocus(p20Var2);
                    }
                    f4536h = null;
                }
            } else {
                AudioManager audioManager4 = f4537i;
                if (audioManager4 != null) {
                    audioManager4.abandonAudioFocusRequest(audioFocusRequest2);
                }
                g = null;
            }
            LiveEventBus.get("lose_audio_focus").post("");
            return;
        }
        if (i2 != -1) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26 || (audioFocusRequest3 = g) == null) {
            p20 p20Var3 = f4536h;
            if (p20Var3 != null) {
                AudioManager audioManager5 = f4537i;
                if (audioManager5 != null) {
                    audioManager5.abandonAudioFocus(p20Var3);
                }
                f4536h = null;
            }
        } else {
            AudioManager audioManager6 = f4537i;
            if (audioManager6 != null) {
                audioManager6.abandonAudioFocusRequest(audioFocusRequest3);
            }
            g = null;
        }
        LiveEventBus.get("lose_audio_focus").post("");
    }

    public static final ul5 l(ul5[] ul5VarArr, String str) {
        String lowerCase;
        String key;
        ul5VarArr.getClass();
        if (str != null && str.length() != 0) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            for (ul5 ul5Var : ul5VarArr) {
                if (ul5Var == null || (key = ul5Var.getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String()) == null) {
                    lowerCase = null;
                } else {
                    Locale locale2 = Locale.getDefault();
                    locale2.getClass();
                    lowerCase = key.toLowerCase(locale2);
                    lowerCase.getClass();
                }
                if (d.q(lowerCase, lowerCase2, false)) {
                    return ul5Var;
                }
            }
        }
        return null;
    }

    public static final Activity m(ContextWrapper contextWrapper, int i2) {
        if (i2 >= 10) {
            return null;
        }
        Context baseContext = contextWrapper.getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        if (baseContext instanceof ContextWrapper) {
            return m((ContextWrapper) baseContext, i2 + 1);
        }
        return null;
    }

    public static void n(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i2 = configuration.colorMode & 3;
        int i3 = configuration2.colorMode & 3;
        if (i2 != i3) {
            configuration3.colorMode |= i3;
        }
        int i4 = configuration.colorMode & 12;
        int i5 = configuration2.colorMode & 12;
        if (i4 != i5) {
            configuration3.colorMode |= i5;
        }
    }

    public static final int o(Bitmap bitmap) {
        int i2;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config == Bitmap.Config.ALPHA_8) {
                    i2 = 1;
                } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                    i2 = 2;
                } else {
                    i2 = (Build.VERSION.SDK_INT < 26 || config != Bitmap.Config.RGBA_F16) ? 4 : 8;
                }
                return height * i2;
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Bitmap.Config config2 = bitmap.getConfig();
        sb.append(" [");
        sb.append(width);
        sb.append(" x ");
        sb.append(height2);
        sb.append("] + ");
        sb.append(config2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static synchronized AudioManager p(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                pm1 pm1Var = new pm1(0);
                lb0.w().execute(new ae(20, applicationContext, pm1Var));
                pm1Var.a();
                AudioManager audioManager2 = a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Double q(Context context) {
        try {
            Intent intentK = K(context, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentK == null) {
                return null;
            }
            int intExtra = intentK.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intentK.getIntExtra("scale", -1);
            if (intExtra < 0 || intExtra2 <= 0) {
                return null;
            }
            return Double.valueOf(Math.round((((double) intExtra) / ((double) intExtra2)) * 100.0d) / 100.0d);
        } catch (Exception unused) {
            return null;
        }
    }

    public static ConnectionType r(Context context) {
        NetworkInfo activeNetworkInfo = null;
        try {
            ConnectivityManager connectivityManagerG = rya.g(context);
            if (connectivityManagerG != null) {
                activeNetworkInfo = connectivityManagerG.getActiveNetworkInfo();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
        if (activeNetworkInfo == null) {
            return ConnectionType.CONNECTION_TYPE_INVALID;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type != 1) {
                return type != 9 ? ConnectionType.CONNECTION_TYPE_INVALID : ConnectionType.CONNECTION_TYPE_ETHERNET;
            }
            return ConnectionType.CONNECTION_TYPE_WIFI;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 0:
                return ConnectionType.CONNECTION_TYPE_CELLULAR_NETWORK_UNKNOWN;
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return ConnectionType.CONNECTION_TYPE_CELLULAR_NETWORK_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return ConnectionType.CONNECTION_TYPE_CELLULAR_NETWORK_3G;
            case 13:
            case 18:
            case 19:
            default:
                return ConnectionType.CONNECTION_TYPE_CELLULAR_NETWORK_4G;
            case 20:
                return ConnectionType.CONNECTION_TYPE_CELLULAR_NETWORK_5G;
        }
    }

    public static PackageInfo s() {
        return WebView.getCurrentWebViewPackage();
    }

    public static String t(Context context) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            String string = Settings.Global.getString(contentResolver, "device_name");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String string2 = Settings.Secure.getString(contentResolver, "bluetooth_name");
            if (!TextUtils.isEmpty(string2)) {
                return string2;
            }
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (!rya.j(context, "android.permission.BLUETOOTH_CONNECT") || defaultAdapter == null) {
                return null;
            }
            return defaultAdapter.getName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static HashSet u(Context context) {
        HashSet hashSet = new HashSet();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null) {
                Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                while (it.hasNext()) {
                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                        if (inputMethodSubtype.getMode().equals("keyboard")) {
                            String languageTag = inputMethodSubtype.getLanguageTag();
                            if (TextUtils.isEmpty(languageTag)) {
                                languageTag = inputMethodSubtype.getLocale();
                            }
                            if (!TextUtils.isEmpty(languageTag)) {
                                int iIndexOf = languageTag.indexOf("_");
                                if (iIndexOf > 0) {
                                    languageTag = languageTag.substring(0, iIndexOf);
                                }
                                hashSet.add(languageTag);
                            }
                        }
                    }
                }
                String language = Locale.getDefault().getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    hashSet.add(language);
                }
            }
        } catch (Exception unused) {
        }
        return hashSet;
    }

    public static Double v(Context context) {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(Settings.System.getInt(context.getContentResolver(), "screen_brightness"));
        } catch (Exception unused) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        return Double.valueOf(Math.round((((double) numValueOf.intValue()) / 255.0d) * 100.0d) / 100.0d);
    }

    public static String w(Context context, String str) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr.length == 0) {
                return null;
            }
            return rya.n(MessageDigest.getInstance(str).digest(signatureArr[0].toByteArray()));
        } catch (Throwable th) {
            az5.i(th);
            return null;
        }
    }

    public static final TelephonyManager x(Context context) {
        try {
            Object systemService = context.getSystemService("phone");
            if (!(systemService instanceof TelephonyManager)) {
                systemService = null;
            }
            return (TelephonyManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static WebViewClient y(WebView webView) {
        return webView.getWebViewClient();
    }

    public static final float z(int i2) {
        return X(Integer.valueOf(Color.green(i2)), 255.0f, 100.0f);
    }
}

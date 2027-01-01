package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1dSDK {
    private final LinkedHashMap<String, Object> getRevenue;
    public static final Object getMonetizationNetwork = new Object() { // from class: com.appsflyer.internal.AFg1dSDK.1
        public final boolean equals(Object obj) {
            return obj == this || obj == null;
        }

        public final int hashCode() {
            return 0;
        }

        public final String toString() {
            return "null";
        }
    };
    private static final Double getMediationNetwork = Double.valueOf(-0.0d);

    private AFg1dSDK(Object obj) throws Throwable {
        try {
            Map map = AFa1kSDK.e;
            Object declaredMethod = map.get(-1843957041);
            if (declaredMethod == null) {
                declaredMethod = ((Class) AFa1kSDK.getMediationNetwork(357 - (ViewConfiguration.getTapTimeout() >> 16), (char) (6865 - Process.getGidForName("")), Color.red(0) + 37)).getDeclaredMethod("getCurrencyIso4217Code", null);
                map.put(-1843957041, declaredMethod);
            }
            Object objInvoke = ((Method) declaredMethod).invoke(obj, null);
            if (objInvoke instanceof AFg1dSDK) {
                this.getRevenue = ((AFg1dSDK) objInvoke).getRevenue;
                return;
            }
            Object[] objArr = {objInvoke, "AFJsonObject"};
            Object declaredMethod2 = map.get(118149017);
            if (declaredMethod2 == null) {
                declaredMethod2 = ((Class) AFa1kSDK.getMediationNetwork(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 285, (char) View.MeasureSpec.getMode(0), Color.rgb(0, 0, 0) + 16777253)).getDeclaredMethod("getCurrencyIso4217Code", Object.class, String.class);
                map.put(118149017, declaredMethod2);
            }
            throw ((Throwable) ((Method) declaredMethod2).invoke(null, objArr));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public static Object AFAdRevenueData(Object obj) throws Throwable {
        if (obj == null) {
            return getMonetizationNetwork;
        }
        if (((Class) AFa1kSDK.getMediationNetwork(321 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 2133), TextUtils.lastIndexOf("", '0', 0, 0) + 37)).isInstance(obj) || (obj instanceof AFg1dSDK)) {
            return obj;
        }
        try {
            if (obj instanceof JSONArray) {
                try {
                    Object[] objArr = {obj.toString()};
                    Map map = AFa1kSDK.e;
                    Object declaredConstructor = map.get(-22273894);
                    if (declaredConstructor == null) {
                        declaredConstructor = ((Class) AFa1kSDK.getMediationNetwork((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, (char) (ImageFormat.getBitsPerPixel(0) + 2134), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 36)).getDeclaredConstructor(String.class);
                        map.put(-22273894, declaredConstructor);
                    }
                    obj = ((Constructor) declaredConstructor).newInstance(objArr);
                    return obj;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            if (obj instanceof JSONObject) {
                return new AFg1dSDK(obj.toString());
            }
            if (obj.equals(getMonetizationNetwork)) {
                return obj;
            }
            try {
                if (obj instanceof Collection) {
                    try {
                        Object[] objArr2 = {(Collection) obj};
                        Map map2 = AFa1kSDK.e;
                        Object declaredConstructor2 = map2.get(1460610771);
                        if (declaredConstructor2 == null) {
                            declaredConstructor2 = ((Class) AFa1kSDK.getMediationNetwork(321 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (2133 - Drawable.resolveOpacity(0, 0)), 36 - TextUtils.getTrimmedLength(""))).getDeclaredConstructor(Collection.class);
                            map2.put(1460610771, declaredConstructor2);
                        }
                        return ((Constructor) declaredConstructor2).newInstance(objArr2);
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th2;
                    }
                }
                if (obj.getClass().isArray()) {
                    try {
                        Object[] objArr3 = {obj};
                        Map map3 = AFa1kSDK.e;
                        Object declaredConstructor3 = map3.get(-1726787512);
                        if (declaredConstructor3 == null) {
                            declaredConstructor3 = ((Class) AFa1kSDK.getMediationNetwork(321 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (2133 - Drawable.resolveOpacity(0, 0)), 37 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).getDeclaredConstructor(Object.class);
                            map3.put(-1726787512, declaredConstructor3);
                        }
                        return ((Constructor) declaredConstructor3).newInstance(objArr3);
                    } catch (Throwable th3) {
                        Throwable cause3 = th3.getCause();
                        if (cause3 != null) {
                            throw cause3;
                        }
                        throw th3;
                    }
                }
                if (obj instanceof Map) {
                    return new AFg1dSDK((Map) obj);
                }
                if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                    return obj;
                }
                if (obj.getClass().getPackage().getName().startsWith("java.")) {
                    return obj.toString();
                }
                return null;
            } catch (Exception unused) {
            }
            return null;
        } catch (AFg1mSDK unused2) {
        }
    }

    public final AFg1dSDK getRevenue(String str, Object obj) throws Throwable {
        if (obj == null) {
            this.getRevenue.remove(str);
            return this;
        }
        if (obj instanceof Number) {
            try {
                Object[] objArr = {Double.valueOf(((Number) obj).doubleValue())};
                Map map = AFa1kSDK.e;
                Object method = map.get(224125176);
                if (method == null) {
                    method = ((Class) AFa1kSDK.getMediationNetwork((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 283, (char) KeyEvent.keyCodeFromString(""), Color.argb(0, 0, 0, 0) + 37)).getMethod("AFAdRevenueData", Double.TYPE);
                    map.put(224125176, method);
                }
                ((Double) ((Method) method).invoke(null, objArr)).getClass();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        LinkedHashMap<String, Object> linkedHashMap = this.getRevenue;
        if (str == null) {
            throw new AFg1mSDK("Names must be non-null");
        }
        linkedHashMap.put(str, obj);
        return this;
    }

    public final String toString() {
        try {
            AFg1eSDK aFg1eSDK = new AFg1eSDK();
            getRevenue(aFg1eSDK);
            return aFg1eSDK.toString();
        } catch (AFg1mSDK unused) {
            return null;
        }
    }

    public final void getRevenue(AFg1eSDK aFg1eSDK) throws AFg1mSDK {
        aFg1eSDK.AFAdRevenueData(AFg1eSDK.AFa1uSDK.EMPTY_OBJECT, "{");
        for (Map.Entry<String, Object> entry : this.getRevenue.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                aFg1eSDK.getMonetizationNetwork();
                aFg1eSDK.getMediationNetwork(key);
                aFg1eSDK.getCurrencyIso4217Code(entry.getValue());
            } else {
                throw new AFg1mSDK("Names must be non-null");
            }
        }
        aFg1eSDK.getMediationNetwork(AFg1eSDK.AFa1uSDK.EMPTY_OBJECT, AFg1eSDK.AFa1uSDK.NONEMPTY_OBJECT, "}");
    }

    public AFg1dSDK(Map map) {
        this();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                this.getRevenue.put(str, AFAdRevenueData(entry.getValue()));
            } else {
                j2b.o("key == null");
                throw null;
            }
        }
    }

    public AFg1dSDK() {
        this.getRevenue = new LinkedHashMap<>();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private AFg1dSDK(String str) throws Throwable {
        try {
            Object[] objArr = {str};
            Map map = AFa1kSDK.e;
            Object declaredConstructor = map.get(1502086856);
            if (declaredConstructor == null) {
                declaredConstructor = ((Class) AFa1kSDK.getMediationNetwork(Color.red(0) + 357, (char) (6866 - View.MeasureSpec.getMode(0)), 37 - TextUtils.indexOf("", "", 0))).getDeclaredConstructor(String.class);
                map.put(1502086856, declaredConstructor);
            }
            this(((Constructor) declaredConstructor).newInstance(objArr));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public static String AFAdRevenueData(Number number) throws Throwable {
        if (number != null) {
            double dDoubleValue = number.doubleValue();
            try {
                Object[] objArr = {Double.valueOf(dDoubleValue)};
                Map map = AFa1kSDK.e;
                Object declaredMethod = map.get(224125176);
                if (declaredMethod == null) {
                    declaredMethod = ((Class) AFa1kSDK.getMediationNetwork(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 285, (char) View.MeasureSpec.makeMeasureSpec(0, 0), 36 - TextUtils.lastIndexOf("", '0', 0, 0))).getDeclaredMethod("AFAdRevenueData", Double.TYPE);
                    map.put(224125176, declaredMethod);
                }
                ((Double) ((Method) declaredMethod).invoke(null, objArr)).getClass();
                if (number.equals(getMediationNetwork)) {
                    return "-0";
                }
                long jLongValue = number.longValue();
                if (dDoubleValue == jLongValue) {
                    return Long.toString(jLongValue);
                }
                return number.toString();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        throw new AFg1mSDK("Number must be non-null");
    }
}

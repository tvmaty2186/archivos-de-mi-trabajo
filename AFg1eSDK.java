package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.v10;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1eSDK {
    private StringBuilder getMediationNetwork = new StringBuilder();
    private final List<AFa1uSDK> AFAdRevenueData = new ArrayList();
    private final String getCurrencyIso4217Code = null;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum AFa1uSDK {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    private void AFAdRevenueData() throws AFg1mSDK {
        if (this.AFAdRevenueData.isEmpty()) {
            return;
        }
        AFa1uSDK revenue = getRevenue();
        if (revenue == AFa1uSDK.EMPTY_ARRAY) {
            AFa1uSDK aFa1uSDK = AFa1uSDK.NONEMPTY_ARRAY;
            List<AFa1uSDK> list = this.AFAdRevenueData;
            list.set(list.size() - 1, aFa1uSDK);
        } else {
            if (revenue == AFa1uSDK.NONEMPTY_ARRAY) {
                this.getMediationNetwork.append(',');
                return;
            }
            if (revenue != AFa1uSDK.DANGLING_KEY) {
                if (revenue != AFa1uSDK.NULL) {
                    throw new AFg1mSDK("Nesting problem");
                }
            } else {
                this.getMediationNetwork.append(":");
                AFa1uSDK aFa1uSDK2 = AFa1uSDK.NONEMPTY_OBJECT;
                List<AFa1uSDK> list2 = this.AFAdRevenueData;
                list2.set(list2.size() - 1, aFa1uSDK2);
            }
        }
    }

    private AFa1uSDK getRevenue() throws AFg1mSDK {
        if (this.AFAdRevenueData.isEmpty()) {
            throw new AFg1mSDK("Nesting problem");
        }
        return (AFa1uSDK) v10.c(1, this.AFAdRevenueData);
    }

    public final AFg1eSDK getCurrencyIso4217Code(Object obj) throws Throwable {
        if (this.AFAdRevenueData.isEmpty()) {
            throw new AFg1mSDK("Nesting problem");
        }
        if (((Class) AFa1kSDK.getMediationNetwork(Color.green(0) + Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, (char) (2132 - ImageFormat.getBitsPerPixel(0)), 37 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).isInstance(obj)) {
            try {
                Object[] objArr = {this};
                Map map = AFa1kSDK.e;
                Object declaredMethod = map.get(1887886649);
                if (declaredMethod == null) {
                    declaredMethod = ((Class) AFa1kSDK.getMediationNetwork(320 - MotionEvent.axisFromString(""), (char) (2133 - TextUtils.indexOf("", "")), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 36)).getDeclaredMethod("getCurrencyIso4217Code", AFg1eSDK.class);
                    map.put(1887886649, declaredMethod);
                }
                ((Method) declaredMethod).invoke(obj, objArr);
                return this;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (obj instanceof AFg1dSDK) {
            ((AFg1dSDK) obj).getRevenue(this);
            return this;
        }
        AFAdRevenueData();
        if (obj == null || (obj instanceof Boolean) || obj == AFg1dSDK.getMonetizationNetwork) {
            this.getMediationNetwork.append(obj);
            return this;
        }
        if (obj instanceof Number) {
            this.getMediationNetwork.append(AFg1dSDK.AFAdRevenueData((Number) obj));
            return this;
        }
        getMediationNetwork(obj.toString());
        return this;
    }

    public final void getMediationNetwork(String str) {
        this.getMediationNetwork.append("\"");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\f') {
                this.getMediationNetwork.append("\\f");
            } else if (cCharAt == '\r') {
                this.getMediationNetwork.append("\\r");
            } else if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        this.getMediationNetwork.append("\\b");
                        break;
                    case '\t':
                        this.getMediationNetwork.append("\\t");
                        break;
                    case '\n':
                        this.getMediationNetwork.append("\\n");
                        break;
                    default:
                        StringBuilder sb = this.getMediationNetwork;
                        if (cCharAt <= 31) {
                            sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        } else {
                            sb.append(cCharAt);
                        }
                        break;
                }
            } else {
                StringBuilder sb2 = this.getMediationNetwork;
                sb2.append('\\');
                sb2.append(cCharAt);
            }
        }
        this.getMediationNetwork.append("\"");
    }

    public final void getMonetizationNetwork() throws AFg1mSDK {
        AFa1uSDK revenue = getRevenue();
        if (revenue == AFa1uSDK.NONEMPTY_OBJECT) {
            this.getMediationNetwork.append(',');
        } else if (revenue != AFa1uSDK.EMPTY_OBJECT) {
            throw new AFg1mSDK("Nesting problem");
        }
        AFa1uSDK aFa1uSDK = AFa1uSDK.DANGLING_KEY;
        List<AFa1uSDK> list = this.AFAdRevenueData;
        list.set(list.size() - 1, aFa1uSDK);
    }

    public final String toString() {
        if (this.getMediationNetwork.length() == 0) {
            return null;
        }
        return this.getMediationNetwork.toString();
    }

    public final AFg1eSDK AFAdRevenueData(AFa1uSDK aFa1uSDK, String str) throws AFg1mSDK {
        if (this.AFAdRevenueData.isEmpty() && this.getMediationNetwork.length() > 0) {
            throw new AFg1mSDK("Nesting problem: multiple top-level roots");
        }
        AFAdRevenueData();
        this.AFAdRevenueData.add(aFa1uSDK);
        this.getMediationNetwork.append(str);
        return this;
    }

    public final AFg1eSDK getMediationNetwork(AFa1uSDK aFa1uSDK, AFa1uSDK aFa1uSDK2, String str) throws AFg1mSDK {
        AFa1uSDK revenue = getRevenue();
        if (revenue != aFa1uSDK2 && revenue != aFa1uSDK) {
            throw new AFg1mSDK("Nesting problem");
        }
        List<AFa1uSDK> list = this.AFAdRevenueData;
        list.remove(list.size() - 1);
        this.getMediationNetwork.append(str);
        return this;
    }
}

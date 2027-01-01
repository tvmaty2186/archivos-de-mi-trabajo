package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFf1ySDK extends AFe1dSDK<Map<String, String>> {
    private final UUID AFKeystoreWrapper;

    @Nullable
    public AFa1ySDK component4;
    private String copy;
    private final boolean copydefault;
    private String equals;
    private final AFd1oSDK hashCode;
    private String toString;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface AFa1ySDK {
        void getCurrencyIso4217Code(Map<String, String> map);

        void getMonetizationNetwork(String str);
    }

    public AFf1ySDK(@NonNull AFc1dSDK aFc1dSDK, @NonNull UUID uuid, @NonNull Uri uri) throws Throwable {
        super(AFe1mSDK.ONELINK, new AFe1mSDK[]{AFe1mSDK.RC_CDN}, aFc1dSDK, uuid.toString());
        this.hashCode = aFc1dSDK.getMediationNetwork();
        this.AFKeystoreWrapper = uuid;
        boolean zBooleanValue = false;
        try {
            if (!AFk1ySDK.getMonetizationNetwork(uri.getHost()) && !AFk1ySDK.getMonetizationNetwork(uri.getPath())) {
                try {
                    Object[] objArr = {uri, aFc1dSDK.i()};
                    Map map = AFa1kSDK.e;
                    Object declaredConstructor = map.get(-1523018365);
                    if (declaredConstructor == null) {
                        declaredConstructor = ((Class) AFa1kSDK.getMediationNetwork(ViewConfiguration.getWindowTouchSlop() >> 8, (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), KeyEvent.keyCodeFromString("") + 37)).getDeclaredConstructor(Uri.class, AFa1oSDK.class);
                        map.put(-1523018365, declaredConstructor);
                    }
                    Object objNewInstance = ((Constructor) declaredConstructor).newInstance(objArr);
                    try {
                        Object method = map.get(1191605722);
                        if (method == null) {
                            method = ((Class) AFa1kSDK.getMediationNetwork(ViewConfiguration.getKeyRepeatDelay() >> 16, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 37 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)))).getMethod("getRevenue", null);
                            map.put(1191605722, method);
                        }
                        Object objInvoke = ((Method) method).invoke(objNewInstance, null);
                        try {
                            Object method2 = map.get(-344076554);
                            if (method2 == null) {
                                method2 = ((Class) AFa1kSDK.getMediationNetwork((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 36, (char) (44102 - View.MeasureSpec.getSize(0)), 50 - TextUtils.getCapsMode("", 0, 0))).getMethod("AFAdRevenueData", null);
                                map.put(-344076554, method2);
                            }
                            boolean zBooleanValue2 = ((Boolean) ((Method) method2).invoke(objInvoke, null)).booleanValue();
                            try {
                                Object method3 = map.get(-1366801308);
                                if (method3 == null) {
                                    method3 = ((Class) AFa1kSDK.getMediationNetwork(37 - Color.green(0), (char) ((-16733114) - Color.rgb(0, 0, 0)), 49 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).getMethod("getMediationNetwork", null);
                                    map.put(-1366801308, method3);
                                }
                                zBooleanValue = ((Boolean) ((Method) method3).invoke(objInvoke, null)).booleanValue();
                                String[] strArrSplit = uri.getPath().split("/");
                                if (zBooleanValue2 && strArrSplit.length == 3) {
                                    this.copy = strArrSplit[1];
                                    this.equals = strArrSplit[2];
                                    this.toString = uri.toString();
                                }
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause == null) {
                                    throw th;
                                }
                                throw cause;
                            }
                        } catch (Throwable th2) {
                            Throwable cause2 = th2.getCause();
                            if (cause2 == null) {
                                throw th2;
                            }
                            throw cause2;
                        }
                    } catch (Throwable th3) {
                        Throwable cause3 = th3.getCause();
                        if (cause3 == null) {
                            throw th3;
                        }
                        throw cause3;
                    }
                } catch (Throwable th4) {
                    Throwable cause4 = th4.getCause();
                    if (cause4 == null) {
                        throw th4;
                    }
                    throw cause4;
                }
            }
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("OneLinkValidator: reflection init failed", e);
        }
        this.copydefault = zBooleanValue;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean a_() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return null;
    }

    public final boolean copy() {
        return this.copydefault;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    public final boolean equals() {
        return (TextUtils.isEmpty(this.copy) || TextUtils.isEmpty(this.equals) || this.copy.equals(MBridgeConstans.DYNAMIC_VIEW_WX_APP)) ? false : true;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFd1nSDK<Map<String, String>> getCurrencyIso4217Code(@NonNull String str) {
        AFd1oSDK aFd1oSDK = this.hashCode;
        return (AFd1nSDK) AFd1oSDK.getMediationNetwork(new Object[]{aFd1oSDK, this.copy, this.equals, this.AFKeystoreWrapper, str}, -2120902181, 2120902181, System.identityHashCode(aFd1oSDK));
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final void getMediationNetwork() {
        ResponseNetwork responseNetwork;
        super.getMediationNetwork();
        AFa1ySDK aFa1ySDK = this.component4;
        if (aFa1ySDK != null) {
            if (this.getMediationNetwork == AFe1rSDK.SUCCESS && (responseNetwork = ((AFe1dSDK) this).component2) != null) {
                aFa1ySDK.getCurrencyIso4217Code((Map) responseNetwork.getBody());
                return;
            }
            Throwable thComponent1 = component1();
            if (!(thComponent1 instanceof ParsingException)) {
                String str = this.toString;
                aFa1ySDK.getMonetizationNetwork(str != null ? str : "Can't get OneLink data");
            } else if (((ParsingException) thComponent1).getRawResponse().isSuccessful()) {
                aFa1ySDK.getMonetizationNetwork("Can't parse one link data");
            } else {
                String str2 = this.toString;
                aFa1ySDK.getMonetizationNetwork(str2 != null ? str2 : "Can't get OneLink data");
            }
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 3000L;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }
}

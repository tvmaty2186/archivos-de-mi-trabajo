package com.appsflyer.internal;

import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class AFf1rSDK extends AFe1dSDK<String> {
    private static final AFe1mSDK[] AFLogger = {AFe1mSDK.DLSDK, AFe1mSDK.ONELINK, AFe1mSDK.REGISTER};
    private final AFf1dSDK AFInAppEventType;
    private final AFc1iSDK AFKeystoreWrapper;
    public final AFh1rSDK component4;
    private final AFf1oSDK copy;

    @NonNull
    private final AFc1pSDK copydefault;
    protected final AFg1qSDK equals;
    private final AFe1zSDK hashCode;
    protected final AFc1qSDK toString;

    public AFf1rSDK(@NonNull AFh1rSDK aFh1rSDK, @NonNull AFc1dSDK aFc1dSDK, String str) {
        super(aFh1rSDK.getMonetizationNetwork(), new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, aFc1dSDK, str);
        this.component4 = aFh1rSDK;
        this.hashCode = aFc1dSDK.AFKeystoreWrapper();
        this.toString = aFc1dSDK.component1();
        this.copy = aFc1dSDK.component3();
        this.AFKeystoreWrapper = aFc1dSDK.AFLogger();
        this.copydefault = aFc1dSDK.getMonetizationNetwork();
        this.equals = aFc1dSDK.component2();
        this.AFInAppEventType = aFc1dSDK.force();
        for (AFe1mSDK aFe1mSDK : AFLogger) {
            if (this.getCurrencyIso4217Code == aFe1mSDK) {
                return;
            }
        }
        int i2 = this.component4.component2;
        AFe1mSDK aFe1mSDK2 = this.getCurrencyIso4217Code;
        if (i2 > 0) {
            this.AFAdRevenueData.add(AFe1mSDK.CONVERSION);
        } else {
            AFe1mSDK aFe1mSDK3 = AFe1mSDK.CONVERSION;
            if (aFe1mSDK2 != aFe1mSDK3) {
                this.getRevenue.add(aFe1mSDK3);
            }
        }
    }

    public void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        this.equals.getMonetizationNetwork(aFh1rSDK);
    }

    public void component2(AFh1rSDK aFh1rSDK) {
        this.equals.AFAdRevenueData(aFh1rSDK);
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return this.component4.getMediationNetwork;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public boolean copydefault() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0155  */
    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFd1nSDK<String> getCurrencyIso4217Code(@NonNull String str) {
        double d;
        JSONObject jSONObject;
        String string;
        String str2;
        Exception exc;
        String strReplaceAll;
        String str3;
        getMonetizationNetwork(this.component4);
        if (this.component4.getRevenue.containsKey("meta")) {
            try {
                d = this.copy.getRevenue.getMonetizationNetwork.getMonetizationNetwork.getRevenue.getMediationNetwork;
            } catch (NullPointerException unused) {
                d = 1.0d;
            }
            if (AFh1rSDK.AFAdRevenueData(d)) {
                this.component4.getRevenue.remove("meta");
            }
        }
        AFd1nSDK<String> aFd1nSDKAFAdRevenueData = ((AFe1dSDK) this).component1.AFAdRevenueData(this.component4, str, this.AFKeystoreWrapper);
        Map<String, Object> map = this.component4.getRevenue;
        try {
            jSONObject = new JSONObject(map);
            try {
                string = jSONObject.toString();
                try {
                    if (string == null) {
                        throw new NullPointerException("JSON toString of eventParams map returns null");
                    }
                    strReplaceAll = string.replaceAll("\\p{C}", "*Non-printing character*");
                    str2 = strReplaceAll;
                    str3 = string != null ? string : "";
                    if (str2.equals(str3)) {
                        str2 = str3;
                    } else {
                        AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Payload contains non-printing characters");
                        try {
                            jSONObject = new JSONObject(str2);
                        } catch (JSONException e) {
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Couldn't parse the payload to a json object", e);
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(this);
                    sb.append(": preparing data: ");
                    AFh1ySDK.getRevenue(sb.toString(), jSONObject);
                    this.areAllFieldsValid.getCurrencyIso4217Code(aFd1nSDKAFAdRevenueData != null ? aFd1nSDKAFAdRevenueData.getCurrencyIso4217Code.AFAdRevenueData : null, str2);
                    return aFd1nSDKAFAdRevenueData;
                } catch (NullPointerException e2) {
                    e = e2;
                    AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "JSONObject return null String object. Trying to create AFJsonObject.", e);
                    try {
                        Object[] objArr = {map};
                        Map map2 = AFa1kSDK.e;
                        Object method = map2.get(-2021397147);
                        if (method == null) {
                            method = ((Class) AFa1kSDK.getMediationNetwork(196 - View.MeasureSpec.getSize(0), (char) View.MeasureSpec.getMode(0), KeyEvent.keyCodeFromString("") + 37)).getMethod("getMonetizationNetwork", Map.class);
                            map2.put(-2021397147, method);
                        }
                        String str4 = (String) ((Method) method).invoke(null, objArr);
                        try {
                            if (str4 == null) {
                                throw new NullPointerException("JSON toString of eventParams map returns null");
                            }
                            strReplaceAll = str4.replaceAll("\\p{C}", "*Non-printing character*");
                            string = str4;
                        } catch (NullPointerException e3) {
                            e = e3;
                            string = str4;
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFJsonObject return null String object.", e);
                            str2 = "";
                        } catch (Exception e4) {
                            exc = e4;
                            string = str4;
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: reflection init failed.", exc, false, false, true);
                            str2 = "";
                        } catch (Throwable th) {
                            th = th;
                            string = str4;
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Unexpected error", th);
                            str2 = "";
                        }
                    } catch (Throwable th2) {
                        try {
                            Throwable cause = th2.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        } catch (NullPointerException e5) {
                            e = e5;
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFJsonObject return null String object.", e);
                            str2 = "";
                            if (string != null) {
                            }
                            if (str2.equals(str3)) {
                                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Payload contains non-printing characters");
                                jSONObject = new JSONObject(str2);
                            } else {
                                str2 = str3;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this);
                            sb2.append(": preparing data: ");
                            AFh1ySDK.getRevenue(sb2.toString(), jSONObject);
                            this.areAllFieldsValid.getCurrencyIso4217Code(aFd1nSDKAFAdRevenueData != null ? aFd1nSDKAFAdRevenueData.getCurrencyIso4217Code.AFAdRevenueData : null, str2);
                            return aFd1nSDKAFAdRevenueData;
                        } catch (Exception e6) {
                            exc = e6;
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: reflection init failed.", exc, false, false, true);
                            str2 = "";
                            if (string != null) {
                            }
                            if (str2.equals(str3)) {
                                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Payload contains non-printing characters");
                                jSONObject = new JSONObject(str2);
                            } else {
                                str2 = str3;
                            }
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this);
                            sb3.append(": preparing data: ");
                            AFh1ySDK.getRevenue(sb3.toString(), jSONObject);
                            this.areAllFieldsValid.getCurrencyIso4217Code(aFd1nSDKAFAdRevenueData != null ? aFd1nSDKAFAdRevenueData.getCurrencyIso4217Code.AFAdRevenueData : null, str2);
                            return aFd1nSDKAFAdRevenueData;
                        } catch (Throwable th3) {
                            th = th3;
                            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Unexpected error", th);
                            str2 = "";
                            if (string != null) {
                            }
                            if (str2.equals(str3)) {
                                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Payload contains non-printing characters");
                                jSONObject = new JSONObject(str2);
                            } else {
                                str2 = str3;
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(this);
                            sb4.append(": preparing data: ");
                            AFh1ySDK.getRevenue(sb4.toString(), jSONObject);
                            this.areAllFieldsValid.getCurrencyIso4217Code(aFd1nSDKAFAdRevenueData != null ? aFd1nSDKAFAdRevenueData.getCurrencyIso4217Code.AFAdRevenueData : null, str2);
                            return aFd1nSDKAFAdRevenueData;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Unexpected error", th);
                    str2 = "";
                    if (string != null) {
                    }
                    if (str2.equals(str3)) {
                        AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Payload contains non-printing characters");
                        jSONObject = new JSONObject(str2);
                    } else {
                        str2 = str3;
                    }
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this);
                    sb5.append(": preparing data: ");
                    AFh1ySDK.getRevenue(sb5.toString(), jSONObject);
                    this.areAllFieldsValid.getCurrencyIso4217Code(aFd1nSDKAFAdRevenueData != null ? aFd1nSDKAFAdRevenueData.getCurrencyIso4217Code.AFAdRevenueData : null, str2);
                    return aFd1nSDKAFAdRevenueData;
                }
            } catch (NullPointerException e7) {
                e = e7;
                string = null;
            } catch (Throwable th5) {
                th = th5;
                string = null;
            }
        } catch (NullPointerException e8) {
            e = e8;
            jSONObject = null;
            string = null;
        } catch (Throwable th6) {
            th = th6;
            jSONObject = null;
            string = null;
        }
    }

    public void getMediationNetwork(AFh1rSDK aFh1rSDK) {
        this.equals.AFAdRevenueData(aFh1rSDK.getRevenue);
    }

    public void getMonetizationNetwork(AFh1rSDK aFh1rSDK) {
        try {
            try {
                getRevenue(aFh1rSDK);
                getMediationNetwork(aFh1rSDK);
                AFAdRevenueData(aFh1rSDK);
                getCurrencyIso4217Code(aFh1rSDK);
                component2(aFh1rSDK);
            } catch (Throwable th) {
                AFLogger.INSTANCE.e(AFg1cSDK.QUEUE, "Error while collecting payload params", th, true, true, false);
            }
            if (aFh1rSDK.getCurrencyIso4217Code()) {
                aFh1rSDK.getCurrencyIso4217Code((Map<String, ?>) ((AFe1dSDK) this).component3.getMonetizationNetwork(aFh1rSDK.getRevenue));
                aFh1rSDK.getCurrencyIso4217Code((Map<String, ?>) ((AFe1dSDK) this).component3.getMediationNetwork(aFh1rSDK.getRevenue));
                if (this.copydefault.getCurrencyIso4217Code("com.appsflyer.security.enable")) {
                    AFf1gSDK.getCurrencyIso4217Code(aFh1rSDK);
                }
            }
            if (aFh1rSDK.component2()) {
                aFh1rSDK.getCurrencyIso4217Code((Map<String, ?>) ((AFe1dSDK) this).component3.getMonetizationNetwork());
            }
            Set<AFe1mSDK> set = this.getRevenue;
            boolean z = set.contains(AFe1mSDK.LAUNCH) || set.contains(AFe1mSDK.CONVERSION);
            if (component2() && z) {
                aFh1rSDK.getCurrencyIso4217Code(this.toString.AFAdRevenueData("appsFlyerCount", 0));
            }
            if (aFh1rSDK.areAllFieldsValid()) {
                Map<String, Object> mapAFAdRevenueData = AFj1dSDK.AFAdRevenueData(aFh1rSDK.getRevenue);
                AFe1zSDK aFe1zSDK = this.hashCode;
                AFe1xSDK aFe1xSDK = new AFe1xSDK(aFe1zSDK.getMonetizationNetwork(), aFe1zSDK.getMediationNetwork(), AFe1zSDK.getCurrencyIso4217Code() ? AFe1wSDK.DEFAULT : AFe1wSDK.API);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", aFe1xSDK.getRevenue);
                AFe1wSDK aFe1wSDK = aFe1xSDK.getMonetizationNetwork;
                if (aFe1wSDK != AFe1wSDK.DEFAULT) {
                    jSONObject.put(TJAdUnitConstants.String.METHOD, aFe1wSDK.getMediationNetwork);
                }
                String str = aFe1xSDK.getCurrencyIso4217Code;
                if (str != null && !StringsKt.V(str)) {
                    jSONObject.put(RequestParameters.PREFIX, aFe1xSDK.getCurrencyIso4217Code);
                }
                mapAFAdRevenueData.put("host", jSONObject);
            }
            if (this.copydefault.getCurrencyIso4217Code("AF_PREINSTALL_DISABLED")) {
                AFj1dSDK.AFAdRevenueData(aFh1rSDK.getRevenue).put("preinstall_disabled", Boolean.TRUE);
            }
            this.AFInAppEventType.getMonetizationNetwork(aFh1rSDK.getRevenue, aFh1rSDK.getMonetizationNetwork());
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1cSDK.QUEUE, "Error while preparing to send event", th2, true, true, false);
        }
    }

    public void getRevenue(AFh1rSDK aFh1rSDK) {
        this.equals.getRevenue(aFh1rSDK);
    }

    public AFf1rSDK(@NonNull AFh1rSDK aFh1rSDK, @NonNull AFc1dSDK aFc1dSDK) {
        this(aFh1rSDK, aFc1dSDK, null);
    }

    public void getCurrencyIso4217Code(AFh1rSDK aFh1rSDK) {
        this.equals.getCurrencyIso4217Code(aFh1rSDK);
    }
}

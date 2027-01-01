package com.appsflyer.internal;

import android.content.Context;
import android.media.AudioTrack;
import android.os.Build;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.j2b;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFf1tSDK extends AFf1rSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = -1614924401;
    private static int AFKeystoreWrapper = 1;
    private static int AFLogger;
    private final AFc1iSDK copy;
    private final AFc1pSDK copydefault;
    private final String hashCode;
    private final AFg1qSDK registerClient;

    public AFf1tSDK(@NonNull String str, @NonNull AFc1dSDK aFc1dSDK) {
        super(new AFg1wSDK(), aFc1dSDK, str);
        this.copydefault = aFc1dSDK.getMonetizationNetwork();
        this.copy = aFc1dSDK.AFLogger();
        this.hashCode = str;
        this.registerClient = aFc1dSDK.component2();
    }

    private static void a(int i2, int i3, int i4, String str, boolean z, Object[] objArr) {
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1iSDK aFk1iSDK = new AFk1iSDK();
        char[] cArr2 = new char[i3];
        aFk1iSDK.getMediationNetwork = 0;
        while (true) {
            int i5 = aFk1iSDK.getMediationNetwork;
            if (i5 >= i3) {
                break;
            }
            char c = cArr[i5];
            aFk1iSDK.getRevenue = c;
            char c2 = (char) (c + i4);
            cArr2[i5] = c2;
            cArr2[i5] = (char) (c2 - ((int) (((long) AFInAppEventParameterName) ^ (-549369680763144884L))));
            aFk1iSDK.getMediationNetwork = i5 + 1;
        }
        if (i2 > 0) {
            $10 = ($11 + 51) % 128;
            aFk1iSDK.getCurrencyIso4217Code = i2;
            char[] cArr3 = new char[i3];
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i6 = aFk1iSDK.getCurrencyIso4217Code;
            System.arraycopy(cArr3, 0, cArr2, i3 - i6, i6);
            int i7 = aFk1iSDK.getCurrencyIso4217Code;
            System.arraycopy(cArr3, i7, cArr2, 0, i3 - i7);
        }
        if (z) {
            int i8 = ($11 + 71) % 128;
            $10 = i8;
            char[] cArr4 = new char[i3];
            aFk1iSDK.getMediationNetwork = 0;
            $11 = (i8 + 53) % 128;
            while (true) {
                int i9 = aFk1iSDK.getMediationNetwork;
                if (i9 >= i3) {
                    break;
                }
                cArr4[i9] = cArr2[(i3 - i9) - 1];
                aFk1iSDK.getMediationNetwork = i9 + 1;
            }
            cArr2 = cArr4;
        }
        String str2 = new String(cArr2);
        int i10 = $11 + 5;
        $10 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private void equals() {
        getCurrencyIso4217Code(new Object[]{this}, -785503422, 785503422, System.identityHashCode(this));
    }

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i2, int i3, int i4) {
        AFc1qSDK aFc1qSDK;
        boolean z = false;
        AFf1tSDK aFf1tSDK = (AFf1tSDK) objArr[0];
        int i5 = AFLogger + 43;
        AFKeystoreWrapper = i5 % 128;
        if (i5 % 2 == 0) {
            aFc1qSDK = ((AFf1rSDK) aFf1tSDK).toString;
        } else {
            aFc1qSDK = ((AFf1rSDK) aFf1tSDK).toString;
            z = true;
        }
        aFc1qSDK.AFAdRevenueData("sentRegisterRequestToAF", z);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        return null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        AFKeystoreWrapper = (AFLogger + 89) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void component2(AFh1rSDK aFh1rSDK) {
        int i2 = AFKeystoreWrapper + 73;
        AFLogger = i2 % 128;
        int i3 = i2 % 2;
        AFc1pSDK aFc1pSDK = this.copydefault;
        if (i3 != 0) {
            aFc1pSDK.component3();
            throw null;
        }
        String strComponent3 = aFc1pSDK.component3();
        if (strComponent3 != null) {
            aFh1rSDK.getMonetizationNetwork("advertiserId", strComponent3);
            AFLogger = (AFKeystoreWrapper + 37) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        AFLogger = (AFKeystoreWrapper + 89) % 128;
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final void getMediationNetwork() {
        AFKeystoreWrapper = (AFLogger + 7) % 128;
        super.getMediationNetwork();
        ResponseNetwork responseNetwork = ((AFe1dSDK) this).component2;
        if (responseNetwork == null || !responseNetwork.isSuccessful()) {
            return;
        }
        AFLogger = (AFKeystoreWrapper + 103) % 128;
        getCurrencyIso4217Code(new Object[]{this}, -785503422, 785503422, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getMonetizationNetwork(AFh1rSDK aFh1rSDK) {
        int i2 = AFKeystoreWrapper + 83;
        AFLogger = i2 % 128;
        if (i2 % 2 != 0) {
            super.getMonetizationNetwork(aFh1rSDK);
            Context context = this.copy.getRevenue;
            AFa1tSDK.getRevenue();
            throw null;
        }
        super.getMonetizationNetwork(aFh1rSDK);
        Context context2 = this.copy.getRevenue;
        AFa1tSDK revenue = AFa1tSDK.getRevenue();
        if (context2 == null) {
            j2b.h("Context is not provided, can't send register request");
            return;
        }
        if (revenue.getMediationNetwork()) {
            AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
            j2b.h("CustomerUserId not set, register is not sent");
            return;
        }
        try {
            aFh1rSDK.getMonetizationNetwork("app_version_code", Integer.toString(this.copydefault.n_().versionCode));
            aFh1rSDK.getMonetizationNetwork("app_version_name", this.copydefault.n_().versionName);
            aFh1rSDK.getMonetizationNetwork("app_name", context2.getPackageManager().getApplicationLabel(this.copydefault.n_().applicationInfo).toString());
            aFh1rSDK.getMonetizationNetwork("installDate", AFa1tSDK.getMediationNetwork(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), this.copydefault.n_().firstInstallTime));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting application version info.", th);
        }
        this.registerClient.getMediationNetwork(aFh1rSDK.getRevenue);
        aFh1rSDK.getRevenue.remove("ivc");
        String strAFAdRevenueData = AFa1tSDK.AFAdRevenueData();
        if (strAFAdRevenueData != null) {
            aFh1rSDK.getMonetizationNetwork("appUserId", strAFAdRevenueData);
        }
        try {
            aFh1rSDK.getMonetizationNetwork("model", Build.MODEL);
            Object[] objArr = new Object[1];
            a(5 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), ExpandableListView.getPackedPositionChild(0L) + 6, 299 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "\ufffb\u000b\ufffa\u0007�", false, objArr);
            aFh1rSDK.getMonetizationNetwork(((String) objArr[0]).intern(), Build.BRAND);
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting device brand and model.", th2);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            aFh1rSDK.getMonetizationNetwork(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        }
        AFb1mSDK aFb1mSDKL_ = AFb1jSDK.l_(context2.getContentResolver());
        if (aFb1mSDKL_ != null) {
            AFLogger = (AFKeystoreWrapper + 75) % 128;
            aFh1rSDK.getMonetizationNetwork("amazon_aid", aFb1mSDKL_.getRevenue);
            aFh1rSDK.getMonetizationNetwork("amazon_aid_limit", String.valueOf(aFb1mSDKL_.getCurrencyIso4217Code));
        }
        aFh1rSDK.getMonetizationNetwork("devkey", ((AFe1dSDK) this).component3.getCurrencyIso4217Code());
        aFh1rSDK.getMonetizationNetwork("uid", AFb1iSDK.getMediationNetwork(this.copydefault.getMediationNetwork));
        aFh1rSDK.getMonetizationNetwork("af_gcm_token", this.hashCode);
        aFh1rSDK.getMonetizationNetwork("launch_counter", Integer.toString(((AFf1rSDK) this).toString.AFAdRevenueData("appsFlyerCount", 0)));
        aFh1rSDK.getMonetizationNetwork(ServiceProvider.NAMED_SDK, Integer.toString(Build.VERSION.SDK_INT));
        String strComponent2 = this.copydefault.component2();
        if (strComponent2 != null) {
            AFKeystoreWrapper = (AFLogger + 109) % 128;
            aFh1rSDK.getMonetizationNetwork(AppsFlyerProperties.CHANNEL, strComponent2);
        }
        int i3 = AFLogger + 13;
        AFKeystoreWrapper = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 72 / 0;
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getRevenue(AFh1rSDK aFh1rSDK) {
        int i2 = AFLogger + 103;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getCurrencyIso4217Code(AFh1rSDK aFh1rSDK) {
        AFKeystoreWrapper = (AFLogger + 107) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getMediationNetwork(AFh1rSDK aFh1rSDK) {
        int i2 = AFKeystoreWrapper + 67;
        AFLogger = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
    }
}

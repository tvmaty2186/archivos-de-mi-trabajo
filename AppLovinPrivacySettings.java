package com.applovin.sdk;

import android.content.Context;
import androidx.annotation.Nullable;
import com.applovin.impl.q0;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.p;
import com.applovin.impl.u7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppLovinPrivacySettings {
    @Nullable
    public static Boolean getAdditionalConsentStatus(int i2) {
        l lVarF = u7.f();
        if (lVarF != null) {
            return lVarF.t0().a(i2);
        }
        p.h("AppLovinPrivacySettings", "Unable to retrieve additional consent status");
        return null;
    }

    @Nullable
    public static Boolean getPurposeConsentStatus(int i2) {
        l lVarF = u7.f();
        if (lVarF != null) {
            return lVarF.t0().b(i2);
        }
        p.h("AppLovinPrivacySettings", "Unable to retrieve purpose consent status");
        return null;
    }

    @Nullable
    public static Boolean getSpecialFeatureOptInStatus(int i2) {
        l lVarF = u7.f();
        if (lVarF != null) {
            return lVarF.t0().c(i2);
        }
        p.h("AppLovinPrivacySettings", "Unable to retrieve special feature opt in status");
        return null;
    }

    @Nullable
    public static Boolean getTcfVendorConsentStatus(int i2) {
        l lVarF = u7.f();
        if (lVarF != null) {
            return lVarF.t0().d(i2);
        }
        p.h("AppLovinPrivacySettings", "Unable to retrieve TCF vendor consent status");
        return null;
    }

    @Deprecated
    public static boolean hasUserConsent(Context context) {
        Boolean boolB = q0.b().b(context);
        if (boolB != null) {
            return boolB.booleanValue();
        }
        return false;
    }

    @Deprecated
    public static boolean isDoNotSell(Context context) {
        Boolean boolB = q0.a().b(context);
        if (boolB != null) {
            return boolB.booleanValue();
        }
        return false;
    }

    @Deprecated
    public static boolean isDoNotSellSet(Context context) {
        return q0.a().b(context) != null;
    }

    @Deprecated
    public static boolean isUserConsentSet(Context context) {
        return q0.b().b(context) != null;
    }

    @Deprecated
    public static void setDoNotSell(boolean z, Context context) {
        p.g("AppLovinPrivacySettings", "setDoNotSell()");
        if (q0.a(z, context)) {
            AppLovinSdk.getInstance(context).reinitialize(null, Boolean.valueOf(z));
        }
    }

    @Deprecated
    public static void setHasUserConsent(boolean z, Context context) {
        p.g("AppLovinPrivacySettings", "setHasUserConsent()");
        if (q0.b(z, context)) {
            AppLovinSdk.getInstance(context).reinitialize(Boolean.valueOf(z), null);
        }
    }

    public static boolean isDoNotSellSet() {
        return isDoNotSellSet(l.p());
    }

    public static boolean isUserConsentSet() {
        return isUserConsentSet(l.p());
    }

    public static boolean hasUserConsent() {
        return hasUserConsent(l.p());
    }

    public static boolean isDoNotSell() {
        return isDoNotSell(l.p());
    }

    public static void setDoNotSell(boolean z) {
        setDoNotSell(z, l.p());
    }

    public static void setHasUserConsent(boolean z) {
        setHasUserConsent(z, l.p());
    }
}

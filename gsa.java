package defpackage;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MetaData;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gsa {
    public static AdError a(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        int i2;
        int i3 = fsa.b[unityAdsInitializationError.ordinal()];
        if (i3 == 1) {
            i2 = Sdk.SDKError.Reason.MRAID_ERROR_VALUE;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? 300 : 303;
        } else {
            i2 = Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE;
        }
        return new AdError(i2, str, "com.unity3d.ads");
    }

    public static AdError b(UnityAds.UnityAdsLoadError unityAdsLoadError, String str) {
        int i2;
        int i3 = fsa.c[unityAdsLoadError.ordinal()];
        if (i3 == 1) {
            i2 = TTAdConstant.MATE_IS_NULL_CODE;
        } else if (i3 == 2) {
            i2 = TTAdConstant.AD_ID_IS_NULL_CODE;
        } else if (i3 == 3) {
            i2 = TTAdConstant.DEEPLINK_UNAVAILABLE_CODE;
        } else if (i3 != 4) {
            i2 = i3 != 5 ? 400 : TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE;
        } else {
            i2 = 404;
        }
        return new AdError(i2, str, "com.unity3d.ads");
    }

    public static AdError c(UnityAds.UnityAdsShowError unityAdsShowError, String str) {
        int i2;
        switch (fsa.d[unityAdsShowError.ordinal()]) {
            case 1:
                i2 = 501;
                break;
            case 2:
                i2 = 502;
                break;
            case 3:
                i2 = 503;
                break;
            case 4:
                i2 = 504;
                break;
            case 5:
                i2 = 505;
                break;
            case 6:
                i2 = 506;
                break;
            case 7:
                i2 = 507;
                break;
            case 8:
                i2 = 508;
                break;
            default:
                i2 = 500;
                break;
        }
        return new AdError(i2, str, "com.unity3d.ads");
    }

    public static void d(RequestConfiguration requestConfiguration, MetaData metaData) {
        int tagForChildDirectedTreatment = requestConfiguration.getTagForChildDirectedTreatment();
        int tagForUnderAgeOfConsent = requestConfiguration.getTagForUnderAgeOfConsent();
        if (tagForChildDirectedTreatment == 1 || tagForUnderAgeOfConsent == 1 || !(tagForChildDirectedTreatment == 0 || tagForUnderAgeOfConsent == 0)) {
            metaData.set("user.nonbehavioral", Boolean.TRUE);
        } else {
            metaData.set("user.nonbehavioral", Boolean.FALSE);
        }
        metaData.commit();
    }
}

package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.applovin.mediation.adapters.unityads.BuildConfig;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.google.ads.mediation.unity.UnityAdsAdapterUtils$ConsentResult;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class msa {
    public static msa a;

    public final void a(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        UnityAdsAdapterUtils$ConsentResult unityAdsAdapterUtils$ConsentResult;
        if (UnityAds.isInitialized()) {
            iUnityAdsInitializationListener.onInitializationComplete();
            return;
        }
        String string = "";
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int i2 = -1;
        try {
            i2 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused) {
        }
        if (i2 != 1) {
            unityAdsAdapterUtils$ConsentResult = UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
        } else {
            try {
                string = defaultSharedPreferences.getString("IABTCF_AddtlConsent", "");
            } catch (ClassCastException unused2) {
            }
            if (TextUtils.isEmpty(string)) {
                unityAdsAdapterUtils$ConsentResult = UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
            } else {
                String strValueOf = String.valueOf(UnityMediationAdapter.AD_TECHNOLOGY_PROVIDER_ID);
                String[] strArrSplit = string.split("~");
                try {
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    if (i3 == 1) {
                        unityAdsAdapterUtils$ConsentResult = (strArrSplit.length != 1 && strArrSplit.length == 2 && Arrays.asList(strArrSplit[1].split("\\.")).contains(strValueOf)) ? UnityAdsAdapterUtils$ConsentResult.TRUE : UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
                    } else if (i3 < 2 || strArrSplit.length < 3) {
                        unityAdsAdapterUtils$ConsentResult = UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
                    } else {
                        String[] strArrSplit2 = strArrSplit[2].split("\\.");
                        if (!strArrSplit2[0].equals("dv")) {
                            unityAdsAdapterUtils$ConsentResult = UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
                        } else if (Arrays.asList(strArrSplit[1].split("\\.")).contains(strValueOf)) {
                            unityAdsAdapterUtils$ConsentResult = UnityAdsAdapterUtils$ConsentResult.TRUE;
                        } else {
                            unityAdsAdapterUtils$ConsentResult = Arrays.asList(strArrSplit2).contains(strValueOf) ? UnityAdsAdapterUtils$ConsentResult.FALSE : UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
                        }
                    }
                } catch (Exception unused3) {
                    unityAdsAdapterUtils$ConsentResult = UnityAdsAdapterUtils$ConsentResult.UNKNOWN;
                }
            }
        }
        if (unityAdsAdapterUtils$ConsentResult == UnityAdsAdapterUtils$ConsentResult.TRUE) {
            MetaData metaData = new MetaData(context);
            metaData.set("gdpr.consent", Boolean.TRUE);
            metaData.commit();
        } else if (unityAdsAdapterUtils$ConsentResult == UnityAdsAdapterUtils$ConsentResult.FALSE) {
            MetaData metaData2 = new MetaData(context);
            metaData2.set("gdpr.consent", Boolean.FALSE);
            metaData2.commit();
        }
        MediationMetaData mediationMetaData = new MediationMetaData(context);
        mediationMetaData.setName(MolocoMediationAdapter.MEDIATION_PLATFORM_NAME);
        mediationMetaData.setVersion(UnityAds.getVersion());
        mediationMetaData.set("adapter_version", BuildConfig.VERSION_NAME);
        mediationMetaData.commit();
        UnityAds.initialize(context, str, false, iUnityAdsInitializationListener);
    }
}

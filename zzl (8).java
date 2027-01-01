package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzl {
    private final zzam zza;
    private final Context zzb;

    public zzl(Application application, zzam zzamVar) {
        this.zza = zzamVar;
        this.zzb = application.getApplicationContext();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void zza(Map map) {
        String str;
        String str2;
        Object objZza;
        zzam zzamVar = this.zza;
        if (zzamVar.zzd()) {
            zzamVar.zzb(this.zzb);
            Integer num = (Integer) map.get("IABTCF_gdprApplies");
            HashMap map2 = new HashMap();
            for (String str3 : map.keySet()) {
                if (!str3.equals("IABTCF_gdprApplies")) {
                    switch (str3.hashCode()) {
                        case -1926457382:
                            if (str3.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_personalization_signals";
                                str2 = "AD_PERSONALIZATION";
                            }
                            break;
                        case -142866440:
                            if (str3.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus")) {
                                str = "google_analytics_default_allow_analytics_storage";
                                str2 = "ANALYTICS_STORAGE";
                            }
                            break;
                        case 1068702385:
                            if (str3.equals("UMP_CoMoAdStoragePurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_storage";
                                str2 = "AD_STORAGE";
                            }
                            break;
                        case 1479307131:
                            if (str3.equals("UMP_CoMoAdUserDataPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_user_data";
                                str2 = "AD_USER_DATA";
                            }
                            break;
                        default:
                            continue;
                    }
                    int iIntValue = ((Integer) map.get(str3)).intValue();
                    if (iIntValue == 1) {
                        map2.put(str2, "GRANTED");
                    } else if (iIntValue == 2) {
                        map2.put(str2, "DENIED");
                    } else if (iIntValue == 5 && (objZza = zzamVar.zza(str)) != null) {
                        if (objZza instanceof Boolean) {
                            map2.put(str2, true != ((Boolean) objZza).booleanValue() ? "DENIED" : "GRANTED");
                        } else if ((objZza instanceof String) && objZza.equals("eu_consent_policy") && (str2.equals("AD_PERSONALIZATION") || str2.equals("AD_USER_DATA"))) {
                            if (num != null) {
                                map2.put(str2, num.intValue() == 1 ? "DENIED" : "GRANTED");
                            }
                        }
                    }
                }
            }
            zzamVar.zzc(map2);
        }
    }
}

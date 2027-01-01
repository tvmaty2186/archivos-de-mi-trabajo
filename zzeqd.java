package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventParameters;
import defpackage.k5c;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzeqd implements zzend {
    private static Bundle zzd(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        return !TextUtils.isEmpty(zzflqVar.zzv.optString("pubid", ""));
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        JSONObject jSONObject = zzflqVar.zzv;
        String strOptString = jSONObject.optString("pubid", "");
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        zzfmi zzfmiVar = new zzfmi();
        zzfmiVar.zzA(zzfmjVar);
        zzfmiVar.zzg(strOptString);
        zzfmiVar.zzy(true);
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfmjVar.zzd;
        Bundle bundleZzd = zzd(zzmVar.zzm);
        Bundle bundleZzd2 = zzd(bundleZzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        bundleZzd2.putInt("gw", 1);
        String strOptString2 = jSONObject.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundleZzd2.putString("mad_hac", strOptString2);
        }
        String strOptString3 = jSONObject.optString("adJson", null);
        if (strOptString3 != null) {
            bundleZzd2.putString("_ad", strOptString3);
        }
        bundleZzd2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = zzflqVar.zzD;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundleZzd2.putString(next, strOptString4);
            }
        }
        bundleZzd.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundleZzd2);
        zzfmiVar.zza(new com.google.android.gms.ads.internal.client.zzm(zzmVar.zza, zzmVar.zzb, bundleZzd2, zzmVar.zzd, zzmVar.zze, zzmVar.zzf, zzmVar.zzg, zzmVar.zzh, zzmVar.zzi, zzmVar.zzj, zzmVar.zzk, zzmVar.zzl, bundleZzd, zzmVar.zzn, zzmVar.zzo, zzmVar.zzp, zzmVar.zzq, zzmVar.zzr, zzmVar.zzs, zzmVar.zzt, zzmVar.zzu, zzmVar.zzv, zzmVar.zzw, zzmVar.zzx, zzmVar.zzy, zzmVar.zzz, zzmVar.zzA, zzmVar.zzB));
        zzfmiVar.zzz(zzflqVar.zzaK);
        zzfmj zzfmjVarZzB = zzfmiVar.zzB();
        Bundle bundle = new Bundle();
        zzflt zzfltVar = zzfmbVar.zzb.zzb;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList<>(zzfltVar.zza));
        bundle2.putInt("refresh_interval", zzfltVar.zzc);
        bundle2.putString("gws_query_id", zzfltVar.zzb);
        bundle.putBundle("parent_common_config", bundle2);
        Bundle bundleF = k5c.f("initial_ad_unit_id", zzfmjVar.zzg);
        bundleF.putString("allocation_id", zzflqVar.zzw);
        bundleF.putString("ad_source_name", zzflqVar.zzF);
        bundleF.putStringArrayList("click_urls", new ArrayList<>(zzflqVar.zzc));
        bundleF.putStringArrayList("imp_urls", new ArrayList<>(zzflqVar.zzd));
        bundleF.putStringArrayList("manual_tracking_urls", new ArrayList<>(zzflqVar.zzp));
        bundleF.putStringArrayList("fill_urls", new ArrayList<>(zzflqVar.zzm));
        bundleF.putStringArrayList("video_start_urls", new ArrayList<>(zzflqVar.zzg));
        bundleF.putStringArrayList("video_reward_urls", new ArrayList<>(zzflqVar.zzh));
        bundleF.putStringArrayList("video_complete_urls", new ArrayList<>(zzflqVar.zzi));
        bundleF.putString(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, zzflqVar.zzj);
        bundleF.putString("valid_from_timestamp", zzflqVar.zzk);
        bundleF.putBoolean("is_closable_area_disabled", zzflqVar.zzP);
        bundleF.putString("recursive_server_response_data", zzflqVar.zzao);
        bundleF.putBoolean("is_analytics_logging_enabled", zzflqVar.zzW);
        zzcdf zzcdfVar = zzflqVar.zzl;
        if (zzcdfVar != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("rb_amount", zzcdfVar.zzb);
            bundle3.putString("rb_type", zzcdfVar.zza);
            bundleF.putParcelableArray("rewards", new Bundle[]{bundle3});
        }
        bundle.putBundle("parent_ad_config", bundleF);
        return zzc(zzfmjVarZzB, bundle, zzflqVar, zzfmbVar);
    }

    public abstract zu5 zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar);
}

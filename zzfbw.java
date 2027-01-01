package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfbw implements zzfdt {
    private final zzfmj zza;

    @Nullable
    private final PackageInfo zzb;
    private final com.google.android.gms.ads.internal.util.zzg zzc;

    public zzfbw(zzfmj zzfmjVar, @Nullable PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzfmjVar;
        this.zzb = packageInfo;
        this.zzc = zzgVar;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00ea  */
    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        zzfmj zzfmjVar = this.zza;
        ArrayList<String> arrayList = zzfmjVar.zzh;
        Bundle bundle = (Bundle) obj;
        if (arrayList == null) {
            return;
        }
        if (arrayList.isEmpty()) {
            bundle.putInt("native_version", 0);
            return;
        }
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", zzfmjVar.zzi);
        zzbmv zzbmvVar = zzfmjVar.zzj;
        if (zzbmvVar != null) {
            String str2 = "any";
            if (zzbmvVar.zza > 3) {
                bundle.putBoolean("enable_native_media_orientation", true);
                int i2 = zzbmvVar.zzh;
                if (i2 == 1) {
                    str = "any";
                } else if (i2 == 2) {
                    str = TJAdUnitConstants.String.LANDSCAPE;
                } else if (i2 != 3) {
                    str = i2 != 4 ? "unknown" : "square";
                } else {
                    str = TJAdUnitConstants.String.PORTRAIT;
                }
                if (!"unknown".equals(str)) {
                    bundle.putString("native_media_orientation", str);
                }
            }
            int i3 = zzbmvVar.zzc;
            if (i3 != 0) {
                if (i3 != 1) {
                    str2 = i3 != 2 ? "unknown" : TJAdUnitConstants.String.LANDSCAPE;
                } else {
                    str2 = TJAdUnitConstants.String.PORTRAIT;
                }
            }
            if (!"unknown".equals(str2)) {
                bundle.putString("native_image_orientation", str2);
            }
            bundle.putBoolean("native_multiple_images", zzbmvVar.zzd);
            bundle.putBoolean("use_custom_mute", zzbmvVar.zzg);
            int i4 = zzbmvVar.zzi;
            if (i4 != 0) {
                bundle.putBoolean("sccg_tap", zzbmvVar.zzj);
                bundle.putInt("sccg_dir", i4);
            }
        }
        PackageInfo packageInfo = this.zzb;
        int i5 = packageInfo != null ? packageInfo.versionCode : 0;
        com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzc;
        if (i5 > zzgVar.zzg()) {
            zzgVar.zzt();
            zzgVar.zzf(i5);
        }
        JSONObject jSONObjectZzs = zzgVar.zzs();
        String string = null;
        if (jSONObjectZzs != null && (jSONArrayOptJSONArray = jSONObjectZzs.optJSONArray(zzfmjVar.zzg)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i6 = zzfmjVar.zzl;
        if (i6 > 1) {
            bundle.putInt("max_num_ads", i6);
        }
        zzbtf zzbtfVar = zzfmjVar.zzb;
        if (zzbtfVar != null) {
            String str3 = zzbtfVar.zzc;
            if (TextUtils.isEmpty(str3)) {
                String str4 = "p";
                if (zzbtfVar.zza >= 2) {
                    int i7 = zzbtfVar.zzd;
                    if (i7 == 2 || i7 != 3) {
                        str4 = "l";
                    }
                } else {
                    int i8 = zzbtfVar.zzb;
                    if (i8 == 1) {
                        str4 = "l";
                    } else if (i8 != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 41);
                        sb.append("Instream ad video aspect ratio ");
                        sb.append(i8);
                        sb.append(" is wrong.");
                        com.google.android.gms.ads.internal.util.client.zzo.zzf(sb.toString());
                        str4 = "l";
                    }
                }
                bundle.putString("ia_var", str4);
            } else {
                bundle.putString("ad_tag", str3);
            }
            bundle.putBoolean("instr", true);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznK)).booleanValue() || zzbmvVar == null) {
            return;
        }
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzbmvVar.zzf;
        if (zzfwVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("startMuted", zzfwVar.zza);
            bundle2.putBoolean("clickToExpandRequested", zzfwVar.zzc);
            bundle2.putBoolean("customControlsRequested", zzfwVar.zzb);
            bundle.putBundle("video", bundle2);
        }
        bundle.putBoolean("disable_image_loading", zzbmvVar.zzb);
        bundle.putInt("preferred_ad_choices_position", zzbmvVar.zze);
    }
}

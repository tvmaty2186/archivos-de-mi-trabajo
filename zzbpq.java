package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbpq implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
            com.google.android.gms.ads.internal.util.zze.zza("Missing App Id, cannot show LMD Overlay without it");
            return;
        }
        zzguh zzguhVarZzm = zzgui.zzm();
        zzguhVarZzm.zzb((String) map.get("appId"));
        zzguhVarZzm.zzh(zzclyVar.getWidth());
        zzguhVarZzm.zza(zzclyVar.zzE().getWindowToken());
        if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
            zzguhVarZzm.zzc(Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY")));
        } else {
            zzguhVarZzm.zzc(81);
        }
        if (map.containsKey("verticalMargin")) {
            zzguhVarZzm.zzd(Float.parseFloat((String) map.get("verticalMargin")));
        } else {
            zzguhVarZzm.zzd(0.02f);
        }
        if (map.containsKey("enifd")) {
            zzguhVarZzm.zzi((String) map.get("enifd"));
        }
        try {
            com.google.android.gms.ads.internal.zzt.zzt().zzc(zzclyVar, zzguhVarZzm.zzj());
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "DefaultGmsgHandlers.ShowLMDOverlay");
            com.google.android.gms.ads.internal.util.zze.zza("Missing parameters for LMD Overlay show request");
        }
    }
}

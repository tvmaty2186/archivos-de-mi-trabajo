package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.CollectionUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbqz implements zzbqs {
    static final Map zza = CollectionUtils.mapOfKeyValueArrays(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    private final com.google.android.gms.ads.internal.zzb zzb;
    private final zzbze zzc;
    private final zzbzl zzd;

    public zzbqz(com.google.android.gms.ads.internal.zzb zzbVar, zzbze zzbzeVar, zzbzl zzbzlVar) {
        this.zzb = zzbVar;
        this.zzc = zzbzeVar;
        this.zzd = zzbzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        int iIntValue = ((Integer) zza.get((String) map.get("a"))).intValue();
        int i2 = 6;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzb;
                if (!zzbVar.zzb()) {
                    zzbVar.zzc(null);
                    return;
                }
                if (iIntValue == 1) {
                    this.zzc.zza(map);
                    return;
                }
                if (iIntValue == 3) {
                    new zzbzh(zzclyVar, map).zza();
                    return;
                }
                if (iIntValue == 4) {
                    new zzbzb(zzclyVar, map).zza();
                    return;
                }
                if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        this.zzc.zzb(true);
                        return;
                    } else if (iIntValue != 7) {
                        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.zzd.zzc();
            return;
        }
        String str = (String) map.get("forceOrientation");
        boolean z = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (zzclyVar == null) {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("AdWebView is null");
            return;
        }
        if (TJAdUnitConstants.String.PORTRAIT.equalsIgnoreCase(str)) {
            i2 = 7;
        } else if (!TJAdUnitConstants.String.LANDSCAPE.equalsIgnoreCase(str)) {
            i2 = z ? -1 : 14;
        }
        zzclyVar.zzam(i2);
    }
}

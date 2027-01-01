package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcvy {
    private final zzeaw zza;
    private final zzfmb zzb;

    public zzcvy(zzeaw zzeawVar, zzfmb zzfmbVar) {
        this.zza = zzeawVar;
        this.zzb = zzfmbVar;
    }

    public final void zza(long j, int i2) {
        String str;
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zza(this.zzb.zzb.zzb);
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "ad_closed");
        zzeavVarZza.zzc("show_time", String.valueOf(j));
        zzeavVarZza.zzc("ad_format", "app_open_ad");
        int i3 = i2 - 1;
        if (i3 == 0) {
            str = "h";
        } else if (i3 == 1) {
            str = "bb";
        } else if (i3 == 2) {
            str = "cc";
        } else if (i3 != 3) {
            str = i3 != 4 ? "u" : CampaignEx.KEY_ACTIVITY_PATH_AND_NAME;
        } else {
            str = "cb";
        }
        zzeavVarZza.zzc("acr", str);
        zzeavVarZza.zzd();
    }
}

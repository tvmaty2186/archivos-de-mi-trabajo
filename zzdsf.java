package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdsf {
    private final zzeaw zza;

    public zzdsf(zzeaw zzeawVar) {
        this.zza = zzeawVar;
    }

    public final void zza(@Nullable View view, zzflq zzflqVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoX)).booleanValue() || view == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzab.zza(view) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1";
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "hcp");
        zzeavVarZza.zzc("hcp", str);
        zzeavVarZza.zzb(zzflqVar);
        zzeavVarZza.zzd();
    }
}

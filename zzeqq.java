package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqq {
    private final zzfnc zza;
    private final zzdyk zzb;
    private final zzeaw zzc;

    public zzeqq(zzfnc zzfncVar, zzdyk zzdykVar, zzeaw zzeawVar) {
        this.zza = zzfncVar;
        this.zzb = zzdykVar;
        this.zzc = zzeawVar;
    }

    public final void zza(zzflt zzfltVar, zzflq zzflqVar, int i2, zzenh zzenhVar, long j) {
        zzdyj zzdyjVarZzc;
        zzeav zzeavVarZza = this.zzc.zza();
        zzeavVarZza.zza(zzfltVar);
        zzeavVarZza.zzb(zzflqVar);
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "adapter_status");
        zzeavVarZza.zzc("adapter_l", String.valueOf(j));
        zzeavVarZza.zzc("sc", Integer.toString(i2));
        if (zzenhVar != null) {
            zzeavVarZza.zzc("arec", Integer.toString(zzenhVar.zzb().zza));
            String strZza = this.zza.zza(zzenhVar.getMessage());
            if (strZza != null) {
                zzeavVarZza.zzc("areec", strZza);
            }
        }
        zzdyk zzdykVar = this.zzb;
        Iterator it = zzflqVar.zzt.iterator();
        do {
            if (!it.hasNext()) {
                zzdyjVarZzc = null;
                break;
            }
            zzdyjVarZzc = zzdykVar.zzc((String) it.next());
        } while (zzdyjVarZzc == null);
        if (zzdyjVarZzc != null) {
            zzeavVarZza.zzc("ancn", zzdyjVarZzc.zza);
            zzbyu zzbyuVar = zzdyjVarZzc.zzb;
            if (zzbyuVar != null) {
                zzeavVarZza.zzc("adapter_v", zzbyuVar.toString());
            }
            zzbyu zzbyuVar2 = zzdyjVarZzc.zzc;
            if (zzbyuVar2 != null) {
                zzeavVarZza.zzc("adapter_sv", zzbyuVar2.toString());
            }
        }
        zzeavVarZza.zzd();
    }
}

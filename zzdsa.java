package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdsa implements zzbmt {
    final /* synthetic */ zzdtb zza;
    final /* synthetic */ ViewGroup zzb;

    public zzdsa(zzdtb zzdtbVar, ViewGroup viewGroup) {
        this.zza = zzdtbVar;
        this.zzb = viewGroup;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zza() {
        zzgzb zzgzbVar = zzdrz.zza;
        zzdtb zzdtbVar = this.zza;
        Map mapZzi = zzdtbVar.zzi();
        if (mapZzi == null) {
            return;
        }
        int size = zzgzbVar.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = mapZzi.get((String) zzgzbVar.get(i2));
            i2++;
            if (obj != null) {
                zzdtbVar.onClick(this.zzb);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zzb(MotionEvent motionEvent) {
        this.zza.onTouch(null, motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final JSONObject zzc() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final JSONObject zzd() {
        return this.zza.zzo();
    }
}

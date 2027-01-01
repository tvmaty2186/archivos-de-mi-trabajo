package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcki extends zzcke {
    public zzcki(zzcir zzcirVar) {
        super(zzcirVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final boolean zze(String str) {
        String strZzg = com.google.android.gms.ads.internal.util.client.zzf.zzg(str);
        zzcir zzcirVar = (zzcir) this.zzc.get();
        if (zzcirVar != null && strZzg != null) {
            zzcirVar.zzt(strZzg, this);
        }
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("VideoStreamNoopCache is doing nothing.");
        zzq(str, strZzg, "noop", "Noop cache is a noop.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzl() {
    }
}

package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeva {
    private final zzdro zza;
    private final zzeun zzb;
    private final zzdef zzc;

    public zzeva(zzdro zzdroVar, zzeaw zzeawVar) {
        this.zza = zzdroVar;
        final zzeun zzeunVar = new zzeun(zzeawVar);
        this.zzb = zzeunVar;
        final zzbto zzbtoVarZze = zzdroVar.zze();
        this.zzc = new zzdef() { // from class: com.google.android.gms.internal.ads.zzeuz
            @Override // com.google.android.gms.internal.ads.zzdef
            public final /* synthetic */ void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
                zzeunVar.zzdK(zzeVar);
                zzbto zzbtoVar = zzbtoVarZze;
                if (zzbtoVar != null) {
                    try {
                        zzbtoVar.zzg(zzeVar);
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
                    }
                }
                if (zzbtoVar != null) {
                    try {
                        zzbtoVar.zzf(zzeVar.zza);
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e2);
                    }
                }
            }
        };
    }

    public final void zza(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        this.zzb.zzl(zzbhVar);
    }

    public final zzdpi zzb() {
        return new zzdpi(this.zza, this.zzb.zzi());
    }

    public final zzeun zzc() {
        return this.zzb;
    }

    public final zzdfq zzd() {
        return this.zzb;
    }

    public final zzdef zze() {
        return this.zzc;
    }
}

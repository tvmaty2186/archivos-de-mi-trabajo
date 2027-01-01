package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzetp extends com.google.android.gms.ads.internal.client.zzbm {
    private final zzeuy zza;

    public zzetp(Context context, zzcoo zzcooVar, zzfmi zzfmiVar, zzdro zzdroVar, com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        zzeva zzevaVar = new zzeva(zzdroVar, zzcooVar.zzD());
        zzevaVar.zza(zzbhVar);
        this.zza = new zzeuy(new zzevk(zzcooVar, context, zzevaVar, zzfmiVar), zzfmiVar.zzh());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final void zze(com.google.android.gms.ads.internal.client.zzm zzmVar) throws RemoteException {
        this.zza.zzb(zzmVar, 1);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized String zzf() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized boolean zzg() throws RemoteException {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized String zzh() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized void zzi(com.google.android.gms.ads.internal.client.zzm zzmVar, int i2) throws RemoteException {
        this.zza.zzb(zzmVar, i2);
    }
}

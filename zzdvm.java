package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import defpackage.lp4;
import defpackage.vb7;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdvm extends zzbnr {

    @Nullable
    private final String zza;
    private final zzdqz zzb;
    private final zzdre zzc;

    public zzdvm(@Nullable String str, zzdqz zzdqzVar, zzdre zzdreVar) {
        this.zza = str;
        this.zzb = zzdqzVar;
        this.zzc = zzdreVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final lp4 zza() throws RemoteException {
        return new vb7(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final String zzb() throws RemoteException {
        return this.zzc.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final List zzc() throws RemoteException {
        return this.zzc.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final String zzd() throws RemoteException {
        return this.zzc.zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final zzbng zze() throws RemoteException {
        return this.zzc.zzP();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final String zzf() throws RemoteException {
        return this.zzc.zzI();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final double zzg() throws RemoteException {
        return this.zzc.zzO();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final String zzh() throws RemoteException {
        return this.zzc.zzM();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final String zzi() throws RemoteException {
        return this.zzc.zzN();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final Bundle zzj() throws RemoteException {
        return this.zzc.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final void zzk() throws RemoteException {
        this.zzb.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final com.google.android.gms.ads.internal.client.zzea zzl() throws RemoteException {
        return this.zzc.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final void zzm(Bundle bundle) throws RemoteException {
        this.zzb.zzc(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final boolean zzn(Bundle bundle) throws RemoteException {
        return this.zzb.zze(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final void zzo(Bundle bundle) throws RemoteException {
        this.zzb.zzf(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final zzbmz zzp() throws RemoteException {
        return this.zzc.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final lp4 zzq() throws RemoteException {
        return this.zzc.zzL();
    }

    @Override // com.google.android.gms.internal.ads.zzbns
    public final String zzr() throws RemoteException {
        return this.zza;
    }
}

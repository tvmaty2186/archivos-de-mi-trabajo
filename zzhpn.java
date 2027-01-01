package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhpn {
    private static final zzhpn zza = (zzhpn) zzhqp.zza(zzhpm.zza);
    private final AtomicReference zzb = new AtomicReference(new zzhqm(new zzhql(), null));

    public static zzhpn zza() {
        return zza;
    }

    public final synchronized void zzb(zzhoq zzhoqVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zzhql zzhqlVar = new zzhql((zzhqm) atomicReference.get());
        zzhqlVar.zza(zzhoqVar);
        atomicReference.set(new zzhqm(zzhqlVar, null));
    }

    public final synchronized void zzc(zzhon zzhonVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zzhql zzhqlVar = new zzhql((zzhqm) atomicReference.get());
        zzhqlVar.zzb(zzhonVar);
        atomicReference.set(new zzhqm(zzhqlVar, null));
    }

    public final synchronized void zzd(zzhpu zzhpuVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zzhql zzhqlVar = new zzhql((zzhqm) atomicReference.get());
        zzhqlVar.zzc(zzhpuVar);
        atomicReference.set(new zzhqm(zzhqlVar, null));
    }

    public final synchronized void zze(zzhpr zzhprVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zzhql zzhqlVar = new zzhql((zzhqm) atomicReference.get());
        zzhqlVar.zzd(zzhprVar);
        atomicReference.set(new zzhqm(zzhqlVar, null));
    }

    public final boolean zzf(zzhgx zzhgxVar) {
        return ((zzhqm) this.zzb.get()).zze(zzhgxVar);
    }

    public final zzhgc zzg(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return ((zzhqm) this.zzb.get()).zza(zzhgxVar, zzhhgVar);
    }

    public final zzhgx zzh(zzhgc zzhgcVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return ((zzhqm) this.zzb.get()).zzb(zzhgcVar, zzhhgVar);
    }

    public final boolean zzi(zzhgz zzhgzVar) {
        return ((zzhqm) this.zzb.get()).zzf(zzhgzVar);
    }

    public final zzhgt zzj(zzhgz zzhgzVar) throws GeneralSecurityException {
        return ((zzhqm) this.zzb.get()).zzd(zzhgzVar);
    }

    public final zzhgz zzk(zzhgt zzhgtVar) throws GeneralSecurityException {
        return ((zzhqm) this.zzb.get()).zzc(zzhgtVar);
    }
}

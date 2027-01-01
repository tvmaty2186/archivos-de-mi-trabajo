package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzmw extends zzmu<zzmx, zzmx> {
    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zza(zzmx zzmxVar, zzmx zzmxVar2) {
        zzmx zzmxVar3 = zzmxVar;
        zzmx zzmxVar4 = zzmxVar2;
        if (zzmx.zzc().equals(zzmxVar4)) {
            return zzmxVar3;
        }
        return zzmx.zzc().equals(zzmxVar3) ? zzmx.zza(zzmxVar3, zzmxVar4) : zzmxVar3.zza(zzmxVar4);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzb(zzmx zzmxVar, int i2, long j) {
        zzmxVar.zza(i2 << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zzc(Object obj) {
        zzmx zzmxVar = ((zzkg) obj).zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zza(obj, zzmxVarZzd);
        return zzmxVarZzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zzd(Object obj) {
        return ((zzkg) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zze(zzmx zzmxVar) {
        zzmx zzmxVar2 = zzmxVar;
        zzmxVar2.zze();
        return zzmxVar2;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final void zzf(Object obj) {
        ((zzkg) obj).zzb.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ int zzb(zzmx zzmxVar) {
        return zzmxVar.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzb(Object obj, zzmx zzmxVar) {
        zza(obj, zzmxVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzb(zzmx zzmxVar, zznl zznlVar) throws IOException {
        zzmxVar.zzb(zznlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzc(Object obj, zzmx zzmxVar) {
        zza(obj, zzmxVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ int zza(zzmx zzmxVar) {
        return zzmxVar.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final boolean zza(zzmf zzmfVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zza() {
        return zzmx.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i2, int i3) {
        zzmxVar.zza((i2 << 3) | 5, Integer.valueOf(i3));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i2, long j) {
        zzmxVar.zza((i2 << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i2, zzmx zzmxVar2) {
        zzmxVar.zza((i2 << 3) | 3, zzmxVar2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i2, zziy zziyVar) {
        zzmxVar.zza((i2 << 3) | 2, zziyVar);
    }

    private static void zza(Object obj, zzmx zzmxVar) {
        ((zzkg) obj).zzb = zzmxVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, zznl zznlVar) throws IOException {
        zzmxVar.zza(zznlVar);
    }
}

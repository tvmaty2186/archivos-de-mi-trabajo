package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzijm extends zzijk {
    public static final void zzi(zzijl zzijlVar, int i2, long j) {
        zzijlVar.zzk(i2 << 3, Long.valueOf(j));
    }

    public static final zzijl zzj(Object obj) {
        zzihc zzihcVar = (zzihc) obj;
        zzijl zzijlVar = zzihcVar.zzt;
        if (zzijlVar != zzijl.zza()) {
            return zzijlVar;
        }
        zzijl zzijlVarZzb = zzijl.zzb();
        zzihcVar.zzt = zzijlVarZzb;
        return zzijlVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zza(Object obj, int i2, long j) {
        zzi((zzijl) obj, i2, j);
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zzb(Object obj, int i2, int i3) {
        ((zzijl) obj).zzk((i2 << 3) | 5, Integer.valueOf(i3));
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zzc(Object obj, int i2, long j) {
        ((zzijl) obj).zzk((i2 << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* synthetic */ void zzd(Object obj, int i2, zzifx zzifxVar) {
        ((zzijl) obj).zzk((i2 << 3) | 2, zzifxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i2, Object obj2) {
        ((zzijl) obj).zzk((i2 << 3) | 3, (zzijl) obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* synthetic */ Object zzf() {
        return zzijl.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* synthetic */ Object zzg(Object obj) {
        zzijl zzijlVar = (zzijl) obj;
        zzijlVar.zzd();
        return zzijlVar;
    }
}

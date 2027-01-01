package com.google.android.gms.internal.pal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzafk extends zzafi {
    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ int zza(Object obj) {
        return ((zzafj) obj).zza();
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ int zzb(Object obj) {
        return ((zzafj) obj).zzb();
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ Object zzc(Object obj) {
        zzacz zzaczVar = (zzacz) obj;
        zzafj zzafjVar = zzaczVar.zzc;
        if (zzafjVar != zzafj.zzc()) {
            return zzafjVar;
        }
        zzafj zzafjVarZze = zzafj.zze();
        zzaczVar.zzc = zzafjVarZze;
        return zzafjVarZze;
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ Object zzd(Object obj) {
        return ((zzacz) obj).zzc;
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Object obj2) {
        zzafj zzafjVar = (zzafj) obj2;
        return zzafjVar.equals(zzafj.zzc()) ? obj : zzafj.zzd((zzafj) obj, zzafjVar);
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ Object zzf() {
        return zzafj.zze();
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ Object zzg(Object obj) {
        ((zzafj) obj).zzf();
        return obj;
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i2, int i3) {
        ((zzafj) obj).zzh((i2 << 3) | 5, Integer.valueOf(i3));
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ void zzi(Object obj, int i2, long j) {
        ((zzafj) obj).zzh((i2 << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ void zzj(Object obj, int i2, Object obj2) {
        ((zzafj) obj).zzh((i2 << 3) | 3, obj2);
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ void zzk(Object obj, int i2, zzaby zzabyVar) {
        ((zzafj) obj).zzh((i2 << 3) | 2, zzabyVar);
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* bridge */ /* synthetic */ void zzl(Object obj, int i2, long j) {
        ((zzafj) obj).zzh(i2 << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final void zzm(Object obj) {
        ((zzacz) obj).zzc.zzf();
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ void zzn(Object obj, Object obj2) {
        ((zzacz) obj).zzc = (zzafj) obj2;
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ void zzo(Object obj, Object obj2) {
        ((zzacz) obj).zzc = (zzafj) obj2;
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final /* synthetic */ void zzp(Object obj, zzaga zzagaVar) throws IOException {
        ((zzafj) obj).zzi(zzagaVar);
    }

    @Override // com.google.android.gms.internal.pal.zzafi
    public final boolean zzr(zzaeq zzaeqVar) {
        return false;
    }
}

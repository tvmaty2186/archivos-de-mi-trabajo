package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaez extends zzaex {
    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* bridge */ /* synthetic */ void zza(Object obj, int i2, long j) {
        ((zzaey) obj).zzk(i2 << 3, Long.valueOf(j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* bridge */ /* synthetic */ void zzb(Object obj, int i2, int i3) {
        ((zzaey) obj).zzk((i2 << 3) | 5, Integer.valueOf(i3));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* bridge */ /* synthetic */ void zzc(Object obj, int i2, long j) {
        ((zzaey) obj).zzk((i2 << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i2, zzabt zzabtVar) {
        ((zzaey) obj).zzk((i2 << 3) | 2, zzabtVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i2, Object obj2) {
        ((zzaey) obj).zzk((i2 << 3) | 3, (zzaey) obj2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* synthetic */ Object zzf() {
        return zzaey.zzb();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* synthetic */ Object zzg(Object obj) {
        zzaey zzaeyVar = (zzaey) obj;
        zzaeyVar.zzd();
        return zzaeyVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* bridge */ /* synthetic */ Object zzh(Object obj) {
        zzacs zzacsVar = (zzacs) obj;
        zzaey zzaeyVar = zzacsVar.zzc;
        if (zzaeyVar != zzaey.zza()) {
            return zzaeyVar;
        }
        zzaey zzaeyVarZzb = zzaey.zzb();
        zzacsVar.zzc = zzaeyVarZzb;
        return zzaeyVarZzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final /* synthetic */ void zzi(Object obj, Object obj2) {
        ((zzacs) obj).zzc = (zzaey) obj2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaex
    public final void zzj(Object obj) {
        ((zzacs) obj).zzc.zzd();
    }
}

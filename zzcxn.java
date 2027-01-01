package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxn implements zzipf {
    private final zzipo zza;

    private zzcxn(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcxn zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxn(zzcwxVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        final zzdhd zzdhdVarZza = ((zzcyt) this.zza).zza();
        return new zzdmb(new zzdiz() { // from class: com.google.android.gms.internal.ads.zzcwv
            @Override // com.google.android.gms.internal.ads.zzdiz
            public final /* synthetic */ void zza() {
                zzdhdVarZza.zzc();
            }
        }, zzcgv.zzh);
    }
}

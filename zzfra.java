package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfra implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzfra(zzfqz zzfqzVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
    }

    public static zzfra zza(zzfqz zzfqzVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzfra(zzfqzVar, zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbvm zzbvmVarZzb = new zzbvd().zzb(((zzcox) this.zza).zza(), ((zzcpn) this.zzb).zza(), (zzfrw) this.zzc.zzb());
        zzipn.zzb(zzbvmVarZzb);
        return zzbvmVarZzb;
    }
}

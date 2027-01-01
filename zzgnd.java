package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgnd implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;

    private zzgnd(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
    }

    public static zzgnd zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzgnd(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzipo zzipoVar = this.zzd;
        zzipo zzipoVar2 = this.zzc;
        zzipo zzipoVar3 = this.zzb;
        zzioz zziozVarZzc = zzipe.zzc(this.zza);
        zzioz zziozVarZzc2 = zzipe.zzc(zzipoVar3);
        zzioz zziozVarZzc3 = zzipe.zzc(zzipoVar2);
        zzgfx zzgfxVar = (zzgfx) zzipoVar.zzb();
        return new zzgnc(zziozVarZzc, zziozVarZzc2, zziozVarZzc3, zzgfxVar.zzk().zza(), zzgfxVar.zzk().zzd(), zzgfxVar.zzc(), zzgfxVar.zzw());
    }
}

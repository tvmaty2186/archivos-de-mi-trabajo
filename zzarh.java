package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzarh implements zzarp {
    private zzv zza;
    private zzfn zzb;
    private zzaia zzc;

    public zzarh(String str, String str2) {
        zzt zztVar = new zzt();
        zztVar.zzn("video/mp2t");
        zztVar.zzo(str);
        this.zza = zztVar.zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
        this.zzb = zzfnVar;
        zzasdVar.zza();
        zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 5);
        this.zzc = zzaiaVarZzt;
        zzaiaVarZzt.zzD(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zzb(zzey zzeyVar) {
        this.zzb.getClass();
        String str = zzfq.zza;
        long jZzb = this.zzb.zzb();
        long jZzc = this.zzb.zzc();
        if (jZzb == C.TIME_UNSET || jZzc == C.TIME_UNSET) {
            return;
        }
        zzv zzvVar = this.zza;
        if (jZzc != zzvVar.zzu) {
            zzt zztVarZza = zzvVar.zza();
            zztVarZza.zzt(jZzc);
            zzv zzvVarZzQ = zztVarZza.zzQ();
            this.zza = zzvVarZzQ;
            this.zzc.zzD(zzvVarZzQ);
        }
        int iZzd = zzeyVar.zzd();
        this.zzc.zzc(zzeyVar, iZzd);
        this.zzc.zze(jZzb, 1, iZzd, 0, null);
    }
}

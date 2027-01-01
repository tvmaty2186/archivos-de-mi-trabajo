package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzzu implements zzxr, zzxq {
    private final zzxr zza;
    private final long zzb;
    private zzxq zzc;

    public zzzu(zzxr zzxrVar, long j) {
        this.zza = zzxrVar;
        this.zzb = j;
    }

    public final zzxr zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        long jZzb = this.zza.zzb();
        if (jZzb == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzb + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        long jZzc = this.zza.zzc();
        if (jZzc == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzc + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        long j = zzmiVar.zza;
        long j2 = this.zzb;
        zzmh zzmhVarZza = zzmiVar.zza();
        zzmhVarZza.zza(j - j2);
        return this.zza.zzd(zzmhVarZza.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        this.zza.zzf(j - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzc = zzxqVar;
        this.zza.zzl(this, j - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        zzzm[] zzzmVarArr2 = new zzzm[zzzmVarArr.length];
        int i2 = 0;
        while (true) {
            zzzm zzzmVarZza = null;
            if (i2 >= zzzmVarArr.length) {
                break;
            }
            zzzt zzztVar = (zzzt) zzzmVarArr[i2];
            if (zzztVar != null) {
                zzzmVarZza = zzztVar.zza();
            }
            zzzmVarArr2[i2] = zzzmVarZza;
            i2++;
        }
        zzxr zzxrVar = this.zza;
        long j2 = this.zzb;
        long jZzo = zzxrVar.zzo(zzabkVarArr, zArr, zzzmVarArr2, zArr2, j - j2);
        for (int i3 = 0; i3 < zzzmVarArr.length; i3++) {
            zzzm zzzmVar = zzzmVarArr2[i3];
            if (zzzmVar == null) {
                zzzmVarArr[i3] = null;
            } else {
                zzzm zzzmVar2 = zzzmVarArr[i3];
                if (zzzmVar2 == null || ((zzzt) zzzmVar2).zza() != zzzmVar) {
                    zzzmVarArr[i3] = new zzzt(zzzmVar, j2);
                }
            }
        }
        return jZzo + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        this.zza.zzp(j - this.zzb, false);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        zzxq zzxqVar = this.zzc;
        zzxqVar.getClass();
        zzxqVar.zzq(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        String str = zzfq.zza;
        this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        long jZzs = this.zza.zzs();
        return jZzs == C.TIME_UNSET ? C.TIME_UNSET : jZzs + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        zzxq zzxqVar = this.zzc;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzu(long j) {
        long j2 = this.zzb;
        return this.zza.zzu(j - j2) + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzv(long j, zznq zznqVar) {
        long j2 = this.zzb;
        return this.zza.zzv(j - j2, zznqVar) + j2;
    }
}

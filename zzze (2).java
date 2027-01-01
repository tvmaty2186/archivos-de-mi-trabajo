package com.google.android.gms.internal.ads;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzze extends zzwt implements zzyr {
    private final zzhv zza;
    private final zzym zzb;
    private final zzux zzc;
    private final int zzd;
    private boolean zze = true;
    private long zzf = C.TIME_UNSET;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    @Nullable
    private zziu zzj;
    private zzak zzk;
    private final zzacf zzl;

    public /* synthetic */ zzze(zzak zzakVar, zzhv zzhvVar, zzym zzymVar, zzux zzuxVar, zzacf zzacfVar, int i2, boolean z, int i3, zzv zzvVar, zzgwr zzgwrVar, byte[] bArr) {
        this.zzk = zzakVar;
        this.zza = zzhvVar;
        this.zzb = zzymVar;
        this.zzc = zzuxVar;
        this.zzl = zzacfVar;
        this.zzd = i2;
    }

    private final void zzv() {
        long j = this.zzf;
        boolean z = this.zzg;
        boolean z2 = this.zzh;
        zzak zzakVarZzK = zzK();
        zzbf zzzqVar = new zzzq(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j, j, 0L, 0L, z, false, false, null, zzakVarZzK, z2 ? zzakVarZzK.zzc : null);
        if (this.zze) {
            zzzqVar = new zzzb(this, zzzqVar);
        }
        zze(zzzqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final synchronized void zzB(zzak zzakVar) {
        this.zzk = zzakVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzE(zzxr zzxrVar) {
        ((zzza) zzxrVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final zzxr zzH(zzxt zzxtVar, zzabv zzabvVar, long j) {
        zzhw zzhwVarZza = this.zza.zza();
        zziu zziuVar = this.zzj;
        if (zziuVar != null) {
            zzhwVarZza.zze(zziuVar);
        }
        zzag zzagVar = zzK().zzb;
        zzagVar.getClass();
        return new zzza(zzagVar.zza, zzhwVarZza, this.zzb.zza(zzk()), this.zzc, zzh(zzxtVar), this.zzl, zzf(zzxtVar), this, zzabvVar, null, this.zzd, true, 0, null, zzfq.zzt(C.TIME_UNSET), null);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final synchronized zzak zzK() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zza(@Nullable zziu zziuVar) {
        this.zzj = zziuVar;
        Looper.myLooper().getClass();
        zzk();
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    public final void zzb(long j, zzahr zzahrVar, boolean z) {
        if (this.zzi && zzahrVar.zzm()) {
            return;
        }
        this.zzi = !zzahrVar.zzm();
        if (j == C.TIME_UNSET) {
            j = this.zzf;
        }
        boolean zZzb = zzahrVar.zzb();
        if (!this.zze && this.zzf == j && this.zzg == zZzb && this.zzh == z) {
            return;
        }
        this.zzf = j;
        this.zzg = zZzb;
        this.zzh = z;
        this.zze = false;
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzd() {
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzu() {
    }
}

package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzts implements zzrb {
    final /* synthetic */ zzub zza;
    private final zzrm zzb;

    public /* synthetic */ zzts(zzub zzubVar, zzrm zzrmVar, byte[] bArr) {
        Objects.requireNonNull(zzubVar);
        this.zza = zzubVar;
        this.zzb = zzrmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zza(long j) {
        zzub zzubVar = this.zza;
        if (this == zzubVar.zzI() && zzubVar.zzJ() != null) {
            zzuh zzuhVar = ((zzug) zzubVar.zzJ()).zza;
            zzuhVar.zzaE(true);
            zzuhVar.zzaB().zzd(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zzb() {
        zznh zznhVarZzbe;
        zzub zzubVar = this.zza;
        if (this == zzubVar.zzI() && zzubVar.zzJ() != null && zzubVar.zzO() && (zznhVarZzbe = ((zzug) zzubVar.zzJ()).zza.zzbe()) != null) {
            zznhVarZzbe.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zzc() {
        zzub zzubVar = this.zza;
        if (this == zzubVar.zzI() && zzubVar.zzM()) {
            zzubVar.zzN(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zzd() {
        long jZzu;
        zzub zzubVar = this.zza;
        if (this == zzubVar.zzI() && zzubVar.zzJ() != null) {
            if (zzubVar.zzK().zzi() != -1) {
                long jZzi = zzubVar.zzK().zzj().zze / zzubVar.zzK().zzi();
                zzrd zzrdVarZzL = zzubVar.zzL();
                zzrdVarZzL.getClass();
                jZzu = zzfq.zzu(jZzi, zzrdVarZzL.zzi());
            } else {
                jZzu = C.TIME_UNSET;
            }
            ((zzug) zzubVar.zzJ()).zza.zzaB().zze(zzubVar.zzK().zzj().zze, zzfq.zzs(jZzu), SystemClock.elapsedRealtime() - zzubVar.zzP());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zze() {
        zzub zzubVar = this.zza;
        if (zzubVar.zzJ() != null) {
            zzrm zzrmVar = this.zzb;
            ((zzug) zzubVar.zzJ()).zza.zzaB().zzl(new zzsg(zzrmVar.zza, zzrmVar.zzb, zzrmVar.zzc, false, false, zzrmVar.zze));
        }
    }
}

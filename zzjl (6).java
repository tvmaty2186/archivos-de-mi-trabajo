package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjl implements zzabv {
    final /* synthetic */ zzjn zza;
    private final HashMap zzb;
    private final zzqn zzc;

    public zzjl(zzjn zzjnVar, zzqn zzqnVar) {
        Objects.requireNonNull(zzjnVar);
        this.zza = zzjnVar;
        this.zzb = new HashMap();
        this.zzc = zzqnVar;
    }

    private final void zze(zzabt zzabtVar) {
        zzqn zzqnVar = (zzqn) this.zzb.remove(zzabtVar);
        zzqnVar.getClass();
        zzjm zzjmVar = (zzjm) this.zza.zzl().get(zzqnVar);
        if (zzjmVar != null) {
            zzjmVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized zzabt zza() {
        zzabt zzabtVarZza;
        zzjn zzjnVar = this.zza;
        zzacb zzacbVarZzk = zzjnVar.zzk();
        HashMap map = this.zzb;
        zzabtVarZza = zzacbVarZzk.zza();
        zzqn zzqnVar = this.zzc;
        map.put(zzabtVarZza, zzqnVar);
        zzjm zzjmVar = (zzjm) zzjnVar.zzl().get(zzqnVar);
        if (zzjmVar != null) {
            zzjmVar.zza();
        }
        return zzabtVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzb(zzabt zzabtVar) {
        this.zza.zzk().zzb(zzabtVar);
        zze(zzabtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzc(@Nullable zzabu zzabuVar) {
        this.zza.zzk().zzc(zzabuVar);
        while (zzabuVar != null) {
            zze(zzabuVar.zzd());
            zzabuVar = zzabuVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzd() {
        this.zza.zzk().zzd();
    }
}

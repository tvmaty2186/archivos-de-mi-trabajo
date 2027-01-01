package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfjd {
    private final zzfny zza;
    private final zzddk zzb;
    private final Executor zzc;
    private zzfjb zzd;

    public zzfjd(zzfny zzfnyVar, zzddk zzddkVar, Executor executor) {
        this.zza = zzfnyVar;
        this.zzb = zzddkVar;
        this.zzc = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzfoi zzb() {
        zzfmj zzfmjVarZzb = this.zzb.zzb();
        return this.zza.zzd(zzfmjVarZzb.zzd, zzfmjVarZzb.zzg, zzfmjVarZzb.zzk);
    }

    public final zu5 zza() {
        zu5 zu5VarZza;
        zzfjb zzfjbVar = this.zzd;
        if (zzfjbVar != null) {
            return zzheh.zza(zzfjbVar);
        }
        if (((Boolean) zzblz.zza.zze()).booleanValue()) {
            zzhdy zzhdyVarZzw = zzhdy.zzw(this.zzb.zza().zze(this.zza.zze()));
            zzfja zzfjaVar = new zzfja(this);
            Executor executor = this.zzc;
            zu5VarZza = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk(zzhdyVarZzw, zzfjaVar, executor), zzeic.class, new zzfiz(this), executor);
        } else {
            zzfjb zzfjbVar2 = new zzfjb(null, zzb(), null);
            this.zzd = zzfjbVar2;
            zu5VarZza = zzheh.zza(zzfjbVar2);
        }
        return zzheh.zzk(zu5VarZza, zzfjc.zza, this.zzc);
    }

    public final /* synthetic */ zzfjb zzc() {
        return this.zzd;
    }

    public final /* synthetic */ void zzd(zzfjb zzfjbVar) {
        this.zzd = zzfjbVar;
    }
}

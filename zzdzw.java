package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdzw implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzdzw(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar4;
    }

    public static zzdzw zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzdzw(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton;
        final String strZza = ((zzfgf) this.zza).zza();
        Context contextZza = ((zzcox) this.zzb).zza();
        zzher zzherVarZzc = zzfpl.zzc();
        Map mapZzb = ((zzipj) this.zzc).zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgr)).booleanValue()) {
            zzbiq zzbiqVar = new zzbiq(new zzbiv(contextZza));
            zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzx
                @Override // com.google.android.gms.internal.ads.zzbip
                public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                    zzaVar.zzh(strZza);
                }
            });
            setSingleton = Collections.singleton(new zzdmb(new zzdzz(zzbiqVar, mapZzb), zzherVarZzc));
        } else {
            setSingleton = Collections.EMPTY_SET;
        }
        zzipn.zzb(setSingleton);
        return setSingleton;
    }
}

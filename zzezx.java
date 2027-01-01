package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzezx implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzezx(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzezx zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzezx(zzipoVar, zzipoVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0030  */
    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgzl zzgzlVarZzh;
        zzfav zzfavVarZzb = ((zzfax) this.zza).zzb();
        Context contextZza = ((zzcox) this.zzb).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzni)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzc();
            if (com.google.android.gms.ads.internal.util.zzs.zzE(contextZza)) {
                zzgzlVarZzh = zzgzl.zzi(zzfavVarZzb);
            } else {
                zzgzlVarZzh = zzgzl.zzh();
            }
        } else {
            zzgzlVarZzh = zzgzl.zzh();
        }
        zzipn.zzb(zzgzlVarZzh);
        return zzgzlVarZzh;
    }
}

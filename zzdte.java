package com.google.android.gms.internal.ads;

import defpackage.uy;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdte implements zzdew {
    private final zzdre zza;
    private final zzdrj zzb;
    private final Executor zzc;
    private final Executor zzd;

    public zzdte(zzdre zzdreVar, zzdrj zzdrjVar, Executor executor, Executor executor2) {
        this.zza = zzdreVar;
        this.zzb = zzdrjVar;
        this.zzc = executor;
        this.zzd = executor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(final zzcly zzclyVar) {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdtd
            @Override // java.lang.Runnable
            public final void run() {
                zzclyVar.zze("onSdkImpression", new uy(0));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        if (this.zzb.zzd()) {
            zzdre zzdreVar = this.zza;
            zzemy zzemyVarZzZ = zzdreVar.zzZ();
            if (zzemyVarZzZ == null && zzdreVar.zzX() != null && ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue()) {
                zu5 zu5VarZzX = zzdreVar.zzX();
                zzcha zzchaVarZzY = zzdreVar.zzY();
                if (zu5VarZzX == null || zzchaVarZzY == null) {
                    return;
                }
                zzheh.zzs(zzheh.zzr(zu5VarZzX, zzchaVarZzY), new zzdtc(this), this.zzd);
                return;
            }
            if (zzemyVarZzZ != null) {
                zzcly zzclyVarZzW = zzdreVar.zzW();
                zzcly zzclyVarZzT = zzdreVar.zzT();
                if (zzclyVarZzW == null) {
                    zzclyVarZzW = zzclyVarZzT == null ? null : zzclyVarZzT;
                }
                if (zzclyVarZzW != null) {
                    zza(zzclyVarZzW);
                }
            }
        }
    }
}

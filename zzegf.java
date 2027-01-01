package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzegf implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;

    private zzegf(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
    }

    public static zzegf zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        return new zzegf(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x004f  */
    /* JADX WARN: Code duplicated, block: B:8:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0077  */
    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        zu5 zu5VarSubmit;
        final zzbbo zzbboVar = (zzbbo) this.zza.zzb();
        final Context contextZza = ((zzcox) this.zzb).zza();
        zzfmj zzfmjVarZza = ((zzddt) this.zzc).zza();
        long jLongValue = ((Long) this.zzd.zzb()).longValue();
        zzher zzherVarZzc = zzfpl.zzc();
        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdI)).intValue();
        if (iIntValue != -1) {
            if (Integer.toString(iIntValue).equals(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(zzfmjVarZza.zzd)))) {
                if (com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - jLongValue < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdK)).intValue()) {
                    zu5VarSubmit = zzherVarZzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzega
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return zzbboVar.zzb().zzk(contextZza);
                        }
                    });
                } else {
                    zu5VarSubmit = zzherVarZzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzefz
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return zzbboVar.zzb().zzl(contextZza);
                        }
                    });
                }
            } else {
                zu5VarSubmit = zzherVarZzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzefz
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return zzbboVar.zzb().zzl(contextZza);
                    }
                });
            }
        } else {
            if (com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - jLongValue < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdK)).intValue()) {
                zu5VarSubmit = zzherVarZzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzega
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return zzbboVar.zzb().zzk(contextZza);
                    }
                });
            } else {
                zu5VarSubmit = zzherVarZzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzefz
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return zzbboVar.zzb().zzl(contextZza);
                    }
                });
            }
        }
        zzipn.zzb(zu5VarSubmit);
        return zu5VarSubmit;
    }
}

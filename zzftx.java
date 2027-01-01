package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzftx {
    private final Context zza;
    private final Executor zzb;
    private final zzhes zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzftp zze;
    private final zzfrw zzf;
    private final zzcol zzg;

    public zzftx(Context context, Executor executor, zzhes zzhesVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzftp zzftpVar, zzfrw zzfrwVar, zzcol zzcolVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzhesVar;
        this.zzd = zzuVar;
        this.zze = zzftpVar;
        this.zzf = zzfrwVar;
        this.zzg = zzcolVar;
    }

    public final void zza(List list, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb((String) it.next(), zzvVar, null, null);
        }
    }

    public final void zzb(final String str, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar, @Nullable zzfrt zzfrtVar, @Nullable zzdgr zzdgrVar) {
        zu5 zu5VarSubmit;
        zzfrj zzfrjVarZzn = null;
        if (zzfrw.zza() && ((Boolean) zzbll.zzd.zze()).booleanValue()) {
            zzfrjVarZzn = zzfrj.zzn(this.zza, 14);
            zzfrjVarZzn.zza();
        }
        if (zzvVar != null) {
            zu5VarSubmit = new zzfto(zzvVar.zza(), this.zzd, this.zzc, this.zze, this.zzg).zza(str);
        } else {
            zu5VarSubmit = this.zzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzftw
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzc(str);
                }
            });
        }
        zzheh.zzs(zu5VarSubmit, new zzftv(this, zzfrjVarZzn, zzfrtVar, zzdgrVar), this.zzb);
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzt zzc(String str) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkv)).booleanValue() || (!com.google.android.gms.ads.internal.zzt.zzc().zzh(str) && !com.google.android.gms.ads.internal.zzt.zzc().zzi(str))) {
            return this.zzd.zzc(str, null);
        }
        String strZzb = this.zzg.zzb();
        HashMap map = new HashMap();
        if (strZzb != null) {
            map.put((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkw), strZzb);
        }
        return this.zzd.zzc(str, map);
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu zzd() {
        return this.zzd;
    }

    public final /* synthetic */ zzfrw zze() {
        return this.zzf;
    }
}

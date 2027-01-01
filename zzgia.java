package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgia {
    private final zzioz zza;
    private final zzioz zzb;
    private final ExecutorService zzc;
    private final zzioz zzd;
    private zu5 zze = null;

    public zzgia(zzioz zziozVar, zzioz zziozVar2, ExecutorService executorService, zzioz zziozVar3) {
        this.zza = zziozVar;
        this.zzb = zziozVar2;
        this.zzc = executorService;
        this.zzd = zziozVar3;
    }

    public final synchronized zu5 zza() {
        try {
            zu5 zu5Var = this.zze;
            if (zu5Var != null) {
                return zu5Var;
            }
            Set set = (Set) this.zzb.zzb();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzghy) it.next()).zza());
            }
            zzgsw zzgswVar = (zzgsw) this.zzd.zzb();
            zu5 zu5VarZzk = zzheh.zzk(zzheh.zzm(arrayList), zzghz.zza, this.zzc);
            zzgswVar.zze(2, zu5VarZzk);
            this.zze = zu5VarZzk;
            Iterator it2 = ((Set) this.zza.zzb()).iterator();
            while (it2.hasNext()) {
                ((zzghy) it2.next()).zza();
            }
            zu5 zu5Var2 = this.zze;
            if (zu5Var2 != null) {
                return zu5Var2;
            }
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized zu5 zzb() {
        zu5 zu5Var;
        zu5Var = this.zze;
        if (zu5Var == null) {
            throw null;
        }
        return zu5Var;
    }
}

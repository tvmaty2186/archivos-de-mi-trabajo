package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.facebook.g0;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgjq {
    private final zzher zza;
    private final zzgjv zzb;
    private final Set zzc;
    private final String zzd;
    private final zzayj zze;
    private final zzgko zzf;
    private final zzgsw zzg;

    public zzgjq(zzher zzherVar, zzgjv zzgjvVar, zzgko zzgkoVar, zzggx zzggxVar, String str, zzayj zzayjVar, zzipu zzipuVar, zzipu zzipuVar2, zzipu zzipuVar3, zzgsw zzgswVar) {
        this.zza = zzherVar;
        this.zzb = zzgjvVar;
        this.zzd = str;
        this.zzf = zzgkoVar;
        this.zze = zzayjVar;
        this.zzg = zzgswVar;
        int iOrdinal = zzggxVar.ordinal();
        if (iOrdinal == 0) {
            this.zzc = ((zzipr) zzipuVar).zzb();
            return;
        }
        if (iOrdinal == 1) {
            this.zzc = ((zzipr) zzipuVar2).zzb();
        } else if (iOrdinal == 2) {
            this.zzc = ((zzipr) zzipuVar3).zzb();
        } else {
            g0.e();
            throw null;
        }
    }

    public final zu5 zza() {
        if (!this.zzb.zzc()) {
            return zzheh.zza(Integer.toString(7));
        }
        if (!this.zzf.zzb()) {
            return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjp
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzb();
                }
            }, this.zza);
        }
        Set set = this.zzc;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(this.zza.submit((zzglv) it.next()));
        }
        return zzheh.zzn(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjn
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        }, zzhey.zza());
    }

    public final /* synthetic */ String zzb() {
        return this.zzb.zzg(16384, this.zzd);
    }

    public final /* synthetic */ String zzc() {
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzgjo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzd();
            }
        };
        zzgsu zzgsuVarZza = this.zzg.zza(101);
        try {
            zzgsuVarZza.zza();
            Object objCall = callable.call();
            zzgsuVarZza.zzc();
            return (String) objCall;
        } catch (Throwable th) {
            try {
                zzgsuVarZza.zzb(th);
                throw th;
            } catch (Throwable th2) {
                zzgsuVarZza.zzc();
                throw th2;
            }
        }
    }

    public final /* synthetic */ String zzd() {
        zzazk zzazkVar = (zzazk) this.zze.zzbu();
        String str = this.zzd;
        zzgjv zzgjvVar = this.zzb;
        try {
            return Base64.encodeToString(((zzbae) zzgjvVar.zzf(zzazkVar.zzaN(), str).zzbu()).zzaN(), 11);
        } catch (IllegalArgumentException unused) {
            return zzgjvVar.zzg(4096, str);
        }
    }
}

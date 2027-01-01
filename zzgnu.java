package com.google.android.gms.internal.ads;

import defpackage.zg0;
import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgnu {
    private final zzgri zza;
    private final zzgpm zzb;
    private final zzgqg zzc;
    private final zzgsw zzd;
    private final zzghg zze;
    private final boolean zzf;
    private final long zzg;
    private final long zzh;

    public zzgnu(zzgri zzgriVar, zzgpm zzgpmVar, zzgqg zzgqgVar, zzgsw zzgswVar, zzghg zzghgVar, boolean z, long j, long j2) {
        this.zza = zzgriVar;
        this.zzb = zzgpmVar;
        this.zzc = zzgqgVar;
        this.zzd = zzgswVar;
        this.zze = zzghgVar;
        this.zzf = z;
        this.zzg = j;
        this.zzh = j2;
    }

    private final zu5 zzh(final int i2) {
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzg((zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzj((zzhdy) zzheh.zzk(zzhdy.zzw(this.zzb.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgnl
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgij zzgijVar = (zzgij) obj;
                this.zza.zzd(zzgijVar);
                return zzgijVar;
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgnm
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zze((zzgij) obj);
            }
        }, zzhey.zza()), zzgnn.zza, zzhey.zza()), zzgng.class, zzgno.zza, zzhey.zza()), zzgnh.class, zzgnp.zza, zzhey.zza()), zzgnf.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgnq
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzf(i2, (zzgnf) obj);
            }
        }, zzhey.zza());
        this.zzd.zze(1002, zzhdyVar);
        return zzhdyVar;
    }

    public final void zza(long j) {
        if (j > 0) {
            this.zze.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgns
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzb();
                }
            }, j);
        } else {
            zzb();
        }
    }

    public final zu5 zzb() {
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg(zzhdy.zzw(this.zzc.zzb()), Throwable.class, zzgnj.zza, zzhey.zza());
        final zzgri zzgriVar = this.zza;
        Objects.requireNonNull(zzgriVar);
        return (zzhdy) zzheh.zzj((zzhdy) zzheh.zzk(zzhdyVar, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgni
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return new Boolean(zzgriVar.zza((zzgil) obj));
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgnk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc((Boolean) obj);
            }
        }, zzhey.zza());
    }

    public final /* synthetic */ zu5 zzc(Boolean bool) {
        if (bool.booleanValue()) {
            return zzh(0);
        }
        this.zzd.zzb(1003);
        return zzheh.zza(zzgnt.RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID);
    }

    public final /* synthetic */ zzgij zzd(zzgij zzgijVar) {
        int iZzj = zzgijVar.zzj() - 1;
        if (iZzj == 1 || iZzj == 2) {
            return zzgijVar;
        }
        if (iZzj == 3) {
            zzgsw zzgswVar = this.zzd;
            int iZzj2 = zzgijVar.zzj() - 1;
            StringBuilder sb = new StringBuilder(String.valueOf(iZzj2).length());
            sb.append(iZzj2);
            zzgswVar.zzc(1004, sb.toString());
            throw new zzgnh(zzgijVar.zzj() - 1);
        }
        zzgsw zzgswVar2 = this.zzd;
        if (iZzj != 12) {
            int iZzj3 = zzgijVar.zzj() - 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzj3).length());
            sb2.append(iZzj3);
            zzgswVar2.zzc(1005, sb2.toString());
            throw new zzgng(zzgijVar.zzj() - 1);
        }
        int iZzj4 = zzgijVar.zzj() - 1;
        StringBuilder sb3 = new StringBuilder(String.valueOf(iZzj4).length());
        sb3.append(iZzj4);
        zzgswVar2.zzc(1005, sb3.toString());
        throw new zzgnf(zzgijVar.zzj() - 1);
    }

    public final /* synthetic */ zu5 zze(zzgij zzgijVar) {
        if (zzgijVar.zzj() == 2) {
            return this.zzc.zzd(zzgijVar.zza(), zzgijVar.zzb().zzA());
        }
        if (zzgijVar.zzj() == 3) {
            return this.zzc.zzc(zzgijVar.zza(), zzgijVar.zzc().zzA(), zzgijVar.zzb().zzA());
        }
        zg0.o("Unreachable");
        return null;
    }

    public final /* synthetic */ zzgnt zzf(final int i2, zzgnf zzgnfVar) {
        if (this.zzf && i2 < this.zzg) {
            this.zze.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgnr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzg(i2);
                }
            }, this.zzh * ((long) Math.pow(2.0d, i2)));
        }
        return zzgnt.RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION;
    }

    public final /* synthetic */ void zzg(int i2) {
        zzh(i2 + 1);
    }
}

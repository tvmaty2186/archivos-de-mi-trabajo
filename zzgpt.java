package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgpt implements zzgpm {
    private final Context zza;
    private final zzioz zzb;
    private final zzgqg zzc;
    private final zzgsw zzd;
    private final ExecutorService zze;
    private final zzgog zzf;
    private final zzfzx zzg;

    public zzgpt(Context context, zzioz zziozVar, zzgqg zzgqgVar, zzgsw zzgswVar, ExecutorService executorService, zzgog zzgogVar, zzfzx zzfzxVar) {
        this.zza = context;
        this.zzb = zziozVar;
        this.zzc = zzgqgVar;
        this.zzd = zzgswVar;
        this.zze = executorService;
        this.zzf = zzgogVar;
        this.zzg = zzfzxVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzgij zzf(int i2) {
        zzgii zzgiiVarZzd = zzgij.zzd();
        zzgiiVarZzd.zzd(i2);
        return (zzgij) zzgiiVarZzd.zzbu();
    }

    @Override // com.google.android.gms.internal.ads.zzgpm
    public final zu5 zza() {
        final zzioz zziozVar = this.zzb;
        Objects.requireNonNull(zziozVar);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzgpo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zziozVar.zzb();
            }
        };
        ExecutorService executorService = this.zze;
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzj((zzhdy) zzheh.zzk(zzhdy.zzw(zzheh.zzd(callable, executorService)), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgps
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                this.zza.zzb((zzbet) obj);
                return new Integer(0);
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgpp
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc((Integer) obj);
            }
        }, zzhey.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpq
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzd((zzgil) obj);
            }
        }, executorService), zzgpn.class, zzgpr.zza, zzhey.zza());
        this.zzd.zze(15202, zzhdyVar);
        return zzhdyVar;
    }

    public final /* synthetic */ int zzb(zzbet zzbetVar) {
        if (zzgav.zza(zzbetVar)) {
            return 0;
        }
        this.zzd.zzc(15204, zzbetVar.name());
        throw new zzgpn(null);
    }

    public final /* synthetic */ zu5 zzc(Integer num) {
        return this.zzc.zzb();
    }

    public final /* synthetic */ zzgij zzd(zzgil zzgilVar) {
        String strZza = zzgilVar.zza().zza();
        String strZzb = zzgilVar.zza().zzb();
        zzgsu zzgsuVarZza = this.zzd.zza(15203);
        try {
            zzgsuVarZza.zza();
            zzgbm zzgbmVarZza = zzgag.zza(this.zza, 1, (zzbet) this.zzb.zzb(), strZza, strZzb, "1", this.zzg);
            zzgsuVarZza.zzc();
            int i2 = 2;
            if (zzgbmVarZza.zzc == 2) {
                this.zzd.zzb(15208);
                return zzf(4);
            }
            byte[] bArr = zzgbmVarZza.zzb;
            if (bArr == null || bArr.length == 0) {
                this.zzd.zzb(5010);
                return zzf(8);
            }
            try {
                zzbev zzbevVarZze = zzbev.zze(bArr, zzigm.zzc());
                if (zzbevVarZze.zza().zza().isEmpty() || zzbevVarZze.zza().zzb().isEmpty() || zzbevVarZze.zzc().zzA().length == 0) {
                    this.zzd.zzb(15207);
                } else {
                    if (zzgilVar.equals(zzgil.zzi()) || !TextUtils.equals(zzgilVar.zza().zza(), zzbevVarZze.zza().zza()) || !TextUtils.equals(zzgilVar.zza().zzb(), zzbevVarZze.zza().zzb())) {
                        int i3 = zzgbmVarZza.zzc;
                        if (i3 == 4) {
                            if (!this.zzf.zza(zzbevVarZze.zzb().zzA())) {
                                this.zzd.zzb(15206);
                                return zzf(12);
                            }
                            i3 = 4;
                        }
                        zzgii zzgiiVarZzd = zzgij.zzd();
                        if (i3 == 2) {
                            i2 = 4;
                        } else if (i3 != 3) {
                            if (i3 != 4) {
                                i2 = i3 != 6 ? 1 : 5;
                            } else {
                                i2 = 3;
                            }
                        }
                        zzgiiVarZzd.zzd(i2);
                        zzgik zzgikVarZzh = zzgil.zzh();
                        zzgikVarZzh.zza(zzbevVarZze.zza());
                        zzgikVarZzh.zzc((zzbet) this.zzb.zzb());
                        zzgiiVarZzd.zza((zzgil) zzgikVarZzh.zzbu());
                        zzgiiVarZzd.zzc(zzbevVarZze.zzb());
                        zzgiiVarZzd.zzb(zzbevVarZze.zzc());
                        return (zzgij) zzgiiVarZzd.zzbu();
                    }
                    this.zzd.zzb(15209);
                }
                return zzf(11);
            } catch (zzihu e) {
                this.zzd.zzd(15205, e);
                return zzf(9);
            } catch (NullPointerException unused) {
                this.zzd.zzb(15210);
                return zzf(10);
            }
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
}

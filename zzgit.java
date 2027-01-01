package com.google.android.gms.internal.ads;

import defpackage.gx8;
import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgit {
    private final zzioz zza;
    private final zzioz zzb;
    private final zzioz zzc;
    private final zzioz zzd;
    private final ExecutorService zze;
    private final zzgsw zzf;
    private final int zzg;

    public zzgit(zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, zzioz zziozVar4, zzgfx zzgfxVar, ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = zziozVar;
        this.zzb = zziozVar2;
        this.zzc = zziozVar3;
        this.zzd = zziozVar4;
        this.zze = executorService;
        this.zzf = zzgswVar;
        this.zzg = zzgfxVar.zzO();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final zu5 zzd(final int i2) {
        return (zzhdy) zzheh.zzj(zzhdy.zzw(zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgip
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc(i2);
            }
        }, this.zze)), zzgiq.zza, zzhey.zza());
    }

    public final /* synthetic */ zzgsw zza() {
        return this.zzf;
    }

    public final zu5 zzb(int i2, boolean z) {
        zu5 zu5VarZzd = zzd(i2);
        return (!z || i2 == this.zzg) ? zu5VarZzd : (zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzhdy.zzw(zu5VarZzd), Throwable.class, zzgis.zza, zzhey.zza()), new zzgio(this), zzhey.zza());
    }

    public final /* synthetic */ zzgim zzc(int i2) {
        int i3 = i2 - 1;
        if (i3 == 1) {
            return (zzgim) this.zza.zzb();
        }
        if (i3 == 2) {
            return (zzgim) this.zzb.zzb();
        }
        if (i3 == 3) {
            return (zzgim) this.zzc.zzb();
        }
        if (i3 == 4) {
            return (zzgim) this.zzd.zzb();
        }
        gx8.c();
        return null;
    }

    public final /* synthetic */ int zze() {
        return this.zzg;
    }
}

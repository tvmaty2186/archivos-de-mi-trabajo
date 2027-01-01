package com.google.android.gms.internal.ads;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import defpackage.zu5;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgsc implements zzgrr, zzghy {
    private final Context zza;
    private final zzgsw zzb;
    private final zzher zzc;
    private final zzgfx zzd;
    private final zzghg zzf;
    private final AtomicBoolean zze = new AtomicBoolean(false);
    private zu5 zzg = zzheh.zza(null);

    public zzgsc(Context context, zzgsw zzgswVar, zzher zzherVar, zzgfx zzgfxVar, zzgry zzgryVar, zzghg zzghgVar) {
        this.zza = context;
        this.zzb = zzgswVar;
        this.zzc = zzherVar;
        this.zzd = zzgfxVar;
        this.zzf = zzghgVar;
    }

    private final void zzh(final int i2, final long j, final zzhfd zzhfdVar) {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzgrz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzf(zzhfdVar, i2, j);
            }
        };
        if (j > 0) {
            this.zzf.zza(runnable, j);
        } else {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final zu5 zza() {
        if (this.zze.getAndSet(true)) {
            return zzheh.zzb();
        }
        if (!this.zzd.zze()) {
            return zzheh.zzb();
        }
        final zzhfd zzhfdVarZze = zzhfd.zze();
        this.zzg = zzhfdVarZze;
        this.zzb.zzf(53, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zze(zzhfdVarZze);
            }
        });
        return zzheh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzb(Map map) {
        map.put("gs", this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzc(Map map, Context context, View view) {
        map.put("gs", this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzd(Map map) {
        map.put("gs", this.zzg);
    }

    public final /* synthetic */ void zze(zzhfd zzhfdVar) {
        zzh(1, 0L, zzhfdVar);
    }

    public final /* synthetic */ void zzf(final zzhfd zzhfdVar, final int i2, final long j) {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(zzhfdVar, i2, j);
            }
        });
    }

    public final /* synthetic */ void zzg(zzhfd zzhfdVar, int i2, long j) {
        try {
            Context context = this.zza;
            zzazk zzazkVarZza = zzgae.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
            if (zzazkVarZza != null && (!zzazkVarZza.zza() || zzazkVarZza.zzb() != PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
                zzhfdVar.zza(zzazkVarZza);
                return;
            }
        } catch (Throwable unused) {
        }
        if (i2 < 3) {
            zzh(i2 + 1, i2 == 1 ? 100L : j + j, zzhfdVar);
        } else {
            zzhfdVar.zza((Object) null);
        }
    }
}

package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzafe {

    @Nullable
    private final Handler zza;

    @Nullable
    private final zzaff zzb;

    public zzafe(@Nullable Handler handler, @Nullable zzaff zzaffVar) {
        if (zzaffVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.zza = handler;
        this.zzb = zzaffVar;
    }

    public final void zza(final zzji zzjiVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzl(zzjiVar);
                }
            });
        }
    }

    public final void zzb(final String str, final long j, final long j2) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaet
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzm(str, j, j2);
                }
            });
        }
    }

    public final void zzc(final zzv zzvVar, @Nullable final zzjj zzjjVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaeu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzn(zzvVar, zzjjVar);
                }
            });
        }
    }

    public final void zzd(final int i2, final long j) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaev
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzo(i2, j);
                }
            });
        }
    }

    public final void zze(final long j, final int i2) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaew
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzp(j, i2);
                }
            });
        }
    }

    public final void zzf(final zzbv zzbvVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaex
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzq(zzbvVar);
                }
            });
        }
    }

    public final void zzg(final Object obj) {
        Handler handler = this.zza;
        if (handler != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaey
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzr(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final void zzh(final String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaez
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzs(str);
                }
            });
        }
    }

    public final void zzi(final zzji zzjiVar) {
        zzjiVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafa
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzt(zzjiVar);
                }
            });
        }
    }

    public final void zzj(final Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzu(exc);
                }
            });
        }
    }

    public final void zzk(final zzjg zzjgVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzv(zzjgVar);
                }
            });
        }
    }

    public final /* synthetic */ void zzl(zzji zzjiVar) {
        String str = zzfq.zza;
        this.zzb.zzb(zzjiVar);
    }

    public final /* synthetic */ void zzm(String str, long j, long j2) {
        String str2 = zzfq.zza;
        this.zzb.zzc(str, j, j2);
    }

    public final /* synthetic */ void zzn(zzv zzvVar, zzjj zzjjVar) {
        String str = zzfq.zza;
        this.zzb.zzd(zzvVar, zzjjVar);
    }

    public final /* synthetic */ void zzo(int i2, long j) {
        String str = zzfq.zza;
        this.zzb.zze(i2, j);
    }

    public final /* synthetic */ void zzp(long j, int i2) {
        String str = zzfq.zza;
        this.zzb.zzj(j, i2);
    }

    public final /* synthetic */ void zzq(zzbv zzbvVar) {
        String str = zzfq.zza;
        this.zzb.zzf(zzbvVar);
    }

    public final /* synthetic */ void zzr(Object obj, long j) {
        String str = zzfq.zza;
        this.zzb.zzg(obj, j);
    }

    public final /* synthetic */ void zzs(String str) {
        String str2 = zzfq.zza;
        this.zzb.zzh(str);
    }

    public final /* synthetic */ void zzt(zzji zzjiVar) {
        zzjiVar.zza();
        String str = zzfq.zza;
        this.zzb.zzi(zzjiVar);
    }

    public final /* synthetic */ void zzu(Exception exc) {
        String str = zzfq.zza;
        this.zzb.zzk(exc);
    }

    public final /* synthetic */ void zzv(zzjg zzjgVar) {
        String str = zzfq.zza;
        this.zzb.zzz(zzjgVar);
    }
}

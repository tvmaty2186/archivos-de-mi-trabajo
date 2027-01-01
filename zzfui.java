package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfui {
    final AtomicBoolean zza = new AtomicBoolean(false);
    final Map zzb = new LinkedHashMap();
    final AtomicBoolean zzc = new AtomicBoolean(false);
    private final com.google.android.gms.ads.internal.util.zzg zzd;

    @Nullable
    private ScheduledFuture zze;
    private final ScheduledExecutorService zzf;
    private final zzfuy zzg;
    private final Clock zzh;

    public zzfui(com.google.android.gms.ads.internal.util.zzg zzgVar, ScheduledExecutorService scheduledExecutorService, zzfuy zzfuyVar, Clock clock) {
        this.zzd = zzgVar;
        this.zzf = scheduledExecutorService;
        this.zzg = zzfuyVar;
        this.zzh = clock;
    }

    private final boolean zzA(zzfvw zzfvwVar) {
        if (this.zza.get() || zzfvwVar.zzt() != 0 || !zzfvwVar.zzu()) {
            return false;
        }
        zzfvwVar.zze();
        return true;
    }

    private final int zzq() {
        int iZzR = this.zzd.zzR();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzS)).booleanValue() && iZzR > 0) {
            return iZzR;
        }
        return ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzad)).intValue();
    }

    private static String zzr(String str, AdFormat adFormat) {
        return str + ":" + adFormat;
    }

    private final void zzs(final zzfvw zzfvwVar) {
        if (zzfvwVar.zzt() > 0 || zzfvwVar.zzw()) {
            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzftz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzi(zzfvwVar);
                }
            });
        }
        this.zza.set(true);
        synchronized (this) {
            try {
                ScheduledFuture scheduledFuture = this.zze;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.zze = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zzc.set(true);
    }

    private final boolean zzt(zzfvw zzfvwVar) {
        boolean z;
        AdFormat adFormatZzq = zzfvwVar.zzq();
        if (adFormatZzq == null) {
            return true;
        }
        Map map = this.zzb;
        synchronized (map) {
            z = !map.containsKey(zzr(zzfvwVar.zzp(), adFormatZzq));
        }
        return z;
    }

    private final boolean zzu() {
        zzgzb zzgzbVarZzp;
        Map map = this.zzb;
        synchronized (map) {
            zzgzbVarZzp = zzgzb.zzp(map.values());
        }
        int size = zzgzbVarZzp.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzfvw zzfvwVar = (zzfvw) zzgzbVarZzp.get(i2);
            if (zzfvwVar.zzt() == 0 && zzfvwVar.zzu()) {
                return true;
            }
        }
        return false;
    }

    private final void zzv(long j) {
        if (this.zzc.compareAndSet(false, true)) {
            synchronized (this) {
                ScheduledExecutorService scheduledExecutorService = this.zzf;
                try {
                    if (j > 0) {
                        this.zze = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfuc
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzl();
                            }
                        }, j, TimeUnit.MILLISECONDS);
                    } else {
                        scheduledExecutorService.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfub
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzk();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzn() {
        zzfvw zzfvwVar;
        zzgzb zzgzbVarZzp;
        if (this.zza.get()) {
            return;
        }
        synchronized (this) {
            zzfvwVar = null;
            this.zze = null;
        }
        int iZzq = zzq();
        if (zzg() < iZzq || zzu()) {
            Map map = this.zzb;
            synchronized (map) {
                zzgzbVarZzp = zzgzb.zzp(map.values());
            }
            int size = zzgzbVarZzp.size();
            double d = Double.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                zzfvw zzfvwVar2 = (zzfvw) zzgzbVarZzp.get(i2);
                if (zzfvwVar2.zzu()) {
                    double dZzt = ((double) zzfvwVar2.zzt()) / ((double) zzfvwVar2.zzs());
                    if (dZzt < d) {
                        d = dZzt;
                    }
                    if (dZzt < d) {
                        zzfvwVar = zzfvwVar2;
                    }
                }
            }
            if (zzfvwVar != null) {
                zzfvwVar.zze();
                if (zzfvwVar.zzt() > 0) {
                    this.zzg.zzq(this.zzh.currentTimeMillis(), zzfvwVar.zzp(), zzfvwVar.zzr(), zzfvwVar.zzq(), zzfvwVar.zzs(), zzfvwVar.zzt(), zzg(), iZzq);
                }
            }
            if (zzg() >= iZzq) {
                zzy();
            }
            if (zzg() < iZzq || zzu()) {
                if (zzu()) {
                    this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfud
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzm();
                        }
                    });
                    return;
                }
                synchronized (this) {
                    this.zze = this.zzf.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfue
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzn();
                        }
                    }, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaf)).longValue(), TimeUnit.MILLISECONDS);
                }
                return;
            }
        } else {
            zzy();
        }
        this.zzc.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
    public final void zzh() {
        this.zza.set(false);
        zzn();
    }

    private final void zzy() {
        int size;
        Map map = this.zzb;
        synchronized (map) {
            size = map.size();
        }
        this.zzg.zzs(this.zzh.currentTimeMillis(), zzq(), size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public final void zzj(zzfvw zzfvwVar, int i2) {
        this.zzg.zzr(this.zzh.currentTimeMillis(), zzfvwVar.zzp(), zzfvwVar.zzr(), zzfvwVar.zzq(), zzfvwVar.zzs(), zzfvwVar.zzt(), i2, zzg(), zzq());
    }

    public final void zza(zzfvw zzfvwVar) {
        int i2 = 1;
        if (zzfvwVar.zzt() <= 0 && !zzfvwVar.zzw()) {
            i2 = 0;
        }
        zzd(zzfvwVar, i2);
    }

    public final void zzb(zzfvw zzfvwVar) {
        if (zzt(zzfvwVar)) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzY)).booleanValue()) {
            zzs(zzfvwVar);
            return;
        }
        long jZzC = zzfvwVar.zzC();
        if (jZzC <= 0) {
            zza(zzfvwVar);
            return;
        }
        zzs(zzfvwVar);
        synchronized (this) {
            this.zze = this.zzf.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfuh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzh();
                }
            }, jZzC, TimeUnit.MILLISECONDS);
        }
    }

    public final void zzc(zzfvw zzfvwVar, boolean z) {
        this.zzg.zzu(this.zzh.currentTimeMillis(), zzfvwVar.zzq(), zzfvwVar.zzp(), zzfvwVar.zzr(), z);
        zzh();
    }

    public final void zzd(final zzfvw zzfvwVar, final int i2) {
        if (zzt(zzfvwVar)) {
            return;
        }
        if (i2 > 0) {
            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfua
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzj(zzfvwVar, i2);
                }
            });
        }
        if (!zzA(zzfvwVar)) {
            zzv(0L);
        } else {
            zzv(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzae)).longValue());
        }
    }

    public final void zze(String str, AdFormat adFormat, final zzfvw zzfvwVar) {
        Map map = this.zzb;
        String strZzr = zzr(str, adFormat);
        synchronized (map) {
            if (map.containsKey(strZzr)) {
                return;
            }
            map.put(strZzr, zzfvwVar);
            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfuf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzo(zzfvwVar);
                }
            });
        }
    }

    public final void zzf(final zzfvw zzfvwVar) {
        AdFormat adFormatZzq = zzfvwVar.zzq();
        if (adFormatZzq == null) {
            return;
        }
        String strZzr = zzr(zzfvwVar.zzp(), adFormatZzq);
        Map map = this.zzb;
        synchronized (map) {
            if (map.containsKey(strZzr)) {
                map.remove(strZzr);
                final int iZzx = zzfvwVar.zzx();
                this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfug
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzp(iZzx, zzfvwVar);
                    }
                });
            }
        }
    }

    public final int zzg() {
        zzgzb zzgzbVarZzp;
        Map map = this.zzb;
        synchronized (map) {
            zzgzbVarZzp = zzgzb.zzp(map.values());
        }
        int size = zzgzbVarZzp.size();
        int iZzx = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzx += ((zzfvw) zzgzbVarZzp.get(i2)).zzx();
        }
        return iZzx;
    }

    public final /* synthetic */ void zzi(zzfvw zzfvwVar) {
        zzj(zzfvwVar, 1);
    }

    public final /* synthetic */ void zzo(zzfvw zzfvwVar) {
        zzA(zzfvwVar);
        zzv(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzae)).longValue());
    }

    public final /* synthetic */ void zzp(int i2, zzfvw zzfvwVar) {
        if (i2 > 0) {
            zzj(zzfvwVar, i2);
        }
        zzv(0L);
    }
}

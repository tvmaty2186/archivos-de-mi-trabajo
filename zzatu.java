package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzatu extends Thread {
    private final BlockingQueue zza;
    private final zzatt zzb;
    private final zzatk zzc;
    private volatile boolean zzd = false;
    private final zzatr zze;

    public zzatu(BlockingQueue blockingQueue, zzatt zzattVar, zzatk zzatkVar, zzatr zzatrVar) {
        this.zza = blockingQueue;
        this.zzb = zzattVar;
        this.zzc = zzatkVar;
        this.zze = zzatrVar;
    }

    private void zzb() throws InterruptedException {
        zzaua zzauaVar = (zzaua) this.zza.take();
        SystemClock.elapsedRealtime();
        zzauaVar.zze(3);
        try {
            try {
                zzauaVar.zzc("network-queue-take");
                zzauaVar.zzl();
                TrafficStats.setThreadStatsTag(zzauaVar.zzb());
                zzatw zzatwVarZza = this.zzb.zza(zzauaVar);
                zzauaVar.zzc("network-http-complete");
                if (zzatwVarZza.zze && zzauaVar.zzq()) {
                    zzauaVar.zzd("not-modified");
                    zzauaVar.zzw();
                } else {
                    zzaug zzaugVarZzr = zzauaVar.zzr(zzatwVarZza);
                    zzauaVar.zzc("network-parse-complete");
                    zzatj zzatjVar = zzaugVarZzr.zzb;
                    if (zzatjVar != null) {
                        this.zzc.zzb(zzauaVar.zzi(), zzatjVar);
                        zzauaVar.zzc("network-cache-written");
                    }
                    zzauaVar.zzp();
                    this.zze.zza(zzauaVar, zzaugVarZzr, null);
                    zzauaVar.zzv(zzaugVarZzr);
                }
            } catch (zzauj e) {
                SystemClock.elapsedRealtime();
                this.zze.zzb(zzauaVar, e);
                zzauaVar.zzw();
            } catch (Exception e2) {
                zzaum.zzd(e2, "Unhandled exception %s", e2.toString());
                zzauj zzaujVar = new zzauj(e2);
                SystemClock.elapsedRealtime();
                this.zze.zzb(zzauaVar, zzaujVar);
                zzauaVar.zzw();
            }
        } finally {
            zzauaVar.zze(4);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                zzb();
            } catch (InterruptedException unused) {
                if (this.zzd) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzaum.zzc("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zza() {
        this.zzd = true;
        interrupt();
    }
}

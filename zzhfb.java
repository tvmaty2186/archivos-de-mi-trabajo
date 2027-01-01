package com.google.android.gms.internal.ads;

import defpackage.ij6;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhfb implements Runnable {
    Runnable zza;
    final /* synthetic */ zzhfc zzb;

    public /* synthetic */ zzhfb(zzhfc zzhfcVar, byte[] bArr) {
        Objects.requireNonNull(zzhfcVar);
        this.zzb = zzhfcVar;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r3 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
    
        r3 = r3 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        r12.zza.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r12.zza = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0061, code lost:
    
        r5 = com.google.android.gms.internal.ads.zzhfc.zza.zza();
        r6 = java.util.logging.Level.SEVERE;
        r0 = java.lang.String.valueOf(r12.zza);
        r11 = new java.lang.StringBuilder(r0.length() + 35);
        r11.append("Exception while executing runnable ");
        r11.append(r0);
        r5.logp(r6, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", r11.toString(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008d, code lost:
    
        r12.zza = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0090, code lost:
    
        r12.zza = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r12 = this;
            r1 = 1
            java.lang.String r2 = "Exception while executing runnable "
            r0 = 0
            r3 = r0
        L5:
            com.google.android.gms.internal.ads.zzhfc r4 = r12.zzb     // Catch: java.lang.Throwable -> L5b
            java.util.Deque r5 = r4.zzb()     // Catch: java.lang.Throwable -> L5b
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L5b
            if (r0 != 0) goto L33
            int r0 = r4.zze()     // Catch: java.lang.Throwable -> L23
            r6 = 4
            if (r0 != r6) goto L26
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L4a
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L20
            r0.interrupt()     // Catch: java.lang.Error -> L20
            goto L4a
        L20:
            r0 = move-exception
            goto L9f
        L23:
            r0 = move-exception
            goto L93
        L26:
            long r7 = r4.zzc()     // Catch: java.lang.Throwable -> L23
            r9 = 1
            long r7 = r7 + r9
            r4.zzd(r7)     // Catch: java.lang.Throwable -> L23
            r4.zzf(r6)     // Catch: java.lang.Throwable -> L23
        L33:
            java.util.Deque r0 = r4.zzb()     // Catch: java.lang.Throwable -> L23
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L23
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L23
            r12.zza = r0     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L4b
            com.google.android.gms.internal.ads.zzhfc r0 = r12.zzb     // Catch: java.lang.Throwable -> L23
            r0.zzf(r1)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L4a
            goto L18
        L4a:
            return
        L4b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5b
            r3 = r3 | r0
            r4 = 0
            java.lang.Runnable r0 = r12.zza     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r0.run()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r12.zza = r4     // Catch: java.lang.Throwable -> L5b
        L59:
            r0 = r1
            goto L5
        L5b:
            r0 = move-exception
            goto L95
        L5d:
            r0 = move-exception
            goto L90
        L5f:
            r0 = move-exception
            r10 = r0
            com.google.android.gms.internal.ads.zzhep r0 = com.google.android.gms.internal.ads.zzhfc.zza()     // Catch: java.lang.Throwable -> L5d
            java.util.logging.Logger r5 = r0.zza()     // Catch: java.lang.Throwable -> L5d
            java.util.logging.Level r6 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5d
            java.lang.String r7 = "com.google.common.util.concurrent.SequentialExecutor$QueueWorker"
            java.lang.String r8 = "workOnQueue"
            java.lang.Runnable r0 = r12.zza     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L5d
            int r9 = r0.length()     // Catch: java.lang.Throwable -> L5d
            int r9 = r9 + 35
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d
            r11.<init>(r9)     // Catch: java.lang.Throwable -> L5d
            r11.append(r2)     // Catch: java.lang.Throwable -> L5d
            r11.append(r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Throwable -> L5d
            r5.logp(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5d
            r12.zza = r4     // Catch: java.lang.Throwable -> L5b
            goto L59
        L90:
            r12.zza = r4     // Catch: java.lang.Throwable -> L5b
            throw r0     // Catch: java.lang.Throwable -> L5b
        L93:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            throw r0     // Catch: java.lang.Throwable -> L5b
        L95:
            if (r3 == 0) goto L9e
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L20
            r2.interrupt()     // Catch: java.lang.Error -> L20
        L9e:
            throw r0     // Catch: java.lang.Error -> L20
        L9f:
            com.google.android.gms.internal.ads.zzhfc r12 = r12.zzb
            java.util.Deque r2 = r12.zzb()
            monitor-enter(r2)
            r12.zzf(r1)     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lab
            throw r0
        Lab:
            r0 = move-exception
            r12 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lab
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhfb.run():void");
    }

    public final String toString() {
        String str;
        Runnable runnable = this.zza;
        if (runnable != null) {
            String string = runnable.toString();
            return ij6.q(new StringBuilder(string.length() + 34), "SequentialExecutorWorker{running=", string, "}");
        }
        int iZze = this.zzb.zze();
        if (iZze == 1) {
            str = "IDLE";
        } else if (iZze == 2) {
            str = "QUEUING";
        } else if (iZze != 3) {
            str = iZze != 4 ? "null" : "RUNNING";
        } else {
            str = "QUEUED";
        }
        return ij6.q(new StringBuilder(str.length() + 32), "SequentialExecutorWorker{state=", str, "}");
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfep implements zzfdv {
    private final com.google.android.gms.ads.internal.util.zzg zza;
    private final Context zzb;
    private final zzher zzc;
    private final ScheduledExecutorService zzd;
    private final zzenb zze;
    private final zzfmj zzf;
    private final VersionInfoParcel zzg;

    public zzfep(com.google.android.gms.ads.internal.util.zzg zzgVar, Context context, zzher zzherVar, ScheduledExecutorService scheduledExecutorService, zzenb zzenbVar, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel) {
        this.zza = zzgVar;
        this.zzb = context;
        this.zzc = zzherVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzenbVar;
        this.zzf = zzfmjVar;
        this.zzg = versionInfoParcel;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a0, code lost:
    
        if (java.util.Arrays.asList(r1.split(",")).contains(r5.zzb.getPackageName()) != false) goto L30;
     */
    @Override // com.google.android.gms.internal.ads.zzfdv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.zu5 zza() {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfep.zza():zu5");
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 56;
    }

    public final /* synthetic */ zu5 zzc(final Throwable th) {
        zzfeq zzfeqVar;
        this.zzc.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfen
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmi)).booleanValue();
                Throwable th2 = th;
                if (zBooleanValue) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzj(th2, "TopicsSignalUnsampled.fetchTopicsSignal");
                } else {
                    com.google.android.gms.ads.internal.zzt.zzh().zzi(th2, "TopicsSignal.fetchTopicsSignal");
                }
            }
        });
        if (th instanceof SecurityException) {
            zzfeqVar = new zzfeq("", 2, null);
        } else if (th instanceof IllegalStateException) {
            zzfeqVar = new zzfeq("", 3, null);
        } else if (th instanceof IllegalArgumentException) {
            zzfeqVar = new zzfeq("", 4, null);
        } else {
            zzfeqVar = th instanceof TimeoutException ? new zzfeq("", 5, null) : new zzfeq("", 0, null);
        }
        return zzheh.zza(zzfeqVar);
    }
}

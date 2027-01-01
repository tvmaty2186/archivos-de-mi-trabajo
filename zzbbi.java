package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbbi {
    protected volatile Boolean zzb;
    private final zzbcr zzc;
    private static final ConditionVariable zzd = new ConditionVariable();
    protected static volatile zzgbu zza = null;
    private static volatile Random zze = null;

    public zzbbi(zzbcr zzbcrVar) {
        this.zzc = zzbcrVar;
        zzbcrVar.zzd().execute(new zzbbh(this));
    }

    public static final int zzd() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (zze == null) {
                synchronized (zzbbi.class) {
                    try {
                        if (zze == null) {
                            zze = new Random();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return zze.nextInt();
        }
    }

    public final void zza(int i2, int i3, long j, String str, Exception exc) {
        try {
            zzd.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzaxp zzaxpVarZza = zzaxt.zza();
            zzaxpVarZza.zza(this.zzc.zza.getPackageName());
            zzaxpVarZza.zzb(j);
            if (str != null) {
                zzaxpVarZza.zze(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zzaxpVarZza.zzc(stringWriter.toString());
                zzaxpVarZza.zzd(exc.getClass().getName());
            }
            zzgbt zzgbtVarZza = zza.zza(((zzaxt) zzaxpVarZza.zzbu()).zzaN());
            zzgbtVarZza.zzc(i2);
            if (i3 != -1) {
                zzgbtVarZza.zzb(i3);
            }
            zzgbtVarZza.zza();
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ zzbcr zzb() {
        return this.zzc;
    }
}
